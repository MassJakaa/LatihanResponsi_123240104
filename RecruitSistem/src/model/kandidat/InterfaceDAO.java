/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.kandidat;

import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Pongo
 */

public interface InterfaceDAO {

    void tambahKandidat(ModelKandidat kandidat) throws SQLException;

    List<ModelKandidat> getAllKandidat() throws SQLException;

    ModelKandidat getKandidatById(int id) throws SQLException;

    void updateKandidat(ModelKandidat kandidat) throws SQLException;

    void deleteKandidat(int id) throws SQLException;
}
