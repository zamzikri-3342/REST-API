package com.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.EmployeeDAO;
import com.google.gson.Gson;
import com.model.Employee;

@WebServlet("/api/employees/*")
public class EmployeeServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	private static final Gson gson = new Gson();
	private final EmployeeDAO employeeDAO = new EmployeeDAO();

	// GET /api//employees -> list all employees
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

		String pathInfo = req.getPathInfo();
		try {

			if (pathInfo == null) {
				List<Employee> employees = employeeDAO.findAll();

				res.setHeader("Cache-Control", "max-age=60");
				sendJson(res, HttpServletResponse.SC_OK, gson.toJson(employees)); // 200
				return;
			}

			int id = Integer.parseInt(pathInfo.substring(1));
			Employee emp = employeeDAO.findById(id);

			if (emp == null) {
				sendJson(res, HttpServletResponse.SC_NOT_FOUND,"{\"status\":404,\"error\":\"Employee not found\"}"); // 400
				return;
			}
			sendJson(res, HttpServletResponse.SC_OK, gson.toJson(emp)); // 200


		}catch (NumberFormatException e) {
		    sendJson(res, HttpServletResponse.SC_BAD_REQUEST,                 // 400
		            "{\"status\":400,\"error\":\"Invalid id\"}");
		}catch (SQLException e) {
			log("Failed to fetch employees", e);
			sendJson(res, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, // 500
					"{\"status\":500,\"error\":\"Internal server error\"}");
		}
	}

//	@Override
//	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException{
//		try {
//			Employee emp = gson.fromJson(req.getReader(), Employee.class);
//			
//			if (emp == null || emp.getName() == null) { // validate
//				sendJson(res, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,                 // 400
//						"{\"status\":400,\"error\":\"name is required\"}");
//			}
//			
//			Employee created = employeeDAO.insert(emp);
//		}
//	}

	// Writes a JSON string with the given HTTP status
	private void sendJson(HttpServletResponse res, int status, String json) throws IOException {
		res.setStatus(status);
		res.setContentType("application/json");
		res.setCharacterEncoding("UTF-8");
		res.getWriter().write(json);
	}
}