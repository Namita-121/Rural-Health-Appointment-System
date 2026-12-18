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
 * Servlet implementation class Login_Patient
 */
public class Login_Patient extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Login_Patient() {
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
		System.out.println("hello i m from patient");		
		Connection con = DbConnection.connect();
		String pemail = request.getParameter("pemail");
		System.out.println("Email:"+pemail);
		String ppassword = request.getParameter("ppassword");
		System.out.println("Password:"+ppassword);


		try {
			PreparedStatement pstmt = con.prepareStatement("select * from patient where pemail=? and ppassword=?");
			pstmt.setString(1, pemail);
			pstmt.setString(2, ppassword);
			ResultSet rs =pstmt.executeQuery();

			if(rs.next()){
				int pid = rs.getInt(1);
				pojo.setPid(pid);
				String pdisease =rs.getString(2);
				sickness.setPdisease(pdisease);
				
//				response.sendRedirect("09_Book_Appointment.html");
				
				response.sendRedirect("Doctor dashboard.html");
			}else{
				response.sendRedirect("08_Patient_Register.html");
				
			}
			

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		doGet(request, response);
	}

}
