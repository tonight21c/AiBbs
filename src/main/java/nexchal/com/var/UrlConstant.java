package nexchal.com.var;

public class UrlConstant
{
	public final static String MAIN_PAGE = "/main";
	
	public final static String MEMBER_LOGIN_FORM = "/auth/login/form"; // older - /uat/uia/form/login
	public final static String MEMBER_LOGIN = "/auth/login"; // older - /uat/uia/login
	
	public final static String MEMBER_REGIST_FORM = "/page/regist/form/auth"; // older - /page/regist/form/uss 
	public final static String MEMBER_REGIST = "/auth/register";// older - /page/regist/form/uss 
	
	public final static String FIND_USER_ID_FORM = "/page/search/form/auth/find/id";// older -/page/search/form/uss/id 
	public final static String FIND_USER_ID = "/auth/find/id";// older - /uss/umt/cmm/find/id 
	
	public final static String FIND_USER_PASSWORD_FORM = "/page/search/form/auth/reset/password";// older - /page/search/form/uss/password 
	public final static String FIND_USER_PASSWORD = "/auth/reset/password";// older - /uss/umt/cmm/find/password 
	
	public final static String UPDATE_USER_PASSWORD_FORM = "/page/modify/form/uss/password";// older - /page/modify/form/uss/password 
	public final static String UPDATE_USER_PASSWORD = "/uss/umt/cmm/update/password";// older - /uss/umt/cmm/update/password 
	
	public final static String USS_UMT_PREF_FORM = "/page/modify/form/pref";// older - /page/modify/form/pref 
	public final static String USS_UMT_PREF_UPDATE = "/ajax/modify/pref";// older - /ajax/modify/pref 
	
	public final static String MEMBER_LOGOUT = "/logout";	// older - /uat/uia/logout 
	
	public final static String CHECK_USER_PASSWORD = "/page/search/form/uss/check/password";
	
	public final static String ID_DPLCT_CNFIRM = "/ajax/data/check/id";
	
	public final static String APPROVE_USER = "/adm/com/grid/update/user/info/approve";
	public final static String INIT_PASSWORD = "/adm/com/init/user/password";
	
	public final static String TOAST_GRID_INFO_LST = "/toast/grid/info/list";
	public final static String TOAST_GRID_COLUMN_LST = "/toast/grid/column/list";
	

	
	public final static String BTN_PLACE_SIMPLY = "/btn/place/simply";
	public final static String BTN_PLACE_DIV = "/btn/place/div";
	
	public final static String EXCEL_UPLOAD_FORM_PLACE_SIMPLY = "/form/excel/upload/place/simply";
	public final static String EXCEL_UPLOAD_FORM_PLACE_GRID = "/form/excel/upload/place/grid";
	
	public final static String FORM_PLACE_DIALOG = "/form/place/dialog";
	
	public final static String FORM_PLACE_SIMPLY = "/form/place/simply";
	public final static String FORM_PLACE = "/form/place";
	
	public final static String BBS_LIST = "/bbs/{bbsId}";
	public final static String BBS_VIEW = "/bbs/{bbsId}/{nttId}";
	
	public final static String BBS_REGIST_FRM = "/bbs/{bbsId}/regist/form";
	public final static String BBS_UPDATE_FRM = "/bbs/{bbsId}/modify/form/{nttId}";
	
	public final static String BBS_REGIST = "/bbs/{bbsId}/regist";
	public final static String BBS_UPDATE = "/bbs/{bbsId}/modify/{nttId}";
	
	public final static String BBS_DELETE = "/bbs/{bbsId}/delete/{nttId}";	
	public final static String BBS_REACTION = "/bbs/{bbsId}/send/reaction/{nttId}";
	
	public final static String BBS_COMMENT_LIST = "/bbs/comment/{bbsId}/{nttId}";	
	public final static String BBS_COMMENT_REGIST = "/bbs/comment/{bbsId}/{nttId}/regist";
	public final static String BBS_COMMENT_UPDATE = "/bbs/comment/{bbsId}/{nttId}/modify/{answerNo}";
	public final static String BBS_COMMENT_DELETE = "/bbs/comment/{bbsId}/{nttId}/delete/{answerNo}";
	public final static String BBS_COMMENT_REACTION = "/bbs/comment/{bbsId}/{nttId}/reaction";
	public final static String BBS_COMMENT_VIEW = "/bbs/comment/{bbsId}/{nttId}/{answerNo}";
	
	public final static String ADMIN_INDEX = "/adm/index";
	
	public final static String STUDY_LIST = "/study/{categoryId}";
	public final static String STUDY_DETAIL = "/study/{categoryId}/{tbStudySubjectMSq}";
	
	public final static String BUILD_SEARCH_FRM = "/frm/search/adm/build";
}
