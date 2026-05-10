package nexchal.com.excel;

import java.util.List;

import nexchal.com.excel.vo.ExcelColumnVO;

public class ExcelColumnExtractor
{
	private final List<ExcelColumnVO> rowHeader;
	
	public ExcelColumnExtractor(final List<ExcelColumnVO> rowHeader)
	{
		this.rowHeader = rowHeader;
	}
	
	public ExcelColumnVO getHeaderAtColIdx(int columnIdx) 
	{
		if(rowHeader != null)
		{
			for(ExcelColumnVO tmp : rowHeader)
			{
				if(tmp.getIdx() == columnIdx) return tmp;
			}
		}		
		return null;
	}
}
