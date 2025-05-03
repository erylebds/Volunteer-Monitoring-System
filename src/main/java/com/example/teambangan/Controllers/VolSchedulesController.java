package com.example.teambangan.Controllers;

import com.example.teambangan.Model.Schedule;
import com.example.teambangan.Model.VolSchedulesModel;
import com.example.teambangan.Views.VolSchedulesView;
import javafx.scene.layout.Region;

public class VolSchedulesController {

    private final VolSchedulesModel model;
    private final VolSchedulesView view;

    public VolSchedulesController(int volID) {
        this.model = new VolSchedulesModel(volID);
        this.view = new VolSchedulesView(model, this::register);
    }

    public Region getView() {
        return view.build();
    }

    private void register() {
        Schedule schedule = model.getSelectedSchedule();
        // register volunteer to schedule
    }

}
