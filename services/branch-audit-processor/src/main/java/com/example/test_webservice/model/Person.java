package com.example.test_webservice.model;

import java.util.Date;

public class Person {
//    private String name;
//    private int age;
    private int actPointCount;
    private Date auditDate;
    private String branchCode;
    private String branchName;
    private Date fromDate;
    private Integer moduleId;
    private String newBranch;
    private Integer penCount;
    private int pendingCount;
    private Integer replyCount;
    private Date reportDate;
    private Date wrapUpDate;
    private Date toDate;
    // Constructors
    public Person() {}
	public int getActPointCount() {
		return actPointCount;
	}
	
	
	
	public Person(int actPointCount, Date auditDate, String branchCode, String branchName, Date fromDate,
			Integer moduleId, String newBranch, Integer penCount, int pendingCount, Integer replyCount, Date reportDate,
			Date wrapUpDate, Date toDate) {
		super();
		this.actPointCount = actPointCount;
		this.auditDate = auditDate;
		this.branchCode = branchCode;
		this.branchName = branchName;
		this.fromDate = fromDate;
		this.moduleId = moduleId;
		this.newBranch = newBranch;
		this.penCount = penCount;
		this.pendingCount = pendingCount;
		this.replyCount = replyCount;
		this.reportDate = reportDate;
		this.wrapUpDate = wrapUpDate;
		this.toDate = toDate;
	}
	public void setActPointCount(int actPointCount) {
		this.actPointCount = actPointCount;
	}
	public Date getAuditDate() {
		return auditDate;
	}
	public void setAuditDate(Date auditDate) {
		this.auditDate = auditDate;
	}
	public String getBranchCode() {
		return branchCode;
	}
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public Date getFromDate() {
		return fromDate;
	}
	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}
	public Date getToDate() {
		return toDate;
	}
	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}
	public Integer getModuleId() {
		return moduleId;
	}
	public void setModuleId(Integer moduleId) {
		this.moduleId = moduleId;
	}
	public String getNewBranch() {
		return newBranch;
	}
	public void setNewBranch(String newBranch) {
		this.newBranch = newBranch;
	}
	public Integer getPenCount() {
		return penCount;
	}
	public void setPenCount(Integer penCount) {
		this.penCount = penCount;
	}
	public int getPendingCount() {
		return pendingCount;
	}
	public void setPendingCount(int pendingCount) {
		this.pendingCount = pendingCount;
	}
	public Integer getReplyCount() {
		return replyCount;
	}
	public void setReplyCount(Integer replyCount) {
		this.replyCount = replyCount;
	}
	public Date getReportDate() {
		return reportDate;
	}
	public void setReportDate(Date reportDate) {
		this.reportDate = reportDate;
	}
	public Date getWrapUpDate() {
		return wrapUpDate;
	}
	public void setWrapUpDate(Date wrapUpDate) {
		this.wrapUpDate = wrapUpDate;
	}

//    public Person(String name, int age) {
//        this.name = name;
//        this.age = age;
//    }

//    // Getters and Setters
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public int getAge() {
//        return age;
//    }
//
//    public void setAge(int age) {
//        this.age = age;
//    }
    
    
}
