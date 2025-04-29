package com.example.teambangan.Controllers;

import com.example.teambangan.Model.VolunteerModel;
import com.example.teambangan.Views.VolunteerView;
import javafx.scene.layout.Region;

public class VolunteerController {

    private final VolunteerView view;

    public VolunteerController(VolunteerModel model, Runnable toLogin) {
        view = new VolunteerView(model, toLogin);
    }

    public Region getView() {
        return view.build();
    }

}
