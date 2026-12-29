package com.javaexercise.list;
//	ログイン画面	http://localhost:8080/JavaExercise05/auth

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/auth")

public class AuthServlet extends HttpServlet {

//	ログイン画面表示
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("/WEB-INF/jsp/loginPortal.jsp").forward(request, response);

	}

	//認証
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String loginId = request.getParameter("loginId");
		String password = request.getParameter("password");

		EmployeeRepository employeeRepository = new EmployeeRepository();

		Employee matchedEmployee = employeeRepository.findByLoginIdAndPassword(loginId, password);
		System.out
				.println("loginId=[" + loginId + "], password=[" + password + "], matchedEmployee=" + matchedEmployee);

		if (matchedEmployee != null) {
			HttpSession session = request.getSession();
			session.setAttribute("authUser", matchedEmployee);
			session.setMaxInactiveInterval(20);

			System.out.println("ログインに成功しました！");
			response.sendRedirect(request.getContextPath() + "/employees");
			return;
		} else {
			request.setAttribute("errorMessage", "ログインに失敗しました。");

			request.getRequestDispatcher("/WEB-INF/jsp/loginPortal.jsp").forward(request, response);
		}
	}
}
