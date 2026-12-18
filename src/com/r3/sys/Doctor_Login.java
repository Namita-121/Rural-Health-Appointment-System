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
 * Servlet implementation class Doctor_Login
 */
public class Doctor_Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Doctor_Login() {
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
		String dremail = request.getParameter("dremail");
		System.out.println("Email:"+dremail);
		String drpassword = request.getParameter("drpassword");
		System.out.println("Password:"+drpassword);


		try {
			PreparedStatement pstmt = con.prepareStatement("select * from doctor where dremail=? and drpassword=? and dstatus='Approved'");
			pstmt.setString(1, dremail);
			pstmt.setString(2, drpassword);
			
			ResultSet rs =pstmt.executeQuery();

			if(rs.next()){
				int drid = rs.getInt(1);
				 getset.setDrid(drid);
			    dremail = rs.getString(2);
				logo.setDremail(dremail);
				response.sendRedirect("dashboard2.html");
				
			}else{
				response.sendRedirect("06_Doctor_Register.html");
				
			}
			

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

			
				
			}
		
		
	
		
	
	}


