package worker.pemain;

import javax.swing.JOptionPane;
import javax.swing.SwingWorker;
import java.util.List;

import api.PemainApiClient;
import model.Pemain;
import view.PemainFrame;

public class LoadPemainWorker extends SwingWorker<List<Pemain>, Void> {

    private final PemainFrame frame;
    private final PemainApiClient api;

    public LoadPemainWorker(PemainFrame frame, PemainApiClient api) {
        this.frame = frame;
        this.api = api;

        frame.getProgressBar().setIndeterminate(true);
        frame.getProgressBar().setString("Memuat data pemain...");
    }

    @Override
    protected List<Pemain> doInBackground() throws Exception {
        return api.findAll();
    }

    @Override
protected void done() {
    try {
        List<Pemain> list = get();

        frame.getPemainTableModel().setData(list);
        frame.getTotalRecordsLabel().setText(list.size() + " Pemain");

    } catch (Exception e) {
        JOptionPane.showMessageDialog(frame,
            "Gagal memuat data pemain:\n" + e.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    } finally {
        frame.getProgressBar().setIndeterminate(false);
        frame.getProgressBar().setString("");
    }
}

}
