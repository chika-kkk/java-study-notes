package com.javaexercise.list;


import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//DBへ登録
@WebServlet("/employees/register")
public class EmployeeRegisterServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		Employee newEmployee = new Employee();

		newEmployee.setloginId(request.getParameter("loginId"));
		newEmployee.setName(request.getParameter("name"));
		newEmployee.setEmail(request.getParameter("email"));
		newEmployee.setPassword(request.getParameter("password"));

		try {
			newEmployee.setAge(Integer.parseInt(request.getParameter("age")));
		} catch (NumberFormatException error) {
			newEmployee.setAge(0);
		}

		newEmployee.setProfile(request.getParameter("profile"));
		newEmployee.setBirthplace(request.getParameter("birthplace"));

		try {
			newEmployee.setHeight(Double.parseDouble(request.getParameter("height")));
		} catch (NumberFormatException error) {
			newEmployee.setHeight(0.0);
		}

		try {
			newEmployee.setWeight(Double.parseDouble(request.getParameter("weight")));
		} catch (NumberFormatException error) {
			newEmployee.setWeight(0.0);
		}

		EmployeeRepository repository = new EmployeeRepository();
		boolean isSuccess = repository.insertEmployee(newEmployee);
		//DBへ保存

		if (isSuccess) {
			response.sendRedirect(request.getContextPath() + "/employees");
		} else {
			request.setAttribute("errorMessage", "登録に失敗しました。");
			request.getRequestDispatcher("/WEB-INF/jsp/employeeCreate.jsp").forward(request, response);
		}
	}
}
