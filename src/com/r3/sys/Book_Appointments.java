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
 * Servlet implementation class Book_Appointments
 */
public class Book_Appointments extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Book_Appointments() {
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
		
		
		int aid=0;
		int pid = pojo.getPid();
		int drid = getset.getDrid();
		String pdisease = sickness.getPdisease();
		String adate = request.getParameter("adate");//"adate" between "" are html page name 
		System.out.println("Adate:"+adate);
		String atime = request.getParameter("atime");
		System.out.println("Atime:"+atime);
		String astatus = request.getParameter("astatus");
		System.out.println("Astatus:"+astatus);
		
		
		
		
		try {

			PreparedStatement pstmt1 = con.prepareStatement("insert into appointments values(?,?,?,?,?,?,?)");
			pstmt1.setInt(1,aid);
			pstmt1.setInt(2, pid);
			pstmt1.setInt(3, drid);
			pstmt1.setString(4, adate);
			pstmt1.setString(5,atime);
			pstmt1.setString(6, astatus);
			pstmt1.setString(7, pdisease);
			int i= pstmt1.executeUpdate();
			
			PreparedStatement pstmt2 = con.prepareStatement("select * from appointments where aid =?");
			pstmt2.setInt(1, aid);
			ResultSet rs = pstmt2.executeQuery();
			
			if(rs.next()){
				
				 aid = rs.getInt(1);
				setget.setAid(aid);
				response.sendRedirect("dashboard2.html");
			}
			else{
				
			}
			
			
			
			if(i>0){
				
				
				response.sendRedirect("dashboard3.html");
			}
			
			else{
				response.sendRedirect("03_Patient.html");
			}
		
			
	
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	
		
	}
	

}
