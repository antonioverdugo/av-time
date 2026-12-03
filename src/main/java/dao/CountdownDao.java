package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import connection.ConnectionSqlite;
import models.CountdownModel;

public class CountdownDao {

	public int registerCountdown(CountdownModel countdownModel) {
		String sql = "INSERT INTO countdowns (speaker, minutes, seconds) VALUES(?,?,?);";
		try (PreparedStatement stm = ConnectionSqlite.getConnection().prepareStatement(sql,
				Statement.RETURN_GENERATED_KEYS)) {
			stm.setString(1, countdownModel.getSpeaker());
			stm.setInt(2, countdownModel.getMinutes());
			stm.setInt(3, countdownModel.getSeconds());
			stm.execute();
			try (ResultSet rs = stm.getGeneratedKeys()) {
				if (rs.next()) {
					return rs.getInt(1);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return -1;
	}

	public CountdownModel getCountdown(int id) {

		CountdownModel countdown = null;

		String sql = "SELECT * FROM countdowns WHERE id = ?";
		try (PreparedStatement stm = ConnectionSqlite.getConnection().prepareStatement(sql)) {
			stm.setInt(1, id);
			countdown = new CountdownModel();
			try (ResultSet resultSet = stm.executeQuery()) {
				if (resultSet.next()) {
					countdown.setId(resultSet.getInt("id"));
					countdown.setMinutes(resultSet.getInt("minutes"));
					countdown.setSeconds(resultSet.getInt("seconds"));
					countdown.setSpeaker(resultSet.getString("speaker"));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();

		}
		return countdown;
	}

	public List<CountdownModel> getListCountdownModel() {
		List<CountdownModel> listCountdownModel = new ArrayList<>();
		String sql = "SELECT * FROM countdowns;";
		try (PreparedStatement stm = ConnectionSqlite.getConnection().prepareStatement(sql)) {
			try (ResultSet resultSet = stm.executeQuery()) {
				while (resultSet.next()) {
					CountdownModel countdownModel = new CountdownModel();
					countdownModel.setId(resultSet.getInt("id"));
					countdownModel.setSpeaker(resultSet.getString("speaker"));
					countdownModel.setMinutes(resultSet.getInt("minutes"));
					countdownModel.setSeconds(resultSet.getInt("seconds"));

					listCountdownModel.add(countdownModel);
				}

			}

		} catch (SQLException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Error al obtener las cuentas atras del BD", "Error",
					JOptionPane.ERROR_MESSAGE);

		}
		return listCountdownModel;
	}

	public boolean updateCountdown(CountdownModel countdownModel) throws SQLException {
		boolean result = false;
		String sql = "UPDATE countdowns SET speaker=?, minutes=?, seconds=? WHERE id = ?;";

		try (PreparedStatement stm = ConnectionSqlite.getConnection().prepareStatement(sql)) {
			stm.setString(1, countdownModel.getSpeaker());
			stm.setInt(2, countdownModel.getMinutes());
			stm.setInt(3, countdownModel.getSeconds());
			stm.setInt(4, countdownModel.getId());
			stm.execute();
			result = true;

		} catch (SQLException e) {
			System.out.println("Error al actualizar el countdown" + e.getMessage());
			e.printStackTrace();
		}
		return result;
	}

	public boolean deleteCountdown(int id) {
		boolean result = false;

		String sql = "DELETE FROM countdowns WHERE id = ?;";
		try (PreparedStatement stm = ConnectionSqlite.getConnection().prepareStatement(sql)) {
			stm.setInt(1, id);
			stm.execute();
			result = true;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return result;
	}

}
