package egovframework.com.study.vo;

import java.io.Serializable;

import nexchal.com.data.vo.CommonDataVO;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class StudySubjectVO extends CommonDataVO implements Serializable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final ObjectMapper mapper = new ObjectMapper();

	private String tbStudySubjectMSq;
	private String subjectNm;
	private String day1StudyYn;
	private String day2StudyYn;
	private String day3StudyYn;
	private String unknownYn;
	
	private String finishYn;
	private String categoryId;
	private String questionCnt;
	private String subjectPriority;

	@Override
	public String toString()
	{
		try
		{
			return mapper.writeValueAsString(this);
		} catch (JsonProcessingException e)
		{
			return "{}";
		}
	}

	public String getTbStudySubjectMSq()
	{
		return tbStudySubjectMSq;
	}

	public void setTbStudySubjectMSq(String tbStudySubjectMSq)
	{
		this.tbStudySubjectMSq = tbStudySubjectMSq;
	}

	public String getSubjectNm()
	{
		return subjectNm;
	}

	public void setSubjectNm(String subjectNm)
	{
		this.subjectNm = subjectNm;
	}

	public String getDay1StudyYn()
	{
		return day1StudyYn;
	}

	public void setDay1StudyYn(String day1StudyYn)
	{
		this.day1StudyYn = day1StudyYn;
	}

	public String getDay2StudyYn()
	{
		return day2StudyYn;
	}

	public void setDay2StudyYn(String day2StudyYn)
	{
		this.day2StudyYn = day2StudyYn;
	}

	public String getDay3StudyYn()
	{
		return day3StudyYn;
	}

	public void setDay3StudyYn(String day3StudyYn)
	{
		this.day3StudyYn = day3StudyYn;
	}

	public String getFinishYn()
	{
		return finishYn;
	}

	public void setFinishYn(String finishYn)
	{
		this.finishYn = finishYn;
	}

	public String getCategoryId()
	{
		return categoryId;
	}

	public void setCategoryId(String categoryId)
	{
		this.categoryId = categoryId;
	}

	public String getQuestionCnt()
	{
		return questionCnt;
	}

	public void setQuestionCnt(String questionCnt)
	{
		this.questionCnt = questionCnt;
	}

	public String getUnknownYn()
	{
		return unknownYn;
	}

	public void setUnknownYn(String unknownYn)
	{
		this.unknownYn = unknownYn;
	}

	public String getSubjectPriority()
	{
		return subjectPriority;
	}

	public void setSubjectPriority(String subjectPriority)
	{
		this.subjectPriority = subjectPriority;
	}
}
