package org.ies.tierno;

import lombok.extern.log4j.Log4j;
import org.ies.tierno.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Log4j
public class Main {
    public static void main(String[] args) {
        listStudents().forEach(log::info);

        var student = new Student("233444X", "George", "Pig", 2323);
        save(student);
    }

    public static List<Student> listStudents() {
        String sql = "SELECT * FROM student";
        List<Student> students = new ArrayList<>();
        try (
                Connection conn = DatabaseConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                var rs = ps.executeQuery()
        ) {
            while (rs.next()) {
                students.add(
                        new Student(
                                rs.getString("nif"),
                                rs.getString("name"),
                                rs.getString("surname"),
                                rs.getInt("zipCode")
                        )
                );
            }
        } catch (SQLException e) {
            log.error("Error accediendo a la base de datos", e);
        }
        return students;
    }

    public static void save(Student student) {
        String insert = "INSERT INTO student(nif, name, surname, zipCode) VALUES(?, ?, ?, ?)";
        try (
                Connection conn = DatabaseConnectionFactory.getConnection();
                var ps = conn.prepareStatement(insert);
        ) {
            ps.setString(1, student.getNif());
            ps.setString(2, student.getName());
            ps.setString(3, student.getSurname());
            ps.setInt(4, student.getZipCode());

            ps.executeUpdate();
        } catch (SQLException e) {
            log.error("Error al insertar el estudiante", e);
        }
    }//
}