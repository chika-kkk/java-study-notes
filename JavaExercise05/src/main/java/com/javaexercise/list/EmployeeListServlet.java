package com.javaexercise.list;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//DBからテーブル取得
@WebServlet("/employees")
public class EmployeeListServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		System.out.println("【確認】EmployeeListServlet doGet 呼ばれた");

		EmployeeRepository repository = new EmployeeRepository();
		List<Employee> employeeList = repository.getAllEmployees();

		request.setAttribute("employeeList", employeeList);

		request.getRequestDispatcher("/WEB-INF/jsp/employeeList.jsp").forward(request, response);
	}
}
//http://localhost:8080/JavaExercise05/employees