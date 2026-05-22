package model.kandidat;

import model.Connector;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAO implements InterfaceDAO {

    @Override
    public void tambahKandidat(ModelKandidat kandidat) throws SQLException {
        String sql = "INSERT INTO kandidat " +
                     "(nama, jalur, nilai_writing, nilai_coding, nilai_interview, nilai_akhir, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Connector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kandidat.getNama());
            ps.setString(2, kandidat.getJalur());
            ps.setDouble(3, kandidat.getNilaiWriting());
            ps.setDouble(4, kandidat.getNilaiCoding());
            ps.setDouble(5, kandidat.getNilaiInterview());
            ps.setDouble(6, kandidat.getNilaiAkhir());
            ps.setString(7, kandidat.getStatus());

            ps.executeUpdate();
        }
    }

    @Override
    public List<ModelKandidat> getAllKandidat() throws SQLException {
        List<ModelKandidat> list = new ArrayList<>();
        String sql = "SELECT * FROM kandidat ORDER BY id ASC";

        try (Connection conn = Connector.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        }
        return list;
    }

    @Override
    public ModelKandidat getKandidatById(int id) throws SQLException {
        String sql = "SELECT * FROM kandidat WHERE id = ?";

        try (Connection conn = Connector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSet(rs);
                }
            }
        }
        return null;
    }

    @Override
    public void updateKandidat(ModelKandidat kandidat) throws SQLException {
        String sql = "UPDATE kandidat SET " +
                     "nama = ?, jalur = ?, nilai_writing = ?, nilai_coding = ?, " +
                     "nilai_interview = ?, nilai_akhir = ?, status = ? " +
                     "WHERE id = ?";

        try (Connection conn = Connector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kandidat.getNama());
            ps.setString(2, kandidat.getJalur());
            ps.setDouble(3, kandidat.getNilaiWriting());
            ps.setDouble(4, kandidat.getNilaiCoding());
            ps.setDouble(5, kandidat.getNilaiInterview());
            ps.setDouble(6, kandidat.getNilaiAkhir());
            ps.setString(7, kandidat.getStatus());
            ps.setInt(8, kandidat.getId());

            ps.executeUpdate();
        }
    }

    @Override
    public void deleteKandidat(int id) throws SQLException {
        String sql = "DELETE FROM kandidat WHERE id = ?";

        try (Connection conn = Connector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private ModelKandidat mapResultSet(ResultSet rs) throws SQLException {
        return new ModelKandidat(
            rs.getInt("id"),
            rs.getString("nama"),
            rs.getString("jalur"),
            rs.getDouble("nilai_writing"),
            rs.getDouble("nilai_coding"),
            rs.getDouble("nilai_interview"),
            rs.getDouble("nilai_akhir"),
            rs.getString("status")
        );
    }
}
