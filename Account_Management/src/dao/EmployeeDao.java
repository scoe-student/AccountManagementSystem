package dao;

import java.sql.*;
import java.util.List;

import model.Client;
import model.Employee;
import Util.DBConnection;

public class EmployeeDao {
    public void addClient(Client client) throws SQLException {
        Connection con = DBConnection.getConnection();
        String query = "INSERT INTO clients(name, mobile, work_type, total_amount, status) VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, client.getName());
        ps.setString(2, client.getMobile());
        ps.setString(3, client.getWorkType());
        ps.setDouble(4, client.getTotalAmount());
        ps.setString(5, client.getStatus());
        ps.executeUpdate();
        con.close();
    }



public void deleteEmployee(int id) throws SQLException {
    Connection con = DBConnection.getConnection();
    String query = "DELETE FROM clients WHERE id = ?";
    PreparedStatement ps = con.prepareStatement(query);
    ps.setInt(1, id);
    int rows = ps.executeUpdate();
    if (rows == 0) {
        System.out.println("⚠️ No client found with ID: " + id);
    }
    con.close();
}



public void addEmployee(Employee e) {
	// TODO Auto-generated method stub
	
}



public List<Employee> getAllEmployees() {
	// TODO Auto-generated method stub
	return null;
}

}