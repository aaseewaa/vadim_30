package com.example.demo3;

import java.io.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String url = "jdbc:mysql://localhost:3306/mydb1";
        String user = "root";
        String pas = "root";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url,user,pas);
            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM users");
            List<String> usersFromDb = new ArrayList<>();
            while(rs.next()){
                usersFromDb.add(rs.getString("name"));
            }
            request.setAttribute("users",usersFromDb);
            System.out.println(usersFromDb.size());
            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Обшибка");
        }

        RequestDispatcher dispatcher = request.getRequestDispatcher("/hello.jsp");
        dispatcher.forward(request,response);
    }
//    private List<Group> createGroups(){
//        List<Group> groups = new ArrayList<>();
//        groups.add(new Group(1,"РПО1"));
//        groups.add(new Group(2,"ГД1"));
//        groups.add(new Group(3,"КБ1"));
//        return groups;
//    }
//    private List<User> createUsers(){
//        List<User> users = new ArrayList<>();
//        users.add( new User(1,"Vadim",18,1));
//        users.add( new User(1,"Vlad",17,2));
//        users.add( new User(1,"Vova",19,2));
//        users.add( new User(1,"Vasya",17,3));
//        return users;
//    }
}