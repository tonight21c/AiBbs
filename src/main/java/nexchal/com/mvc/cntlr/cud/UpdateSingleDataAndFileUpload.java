package nexchal.com.mvc.cntlr.cud;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import javax.servlet.http.HttpServletRequest;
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
import nexchal.com.mvc.data.cud.UpdDataProcess;
import nexchal.com.mvc.meta.vo.AtchFieldVO;
import nexchal.com.servlet.UrlExtractor;
import nexchal.com.util.EgovFileMngUtil;
import nexchal.com.util.RequestParamMapbuilder;
import nexchal.com.util.cache.CacheStorage;
import nexchal.com.var.CacheNames;
import nexchal.com.var.MetaDataConf;

/**
 * 단순 데이터 및 단순 파일 업로드 수행 클래스이다.
 * -- 추후 확장이 필요할 수도 있음
 * @author tonig
 *
 */
public class UpdateSingleDataAndFileUpload extends CntlrCom
{
	private MultipartHttpServletRequest multiRequest;
	private EgovFileMngUtil fileUtil;
	private EgovFileMngService fileMngService;
	
	/**
	 * 
	 * @param request
	 * @param response
	 * @param dao
	 * @param KeyStr
	 * @throws Exception
	 */
	public UpdateSingleDataAndFileUpload(MultipartHttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		// TODO Auto-generated constructor stub

		super(request, response, dao);
		this.multiRequest = request;
		initUtil();		
	}	
	
	
	public UpdateSingleDataAndFileUpload(MultipartHttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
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
			// 개발자 화면에서 확인 할 수 있음
			List<AtchFieldVO> atchFieldLst = dao.selectCachedList(cacheStorage, CacheNames.ATCH_FILE_FIELD ,MetaDataConf.SELECT_ATCH_FIELD_ID, vo);
			
			final Map<String, MultipartFile> files = multiRequest.getFileMap();
			Set<String> keySet = files.keySet();
			
			for(AtchFieldVO tmp : atchFieldLst) // 첨부파일 필드 목록을 가져와서
			{
				List<FileVO> result = null;
				
				String inputName = tmp.getInputName();
				
				Object atchFileId = paramMap.get(inputName);
				String KeyStr = tmp.getFileNamePre();
				String storePath = tmp.getStorePath();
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
				
				if(atchFileId != null && !"".equals(atchFileId) && !files.isEmpty()) 
				{
					String sAtchFileId = atchFileId.toString();
					FileVO fvo = new FileVO();
					fvo.setAtchFileId(sAtchFileId);
					int cnt = fileMngService.getMaxFileSN(fvo);
					result = fileUtil.parseFileInf(innerFiles, KeyStr, cnt, sAtchFileId, storePath , atchFieldPrefix );
					
					if(result!= null)
					{
						for(int i = 0 ; i < result.size(); i++)
						{
							FileVO tmpFile = result.get(i);
							String fileCnKey = atchFieldPrefix.replace("_", "") + MetaDataConf.FILE_CN_POSTFIX + i;
							String fileCn = multiRequest.getParameter(fileCnKey);
							tmpFile.setFileCn(fileCn);
						}
						
						fileMngService.updateFileInfs(result);
					}
				}
				else if(!files.isEmpty()) // 비어있는 첨부파일 목록 중에 하나라도 파일이 업로드 될 경우
				{
					// 전송받은 파일을 밀어 넣고
					result = fileUtil.parseFileInf(innerFiles, KeyStr, 0, "", storePath, atchFieldPrefix);
					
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
					
					// DB에 저장하고
					atchFileId = fileMngService.insertFileInfs(result);
					//새롭게 발급된 첨부파일 번호를 밀어 넣는다.
					paramMap.put(tmp.getInputName(), atchFileId);
				}	
			}
			
			UpdDataProcess facade = new UpdDataProcess(this);
			facade.updateData(paramMap);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return true;
	}
}
