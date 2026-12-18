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
 * Servlet implementation class Patient_Register
 */
public class Patient_Register extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Patient_Register() {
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
		
		int pid =0;
		
		String pname = request.getParameter("pname");
		System.out.println("PName:"+pname);
		
		
		int pcontact =Integer.parseInt(request.getParameter("pcontact"));
		System.out.println("PContact:"+pcontact);
		
		
		String paddress = request.getParameter("paddress");
		System.out.println("paddress:"+paddress);

		
		String pemail = request.getParameter("pemail");
		System.out.println("PEmail:"+pemail);
			
		
		String ppassword = request.getParameter("ppassword");
		System.out.println("PPassword:"+ppassword);
		
		String pdisease = request.getParameter("pdisease");
		System.out.println("Pdisease:"+pdisease);
		
    
			
	PreparedStatement pstmt;
	try {
		
		pstmt = con.prepareStatement("select * from patient where pemail=? and ppassword=?");
		pstmt.setString(1, pemail);
		pstmt.setString(2,ppassword);
		ResultSet rs = pstmt.executeQuery();
		
		
		if(rs.next()){
			response.sendRedirect("Error.html");
			
		}
		
		else{
			PreparedStatement pstmt1 = con.prepareStatement("insert into patient values(?,?,?,?,?,?,?)");
     		pstmt1.setInt(1, pid);
			pstmt1.setString(2, pname);
			pstmt1.setInt(3, pcontact);
			pstmt1.setString(4,paddress);
			pstmt1.setString(5, pemail);
			pstmt1.setString(6,ppassword);
			pstmt1.setString(7,pdisease);
			int i = pstmt1.executeUpdate();

			if(i>0){
				response.sendRedirect("07_Patient_Login.html");
				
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
