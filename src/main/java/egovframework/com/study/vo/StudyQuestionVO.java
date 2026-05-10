package egovframework.com.study.vo;

import java.io.Serializable;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class StudyQuestionVO extends StudySubjectVO implements Serializable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final ObjectMapper mapper = new ObjectMapper();

	private String questionTxt;
	private String tbStudyQuestionMSq;
	private String correctAnswer;
	private String correctAnswerSum;
	private String userAnswer;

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

	public String getQuestionTxt()
	{
		return questionTxt;
	}

	public void setQuestionTxt(String questionTxt)
	{
		this.questionTxt = questionTxt;
	}

	public String getTbStudyQuestionMSq()
	{
		return tbStudyQuestionMSq;
	}

	public void setTbStudyQuestionMSq(String tbStudyQuestionMSq)
	{
		this.tbStudyQuestionMSq = tbStudyQuestionMSq;
	}

	public String getCorrectAnswer()
	{
		return correctAnswer;
	}

	public void setCorrectAnswer(String correctAnswer)
	{
		this.correctAnswer = correctAnswer;
	}

	public String getCorrectAnswerSum()
	{
		return correctAnswerSum;
	}

	public void setCorrectAnswerSum(String correctAnswerSum)
	{
		this.correctAnswerSum = correctAnswerSum;
	}

	public String getUserAnswer()
	{
		return userAnswer;
	}

	public void setUserAnswer(String userAnswer)
	{
		this.userAnswer = userAnswer;
	}
}
