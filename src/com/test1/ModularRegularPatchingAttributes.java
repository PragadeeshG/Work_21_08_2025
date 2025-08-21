package com.test1;

public class ModularRegularPatchingAttributes {
	private long regularPatchingAttributesCode;
	private String modularData;
	private String dataReqion;
	private String regularPatchingAttributesTeam;
	private String contact;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public ModularRegularPatchingAttributes() {

	}

	public ModularRegularPatchingAttributes(long regularPatchingAttributesCode, String modularData, String dataReqion,
			String regularPatchingAttributesTeam, String contact, String creationDate, String modifiedDate,
			String entityState) {
		super();
		this.regularPatchingAttributesCode = regularPatchingAttributesCode;
		this.modularData = modularData;
		this.dataReqion = dataReqion;
		this.regularPatchingAttributesTeam = regularPatchingAttributesTeam;
		this.contact = contact;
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

	public String getModularData() {
		return modularData;
	}

	public void setModularData(String modularData) {
		this.modularData = modularData;
	}

	public String getDataReqion() {
		return dataReqion;
	}

	public void setDataReqion(String dataReqion) {
		this.dataReqion = dataReqion;
	}

	public String getRegularPatchingAttributesTeam() {
		return regularPatchingAttributesTeam;
	}

	public void setRegularPatchingAttributesTeam(String regularPatchingAttributesTeam) {
		this.regularPatchingAttributesTeam = regularPatchingAttributesTeam;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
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
