package com.example.demo3;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "dromServlet", value = "/drom-servlet")
public class DromServlet extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String url = "jdbc:mysql://localhost:3306/drom";
        String user = "root";
        String pas = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, pas);
            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM users");
            List<String> usersFromDb = new ArrayList<>();
            while (rs.next()) {
                usersFromDb.add(rs.getString("username"));
            }
            System.out.println(usersFromDb.size());

            request.setAttribute("users", usersFromDb);
            System.out.println(usersFromDb.size());
            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Обшибка" + e);
        }

        RequestDispatcher dispatcher = request.getRequestDispatcher("/drom.jsp");
        dispatcher.forward(request, response);
    }
}
