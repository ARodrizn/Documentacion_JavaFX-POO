package com.proyecto.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB{
  // datos para la conexion
  private static final String URL = "jdbc:default:connection";
  private static final String USER = "system";
  private static final String PASS = "TuPassword123";

  public static Connection obtenerConexion() throws SQLException {
      return DriverManager.getConnection(URL, USER, PASS);
  }

  public static void main(String[] args){
      try (Connection conn = obtenerConexion()){
          System.out.println("Conexion realizada exitosamente!");
      } catch (SQLException e){
          System.out.println("ERROR: No se ha podido realizar la conexion" + e.getMessage());
      }
  }
}