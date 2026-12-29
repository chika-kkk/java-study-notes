package com.javaexercise.list;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/employees/confirm")
public class EmployeeConfirmServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		String loginId = request.getParameter("loginId");

		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String passwordConfirm = request.getParameter("passwordConfirm");

		int age = 0;
		try {
			age = Integer.parseInt(request.getParameter("age"));
		} catch (NumberFormatException e) {
			age = 0;
		}

		String profile = request.getParameter("profile");
		String birthplace = request.getParameter("birthplace");

		double height = 0.0;
		try {
			height = Double.parseDouble(request.getParameter("height"));
		} catch (NumberFormatException e) {
			height = 0.0;
		}

		double weight = 0.0;
		try {
			weight = Double.parseDouble(request.getParameter("weight"));
		} catch (NumberFormatException e) {
			weight = 0.0;
		}

		request.setAttribute("loginId", loginId);
		request.setAttribute("name", name);
		request.setAttribute("email", email);
		request.setAttribute("password", password);
		request.setAttribute("passwordConfirm", passwordConfirm);
		request.setAttribute("age", age);
		request.setAttribute("profile", profile);
		request.setAttribute("birthplace", birthplace);
		request.setAttribute("height", height);
		request.setAttribute("weight", weight);

		// 確認画面へ
		request.getRequestDispatcher("/WEB-INF/jsp/employeeConfirm.jsp").forward(request, response);
	}
}

//http://localhost:8080/JavaExercise05/employees/confirm