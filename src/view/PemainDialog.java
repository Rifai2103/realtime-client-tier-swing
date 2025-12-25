package view;

import java.awt.Dimension;
import java.awt.Font;
import javax.swing.*;

import model.Pemain;
import net.miginfocom.swing.MigLayout;

public class PemainDialog extends JDialog {

    private final JTextField namaField = new JTextField(25);
    private final JTextField posisiField = new JTextField(25);
    private final JTextField nomorField = new JTextField(25);
    private final JTextField usiaField = new JTextField(25);
    private final JTextField statusField = new JTextField(25);

    private final JButton saveButton = new JButton("Save");
    private final JButton cancelButton = new JButton("Cancel");

    private boolean saved = false;
    private Pemain pemain;

    public PemainDialog(JFrame owner) {
        super(owner, "Tambah Pemain Persib", true);
        this.pemain = new Pemain();
        setupUI();
    }

    public PemainDialog(JFrame owner, Pemain pemainEdit) {
        super(owner, "Edit Pemain Persib", true);
        this.pemain = pemainEdit;
        setupUI();

        namaField.setText(pemainEdit.getNamaPemain());
        posisiField.setText(pemainEdit.getPosisi());
        nomorField.setText(String.valueOf(pemainEdit.getNomorPunggung()));
        usiaField.setText(String.valueOf(pemainEdit.getUsia()));
        statusField.setText(pemainEdit.getStatus());
    }

    private void setupUI() {
        setLayout(new MigLayout("fill, insets 30", "[right]20[grow]"));

        add(new JLabel("Nama Pemain"));
        add(namaField, "growx, wrap");

        add(new JLabel("Posisi"));
        add(posisiField, "growx, wrap");

        add(new JLabel("Nomor Punggung"));
        add(nomorField, "growx, wrap");

        add(new JLabel("Usia"));
        add(usiaField, "growx, wrap");

        add(new JLabel("Status"));
        add(statusField, "growx, wrap");

        saveButton.setFont(saveButton.getFont().deriveFont(Font.BOLD));

        // 🔥 LISTENER HARUS DI SINI
        saveButton.addActionListener(e -> {
            saved = true;
            dispose();
        });

        cancelButton.addActionListener(e -> dispose());

        JPanel panel = new JPanel(new MigLayout("", "[]10[]"));
        panel.add(cancelButton);
        panel.add(saveButton);

        add(panel, "span, right");

        pack();
        setMinimumSize(new Dimension(500, 450));
        setLocationRelativeTo(getOwner());
    }

    /**
     * @return Pemain jika user klik Save, null jika Cancel
     */
    public Pemain getPemain() {
        if (!saved) return null;

        pemain.setNamaPemain(namaField.getText().trim());
        pemain.setPosisi(posisiField.getText().trim());
        pemain.setNomorPunggung(Integer.parseInt(nomorField.getText().trim()));
        pemain.setUsia(Integer.parseInt(usiaField.getText().trim()));
        pemain.setStatus(statusField.getText().trim());

        return pemain;
    }
}
