package com.r3.sys;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Add_Prescriptions
 */
public class Add_Prescriptions extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Add_Prescriptions() {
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
	
		int id=0;
		int aid = setget.getAid();
		int pid = pojo.getPid();
		int drid = getset.getDrid();
		String pdisease = sickness.getPdisease();
		
		String prtext = request.getParameter("prtext");
		System.out.println("Prescription:"+prtext);
		
		String prdate = request.getParameter("prdate");
		System.out.println("Prescription:"+prdate);
		
		try {
			
			PreparedStatement pstmt = con.prepareStatement("insert into prescriptions values (?,?,?,?,?,?,?)");
			pstmt.setInt(1, id);
			pstmt.setInt(2, aid);
			pstmt.setInt(3, pid);
			pstmt.setInt(4, drid);
			pstmt.setString(5, pdisease);
			pstmt.setString(6, prtext);
			pstmt.setString(7, prdate);
			
			int i = pstmt.executeUpdate();
			
			if(i>0){
				response.sendRedirect("dashboard2.html");
			}
			else{
				response.sendRedirect("Error.html");
			}
		
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		

	}

}
