/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view.kandidat;

import controller.ControllerKandidat;
import model.kandidat.ModelKandidat;

import java.awt.*;

/**
 *
 * @author Pongo
 */

public class EditData extends InputData {
    public EditData(Frame parent, ControllerKandidat controller, ModelKandidat kandidat) {
        super(parent, controller, kandidat);
        setTitle("Edit Data Kandidat — " + kandidat.getNama());
    }
}
