package org.end.uiuverse.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;
import org.end.uiuverse.db.SectionDao;
import org.end.uiuverse.model.Section;

public class ForumController {
    @FXML private TableView<Section> sectionTable;
    @FXML private TableColumn<Section, String> nameCol;
    @FXML private TableColumn<Section, String> descCol;
    @FXML private TableColumn<Section, Integer> topicCol;
    @FXML private TableColumn<Section, Integer> postCol;
    @FXML private TableColumn<Section, String> lastCol;

    @FXML
    public void initialize() {
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        descCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        topicCol.setCellValueFactory(new PropertyValueFactory<>("topicCount"));
        postCol.setCellValueFactory(new PropertyValueFactory<>("postCount"));
        lastCol.setCellValueFactory(new PropertyValueFactory<>("lastActivity"));

        SectionDao dao = new SectionDao();
        ObservableList<Section> sections = FXCollections.observableArrayList(dao.findAll());
        sectionTable.setItems(sections);
    }
}