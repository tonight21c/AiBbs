package nexchal.com.excel;

import java.net.URLEncoder;
import java.util.Collection;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFRichTextString;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

public class ExcelDownloadView extends AbstractXlsxView
{

	public static final String EXCEL_DATA = "excel_data";
	public static final String EXCEL_META_DATA = "excel_meta_data";
	public static final String DATA_FORMAT_INT = "int";
	public static final String DATA_FORMAT_DATE = "date";
	public static final String DATA_FORMAT_FLOAT = "float";
	public static final String VAR_NAME = "var_name";
	public static final String DATA_FORMAT = "data_format";
	public static final String EXCEL_COLUMN_HEADER = "excel_column_header";
	
	

	private String excelFileName = null;

	private Workbook workbook;

	public ExcelDownloadView(String excelFileName) throws Exception
	{
		// TODO Auto-generated constructor stub

		if (excelFileName == null)
			throw new Exception("no Excel File Name");
		this.excelFileName = excelFileName;
	}

	@Override
	protected void buildExcelDocument(Map<String, Object> model, Workbook workbook, HttpServletRequest request, HttpServletResponse response) throws Exception
	{
		// TODO Auto-generated method stub
//		logger.info("엑셀 다운로드 시작");
//		logger.info(model);

		this.workbook = workbook;

		// 컬럼 정보 목록 가져오기 열의 제목 정보
		Collection<Map<String, Object>> columnInfoLst = null;
		if (model.get(EXCEL_META_DATA) instanceof Collection)
		{
			columnInfoLst = (Collection<Map<String, Object>>) model.get(EXCEL_META_DATA);
		}

		Collection<Map<String, Object>> dataLst = null;
		if (model.get(EXCEL_DATA) instanceof Collection)
		{
			dataLst = (Collection<Map<String, Object>>) model.get(EXCEL_DATA);
		}

		response.setContentType("ms-vnd/excel");
		response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(excelFileName, "UTF-8") + ";");

		Sheet aSheet = workbook.createSheet("Sheet1");

