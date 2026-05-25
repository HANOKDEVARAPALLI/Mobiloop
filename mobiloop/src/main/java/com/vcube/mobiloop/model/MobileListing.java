package com.vcube.mobiloop.model;

public class MobileListing {

	private int listingId;
	private int userId;
	private int brandId;
	private int cityId;
	private String mobileName;
	private String description;
	private double price;
	private String phoneCondition;
	private String status;
	private String listingType;
	private String userRole;
	private String brandName;
	private String cityName;
	private String imagePath; 

	// getters and setters

	public String getImagePath() {
		return imagePath;
	}

	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}

	public int getListingId() {
		return listingId;
	}

	public void setListingId(int listingId) {
		this.listingId = listingId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getBrandId() {
		return brandId;
	}

	public void setBrandId(int brandId) {
		this.brandId = brandId;
	}

	public int getCityId() {
		return cityId;
	}

	public void setCityId(int cityId) {
		this.cityId = cityId;
	}

	public String getMobileName() {
		return mobileName;
	}

	public void setMobileName(String mobileName) {
		this.mobileName = mobileName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getPhoneCondition() {
		return phoneCondition;
	}

	public void setPhoneCondition(String phoneCondition) {
		this.phoneCondition = phoneCondition;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	public String getListingType() {
	    return listingType;
	}

	public void setListingType(String listingType) {
	    this.listingType = listingType;
	}
	public String getUserRole() {
	    return userRole;
	}

	public void setUserRole(String userRole) {
	    this.userRole = userRole;
	}
	public String getBrandName() {
	    return brandName;
	}

	public void setBrandName(String brandName) {
	    this.brandName = brandName;
	}

	public String getCityName() {
	    return cityName;
	}

	public void setCityName(String cityName) {
	    this.cityName = cityName;
	}
}
