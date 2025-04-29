package com.example.teambangan.Views;

import com.example.teambangan.Model.CommunityService;
import com.example.teambangan.Model.ServicesModel;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.util.Builder;

public class ServicesView implements Builder<Region> {

    private final ServicesModel model;
    private final Runnable addService;
    private final Runnable editService;
    private TableView<CommunityService> table;

    public ServicesView(ServicesModel model, Runnable addService, Runnable editService) {
        this.model = model;
        this.addService = addService;
        this.editService = editService;
    }

    @Override
    public Region build() {
        table = createServicesTable();
        return GUI.createVBox(10, new Insets(0), Pos.TOP_LEFT,
                GUI.createSubHeading("Community Services"),
                table,
                createServiceButtons());
    }

    private TableView<CommunityService> createServicesTable() {
        table = new TableView<>();

        TableColumn<CommunityService, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        table.getColumns().add(nameCol);

        TableColumn<CommunityService, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        table.getColumns().add(typeCol);

        TableColumn<CommunityService, String> descriptionCol = new TableColumn<>("Description");
        descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        table.getColumns().add(descriptionCol);

        TableColumn<CommunityService, String> categoryCol = new TableColumn<>("Category");
        categoryCol.setCellValueFactory(new PropertyValueFactory<>("category"));
        table.getColumns().add(categoryCol);

        table.setItems(model.getServices());
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        return table;
    }

    private Node createServiceButtons() {
        HBox results = new HBox(10,
            GUI.createButton("Add Service", this::showAddServiceDialog),
            GUI.createButton("Edit Service", this::showEditServiceDialog));
        results.setPadding(new Insets(10, 0, 10, 0));
        return results;
    }

    private void showAddServiceDialog() {
        model.clearFields();
        GUI.showDialog("Add Community Service", createServiceDialog(), "Add", addService);
    }

    private void showEditServiceDialog() {
        CommunityService selectedService = table.getSelectionModel().getSelectedItem();
        if (selectedService == null) {
            GUI.showError("No selected community service row.");
        } else {
            model.setSelectedService(selectedService);
            GUI.showDialog("Edit Community Service", createServiceDialog(), "Save", editService);
        }
    }

    private Region createServiceDialog() {
        int width = 265;
        return GUI.createVBox(10, new Insets(30), Pos.CENTER,
                GUI.createInputRow("Service Name:", model.nameProperty(), width),
                GUI.createInputRow("Service Type:", model.typeProperty(), width),
                GUI.createInputRow("Description:", model.descriptionProperty(), width),
                GUI.createInputRow("Category:", model.categoryProperty(), width));
    }

}
