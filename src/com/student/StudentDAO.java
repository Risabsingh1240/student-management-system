package com.student;

import java.sql.*;

public class StudentDAO {

    // 1.ADD STUDENT
    public void addStudent(Student student){
        String sql="INSERT INTO students(name,email,course,year,marks)VALUES(?,?,?,?,?)";
        try(Connection con=DBConnection.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){

            ps.setString(1,student.getName());
            ps.setString(2,student.getEmail());
            ps.setString(3,student.getCourse());
            ps.setInt(4,student.getYear());
            ps.setDouble(5,student.getMarks());
            ps.executeUpdate();
            System.out.println("Student added successfully!");
        } catch (Exception e){
            System.out.println("Error:"+e.getMessage());
        }
    }
    // 2. VIEW ALL STUDENTS
    public void viewAllStudents(){
        String sql="SELECT*FROM students";
        try(Connection con=DBConnection.getConnection();
    Statement st=con.createStatement();
    ResultSet rs=st.executeQuery(sql)){

        System.out.println("\n----ALL Students-----");
        while(rs.next()){
            System.out.println(
                rs.getInt("id")+"|"+
                rs.getString("name")+"|"+
                rs.getString("email")+"|"+
                rs.getString("course")+"|"+
                "Year:"+ rs.getInt("year")+ " | " +
                "Marks:"+rs.getDouble("marks")
            );
        }
    }catch(Exception e){
        System.out.println("Error:"+e.getMessage());
    }
    }
    // 3. SEARCH STUDENT BY NAME
    public void searchStudent(String keyword){
        String sql="SELECT * FROM students WHERE name LIKE?";
        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql)){

                ps.setString(1,"%"+keyword+"%");
                ResultSet rs=ps.executeQuery();
                System.out.println("\n----Search Result-----");
                while(rs.next()){
                    System.out.println(
                        rs.getInt("id")+"|"+
                        rs.getString("name")+"|"+
                        rs.getString("email")+"|"+
                        rs.getString("email")+"|"+
                        rs.getString("course")+"|"+
                        "Year:"+rs.getInt("year")+"|"+
                        "Marks:"+rs.getDouble("marks")
                    );
                }
            }catch(Exception e){
                System.out.println("Error:"+e.getMessage());
            }
    }
    //UPDATE STUDENT
    public void updateStudent(int id,double marks,int year){
        String sql="UPDATE students SET marks=?, year=? WHERE id=?";
        try(Connection con=DBConnection.getConnection();
           PreparedStatement ps=con.prepareStatement(sql)){

            ps.setDouble(1,marks);
            ps.setInt(2,year);
            ps.setInt(3,id);
            ps.executeUpdate();
            System.out.println("Student updated successfully!");
           }catch(Exception e){
            System.out.println("Error:"+e.getMessage());
           }
    }
    // 5.DELETE STUDENT
    public void deleteStudent(int id){
        String sql="DELETE FROM students WHERE id=?";
        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql)) {

                ps.setInt(1, id);
                ps.executeUpdate();
                System.out.println("Student deleted successfully!");
            }catch(Exception e){
                System.out.println("Error:"+e.getMessage());
            }
    }
}
