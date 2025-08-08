/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.biblio.javafxcrud;

import com.biblio.javafxcrud.data.AppQuery;
import com.biblio.javafxcrud.model.Book;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import java.net.URL;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.stream.Collectors;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

/**
 * FXML Controller class
 *
 * @author mongk
 */
public class BibliothequeController implements Initializable {

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        showBooks();
        btnUpdate.setDisable(true);
        btnDelete.setDisable(true);
        fieldSearch.textProperty().addListener((ObeservableList, oldValue,newValue)->{
            filterData(newValue);
        });
    }    
    @FXML
    public TextField fieldTitre;
    @FXML
    public TextField fieldAuteur;
    @FXML
    public TextField fieldAnnee;
    @FXML
    public TextField fieldSearch;
    
    @FXML
    public Button btnNew;
    @FXML
    public Button btnSave;
    @FXML
    public Button btnUpdate;
    @FXML
    public Button btnDelete;
    
    @FXML
    public TableView<Book> tableView;
    
    @FXML
    public TableColumn<Book, Integer> colId;
    @FXML
    public TableColumn<Book, String> colTitre;
    @FXML
    public TableColumn<Book, String> colAuteur;
    @FXML
    public TableColumn<Book, String> colAnnee;
    
    
    private Book book;
    
    @FXML
    private void addBook(){
        com.biblio.javafxcrud.model.Book book = new com.biblio.javafxcrud.model.Book(fieldTitre.getText(), fieldAuteur.getText(), fieldAnnee.getText());
        com.biblio.javafxcrud.data.AppQuery query = new AppQuery();
        query.addBook(book);
    }
    
    
    @FXML
    private void showBooks(){
        com.biblio.javafxcrud.data.AppQuery query = new com.biblio.javafxcrud.data.AppQuery();
        ObservableList<Book> list = query.getBookList();
        colId.setCellValueFactory(new PropertyValueFactory<Book, Integer>("id"));
        colTitre.setCellValueFactory(new PropertyValueFactory<Book, String>("titre"));
        colAuteur.setCellValueFactory(new PropertyValueFactory<Book, String>("auteur"));
        colAnnee.setCellValueFactory(new PropertyValueFactory<Book, String>("annee"));
        tableView.setItems(list);
    }
    
    
    @FXML
    public void mouseClicked(MouseEvent e){
        try{
            Book book = tableView.getSelectionModel().getSelectedItem();
            book = new Book(book.getId(),book.getTitre(),book.getAuteur(),book.getAnnee());
            this.book = book;
            fieldTitre.setText(book.getTitre());
            fieldAuteur.setText(book.getAuteur());
            fieldAnnee.setText(book.getAnnee());
            btnUpdate.setDisable(false);
            btnDelete.setDisable(false);
            btnSave.setDisable(true);
            
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
    
    
    @FXML
    private void updateBook(){
        try{
            com.biblio.javafxcrud.data.AppQuery query = new com.biblio.javafxcrud.data.AppQuery();
            com.biblio.javafxcrud.model.Book book = new com.biblio.javafxcrud.model.Book(this.book.getId(), fieldTitre.getText(), fieldAuteur.getText(), fieldAnnee.getText());
            query.updateBook(book);
            showBooks();
            clearFields();
            btnUpdate.setDisable(true);
            btnDelete.setDisable(true);
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
    
    @FXML
    private void deleteBook(){
        try{
            com.biblio.javafxcrud.data.AppQuery query = new com.biblio.javafxcrud.data.AppQuery();
            com.biblio.javafxcrud.model.Book book = new com.biblio.javafxcrud.model.Book(this.book.getId(), fieldTitre.getText(), fieldAuteur.getText(), fieldAnnee.getText());
            query.deleteBook(book);
            showBooks();
            btnUpdate.setDisable(true);
            btnDelete.setDisable(true);
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
    
    private void clearFields(){
        fieldTitre.setText("");
        fieldAuteur.setText("");
        fieldAnnee.setText("");
    }
    
    @FXML
    private void clickNew(){
        btnUpdate.setDisable(true);
        btnDelete.setDisable(true);
        clearFields();
        btnSave.setDisable(false);
    }
    
    private void filterData(String searchName){
        ObservableList<Book> filterData = FXCollections.observableArrayList();
        com.biblio.javafxcrud.data.AppQuery query = new com.biblio.javafxcrud.data.AppQuery();
        ObservableList<Book> list = query.getBookList();
        for(Book book:list){
            if(book.getTitre().toLowerCase().contains(searchName.toLowerCase())
                    ||book.getAuteur().toLowerCase().contains(searchName.toLowerCase())
                    ||book.getAnnee().toLowerCase().contains(searchName.toLowerCase())){
                filterData.add(book);
            }
        }
        tableView.setItems(filterData);
        
    }
    
    @FXML
    private void showStats() {
        ObservableList<Book> list = tableView.getItems();

        if (list.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Statistiques");
            alert.setHeaderText(null);
            alert.setContentText("Aucun livre dans la bibliothèque.");
            alert.showAndWait();
            return;
        }

        long totalLivres = list.size();

        Map<String, Long> livresParAuteur = list.stream()
                .collect(Collectors.groupingBy(Book::getAuteur, Collectors.counting()));

        int anneeMin = list.stream()
                .mapToInt(b -> Integer.parseInt(b.getAnnee()))
                .min()
                .orElse(0);

        int anneeMax = list.stream()
                .mapToInt(b -> Integer.parseInt(b.getAnnee()))
                .max()
                .orElse(0);

        StringBuilder sb = new StringBuilder();
        sb.append("Nombre total de livres : ").append(totalLivres).append("\n\n");

        sb.append("Livres par auteur :\n");
        livresParAuteur.forEach((auteur, count) -> sb.append(auteur).append(" : ").append(count).append("\n"));

        sb.append("\nAnnée la plus ancienne : ").append(anneeMin);
        sb.append("\nAnnée la plus récente : ").append(anneeMax);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Statistiques de la bibliothèque");
        alert.setHeaderText(null);
        alert.setContentText(sb.toString());
        alert.showAndWait();
    }
    
    
}
