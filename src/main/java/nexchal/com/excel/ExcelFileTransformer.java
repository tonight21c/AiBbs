package nexchal.com.excel;

import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellAddress;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nexchal.com.excel.vo.ExcelColumnVO;
import nexchal.com.excel.vo.ExcelUploadDetail;
import nexchal.com.math.NumericChecker;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;

public class ExcelFileTransformer
{

	private XSSFWorkbook workbook = null;

	public static final String VAR_NAME = "var_name";
	public static final String EXCEL_COLUMN_HEADER = "excel_column_header";
	public static final String CELL_ADDRESS = "cell_address";
	
	private static final Logger logger = LoggerFactory.getLogger(ExcelFileTransformer.class);

	public ExcelFileTransformer(XSSFWorkbook workbook)
	{
		this.workbook = workbook;
	}

	/**
	 * 주소를 활용하여 데이터를 가져온다. 엑셀 주소는 대문자로 통일한다.
	 * 
	 * @param columnInfo
	 * @return
	 * @throws Exception
	 */
	public List<Map<String, Object>> transformToList(List<ExcelUploadDetail> columnInfoLst, int sheetIdx) throws RuntimeException, IOException
	{
		List<Map<String, Object>> dataList = new ArrayList<Map<String, Object>>();

		XSSFSheet sheetAt = workbook.getSheetAt(sheetIdx);
		Iterator<Row> rowIterator = sheetAt.rowIterator();

		Map<String, String> scanData = new LinkedHashMap<String, String>();

		Map<String, Object> rowData = new LinkedHashMap<String, Object>();

		while (rowIterator.hasNext())
		{
			Row row = rowIterator.next();

			Iterator<Cell> cellIterator = row.cellIterator();

			while (cellIterator.hasNext())
			{
				Cell cell = cellIterator.next();
				CellAddress cellAddr = cell.getAddress();
				String value = getCellValue(cell);

				scanData.put(cellAddr.toString().toUpperCase(), value);
			}
			// System.out.println(rowData);

		}

		for (ExcelUploadDetail columnInfo : columnInfoLst)
		{
			// 엑셀 데이터 주소
			Object cellAddress = columnInfo.getCellAddress();
			// 필드의 컬럼 컬럼 이름을 가져온다.
			Object tblColumnName = columnInfo.getVarName();

			if (cellAddress != null && tblColumnName != null)
			{
				String sCellAddress = cellAddress.toString();
				String sTblColumnName = tblColumnName.toString();
				sCellAddress = sCellAddress.toUpperCase(); // 대문자로 통일한다.
				String cellData = scanData.get(sCellAddress);
				rowData.put(sTblColumnName, cellData);
			}
		}
		dataList.add(rowData);

		return dataList;
	}

	/**
	 * 컬럼 정보 목록을 가져와서 데이터 리스트를 변환한다.
	 * 
	 * @param columnInfo
	 * @return
	 * @throws Exception
	 */
	public List<Map<String, Object>> transformToList(List<ExcelUploadDetail> columnInfo, int sheetIdx, int startRow,
			 int header_row_start, int header_row_end) throws RuntimeException, IOException
	{
		List<Map<String, Object>> dataList = new ArrayList<Map<String, Object>>();

		Iterator<Row> rowIterator = workbook.getSheetAt(sheetIdx).rowIterator(); // sheet index 를 활용하여 row Iterator 를 추출 한다.

		logger.info("columnInfo : " + columnInfo);

		List<ExcelColumnVO> columnInfoLst = new ArrayList<ExcelColumnVO>();
		ExcelColumnExtractor columnExtractor = null;

		while (rowIterator.hasNext())
		{
			Row row = rowIterator.next();

			int rowNum = row.getRowNum();

//			System.out.println("rowNum : " + rowNum);
//			System.out.println("startRow : " + startRow);
			

			if ( header_row_start <= rowNum && rowNum <= header_row_end)
			{
				List<ExcelColumnVO> rowHeaderExtracted = buildColumnInfoAtRow(row, columnInfo, VAR_NAME, EXCEL_COLUMN_HEADER);		
				columnInfoLst.addAll(rowHeaderExtracted);
				//logger.info("rowHeader : " + columnInfoLst);
				
				if(rowNum == header_row_end) {
					columnExtractor = new ExcelColumnExtractor(columnInfoLst);
				}
				
				continue;
			}
			
			
			if(columnInfoLst == null) continue;

			//System.out.println(rowHeader);

			Iterator<Cell> cellIterator = row.cellIterator();
			
			// 추가할 밀어넣을 행 데이터 객체
			Map<String, Object> rowData = new LinkedHashMap<String, Object>();
			
			
			
			// Iterator 패턴을 활용하며
			while(cellIterator.hasNext() && columnExtractor != null)
			{
				Cell cell = cellIterator.next(); 

				int columnIdx = cell.getColumnIndex();
				
				String value = getCellValue(cell);
				
				ExcelColumnVO excelHeader = columnExtractor.getHeaderAtColIdx(columnIdx);

				if (value != null && !"".equals(value) && excelHeader != null)
					rowData.put(excelHeader.getVarName(), value);
			}
			// System.out.println(rowData);
			if(!containsNullData(rowData))dataList.add(rowData);
		}

		return dataList;
	}
	
