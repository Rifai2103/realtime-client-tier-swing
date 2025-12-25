package worker.pemain;

import javax.swing.JOptionPane;
import javax.swing.SwingWorker;

import api.PemainApiClient;
import model.Pemain;
import view.PemainFrame;

public class SavePemainWorker extends SwingWorker<Void, Void> {

    private final PemainFrame frame;
    private final PemainApiClient api;
    private final Pemain pemain;

    public SavePemainWorker(PemainFrame frame, PemainApiClient api, Pemain pemain) {
        this.frame = frame;
        this.api = api;
        this.pemain = pemain;

        frame.getProgressBar().setIndeterminate(true);
        frame.getProgressBar().setString("Menyimpan pemain...");
    }

    @Override
    protected Void doInBackground() throws Exception {
        api.create(pemain);
        return null;
    }

    @Override
protected void done() {
    try {
        get(); // 🔥 WAJIB → lempar exception kalau gagal

        frame.getProgressBar().setIndeterminate(false);
        frame.getProgressBar().setString("");

        JOptionPane.showMessageDialog(frame, "Pemain berhasil ditambahkan");

        // 🔄 RELOAD DATA
        new LoadPemainWorker(frame, api).execute();

    } catch (Exception e) {
        frame.getProgressBar().setIndeterminate(false);
        frame.getProgressBar().setString("");

        JOptionPane.showMessageDialog(
            frame,
            "Gagal menyimpan pemain:\n" + e.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
}

}
