package com.dao;

import com.model.Employee;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public List<Employee> findAll() throws SQLException {
        String sql = "SELECT emp_id, first_name, gender FROM employees ORDER BY emp_id";
        List<Employee> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }
    
    public Employee findById(int Id) throws SQLException{
    	String sql = "SELECT emp_id, first_name, gender FROM employees WHERE emp_id =?";
    	Employee emp = null;
    	
    	try(Connection con = DBConnection.getConnection(); 
    			PreparedStatement ps = con.prepareStatement(sql)){
    		
    		ps.setInt(1, Id);
    		try(ResultSet rs = ps.executeQuery()){
    			if(rs.next()) {
    				emp = mapRow(rs);
    			}
    		}
    	}
    	return emp;
    }
    

    // Converts one row of the ResultSet into an Employee object
    private Employee mapRow(ResultSet rs) throws SQLException {
        return new Employee(
                rs.getString("emp_id"),
                rs.getString("first_name"),
                rs.getString("gender"));
    }
}