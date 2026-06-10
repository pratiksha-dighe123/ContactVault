package com.contactvault.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.contactvault.entity.Contact;

public class ContactDAO {

    private Connection con;

    public ContactDAO(Connection con) {
        this.con = con;
    }

    public boolean addContact(Contact c) {

        boolean status = false;

        try {

            String sql =
            "insert into contacts(user_id,name,phone,alt_phone,email,address,category) values(?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, c.getUserId());
            ps.setString(2, c.getName());
            ps.setString(3, c.getPhone());
            ps.setString(4, c.getAltPhone());
            ps.setString(5, c.getEmail());
            ps.setString(6, c.getAddress());
            ps.setString(7, c.getCategory());

            int row = ps.executeUpdate();

            if(row > 0) {
                status = true;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    
    public List<Contact> getAllContacts(int userId) {

        List<Contact> list = new ArrayList<>();

        try {

            String sql =
            "select * from contacts where user_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Contact c = new Contact();

                c.setId(rs.getInt("id"));
                c.setUserId(rs.getInt("user_id"));
                c.setName(rs.getString("name"));
                c.setPhone(rs.getString("phone"));
                c.setAltPhone(rs.getString("alt_phone"));
                c.setEmail(rs.getString("email"));
                c.setAddress(rs.getString("address"));
                c.setCategory(rs.getString("category"));

                list.add(c);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public boolean deleteContact(int contactId) {

        boolean status = false;

        try {

            String sql = "delete from contacts where id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, contactId);

            int row = ps.executeUpdate();

            if(row > 0) {
                status = true;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    
    public Contact getContactById(int id) {

        Contact c = null;

        try {

            String sql = "select * from contacts where id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                c = new Contact();

                c.setId(rs.getInt("id"));
                c.setUserId(rs.getInt("user_id"));
                c.setName(rs.getString("name"));
                c.setPhone(rs.getString("phone"));
                c.setAltPhone(rs.getString("alt_phone"));
                c.setEmail(rs.getString("email"));
                c.setAddress(rs.getString("address"));
                c.setCategory(rs.getString("category"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return c;
    }
    
    public boolean updateContact(Contact c) {

        boolean status = false;

        try {

            String sql =
            "update contacts set name=?,phone=?,alt_phone=?,email=?,address=?,category=? where id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, c.getName());
            ps.setString(2, c.getPhone());
            ps.setString(3, c.getAltPhone());
            ps.setString(4, c.getEmail());
            ps.setString(5, c.getAddress());
            ps.setString(6, c.getCategory());
            ps.setInt(7, c.getId());

            int row = ps.executeUpdate();

            if(row > 0) {
                status = true;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    
    public List<Contact> searchContacts(int userId, String keyword) {

        List<Contact> list = new ArrayList<>();

        try {

            String sql =
            "select * from contacts where user_id=? and (name like ? or phone like ?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setString(2, "%" + keyword + "%");
            ps.setString(3, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Contact c = new Contact();

                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));
                c.setPhone(rs.getString("phone"));
                c.setEmail(rs.getString("email"));
                c.setCategory(rs.getString("category"));

                list.add(c);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public int getTotalContacts(int userId) {

        int count = 0;

        try {

            String sql =
            "select count(*) from contacts where user_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                count = rs.getInt(1);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return count;
    }
    
    
}