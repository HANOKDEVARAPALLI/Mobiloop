package com.vcube.mobiloop.dao;

import java.util.List;
import java.util.Map;

import com.vcube.mobiloop.model.MobileListing;

public interface MobileListingDAO {

	boolean addListing(MobileListing listing);

	public List<MobileListing> getAllListings();
	
	List<MobileListing> getListingsByUserId(int userId);
	
	boolean deleteListing(int listingId, int userId);
	
	MobileListing getListingById(int listingId, int userId);

    boolean updateListing(MobileListing listing);
    
    List<MobileListing> getAllListingsForAdmin();

    boolean updateListingStatus(int listingId, String status);
    public boolean rejectListing(int listingId);
    boolean addMobileWithImage(MobileListing m, String imagePath);
    public MobileListing getListingById(int id);
    public Map<String, List<String>> getUserMobileDetails();
}
