package com.wipro.ots.entity;

public class TrackingUpdate {
	private String updateId;
	private String orderId;
	private String data;
	private String notes;
	
	public TrackingUpdate(String updateId ,String orderId, String data, String notes) {
		this.updateId = updateId;
		this.orderId = orderId;
		this.data = data;
		this.notes = notes;
	}
	public String getUpdateId() {
		return updateId;
	}
	public void setUpdateId(String updateId) {
		this.updateId = updateId;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data = data;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	
}
