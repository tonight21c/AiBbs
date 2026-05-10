package nexchal.com.mvc.meta.vo;



import nexchal.com.data.vo.ProgrmVO;

public class DataModifySection extends ProgrmVO
{
	private String tbMetaUrlDataModifySectionMSq = null;	
	private String cssClass = null;
	private String sectionId = null;
	private String dataModifySectionType = null;
	private String tbMetaUrlDataModifyFrmMSq = null;
	private String tbMetaUrlToastGridInfoMSq = null;
	private String tbMetaUrlExcelUploadMSq = null;	
	private String sectionOrdr = null;
	private String title;
	private String modifyFrmName;
	private String gridInstanceName;
	private String uploadFrmTitle;
	private String modifyFrmUrl;
	

	/**
	 * tbMetaUrlDataModifySectionMSq (bigint)
	 *
	 * @return tbMetaUrlDataModifySectionMSq
	 */
	public String getTbMetaUrlDataModifySectionMSq() {
		return tbMetaUrlDataModifySectionMSq;
	}

	/**
	 * tbMetaUrlDataModifySectionMSq (bigint)
	 *
	 * @param tbMetaUrlDataModifySectionMSq
	 */
	public void setTbMetaUrlDataModifySectionMSq(String tbMetaUrlDataModifySectionMSq) {
		this.tbMetaUrlDataModifySectionMSq = tbMetaUrlDataModifySectionMSq;
	}

	/**
	 * cssClass (character varying)
	 *
	 * @return cssClass
	 */
	public String getCssClass() {
		return cssClass;
	}

	/**
	 * cssClass (character varying)
	 *
	 * @param cssClass
	 */
	public void setCssClass(String cssClass) {
		this.cssClass = cssClass;
	}

	/**
	 * sectionId (character varying)
	 *
	 * @return sectionId
	 */
	public String getSectionId() {
		return sectionId;
	}

	/**
	 * sectionId (character varying)
	 *
	 * @param sectionId
	 */
	public void setSectionId(String sectionId) {
		this.sectionId = sectionId;
	}

	/**
	 * dataModifySectionType (character varying)
	 *
	 * @return dataModifySectionType
	 */
	public String getDataModifySectionType() {
		return dataModifySectionType;
	}

	/**
	 * dataModifySectionType (character varying)
	 *
	 * @param dataModifySectionType
	 */
	public void setDataModifySectionType(String dataModifySectionType) {
		this.dataModifySectionType = dataModifySectionType;
	}

	/**
	 * tbMetaUrlDataModifyFrmMSq (bigint)
	 *
	 * @return tbMetaUrlDataModifyFrmMSq
	 */
	public String getTbMetaUrlDataModifyFrmMSq() {
		return tbMetaUrlDataModifyFrmMSq;
	}

	/**
	 * tbMetaUrlDataModifyFrmMSq (bigint)
	 *
	 * @param tbMetaUrlDataModifyFrmMSq
	 */
	public void setTbMetaUrlDataModifyFrmMSq(String tbMetaUrlDataModifyFrmMSq) {
		this.tbMetaUrlDataModifyFrmMSq = tbMetaUrlDataModifyFrmMSq;
	}

	/**
	 * tbMetaUrlToastGridInfoMSq (bigint)
	 *
	 * @return tbMetaUrlToastGridInfoMSq
	 */
	public String getTbMetaUrlToastGridInfoMSq() {
		return tbMetaUrlToastGridInfoMSq;
	}

	/**
	 * tbMetaUrlToastGridInfoMSq (bigint)
	 *
	 * @param tbMetaUrlToastGridInfoMSq
	 */
	public void setTbMetaUrlToastGridInfoMSq(String tbMetaUrlToastGridInfoMSq) {
		this.tbMetaUrlToastGridInfoMSq = tbMetaUrlToastGridInfoMSq;
	}

	/**
	 * tbMetaUrlExcelUploadMSq (bigint)
	 *
	 * @return tbMetaUrlExcelUploadMSq
	 */
	public String getTbMetaUrlExcelUploadMSq() {
		return tbMetaUrlExcelUploadMSq;
	}

	/**
	 * tbMetaUrlExcelUploadMSq (bigint)
	 *
	 * @param tbMetaUrlExcelUploadMSq
	 */
	public void setTbMetaUrlExcelUploadMSq(String tbMetaUrlExcelUploadMSq) {
		this.tbMetaUrlExcelUploadMSq = tbMetaUrlExcelUploadMSq;
	}

	/**
	 * sectionOrdr (smallint)
	 *
	 * @return sectionOrdr
	 */
	public String getSectionOrdr() {
		return sectionOrdr;
	}

	/**
	 * sectionOrdr (smallint)
	 *
	 * @param sectionOrdr
	 */
	public void setSectionOrdr(String sectionOrdr) {
		this.sectionOrdr = sectionOrdr;
	}

	public String getTitle()
	{
		return title;
	}

	public void setTitle(String title)
	{
		this.title = title;
	}

	public String getModifyFrmName()
	{
		return modifyFrmName;
	}

	public void setModifyFrmName(String modifyFrmName)
	{
		this.modifyFrmName = modifyFrmName;
	}

	public String getGridInstanceName()
	{
		return gridInstanceName;
	}

	public void setGridInstanceName(String gridInstanceName)
	{
		this.gridInstanceName = gridInstanceName;
	}

	public String getUploadFrmTitle()
	{
		return uploadFrmTitle;
	}

	public void setUploadFrmTitle(String uploadFrmTitle)
	{
		this.uploadFrmTitle = uploadFrmTitle;
	}

	public String getModifyFrmUrl()
	{
		return modifyFrmUrl;
	}

	public void setModifyFrmUrl(String modifyFrmUrl)
	{
		this.modifyFrmUrl = modifyFrmUrl;
	}
}
