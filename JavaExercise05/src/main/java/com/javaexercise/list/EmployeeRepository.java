package com.javaexercise.list;//DB接続

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class EmployeeRepository {

	private DataSource getDataSource() throws NamingException {
		InitialContext context = new InitialContext();
		return (DataSource) context.lookup("java:comp/env/jdbc/test_db");
	}

	public synchronized String getNextLoginId() {
		String sql = "SELECT MAX(CAST(loginId AS UNSIGNED)) AS max_id FROM employees";
		int nextId = 1;

		try (Connection connection = getDataSource().getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				ResultSet resultSet = preparedStatement.executeQuery()) {

			if (resultSet.next()) {
				int maxId = resultSet.getInt("max_id"); // データが0件なら0が返る
				nextId = maxId + 1;
			}

		} catch (SQLException | NamingException error) {
			error.printStackTrace();
		}
		return String.valueOf(nextId);
	}

	// 従業員情報をデータベースに登録する
	public boolean insertEmployee(Employee newEmployee) {
		String sql = "INSERT INTO employees (Id, name, email, password, age, profile, birthplace, height, weight, loginId) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		try (Connection connection = getDataSource().getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

			preparedStatement.setInt(1, newEmployee.getId());
			preparedStatement.setString(2, newEmployee.getName());
			preparedStatement.setString(3, newEmployee.getEmail());
			preparedStatement.setString(4, newEmployee.getPassword());
			preparedStatement.setInt(5, newEmployee.getAge());
			preparedStatement.setString(6, newEmployee.getProfile());
			preparedStatement.setString(7, newEmployee.getBirthplace());
			preparedStatement.setDouble(8, newEmployee.getHeight());
			preparedStatement.setDouble(9, newEmployee.getWeight());
			preparedStatement.setString(10, newEmployee.getloginId());

			int affectedRows = preparedStatement.executeUpdate();
			System.out.println("executeUpdateの結果(影響行数): " + affectedRows);
			return affectedRows > 0;

		} catch (SQLException | NamingException error) {
			error.printStackTrace();
			return false;
		}
	}

	// データベースから従業員の一覧を取得する
	public List<Employee> getAllEmployees() {
		List<Employee> employeeList = new ArrayList<>();
		String sql = "SELECT id, name, email, age, profile, birthplace, height, weight, loginId, updated_at  FROM employees";

		try (Connection connection = getDataSource().getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				ResultSet resultSet = preparedStatement.executeQuery()) {

			while (resultSet.next()) {
				Employee newEmployee = new Employee();
				newEmployee.setId(resultSet.getInt("Id"));
				newEmployee.setName(resultSet.getString("name"));
				newEmployee.setEmail(resultSet.getString("email"));
				newEmployee.setAge(resultSet.getInt("age"));
				newEmployee.setProfile(resultSet.getString("profile"));
				newEmployee.setBirthplace(resultSet.getString("birthplace"));
				newEmployee.setHeight(resultSet.getDouble("height"));
				newEmployee.setWeight(resultSet.getDouble("weight"));
				newEmployee.setloginId(resultSet.getString("loginId"));
				newEmployee.setupdated_at(resultSet.getString("updated_at"));

				employeeList.add(newEmployee);
			}

		} catch (SQLException | NamingException error) {
			error.printStackTrace();
		}

		return employeeList;
	}

	// ログインIDとパスワードが合う従業員を1人探す（合わなければ null）
	public Employee findByLoginIdAndPassword(String loginId, String password) {
		String sql = "SELECT id, name, loginId FROM employees WHERE loginId = ? AND password = ?";

		try (Connection connection = getDataSource().getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

			preparedStatement.setString(1, loginId);
			preparedStatement.setString(2, password);

			try (ResultSet resultSet = preparedStatement.executeQuery()) {
				if (resultSet.next()) {
					Employee newEmployee = new Employee();
					newEmployee.setId(resultSet.getInt("id"));
					newEmployee.setName(resultSet.getString("name"));
					newEmployee.setloginId(resultSet.getString("loginId"));
					return newEmployee;
				}
			}

		} catch (SQLException |

				NamingException error) {
			error.printStackTrace();
		}

		return null;
	}
}
