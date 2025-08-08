/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.biblio.javafxcrud.data;

import java.sql.ResultSet;
import java.sql.Statement;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 *
 * @author mongk
 */
public class AppQuery {
    private DBConnection c =new DBConnection();
    
    
    public void addBook(com.biblio.javafxcrud.model.Book book){
        try{
            c.getDBConn();
            java.sql.PreparedStatement ps = c.getCon().prepareStatement("insert into book(titre,auteur,annee)values(?,?,?)");
            ps.setString(1,book.getTitre());
            ps.setString(2,book.getAuteur());
            ps.setString(3, book.getAnnee());
            ps.execute();
            ps.close();
            c.closeConnection();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    public ObservableList<com.biblio.javafxcrud.model.Book> getBookList(){
        ObservableList<com.biblio.javafxcrud.model.Book> bookList =FXCollections.observableArrayList();
        try{
            String query ="select id, titre, auteur, annee from book order by annee asc";
            c.getDBConn();
            Statement st = c.getCon().createStatement();
            ResultSet rs = st.executeQuery(query);
            com.biblio.javafxcrud.model.Book b;
            while(rs.next()){
                b =new com.biblio.javafxcrud.model.Book(rs.getInt("id"), rs.getString("titre"), rs.getString("auteur"), rs.getString("annee"));
                bookList.add(b);
            }
            rs.close();
            st.close();
            c.closeConnection();
            
        }catch(Exception e){
            e.printStackTrace();
        }
        return bookList;
    }
    
    public void updateBook(com.biblio.javafxcrud.model.Book book){
        try{
            c.getDBConn();
            java.sql.PreparedStatement ps = c.getCon().prepareStatement("UPDATE `book_list`.`book`\n" +
                    "SET\n" +
                    "`titre` = ?,\n" +
                    "`auteur` = ?,\n" +
                    "`annee` = ?\n" +
                    "WHERE `id` = ?");
            ps.setString(1, book.getTitre());
            ps.setString(2, book.getAuteur());
            ps.setString(3, book.getAnnee());
            ps.setInt(4, book.getId());
            ps.execute();
            ps.close();
            c.closeConnection();
            
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
    
    public void deleteBook(com.biblio.javafxcrud.model.Book book){
        try{
            c.getDBConn();
            java.sql.PreparedStatement ps = c.getCon().prepareStatement("DELETE FROM `book`\n" +
                "WHERE id= ?;");
            ps.setInt(1, book.getId());
            ps.execute();
            ps.close();
            c.closeConnection();
            
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
}
