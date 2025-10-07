package org.example.Data;

import org.example.Domain.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import static org.example.Connection.ConnectionDB.getConnection;

public class StudentDAO {
    public List<Student> getStudents(){
        List<Student> students = new ArrayList<>();
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        Connection connection = getConnection();

        String query = "SELECT * FROM estudiante ORDER BY id_estudiante";
        try {
            assert connection != null;
            preparedStatement = connection.prepareStatement(query);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                var student = new Student();
                student.setIdEstudiante(resultSet.getInt("id_estudiante"));
                student.setName(resultSet.getString("nombre"));
                student.setLastName(resultSet.getString("apellido"));
                student.setEmail(resultSet.getString("email"));
                student.setCellphone(resultSet.getString("telefono"));
                students.add(student);
            }
        } catch (Exception e) {
            System.out.println("Error al obtener los estudiantes: " + e.getMessage());
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar la conexion: " + e.getMessage());
            }
        }
        return students;
    }

    public boolean findStudent(Student student){
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        Connection connection = getConnection();
        boolean exists = false;

        String query = "SELECT * FROM estudiante WHERE id_estudiante = ?";
        try {
            assert connection != null;
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, student.getIdEstudiante());
            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                exists = true;
                student.setName(resultSet.getString("nombre"));
                student.setLastName(resultSet.getString("apellido"));
                student.setEmail(resultSet.getString("email"));
                student.setCellphone(resultSet.getString("telefono"));
            }
        } catch (Exception e) {
            System.out.println("Error al buscar el estudiante: " + e.getMessage());
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar la conexion: " + e.getMessage());
            }
        }
        return exists;
    }

    public boolean addStudent(Student student) {
        PreparedStatement preparedStatement = null;
        Connection connection = getConnection();
        boolean added = false;

        String query = "INSERT INTO estudiante (nombre, apellido, email, telefono) VALUES (?, ?, ?, ?)";
        try {
            assert connection != null;
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getLastName());
            preparedStatement.setString(3, student.getEmail());
            preparedStatement.setString(4, student.getCellphone());
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                added = true;
            }
        } catch (Exception e) {
            System.out.println("Error al agregar el estudiante: " + e.getMessage());
        } finally {
            try {
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar la conexion: " + e.getMessage());
            }
        }
        return added;
    }

    public  boolean updateStudent(Student student) {
        PreparedStatement preparedStatement = null;
        Connection connection = getConnection();
        boolean updated = false;

        String query = "UPDATE estudiante SET nombre = ?, apellido = ?, email = ?, telefono = ? WHERE id_estudiante = ?";
        try {
            assert connection != null;
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getLastName());
            preparedStatement.setString(3, student.getEmail());
            preparedStatement.setString(4, student.getCellphone());
            preparedStatement.setInt(5, student.getIdEstudiante());
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                updated = true;
            }
        } catch (Exception e) {
            System.out.println("Error al actualizar el estudiante: " + e.getMessage());
        } finally {
            try {
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar la conexion: " + e.getMessage());
            }
        }
        return updated;
    }

    public  boolean deleteStudent(Student student) {
        PreparedStatement preparedStatement = null;
        Connection connection = getConnection();
        boolean deleted = false;

        String query = "DELETE FROM estudiante WHERE id_estudiante = ?";
        try {
            assert connection != null;
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, student.getIdEstudiante());
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                deleted = true;
            }
        } catch (Exception e) {
            System.out.println("Error al eliminar el estudiante: " + e.getMessage());
        } finally {
            try {
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar la conexion: " + e.getMessage());
            }
        }
        return deleted;
    }

    public static void main(String[] args) {
        var dao = new StudentDAO();
        System.out.println("Listado de estudiantes");
        List<Student> students = dao.getStudents();
        students.forEach(System.out::println);

        System.out.println("\nBuscar estudiante con ID 1");
        var student = new Student(1);
        var found = dao.findStudent(student);
        if (found) {
            System.out.println("Estudiante encontrado: " + student);
        } else {
            System.out.println("Estudiante no encontrado");
        }

        System.out.println("\nAgregar nuevo estudiante");
        var newStudent = new Student("Juan", "Perez", "josor@gmail.com", "3001234567");
        var added = dao.addStudent(newStudent);
        if (added) {
            System.out.println("Estudiante agregado: " + newStudent);
        } else {
            System.out.println("Error al agregar el estudiante");
        }
        System.out.println("\nActualizar estudiante con ID 2");
        var updateStudent = new Student(2, "Maria", "Gomez", "maria@gmail.com", "3007654321");
        var updated = dao.updateStudent(updateStudent);
        if (updated) {
            System.out.println("Estudiante actualizado: " + updateStudent);
        } else {
            System.out.println("Error al actualizar el estudiante");
        }
        System.out.println("\nEliminar estudiante con ID 2");
        var deleteStudent = new Student(2);
        var deleted = dao.deleteStudent(deleteStudent);
        if (deleted) {
            System.out.println("Estudiante eliminado: " + deleteStudent);
        } else {
            System.out.println("Error al eliminar el estudiante");
        }
    }
}
