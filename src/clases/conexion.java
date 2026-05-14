
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Karla
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class conexion {

    Connection oConexion; 

    public void conectar(){
        try {           
            String url = "jdbc:mysql://localhost:3306/p3t4?useSSL=false&serverTimezone=UTC";
            String usuario = "root";
            String password = "12345";
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            oConexion = DriverManager.getConnection(url,usuario,password);
            System.out.println("¡Conexion exitosa!");
            
        } catch (ClassNotFoundException ex) {
            System.out.println("No se pudo conectar a la base de datos. "+ex.toString());
        } catch(SQLException ex){
            System.out.println("Error al conectar..."+ex.toString());   
        }              
    }

    public void desconectar() {
        try {
            oConexion.close();
            System.out.println("¡Desconexion exitosa!");
        } catch (SQLException ex) {
            System.out.println("Error de cierre de la base de datos..." + ex.getMessage());
        }
    }

    // TABLA EMPLEADO
    public void insertarEmpleado(int idEmp, String n1, String n2,
                                 String apPat, String apMat, String calle,
                                 String num, String col, String cp, String cd,
                                 String genero, int idEmpSup) {
        String sql = "INSERT INTO empleado "
                + "(idEmp, n1, n2, apPat, apMat, calle, num, col, cp, cd, genero, idEmpSup) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        try {
            
            this.conectar();
            PreparedStatement ps = oConexion.prepareStatement(sql); 
            
            ps.setInt(1, idEmp);
            ps.setString(2, n1);
            ps.setString(3, n2);
            ps.setString(4, apPat);
            ps.setString(5, apMat);
            ps.setString(6, calle);
            ps.setString(7, num);
            ps.setString(8, col);
            ps.setString(9, cp);
            ps.setString(10, cd);
            ps.setString(11, genero);  //'YYYY-MM-DD'
            ps.setInt(12, idEmpSup);
            
            ps.executeUpdate();            
            System.out.println("Empleado insertado correctamente.");            
            this.desconectar();
            
        } catch (SQLException e) {
            System.out.println("Error al insertar empleado: " + e.getMessage());
        }
    }

    public void modificarEmpleado(int idEmp, String n1, String n2,
                                 String apPat, String apMat, String calle,
                                 String num, String col, String cp, String cd,
                                 String genero, int idEmpSup) {
        String sql = "UPDATE empleado SET "
                + "n1=?, n2=?, apPat=?, apMat=?, calle=?, num=?, col=?, cp=?, cd=?, genero=?, idEmpSup=? "
                + "WHERE idEmp = '"+idEmp+"'";
        try {
            
            this.conectar();
            PreparedStatement ps = oConexion.prepareStatement(sql);

            ps.setString(1, n1);
            ps.setString(2, n2);
            ps.setString(3, apPat);
            ps.setString(4, apMat);
            ps.setString(5, calle);
            ps.setString(6, num);
            ps.setString(7, col);
            ps.setString(8, cp);
            ps.setString(9, cd);
            ps.setString(10, genero);
            ps.setInt(11, idEmpSup);

            ps.executeUpdate();
            System.out.println("Empleado actualizado correctamente.");
            this.desconectar();
            
        } catch (SQLException e) {
            System.out.println("Error al actualizar empleado: " + e.getMessage());
        }
    }

    public void eliminarEmpleado(int idEmp) {
        String sql = "DELETE FROM empleado WHERE idEmp=?";
        try {
            
            this.conectar();
            PreparedStatement ps = oConexion.prepareStatement(sql);

            ps.setInt(1, idEmp);
            ps.executeUpdate();
            System.out.println("Empleado eliminado correctamente.");
            this.desconectar();
            
        } catch (SQLException e) {
            System.out.println("Error al eliminar empleado: " + e.getMessage());
        }
    }    
     
    
    public void mostrarEmpleados(JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        Statement st;
        String sql = "SELECT * FROM empleado";
        try {
            
            this.conectar();
            st = (Statement) oConexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            Object[] arr = new Object[12];
            while (rs.next()) {
                arr[0]= rs.getInt(1);
                arr[1]= rs.getString(2);
                arr[2]= rs.getString(3);
                arr[3]= rs.getString(4);
                arr[4]= rs.getString(5);
                arr[5]= rs.getString(6);
                arr[6]= rs.getString(7);
                arr[7]= rs.getString(8);
                arr[8]= rs.getString(9);
                arr[9]= rs.getString(10);
                arr[10]= rs.getString(11);
                arr[11]= rs.getInt(12);
                modelo.addRow(arr);
            }
            tabla.setModel(modelo);
            this.desconectar();
            
        } catch (SQLException e) {
            System.out.println("Error al mostrar empleados: " + e.getMessage());
        }
    }

    // TABLA PACIENTE_TEL
    public void insertarEmpleadoTel(int idEmp, String telefono) {
        String sql = "INSERT INTO empleado_tel (idEmp, telefono) VALUES (?,?)";
        try {
            
            this.conectar();
            PreparedStatement ps = oConexion.prepareStatement(sql);

            ps.setInt(1, idEmp);
            ps.setString(2, telefono);
            ps.executeUpdate();
            System.out.println("Teléfono de empleado insertado.");
            
            this.desconectar();
        } catch (SQLException e) {
            System.out.println("Error al insertar teléfono de empleado: " + e.getMessage());
        }
    }

    public void eliminarEmpleadoTel(int id) {
        String sql = "DELETE FROM empleado_tel WHERE idEmp = '"+id+"'";
        try {
            
            this.conectar();        
            PreparedStatement ps = oConexion.prepareStatement(sql);
            ps.executeUpdate();
            System.out.println("Teléfono de empleado eliminado.");
            
            this.desconectar();
        } catch (SQLException e) {
            System.out.println("Error al eliminar teléfono de empleado: " + e.getMessage());
        }
    }

    public void modificarEmpleadoTel(int idEmp, String telefonoViejo, String telefonoNuevo) {
        String sql = "UPDATE empleado_tel SET telefono='"+telefonoViejo+"' WHERE idEmp= '"+idEmp+"' AND telefono='"+telefonoViejo+"'";
        try {
            
            this.conectar();
            PreparedStatement ps = oConexion.prepareStatement(sql);
            ps.executeUpdate();
            System.out.println("Telefono de empleado actualizado.");
             
            this.desconectar();
        } catch (SQLException e) {
            System.out.println("Error al actualizar teléfono de empleado: " + e.getMessage());
        }
    }

    public void mostrarEmpleadoTel(JTable tabla, int id) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        Statement st;
        String sql = "SELECT * FROM empleado_tel where idEmp = '"+id+"'";
        
        try {
            this.conectar();
        
            st = (Statement) oConexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            Object[] arr = new Object[2];
            
            while (rs.next()) {
                arr[0]= rs.getInt(1);                
                arr[1]= rs.getString(2);
                modelo.addRow(arr);
            }
            
            this.desconectar();
        } catch (SQLException e) {
            System.out.println("Error al mostrar los datos de los empleados: " + e.getMessage());
        }
    }
    
    
    public void mostrarEmpleadoUnico(JTable tabla, int id) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        Statement st;
        String sql = "SELECT * FROM empleado where idEmp = '"+id+"'";
        try {
            
            this.conectar();
            st = (Statement) oConexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            Object[] arr = new Object[12];
            while (rs.next()) {
                arr[0]= rs.getInt(1);
                arr[1]= rs.getString(2);
                arr[2]= rs.getString(3);
                arr[3]= rs.getString(4);
                arr[4]= rs.getString(5);
                arr[5]= rs.getString(6);
                arr[6]= rs.getString(7);
                arr[7]= rs.getString(8);
                arr[8]= rs.getString(9);
                arr[9]= rs.getString(10);
                arr[10]= rs.getString(11);
                arr[11]= rs.getInt(12);
                modelo.addRow(arr);
            }
            tabla.setModel(modelo);
            this.desconectar();
            
        } catch (SQLException e) {
            System.out.println("Error al mostrar empleado: " + e.getMessage());
        }
    }
    
}

    
