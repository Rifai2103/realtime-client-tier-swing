package worker.pemain;

import javax.swing.JOptionPane;
import javax.swing.SwingWorker;

import api.PemainApiClient;
import model.Pemain;
import view.PemainFrame;

public class DeletePemainWorker extends SwingWorker<Void, Void> {

    private final PemainFrame frame;
    private final PemainApiClient api;
    private final Pemain pemain;

    public DeletePemainWorker(PemainFrame frame, PemainApiClient api, Pemain pemain) {
        this.frame = frame;
        this.api = api;
        this.pemain = pemain;

        frame.getProgressBar().setIndeterminate(true);
        frame.getProgressBar().setString("Menghapus pemain...");
    }

    @Override
    protected Void doInBackground() throws Exception {
        api.delete(pemain.getIdPemain());
        return null;
    }

    @Override
protected void done() {
    try {
        get();

        frame.getProgressBar().setIndeterminate(false);
        frame.getProgressBar().setString("");

        JOptionPane.showMessageDialog(frame, "Pemain berhasil dihapus");

        new LoadPemainWorker(frame, api).execute();

    } catch (Exception e) {
        frame.getProgressBar().setIndeterminate(false);
        frame.getProgressBar().setString("");

        JOptionPane.showMessageDialog(frame,
            "Gagal menghapus pemain:\n" + e.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
}

}
