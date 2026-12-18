package com.r3.sys;

import java.io.IOException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Doctor_Register
 */
public class Doctor_Register extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Doctor_Register() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		
Connection con = DbConnection.connect();
		
		int drid =0;
		String drname = request.getParameter("drname");
		System.out.println("DrName:"+drname);
		
		String drspecialization = request.getParameter("drspecialization");
		System.out.println("DrSpecialization:"+drspecialization);
		
		
		int drcontact =Integer.parseInt(request.getParameter("drcontact"));
		System.out.println("DrContact:"+drcontact);
		
		

		String dremail = request.getParameter("dremail");
		System.out.println("DrEmail:"+dremail);
			
		
		String drpassword = request.getParameter("drpassword");
		System.out.println("DrPassword:"+drpassword);
		
    
			
	PreparedStatement pstmt;
	try {
		
		pstmt = con.prepareStatement("select * from doctor where dremail=? and drpassword=?");
		pstmt.setString(1, dremail);
		pstmt.setString(2,drpassword);
		ResultSet rs = pstmt.executeQuery();
		
		
		if(rs.next()){
			response.sendRedirect("Error.html");
			
		}
		
		else{
			PreparedStatement pstmt1 = con.prepareStatement("insert into doctor values(?,?,?,?,?,?,)");
     		pstmt1.setInt(1, drid);
			pstmt1.setString(2, drname);
			pstmt1.setString(3, drspecialization);
			pstmt1.setInt(4,drcontact);
			pstmt1.setString(5, dremail);
			pstmt1.setString(6,drpassword);
			
			int i = pstmt1.executeUpdate();

			if(i>0){
				response.sendRedirect("05_Doctor_Login.html");
				
			}
			else{
				response.sendRedirect("Error.html");
			}
			
		}
				
	} catch (SQLException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}

	
			
		}
	

		
		
	}


