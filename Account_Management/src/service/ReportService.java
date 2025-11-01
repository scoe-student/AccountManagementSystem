package service;



import Util.DBConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ReportService {
    public void printSummary() {
        String incomeSql = "SELECT COALESCE(SUM(amount),0) AS total FROM transactions WHERE type='INCOME'";
        String expenseSql = "SELECT COALESCE(SUM(amount),0) AS total FROM transactions WHERE type='EXPENSE'";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            ResultSet rs1 = st.executeQuery(incomeSql);
            rs1.next();
            double income = rs1.getDouble("total");

            ResultSet rs2 = st.executeQuery(expenseSql);
            rs2.next();
            double expense = rs2.getDouble("total");

            System.out.println("Total Income : " + income);
            System.out.println("Total Expense: " + expense);
            System.out.println("Net Profit   : " + (income - expense));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
