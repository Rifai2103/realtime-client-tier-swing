package controller;

import api.PemainApiClient;
import api.WebSocketClientHandler;
import model.Pemain;
import view.PemainDialog;
import view.PemainFrame;
import worker.pemain.DeletePemainWorker;
import worker.pemain.SavePemainWorker;

import javax.swing.*;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

public class PemainController {

    private final PemainFrame frame;
    private final PemainApiClient api = new PemainApiClient();

    private List<Pemain> all = new ArrayList<>();
    private List<Pemain> filtered = new ArrayList<>();

    public PemainController(PemainFrame frame) {
        this.frame = frame;
        setupActions();
        setupSearch();
        setupWebSocket();
        loadData();
    }

    /* =========================
       ACTION BUTTON
       ========================= */
    private void setupActions() {

        // ➕ TAMBAH PEMAIN
        frame.getAddButton().addActionListener(e -> {
            PemainDialog dialog = new PemainDialog(frame);
            dialog.setVisible(true);

            Pemain pemain = dialog.getPemain();

            // 🔥 WAJIB: cek null
            if (pemain == null) return;

            new SavePemainWorker(frame, api, pemain).execute();
        });

        // 🔄 REFRESH
        frame.getRefreshButton().addActionListener(e -> loadData());

        // ❌ DELETE
        frame.getDeleteButton().addActionListener(e -> {
            int row = frame.getPemainTable().getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(frame, "Pilih pemain dulu");
                return;
            }

            Pemain pemain =
                    frame.getPemainTableModel().getPemainAt(row);

            int confirm = JOptionPane.showConfirmDialog(
                    frame,
                    "Hapus pemain ini?",
                    "Konfirmasi",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                new DeletePemainWorker(frame, api, pemain).execute();
            }
        });
    }

    /* =========================
       SEARCH
       ========================= */
    private void setupSearch() {
        frame.getSearchField().getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

                    @Override
                    public void insertUpdate(javax.swing.event.DocumentEvent e) {
                        filter();
                    }

                    @Override
                    public void removeUpdate(javax.swing.event.DocumentEvent e) {
                        filter();
                    }

                    @Override
                    public void changedUpdate(javax.swing.event.DocumentEvent e) {
                        filter();
                    }

                    private void filter() {
                        String keyword = frame.getSearchField()
                                .getText()
                                .toLowerCase()
                                .trim();

                        filtered.clear();

                        for (Pemain p : all) {
                            if (p.getNamaPemain().toLowerCase().contains(keyword)
                                    || p.getPosisi().toLowerCase().contains(keyword)
                                    || String.valueOf(p.getNomorPunggung()).contains(keyword)) {
                                filtered.add(p);
                            }
                        }

                        frame.getPemainTableModel().setData(filtered);
                        frame.getTotalRecordsLabel()
                                .setText(filtered.size() + " Pemain");
                    }
                });
    }

    /* =========================
       LOAD DATA
       ========================= */
    private void loadData() {
        SwingWorker<List<Pemain>, Void> worker = new SwingWorker<>() {

            @Override
            protected List<Pemain> doInBackground() throws Exception {
                return api.findAll();
            }

            @Override
            protected void done() {
                try {
                    all = get();
                    filtered = new ArrayList<>(all);
                    frame.getPemainTableModel().setData(filtered);
                    frame.getTotalRecordsLabel()
                            .setText(filtered.size() + " Pemain");
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(frame, "Gagal load data");
                }
            }
        };
        worker.execute();
    }

    /* =========================
       WEBSOCKET
       ========================= */
    private void setupWebSocket() {
        try {
            WebSocketClientHandler ws = new WebSocketClientHandler(
                    new URI("ws://localhost:3000"),
                    msg -> SwingUtilities.invokeLater(this::loadData)
            );
            ws.connect();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "WebSocket gagal");
        }
    }
}
