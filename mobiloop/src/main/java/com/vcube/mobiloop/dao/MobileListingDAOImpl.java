package com.vcube.mobiloop.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.vcube.mobiloop.model.MobileListing;
import com.vcube.mobiloop.utility.Dbconnection;

public class MobileListingDAOImpl implements MobileListingDAO {

	@Override
	public boolean addListing(MobileListing listing) {
		boolean status = false;

		try {
			Connection con = new Dbconnection().getconnection();

			String userRole = listing.getUserRole();

			if ("ADMIN".equalsIgnoreCase(userRole)) {
				listing.setStatus("APPROVED");
			} else {
				listing.setStatus("PENDING");
			}

			String sql = "insert into mobile_listings(user_id,brand_id,city_id,mobile_name,description,price,phone_condition,listing_type,status) values(?,?,?,?,?,?,?,?,?)";
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, listing.getUserId());
			ps.setInt(2, listing.getBrandId());
			ps.setInt(3, listing.getCityId());
			ps.setString(4, listing.getMobileName());
			ps.setString(5, listing.getDescription());
			ps.setDouble(6, listing.getPrice());
			ps.setString(7, listing.getPhoneCondition());
			ps.setString(8, listing.getListingType());
			ps.setString(9, listing.getStatus());

			int i = ps.executeUpdate();

			if (i > 0) {
				status = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}

	public List<MobileListing> getAllListings() {
		List<MobileListing> list = new ArrayList<>();

		try {
			Connection con = new Dbconnection().getconnection();

			String sql = "SELECT ml.*, b.brand_name, c.city_name, li.image_path "
					+ "FROM mobile_listings ml "
					+ "JOIN brands b ON ml.brand_id = b.brand_id "
					+ "JOIN cities c ON ml.city_id = c.city_id "
					+ "LEFT JOIN listing_images li ON ml.listing_id = li.listing_id "
					+ "WHERE ml.status='APPROVED' "
					+ "ORDER BY ml.listing_id DESC";

			PreparedStatement ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				MobileListing m = new MobileListing();

				m.setListingId(rs.getInt("listing_id"));
				m.setUserId(rs.getInt("user_id"));
				m.setBrandId(rs.getInt("brand_id"));
				m.setCityId(rs.getInt("city_id"));
				m.setMobileName(rs.getString("mobile_name"));
				m.setDescription(rs.getString("description"));
				m.setPrice(rs.getDouble("price"));
				m.setPhoneCondition(rs.getString("phone_condition"));
				m.setListingType(rs.getString("listing_type"));
				m.setStatus(rs.getString("status"));
				m.setBrandName(rs.getString("brand_name"));
				m.setCityName(rs.getString("city_name"));
				m.setImagePath(rs.getString("image_path"));

				list.add(m);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	public List<MobileListing> getListingsByUserId(int userId) {
		List<MobileListing> list = new ArrayList<>();

		try {
			Connection con = new Dbconnection().getconnection();

			String sql = "SELECT ml.*, b.brand_name, c.city_name, li.image_path "
					+ "FROM mobile_listings ml "
					+ "JOIN brands b ON ml.brand_id = b.brand_id "
					+ "JOIN cities c ON ml.city_id = c.city_id "
					+ "LEFT JOIN listing_images li ON ml.listing_id = li.listing_id "
					+ "WHERE ml.user_id=? "
					+ "ORDER BY ml.listing_id DESC";

			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, userId);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				MobileListing m = new MobileListing();

				m.setListingId(rs.getInt("listing_id"));
				m.setUserId(rs.getInt("user_id"));
				m.setBrandId(rs.getInt("brand_id"));
				m.setCityId(rs.getInt("city_id"));
				m.setMobileName(rs.getString("mobile_name"));
				m.setDescription(rs.getString("description"));
				m.setPrice(rs.getDouble("price"));
				m.setPhoneCondition(rs.getString("phone_condition"));
				m.setStatus(rs.getString("status"));
				m.setListingType(rs.getString("listing_type"));
				m.setBrandName(rs.getString("brand_name"));
				m.setCityName(rs.getString("city_name"));
				m.setImagePath(rs.getString("image_path"));

				list.add(m);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	@Override
	public boolean deleteListing(int listingId, int userId) {
		boolean status = false;

		try {
			Connection con = new Dbconnection().getconnection();

			String deleteImageSql = "delete from listing_images where listing_id=?";
			PreparedStatement ps1 = con.prepareStatement(deleteImageSql);
			ps1.setInt(1, listingId);
			ps1.executeUpdate();

			String sql = "delete from mobile_listings where listing_id=? and user_id=?";
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, listingId);
			ps.setInt(2, userId);

			int i = ps.executeUpdate();

			if (i > 0) {
				status = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}

	@Override
	public MobileListing getListingById(int listingId, int userId) {
		MobileListing listing = null;

		try {
			Connection con = new Dbconnection().getconnection();

			String sql = "SELECT ml.*, li.image_path "
					+ "FROM mobile_listings ml "
					+ "LEFT JOIN listing_images li ON ml.listing_id = li.listing_id "
					+ "WHERE ml.listing_id=? AND ml.user_id=?";

			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, listingId);
			ps.setInt(2, userId);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				listing = new MobileListing();
				listing.setListingId(rs.getInt("listing_id"));
				listing.setUserId(rs.getInt("user_id"));
				listing.setBrandId(rs.getInt("brand_id"));
				listing.setCityId(rs.getInt("city_id"));
				listing.setMobileName(rs.getString("mobile_name"));
				listing.setDescription(rs.getString("description"));
				listing.setPrice(rs.getDouble("price"));
				listing.setPhoneCondition(rs.getString("phone_condition"));
				listing.setStatus(rs.getString("status"));
				listing.setListingType(rs.getString("listing_type"));
				listing.setImagePath(rs.getString("image_path"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return listing;
	}

	@Override
	public boolean updateListing(MobileListing listing) {
		boolean status = false;

		try {
			Connection con = new Dbconnection().getconnection();

			String sql = "update mobile_listings set brand_id=?, city_id=?, mobile_name=?, description=?, price=?, phone_condition=? where listing_id=? and user_id=?";
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, listing.getBrandId());
			ps.setInt(2, listing.getCityId());
			ps.setString(3, listing.getMobileName());
			ps.setString(4, listing.getDescription());
			ps.setDouble(5, listing.getPrice());
			ps.setString(6, listing.getPhoneCondition());
			ps.setInt(7, listing.getListingId());
			ps.setInt(8, listing.getUserId());

			int i = ps.executeUpdate();

			if (i > 0) {
				status = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}

	@Override
	public List<MobileListing> getAllListingsForAdmin() {
		List<MobileListing> list = new ArrayList<>();

		try {
			Connection con = new Dbconnection().getconnection();

			String sql = "SELECT ml.*, b.brand_name, c.city_name, li.image_path "
					+ "FROM mobile_listings ml "
					+ "JOIN brands b ON ml.brand_id = b.brand_id "
					+ "JOIN cities c ON ml.city_id = c.city_id "
					+ "LEFT JOIN listing_images li ON ml.listing_id = li.listing_id "
					+ "ORDER BY ml.listing_id DESC";

			PreparedStatement ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				MobileListing m = new MobileListing();

				m.setListingId(rs.getInt("listing_id"));
				m.setUserId(rs.getInt("user_id"));
				m.setBrandId(rs.getInt("brand_id"));
				m.setCityId(rs.getInt("city_id"));
				m.setMobileName(rs.getString("mobile_name"));
				m.setDescription(rs.getString("description"));
				m.setPrice(rs.getDouble("price"));
				m.setPhoneCondition(rs.getString("phone_condition"));
				m.setStatus(rs.getString("status"));
				m.setListingType(rs.getString("listing_type"));
				m.setBrandName(rs.getString("brand_name"));
				m.setCityName(rs.getString("city_name"));
				m.setImagePath(rs.getString("image_path"));

				list.add(m);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	@Override
	public boolean updateListingStatus(int listingId, String status) {
		boolean result = false;

		try {
			Connection con = new Dbconnection().getconnection();

			String sql = "update mobile_listings set status=? where listing_id=?";
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setString(1, status);
			ps.setInt(2, listingId);

			int i = ps.executeUpdate();

			if (i > 0) {
				result = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}

	@Override
	public boolean rejectListing(int listingId) {
		boolean rowUpdated = false;

		try {
			Connection con = new Dbconnection().getconnection();
			String sql = "update mobile_listings set status=? where listing_id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, "REJECTED");
			ps.setInt(2, listingId);

			int rows = ps.executeUpdate();

			if (rows > 0) {
				rowUpdated = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rowUpdated;
	}

	@Override
	public boolean addMobileWithImage(MobileListing m, String imagePath) {
		boolean result = false;
		Connection con = null;
		PreparedStatement psListing = null;
		PreparedStatement psImage = null;
		ResultSet rs = null;

		try {
			con = new Dbconnection().getconnection();

			String listingSql = "insert into mobile_listings "
					+ "(user_id, brand_id, city_id, mobile_name, description, price, phone_condition, status, listing_type) "
					+ "values (?, ?, ?, ?, ?, ?, ?, ?, ?)";

			psListing = con.prepareStatement(listingSql, Statement.RETURN_GENERATED_KEYS);

			psListing.setInt(1, m.getUserId());
			psListing.setInt(2, m.getBrandId());
			psListing.setInt(3, m.getCityId());
			psListing.setString(4, m.getMobileName());
			psListing.setString(5, m.getDescription());
			psListing.setDouble(6, m.getPrice());
			psListing.setString(7, m.getPhoneCondition());
			psListing.setString(8, m.getStatus());
			psListing.setString(9, m.getListingType());

			int listingRows = psListing.executeUpdate();

			if (listingRows > 0) {
				rs = psListing.getGeneratedKeys();

				if (rs.next()) {
					int listingId = rs.getInt(1);

					String imageSql = "insert into listing_images(listing_id, image_path) values(?, ?)";
					psImage = con.prepareStatement(imageSql);
					psImage.setInt(1, listingId);
					psImage.setString(2, imagePath);

					int imageRows = psImage.executeUpdate();

					result = imageRows > 0;
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}

	@Override
	public MobileListing getListingById(int id) {
	    MobileListing m = null;

	    try {
	        Connection con = new Dbconnection().getconnection();

	        String sql = "SELECT ml.*, b.brand_name, c.city_name, li.image_path " +
	                "FROM mobile_listings ml " +
	                "JOIN brands b ON ml.brand_id = b.brand_id " +
	                "JOIN cities c ON ml.city_id = c.city_id " +
	                "LEFT JOIN listing_images li ON ml.listing_id = li.listing_id " +
	                "WHERE ml.listing_id = ?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, id);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            m = new MobileListing();

	            m.setListingId(rs.getInt("listing_id"));
	            m.setMobileName(rs.getString("mobile_name"));
	            m.setDescription(rs.getString("description"));
	            m.setPrice(rs.getDouble("price"));
	            m.setPhoneCondition(rs.getString("phone_condition"));
	            m.setListingType(rs.getString("listing_type"));
	            m.setBrandName(rs.getString("brand_name"));
	            m.setCityName(rs.getString("city_name"));
	            m.setImagePath(rs.getString("image_path")); // ✅ IMPORTANT
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return m;
		
	}

	@Override
	public Map<String, List<String>> getUserMobileDetails() {
		Map<String, List<String>> map = new LinkedHashMap<>();

	    try {
	        Connection con = new Dbconnection().getconnection();

	        String sql = "SELECT u.full_name, ml.mobile_name " +
	                     "FROM users u " +
	                     "LEFT JOIN mobile_listings ml ON u.user_id = ml.user_id " +
	                     "ORDER BY u.full_name";

	        PreparedStatement ps = con.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            String user = rs.getString("full_name");
	            String mobile = rs.getString("mobile_name");

	            map.putIfAbsent(user, new ArrayList<>());

	            if (mobile != null) {
	                map.get(user).add(mobile);
	            }
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return map;
		
	}
}