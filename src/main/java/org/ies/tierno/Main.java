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
}