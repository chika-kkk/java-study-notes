package com.javaexercise.list;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.javaexercise.list.EmployeeCreateServlet.CsrfTokenGenerator;

@WebServlet("/employees/create")
public class EmployeeCreateServlet extends HttpServlet {

	//	CSAFトークンの付与
	protected void doGet(HttpServletRequest request, HttpServletResponse response)

			throws ServletException, IOException {

		String nextId = generateRandomLoginId();
		request.setAttribute("randomCode", nextId);

		// ユーザー認証成功後、新しいセッションを作成
		HttpSession session = request.getSession(true);
		// CSRFトークン文字列を生成
		String csrfToken = CsrfTokenGenerator.generateToken();
		// セッションに保存
		session.setAttribute("csrfToken", csrfToken);

		request.getRequestDispatcher("/WEB-INF/jsp/employeeCreate.jsp").forward(request, response);

	}

	//	CSAFトークンの照合
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);

		String savedToken = (String) session.getAttribute("csrfToken");
		String requestToken = request.getParameter("csrfToken");

		if (savedToken == null || !savedToken.equals(requestToken)) {
			//サーブレットからブラウザに返すメソッド
			response.sendError(HttpServletResponse.SC_FORBIDDEN, "登録できません");
			return;
		}
	}

	private String generateRandomLoginId() {
		String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		java.util.Random random = new java.util.Random();
		StringBuilder randomIdBuilder = new StringBuilder();

		for (int i = 0; i < 3; i++) {
			int index = random.nextInt(chars.length());
			randomIdBuilder.append(chars.charAt(index));
		}

		return randomIdBuilder.toString();
	}

//	public class CsrfTokenGenerator {
//
//		private static final SecureRandom secureRandom = new SecureRandom();
//		private static final Base64.Encoder base64Encoder = Base64.getUrlEncoder().withoutPadding();
//
//		public static String generateToken() {
//			byte[] randomBytes = new byte[32]; // 256bit
//			secureRandom.nextBytes(randomBytes);
//			return base64Encoder.encodeToString(randomBytes);
//		}
//	}
//
}
//http://localhost:8080/JavaExercise05/employees/create