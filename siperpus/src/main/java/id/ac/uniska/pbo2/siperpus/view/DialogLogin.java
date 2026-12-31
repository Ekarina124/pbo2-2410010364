package id.ac.uniska.pbo2.siperpus.view;

import com.formdev.flatlaf.FlatLaf;
import java.awt.Color;
import java.awt.Window;
import javax.swing.JButton;
import javax.swing.JOptionPane;

/** Dialog login petugas. */
public class DialogLogin extends javax.swing.JDialog {

    /** Membuat dialog login. */
    public DialogLogin() {
        super((Window) null, ModalityType.APPLICATION_MODAL);
        initComponents();
        // Kode tambahan yang tidak tersedia di jendela Properties
        judulLabel.putClientProperty("FlatLaf.styleClass", "h2");
        keteranganLabel.putClientProperty("FlatLaf.style", "foreground: $Label.disabledForeground");
        kataSandiField.putClientProperty("JPasswordField.showRevealButton", true);
        pesanLabel.putClientProperty("FlatLaf.styleClass", "small");
        pesanLabel.setForeground(FlatLaf.isLafDark()
                ? new Color(0xFF8A80) : new Color(0xC62828));
        getRootPane().setDefaultButton(masukButton);
        pack();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        isiPanel = new javax.swing.JPanel();
        judulLabel = new javax.swing.JLabel();
        keteranganLabel = new javax.swing.JLabel();
        usernameLabel = new javax.swing.JLabel();
        usernameField = new javax.swing.JTextField();
        kataSandiLabel = new javax.swing.JLabel();
        kataSandiField = new javax.swing.JPasswordField();
        pesanLabel = new javax.swing.JLabel();
        tombolPanel = new javax.swing.JPanel();
        batalButton = new javax.swing.JButton();
        masukButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Masuk ke SiPerpus");
        setResizable(false);

        isiPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 28, 8, 28));
        isiPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 6));

        judulLabel.setText("SiPerpus");
        isiPanel.add(judulLabel);

        keteranganLabel.setText("Masuk dengan akun petugas perpustakaan");
        isiPanel.add(keteranganLabel);

        usernameLabel.setDisplayedMnemonic(85);
        usernameLabel.setLabelFor(usernameField);
        usernameLabel.setText("Username");
        isiPanel.add(usernameLabel);

        usernameField.setColumns(22);
        isiPanel.add(usernameField);

        kataSandiLabel.setDisplayedMnemonic(75);
        kataSandiLabel.setLabelFor(kataSandiField);
        kataSandiLabel.setText("Kata sandi");
        isiPanel.add(kataSandiLabel);

        isiPanel.add(kataSandiField);

        pesanLabel.setText(" ");
        isiPanel.add(pesanLabel);

        getContentPane().add(isiPanel, java.awt.BorderLayout.CENTER);

        tombolPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 28, 24, 28));
        tombolPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));

        batalButton.setText("Batal");
        batalButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                batalButtonActionPerformed(evt);
            }
        });
        tombolPanel.add(batalButton);

        masukButton.setText("Masuk");
        tombolPanel.add(masukButton);

        getContentPane().add(tombolPanel, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void batalButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_batalButtonActionPerformed
        dispose();
    }//GEN-LAST:event_batalButtonActionPerformed

    // Listener tombol Masuk dipasang oleh LoginController melalui getter berikut
    public JButton getMasukButton() {
        return masukButton;
    }

    public String getUsername() {
        return usernameField.getText();
    }

    /** Kata sandi sebagai char[] agar dapat dihapus dari memori setelah dipakai. */
    public char[] getKataSandi() {
        return kataSandiField.getPassword();
    }

    public void tampilkanPesan(String pesan) {
        pesanLabel.setText(pesan);
    }

    public void kosongkanKataSandi() {
        kataSandiField.setText("");
        kataSandiField.requestFocusInWindow();
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Tidak Dapat Masuk", JOptionPane.ERROR_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel judulLabel;
    private javax.swing.JLabel keteranganLabel;
    private javax.swing.JLabel usernameLabel;
    private javax.swing.JTextField usernameField;
    private javax.swing.JLabel kataSandiLabel;
    private javax.swing.JPasswordField kataSandiField;
    private javax.swing.JLabel pesanLabel;
    private javax.swing.JButton batalButton;
    private javax.swing.JButton masukButton;
    private javax.swing.JPanel isiPanel;
    private javax.swing.JPanel tombolPanel;
    // End of variables declaration//GEN-END:variables
}
