package com.test1;

public class RegularPatchingAttributes {
	private long regularPatchingAttributesCode;
	private String regularPatchingAttributesName;
	private String regularPatchingAttributesDesc;
	private String remarks;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public RegularPatchingAttributes() {

	}

	public RegularPatchingAttributes(long regularPatchingAttributesCode, String regularPatchingAttributesName,
			String regularPatchingAttributesDesc, String remarks, String creationDate, String modifiedDate,
			String entityState) {
		super();
		this.regularPatchingAttributesCode = regularPatchingAttributesCode;
		this.regularPatchingAttributesName = regularPatchingAttributesName;
		this.regularPatchingAttributesDesc = regularPatchingAttributesDesc;
		this.remarks = remarks;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public long getRegularPatchingAttributesCode() {
		return regularPatchingAttributesCode;
	}

	public void setRegularPatchingAttributesCode(long regularPatchingAttributesCode) {
		this.regularPatchingAttributesCode = regularPatchingAttributesCode;
	}

	public String getRegularPatchingAttributesName() {
		return regularPatchingAttributesName;
	}

	public void setRegularPatchingAttributesName(String regularPatchingAttributesName) {
		this.regularPatchingAttributesName = regularPatchingAttributesName;
	}

	public String getRegularPatchingAttributesDesc() {
		return regularPatchingAttributesDesc;
	}

	public void setRegularPatchingAttributesDesc(String regularPatchingAttributesDesc) {
		this.regularPatchingAttributesDesc = regularPatchingAttributesDesc;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
