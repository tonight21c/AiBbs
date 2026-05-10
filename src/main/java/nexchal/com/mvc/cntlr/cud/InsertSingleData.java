package nexchal.com.mvc.cntlr.cud;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.ModelMap;
import nexchal.com.dao.NcAbstractDAO;

import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.data.cud.InsDataProcess;

import nexchal.com.util.RequestParamMapbuilder;

public class InsertSingleData extends CntlrCom
{
	
	public InsertSingleData(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		// TODO Auto-generated constructor stub

		super(request, response, dao);
	}
	
	public InsertSingleData(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		// TODO Auto-generated constructor stub

		super(request, response, dao, url);
	}
	
	/**
	 * 
	 * @param model
	 * @param paramMap
	 * @param class1
	 * @param request
	 * @throws Exception
	 */
	public Integer action(ModelMap model) throws Exception
	{
		// TODO Auto-generated method stub
		Map<String, Object> paramMap = new RequestParamMapbuilder(getRequest()).build();
		return doConcrete(model, paramMap);
	}

	@Override
	public Integer action(ModelMap model, Map<String, Object> paramMap) throws Exception
	{
		// TODO Auto-generated method stub
		return doConcrete(model, paramMap);
	}

	@Override
	protected Integer doConcrete(ModelMap model, Map<String, Object> paramMap) throws Exception
	{
		// TODO Auto-generated method stub	
		
		InsDataProcess facade = new InsDataProcess(this);
		int generatedKey = facade.insertData(paramMap);
		
		// key field 추출 클래스를 활용하여 key field 가져오기
//		KeyFieldExtractor extractor = new KeyFieldExtractor();		
//		String keyField = extractor.extract(props);
		
//		logger.info("keyField  : " + keyField);
//		model.addAttribute(MetaDataConf.REDIRECT_KEY_PARAM, keyField + "=" + generatedKey);
//		model.addFlashAttribute(keyField, generatedKey);
		
		return generatedKey;
	}
}