	/**
	 * 
	 * @param checkData
	 * @return
	 */
	public static boolean containsNullData(Map<String,Object> checkData)
	{
		Set<String> keySet = checkData.keySet();		
		int cnt = 0;		
		for(String key : keySet)
		{
			Object data = checkData.get(key);			
			if(data==null || "false".equals(data)) cnt++;
			
			if(data!=null)
			{
				String sData = data.toString();
				sData = sData.trim();
				if("".equals(sData)) cnt++;
			}
			
		}
		return (cnt == keySet.size());
	}

	/**
	 * 
	 * @param row
	 * @param columnInfoLst
	 * @param columnNameKey
	 * @param headerNameKey
	 * @return
	 */
	public List<ExcelColumnVO> buildColumnInfoAtRow(Row row, List<ExcelUploadDetail> columnInfoLst, String columnNameKey, String headerNameKey) throws RuntimeException
	{
		Iterator<Cell> cellIterator = row.cellIterator();

		List<ExcelColumnVO> rowHeader = new ArrayList<ExcelColumnVO>();
		while (cellIterator.hasNext())
		{
			Cell cell = cellIterator.next();
			
			int idx = cell.getColumnIndex();

			String cellValue = getCellValue(cell);
			Object columnName = null;

			for (ExcelUploadDetail columnInfo : columnInfoLst)
			{
				String headerName = columnInfo.getExcelColumnHeader();
				if (cellValue != null && cellValue.equals(headerName))
				{
					columnName = columnInfo.getVarName(); 
					break;
				}
			}
			if (columnName != null) {
				rowHeader.add(new ExcelColumnVO(idx, columnName.toString()));
			}
				
		}

		return rowHeader;
	}

	/**
	 * cell 값 가져오기
	 * 
	 * @param cell
	 * @return
	 */
	public String getCellValue(Cell cell)
	{
		String value = "";
		CellType ct = cell.getCellType();
		
		//logger.info("cellType:"+ ct);
		
		if (ct == CellType.FORMULA)
		{
			value = cell.getCellFormula();
		}
		else if (ct == CellType.NUMERIC && DateUtil.isCellDateFormatted(cell))
		{				
			Date tempDate = cell.getDateCellValue();

			value = new SimpleDateFormat("yyyy-MM-dd").format(tempDate);			
		}
		else if (ct == CellType.NUMERIC)
		{				
			double numeircNum = cell.getNumericCellValue();			
			if(NumericChecker.isInteger(numeircNum))
			{
				value = ((int)numeircNum) + "";
			}
			else
			{
				value = numeircNum + "";
			}
			
			
		}		
		else if (ct == CellType.STRING)
		{
			value = cell.getStringCellValue() + "";
		} 
		else if (ct == CellType.BLANK)
		{
			value = cell.getBooleanCellValue() + "";
		} 
		else if (ct == CellType.ERROR)
		{
			value = cell.getErrorCellValue() + "";
		} 
		else if (ct == CellType.BOOLEAN)
		{
			value = cell.getBooleanCellValue() + "";
		}

		return value;
	}

}
