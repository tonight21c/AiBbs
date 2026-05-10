package nexchal.com.mvc.cntlr.cud;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.ModelMap;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import egovframework.com.cmm.service.EgovFileMngService;
import egovframework.com.cmm.service.FileVO;
import nexchal.com.context.BeanFinder;
import nexchal.com.context.BeanNames;
import nexchal.com.dao.NcAbstractDAO;

import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.data.cud.InsDataProcess;
import nexchal.com.mvc.meta.vo.AtchFieldVO;
import nexchal.com.servlet.UrlExtractor;
import nexchal.com.util.EgovFileMngUtil;
import nexchal.com.util.RequestParamMapbuilder;
import nexchal.com.util.cache.CacheStorage;
import nexchal.com.var.CacheNames;
import nexchal.com.var.MetaDataConf;

/**
 * 
 * @author tonig
 *
 */
public class InsertSingleDataAndFileUpload extends CntlrCom
{
	private MultipartHttpServletRequest multiRequest;
	private EgovFileMngUtil fileUtil;
	private EgovFileMngService fileMngService;	
	
	public InsertSingleDataAndFileUpload(MultipartHttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		// TODO Auto-generated constructor stub

		super(request, response, dao);
		this.multiRequest = request;
		initUtil();
	}
	
	public InsertSingleDataAndFileUpload(MultipartHttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		// TODO Auto-generated constructor stub

		super(request, response, dao, url);
		this.multiRequest = request;
		initUtil();
	}
	
	private void initUtil()
	{
		this.fileUtil = (EgovFileMngUtil)BeanFinder.getBean(request, "EgovFileMngUtil");
		this.fileMngService = (EgovFileMngService)BeanFinder.getBean(request, "EgovFileMngService");
	}
	
	/**
	 * 
	 * @param model
	 * @param paramMap
	 * @param class1
	 * @param request
	 * @throws Exception
	 */
	public Boolean action(ModelMap model) throws Exception
	{
		// TODO Auto-generated method stub
		Map<String, Object> paramMap = new RequestParamMapbuilder(getRequest()).build();
		return doConcrete(model, paramMap);
	}

	@Override
	public Boolean action(ModelMap model, Map<String, Object> paramMap) throws Exception
	{
		// TODO Auto-generated method stub
		return doConcrete(model, paramMap);
	}

	@Override
	protected Boolean doConcrete(ModelMap model, Map<String, Object> paramMap) throws Exception
	{
		// TODO Auto-generated method stub	
		try
		{
			// URL 추출
			String url = getUrl();
			
			if( url == null || "".equals(url)) url = UrlExtractor.getInstance().getUrl(request, false);
			
			// 첨부 필드 정보
			AtchFieldVO vo = new AtchFieldVO();
			vo.setUrl(url);
			
			CacheStorage cacheStorage = (CacheStorage)BeanFinder.getBean(request, BeanNames.CACHE_STORAGE) ;
			
			// url 을 활용하여 첨부파일 리스트 정보 가져오기
			List<AtchFieldVO> atchFieldLst = dao.selectCachedList(cacheStorage, CacheNames.ATCH_FILE_FIELD ,MetaDataConf.SELECT_ATCH_FIELD_ID, vo);
			
			final Map<String, MultipartFile> files = multiRequest.getFileMap();
			
			Set<String> keySet = files.keySet();
			
			// 첨부파일 관련된 텥이블 tb_meta_atch_file_d 를 뒤지면 됨
			for(AtchFieldVO tmp : atchFieldLst)
			{
				List<FileVO> result = null;
				String atchFileId = "";
				
				String inputName = tmp.getInputName();				
				String KeyStr = tmp.getFileNamePre();

				String atchFieldPrefix = tmp.getAtchFieldPrefix();
				
				
				Map<String, MultipartFile> innerFiles = new ConcurrentHashMap<String, MultipartFile>();

				// 키 값을 따져서 
				for(String key : keySet)
				{
					if(key.contains(atchFieldPrefix))
					{
						innerFiles.put(key, files.get(key));
					}
				}
				
				
				if (!innerFiles.isEmpty()) {
					result = fileUtil.parseFileInf(innerFiles, KeyStr, 0, "", tmp.getStorePath(), tmp.getAtchFieldPrefix());
					
					if(result!= null)
					{
						for(int i = 0 ; i < result.size(); i++)
						{
							FileVO tmpFile = result.get(i);
							String fileCnKey = atchFieldPrefix.replace("_", "") + MetaDataConf.FILE_CN_POSTFIX + i;
							String fileCn = multiRequest.getParameter(fileCnKey);
							tmpFile.setFileCn(fileCn);
						}
					}
					
					
					atchFileId = fileMngService.insertFileInfs(result);
					paramMap.put(tmp.getInputName(), atchFileId);
				}		
			}			
			
			InsDataProcess facade = new InsDataProcess(this);
			int generatedKey = facade.insertData(paramMap);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		// key field 추출 클래스를 활용하여 key field 가져오기
//		KeyFieldExtractor extractor = new KeyFieldExtractor();		
//		String keyField = extractor.extract(props);
		
//		logger.info("keyField  : " + keyField);
//		model.addAttribute(MetaDataConf.REDIRECT_KEY_PARAM, keyField + "=" + generatedKey);
//		model.addFlashAttribute(keyField, generatedKey);
		
		return true;
	}
}