		setHeader(aSheet, columnInfoLst);
		setData(aSheet, columnInfoLst, dataLst);
	}

	/**
	 * 엑셀 파일 내 데이터 밀어넣기
	 * @param sheet
	 * @param columnInfoLst
	 * @param dataLst
	 */
	private void setData(Sheet sheet, Collection<Map<String, Object>> columnInfoLst, Collection<Map<String, Object>> dataLst)
	{

		CreationHelper helper = workbook.getCreationHelper();
		CellStyle numberStyle = getNumberStyle(helper);
		CellStyle intStyle = getIntStyle(helper);
		CellStyle dateStyle = getDateStyle(helper);
		CellStyle stringStyle = getStringStyle();

		; // Data

		Cell cell = null;
		Row row = null;

		if (dataLst != null && columnInfoLst != null)
		{

			for (Map<String, Object> tmp : dataLst) // 데이터 목록을 먼저 순환한다.
			{
				row = sheet.createRow(sheet.getLastRowNum() + 1);//새로운 행을 추가한다.

				int j = 0;
				for (Map<String, Object> columnTmp : columnInfoLst)
				{
					cell = row.createCell(j);
					cell.setCellStyle(stringStyle);

					// 엑셀 컬럼 이름
					Object tbl_column_name = columnTmp.get(VAR_NAME);
					Object dataFormat = columnTmp.get(DATA_FORMAT);

					// 값 가져오기
					Object dataValue = tmp.get(tbl_column_name);
					
					// 데이터 타입을 체크하여 셀 스타일을 적용한다.
					if(dataFormat != null)
					{
						switch(dataFormat.toString()) // Object 객체 유형이므로 문자열로 변환한다.
						{
							case DATA_FORMAT_INT: cell.setCellStyle(intStyle); break;
							case DATA_FORMAT_DATE: cell.setCellStyle(dateStyle); break;
							case DATA_FORMAT_FLOAT: cell.setCellStyle(numberStyle); break;
						}
					}
					
					// 컬럼 명과 데이터 값이 빈 값일 경우 셀의 값을 밀어 넣지 않는다.
					if (tbl_column_name != null && dataValue != null)
						cell.setCellValue(new XSSFRichTextString(dataValue.toString()));
					j++;
				}

				// 엑셀 컬럼 이름
				Object excel_column_name = tmp.get(EXCEL_COLUMN_HEADER);
				if (excel_column_name != null)
					cell.setCellValue(new XSSFRichTextString(excel_column_name.toString()));
			}

		}
	}

	/**
	 * <pre>
	 * Title Style
	 * </pre>
	 * 
	 * @param sheet
	 * @param model
	 */
	private void setHeader(Sheet aSheet, Collection<Map<String, Object>> columnInfoLst)
	{
		// excel 컬럼명

		Row row = aSheet.createRow(0);
		Cell cell = null;

		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle = getFontStyle(cellStyle, 13, true);
		cellStyle = getCellStyle(cellStyle, "center");
		cellStyle = getColorStyle(cellStyle, IndexedColors.GREY_25_PERCENT.getIndex());

		if (columnInfoLst != null) // 컬럼 정보가 null 이 아닐 경우
		{
			int i = 0;
			for (Map<String, Object> tmp : columnInfoLst)
			{
				cell = row.createCell(i);
				cell.setCellStyle(cellStyle);
				
				// 컬럼 너비
				Object column_width = tmp.get("column_width");
				
				if(column_width != null)
				{
					String sColumnWidth = column_width.toString();
					int iColumnWidth = Integer.parseInt(sColumnWidth);//열의 너비 문자열을 정수형으로 변환
					logger.info("iColumnWidth : " + iColumnWidth);
					aSheet.setColumnWidth(i, iColumnWidth);
				}
				

				// 엑셀 컬럼 이름
				Object excel_column_name = tmp.get(EXCEL_COLUMN_HEADER);
				if (excel_column_name != null)
					cell.setCellValue(new XSSFRichTextString(excel_column_name.toString()));
				i++;
			}
		}
	}

	/**
	 * <pre>
	 * Font Style
	 * </pre>
	 * 
	 * @param Sheet
	 */
	public CellStyle getFontStyle(CellStyle cellStyle, int fontSize, boolean boldYn)
	{
		Font font = workbook.createFont();
		font.setFontHeightInPoints((short) fontSize);
		font.setBold(boldYn);
		font.setFontName("Malgun Gothic");
		cellStyle.setFont(font);

		return cellStyle;
	}

	/**
	 * <pre>
	 * Color Style
	 * </pre>
	 * 
	 * @param Sheet
	 */
	public CellStyle getColorStyle(CellStyle cellStyle, short colorIdx)
	{
		cellStyle.setFillForegroundColor(colorIdx);
		cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
//		cellStyle.setFillBackgroundColor(IndexedColors.BLUE_GREY.getIndex());

//		cellStyle.setFillPattern(FillPatternType.FINE_DOTS);

		return cellStyle;
	}

	/**
	 * <pre>
	 * Font Style
	 * </pre>
	 * 
	 * @param Sheet
	 */
	private CellStyle getCellStyle(CellStyle cellStyle, String align)
	{
		if (align.equals("center"))
		{
			cellStyle.setAlignment(HorizontalAlignment.CENTER);
		} else if (align.equals("left"))
		{
			cellStyle.setAlignment(HorizontalAlignment.LEFT);
		} else if (align.equals("right"))
		{
			cellStyle.setAlignment(HorizontalAlignment.RIGHT);
		} else
		{
			cellStyle.setAlignment(HorizontalAlignment.CENTER);
		}

		cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		
		return cellStyle;
	}

	/**
	 * <pre>
	 * Cell Style - 문자열 스타일
	 * </pre>
	 * 
	 * @return
	 */
	private CellStyle getStringStyle()
	{
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setAlignment(HorizontalAlignment.LEFT);

		return cellStyle;
	}

	/**
	 * <pre>
	 * Cell Style - 숫자 스타일
	 * </pre>
	 * 
	 * @return
	 */
	private CellStyle getIntStyle(CreationHelper helper)
	{
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(helper.createDataFormat().getFormat("#,##0"));
		cellStyle.setAlignment(HorizontalAlignment.RIGHT);

		return cellStyle;
	}

	/**
	 * <pre>
	 * Cell Style - 숫자 스타일
	 * </pre>
	 * 
	 * @return
	 */
	private CellStyle getNumberStyle(CreationHelper helper)
	{
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(helper.createDataFormat().getFormat("#,##0.0#"));
		cellStyle.setAlignment(HorizontalAlignment.RIGHT);

		return cellStyle;
	}

	/**
	 * <pre>
	 * Cell Style - 날짜 스타일
	 * </pre>
	 * 
	 * @return
	 */
	private CellStyle getDateStyle(CreationHelper helper)
	{
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(helper.createDataFormat().getFormat("yyyy-mm-dd"));
		cellStyle.setAlignment(HorizontalAlignment.CENTER);

		return cellStyle;
	}
}
