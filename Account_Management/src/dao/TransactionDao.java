package dao;



import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import Util.DBConnection;
import model.Transaction;

public class TransactionDao {
    public void addTransaction(Transaction t) throws SQLException {
        String sql = "INSERT INTO transactions(type,description,amount,date,client_id,employee_id) VALUES(?,?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, t.getType());
            ps.setString(2, t.getDescription());
            ps.setDouble(3, t.getAmount());
            ps.setDate(4, (Date) t.getDate());
            if (t.getClientId() == null) ps.setNull(5, Types.INTEGER);
            else ps.setInt(5, t.getClientId());
            if (t.getEmployeeId() == null) ps.setNull(6, Types.INTEGER);
            else ps.setInt(6, t.getEmployeeId());
            ps.executeUpdate();
        }
    }

    public List<Transaction> getAllTransactions() throws SQLException {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Transaction t = new Transaction();
               
                t.setId(rs.getInt("transaction_id"));

                t.setType(rs.getString("type"));
                t.setDescription(rs.getString("description"));
                t.setAmount(rs.getDouble("amount"));
                t.setDate(rs.getDate("date"));
                int cid = rs.getInt("client_id");
                t.setClientId(rs.wasNull() ? null : cid);
                int eid = rs.getInt("employee_id");
                t.setEmployeeId(rs.wasNull() ? null : eid);
                list.add(t);
            }
        }
        return list;
    }
}

