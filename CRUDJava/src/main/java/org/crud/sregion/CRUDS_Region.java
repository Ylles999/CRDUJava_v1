package org.crud.sregion;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.io.IOException;
import java.sql.SQLException;
import java.sql.Types;

/* 
 * CRUD (CREATE READ UPDATE DELETE): JAVA 1.8
 */

public class CRUDS_Region {

	static Connection conecction = null;
	static String driver = "oracle.jdbc.driver.OracleDriver";
	static String URL = "jdbc:oracle:thin:@localhost:1521:orcl";
	
	public static void connectDatabaseOracle() throws IOException,SQLException {
		try {
			Class.forName(driver).newInstance();
			System.out.println("CARGO DRIVER CORRECTAMENTE: ojdbc8.jar");
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		try {
			conecction = DriverManager.getConnection(URL, "system", "Yllescas23");
			System.out.println("REALIZO CONEXION CORRECTAMENTE: Oracle19c");
		} catch (Exception e) {
			System.out.println("Exeption:" + e.getMessage());
		}
	}
	
	public static void agregarS_Region(int id, String name) throws IOException, SQLException{
		try {
			//CONEXION
			connectDatabaseOracle();
			
			//Query
			//PARAMETROS: ALIAS a, Parameter P, ?, :P	1,2
			String sql = "INSERT INTO S_REGION (ID,NAME) VALUES (?,?)";
			
			PreparedStatement ps = conecction.prepareStatement(sql);
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.executeQuery();
			System.out.println("AGREGO UN REGISTRO:" + id + ";" + name);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}finally {
			conecction.close();
		}
	}
	
	public static void modificarS_region(String name, int id) throws IOException, SQLException{
		try {
			//CONEXION
			connectDatabaseOracle();
			
			//Query
			//PARAMETROS: ALIAS a, Parameter P, ?, :P	1,2
			String sql = "UPDATE S_REGION SET NAME = ? WHERE ID = ?";
			
			PreparedStatement ps = conecction.prepareStatement(sql);
			ps.setString(1, name);
			ps.setInt(2, id);
			
			ps.executeQuery();
			System.out.println("MODIFICO EL REGISTRO:" + id + ";" + name);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}finally {
			conecction.close();
		}
	}
	
	public static void eliminarS_Region(int id) throws IOException,SQLException{
		try {
			//CONEXION
			connectDatabaseOracle();
			
			//Query
			//PARAMETROS: 
			String sql = "DELETE FROM S_REGION WHERE ID = ?";
			
			PreparedStatement ps = conecction.prepareStatement(sql);
			ps.setInt(1, id);
			
			ps.executeQuery();
			System.out.println("ELIMINO EL REGISTRO:" + id);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}finally {
			conecction.close();
		}
	}
	
	public static void consultaIndividualS_Region(int id) throws IOException, SQLException{
		try {
			//CONEXION
			connectDatabaseOracle();
			
			//Query
			//PARAMETROS: 
			String sql = "SELECT * FROM S_REGION WHERE ID = ?";
			PreparedStatement ps = conecction.prepareStatement(sql);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				System.out.println(rs.getInt("id") + "," + rs.getString("name"));
			}
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}finally {
			conecction.close();
		}
	}
	
	public static void consultaGeneralS_Region() throws IOException, SQLException{
		try {
			//CONEXION
			connectDatabaseOracle();
			
			//Query
			//PARAMETROS: 
			String sql = "SELECT * FROM S_REGION";
			PreparedStatement ps = conecction.prepareStatement(sql);
			
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				System.out.println(rs.getInt("id") + "," + rs.getString("name"));
			}
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}finally {
			conecction.close();
		}
	}
	
	public static void invocaStoredProcedureProc(int id, String name) throws IOException,SQLException{
		try {
			connectDatabaseOracle();
			
			//PARAMETROS
			CallableStatement cs = conecction.prepareCall("CALL proc(?,?)");
			cs.setInt(1, id);
			cs.setString(2, name);
			cs.execute();
			System.out.println("EJECUTO STORED PROCEDURE: PROC");
		} catch (Exception e) {
			System.out.println("Exception: " + e.getMessage());
		} finally {
			conecction.close();
		}
	}
	
	public static void invocaFunctionSalarioBonoEmpleado(double salario, double bono) throws IOException, SQLException{
		try {
			connectDatabaseOracle();
			
			//QUERY
			CallableStatement cs = conecction.prepareCall ("{ ? = call FUNCION_SALARIO_BONO_EMPLEADO (?,?)}");
			cs.registerOutParameter(1, Types.FLOAT);
			cs.setDouble(2, salario);
			cs.setDouble(3, bono);
			cs.execute();
			
			float resultado = cs.getFloat(1);
			System.out.println("RETURN = " + resultado);
		} catch (Exception e) {
			System.out.println("Exception: " + e.getMessage());
		} finally {
			conecction.close();
		}
	}

	public static void main (String[] args) throws IOException,SQLException {
		//connectDatabaseOracle();
		//agregarS_Region(6, "TAMAULIPAS");
		//modificarS_region("CIUDAD VICTORIA",2);
		//eliminarS_Region(3);
		//consultaIndividualS_Region(1)
		//consultaGeneralS_Region();
		//invocaStoredProcedureProc(7, "NUEVO LEON");
		invocaFunctionSalarioBonoEmpleado(28000.0, 4900.0);
	}

}
