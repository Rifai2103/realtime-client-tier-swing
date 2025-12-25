package worker.pemain;

import javax.swing.JOptionPane;
import javax.swing.SwingWorker;

import api.PemainApiClient;
import model.Pemain;
import view.PemainFrame;

public class UpdatePemainWorker extends SwingWorker<Void, Void> {

    private final PemainFrame frame;
    private final PemainApiClient api;
    private final Pemain pemain;

    public UpdatePemainWorker(PemainFrame frame, PemainApiClient api, Pemain pemain) {
        this.frame = frame;
        this.api = api;
        this.pemain = pemain;

        frame.getProgressBar().setIndeterminate(true);
        frame.getProgressBar().setString("Mengupdate pemain...");
    }

    @Override
    protected Void doInBackground() throws Exception {
        api.update(pemain);
        return null;
    }

    @Override
protected void done() {
    try {
        get();

        frame.getProgressBar().setIndeterminate(false);
        frame.getProgressBar().setString("");

        JOptionPane.showMessageDialog(frame, "Data pemain berhasil diupdate");

        new LoadPemainWorker(frame, api).execute();

    } catch (Exception e) {
        frame.getProgressBar().setIndeterminate(false);
        frame.getProgressBar().setString("");

        JOptionPane.showMessageDialog(frame,
            "Gagal update pemain:\n" + e.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
}

}
