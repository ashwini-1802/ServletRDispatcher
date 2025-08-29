package com.rdispatcher;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Login")
public class Login extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String Uname=req.getParameter("username");
		String pass=req.getParameter("password");
		System.out.println(Uname + " " +pass);
		PrintWriter out= resp.getWriter();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch227","root","root");
			PreparedStatement ps= c.prepareStatement("select * from studentinfos where email=? AND password=?");
			ps.setString(1, Uname);
			ps.setString(2, pass);
			ResultSet rs = ps.executeQuery();
		
	/*	resp.setContentType("text/html");
		if(Uname.equals("Ashwini@gmail.com") && pass.equals("Ash@123"))
		{
			out.print("<h1>"+"successfully Login...."+"</h1>");
			RequestDispatcher rd=req.getRequestDispatcher("profile.jsp");
			rd.include(req, resp);
	 	}
		else
		{
			out.print("<h1>"+"Invalid crendentials"+"</h1>");
			RequestDispatcher rd=req.getRequestDispatcher("register.html");
			rd.include(req, resp);
		}
		*/
		if(rs.next())
		{
			out.print("<h1>"+"Login successfully..."+"</h1>");
			req.setAttribute("sname", rs.getString(1));
			req.setAttribute("email", rs.getString(2));
			req.setAttribute("mobno", rs.getString(4));
			RequestDispatcher rd=req.getRequestDispatcher("/profile.jsp");
			rd.forward(req, resp);
		}
		else
		{
			out.print("<h1>"+"Invalid crendentials"+"</h1>");
			RequestDispatcher rd=req.getRequestDispatcher("register.html");
			rd.forward(req, resp);
		}
		c.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
