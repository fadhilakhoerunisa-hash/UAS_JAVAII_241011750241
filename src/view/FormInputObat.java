package view;

import java.io.File;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import koneksi.KoneksiDB;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.engine.util.JRSaver;
import net.sf.jasperreports.view.JasperViewer;

public class FormInputObat extends javax.swing.JInternalFrame {

    private DefaultTableModel modelTabel;

    public FormInputObat() {
        initComponents();
        ((javax.swing.JTextField) dcKadaluarsa.getDateEditor().getUiComponent()).setEditable(false);

        tblObat.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblObatMouseClicked(evt);
            }
        });

        // Fitur Auto Searching real-time saat mengetik di kolom pencarian
        txtCari.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                tampilData(txtCari.getText().trim());
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                tampilData(txtCari.getText().trim());
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                tampilData(txtCari.getText().trim());
            }
        });

        aturTabel();
        tampilData("");
    }

    private void aturTabel() {
        modelTabel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        modelTabel.addColumn("Kode Obat");
        modelTabel.addColumn("Nama Obat/Alkes");
        modelTabel.addColumn("Jenis");
        modelTabel.addColumn("Kategori");
        modelTabel.addColumn("Tgl Kadaluarsa");
        modelTabel.addColumn("Satuan");
        modelTabel.addColumn("Stok");
        modelTabel.addColumn("Harga");
        modelTabel.addColumn("Keterangan");
        tblObat.setModel(modelTabel);
    }

    private void tampilData(String keyword) {
        modelTabel.setRowCount(0);
        try {
            Connection conn = KoneksiDB.getKoneksi();
            if (conn == null) return;
            String sql = "SELECT * FROM tb_obat WHERE kode_obat LIKE ? OR nama_obat LIKE ? OR jenis_produk LIKE ? OR kategori LIKE ? ORDER BY kode_obat ASC";
            PreparedStatement pst = conn.prepareStatement(sql);
            String cari = "%" + keyword + "%";
            pst.setString(1, cari);
            pst.setString(2, cari);
            pst.setString(3, cari);
            pst.setString(4, cari);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                modelTabel.addRow(new Object[]{
                    rs.getString("kode_obat"),
                    rs.getString("nama_obat"),
                    rs.getString("jenis_produk"),
                    rs.getString("kategori"),
                    rs.getString("tgl_kadaluarsa"),
                    rs.getString("satuan"),
                    rs.getInt("stok"),
                    formatRupiah(rs.getDouble("harga")),
                    rs.getString("keterangan")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage(), "Error Database", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean validasiInput() {
        if (txtKodeObat.getText().trim().isEmpty()
                || txtNamaObat.getText().trim().isEmpty()
                || (!rbObat.isSelected() && !rbAlkes.isSelected())
                || dcKadaluarsa.getDate() == null
                || txtStok.getText().trim().isEmpty()
                || txtHarga.getText().trim().isEmpty()
                || txtKeterangan.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua field input wajib diisi lengkap!", "Validasi Input", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try {
            int stok = Integer.parseInt(txtStok.getText().trim());
            double harga = parseHarga(txtHarga.getText());
            if (stok < 0 || harga < 0) {
                JOptionPane.showMessageDialog(this, "Stok dan Harga tidak boleh bernilai negatif!", "Validasi Angka", JOptionPane.WARNING_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Stok dan Harga harus berupa angka yang valid!", "Validasi Tipe Data", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void resetForm() {
        txtKodeObat.setText("");
        txtKodeObat.setEditable(true);
        txtNamaObat.setText("");
        bgJenisProduk.clearSelection();
        rbObat.setSelected(true);
        cmbKategori.setSelectedIndex(0);
        dcKadaluarsa.setDate(null);
        cmbSatuan.setSelectedIndex(0);
        txtStok.setText("");
        txtHarga.setText("");
        txtKeterangan.setText("");
        tblObat.clearSelection();
        txtKodeObat.requestFocus();
    }

    private String formatRupiah(double nilai) {
        NumberFormat nf = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"));
        nf.setMaximumFractionDigits(0);
        return nf.format(nilai);
    }

    private double parseHarga(String teks) {
        return Double.parseDouble(teks.trim().replace(".", "").replace(",", ""));
    }

    private String getTanggalKadaluarsa() {
        java.util.Date d = dcKadaluarsa.getDate();
        if (d == null) return "";
        return new SimpleDateFormat("yyyy-MM-dd").format(d);
    }

    private String getJenisProduk() {
        if (rbObat.isSelected()) {
            return "Obat";
        } else if (rbAlkes.isSelected()) {
            return "Alat Kesehatan";
        }
        return "";
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bgJenisProduk = new javax.swing.ButtonGroup();
        panelInput = new javax.swing.JPanel();
        lblKode = new javax.swing.JLabel();
        txtKodeObat = new javax.swing.JTextField();
        lblNama = new javax.swing.JLabel();
        txtNamaObat = new javax.swing.JTextField();
        lblJenis = new javax.swing.JLabel();
        rbObat = new javax.swing.JRadioButton();
        rbAlkes = new javax.swing.JRadioButton();
        lblKategori = new javax.swing.JLabel();
        cmbKategori = new javax.swing.JComboBox<>();
        lblKadaluarsa = new javax.swing.JLabel();
        dcKadaluarsa = new com.toedter.calendar.JDateChooser();
        lblSatuan = new javax.swing.JLabel();
        cmbSatuan = new javax.swing.JComboBox<>();
        lblStok = new javax.swing.JLabel();
        txtStok = new javax.swing.JTextField();
        lblHarga = new javax.swing.JLabel();
        txtHarga = new javax.swing.JTextField();
        lblKeterangan = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtKeterangan = new javax.swing.JTextArea();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        btnCetak = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblObat = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Form Input Data");

        panelInput.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Form Input Data Obat & Alat Kesehatan", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        lblKode.setText("Kode Obat");

        lblNama.setText("Nama Obat/Alkes");

        lblJenis.setText("Jenis Produk");

        bgJenisProduk.add(rbObat);
        rbObat.setSelected(true);
        rbObat.setText("Obat");

        bgJenisProduk.add(rbAlkes);
        rbAlkes.setText("Alat Kesehatan");

        lblKategori.setText("Kategori");

        cmbKategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Obat Bebas", "Obat Bebas Terbatas", "Obat Keras", "Vitamin & Suplemen", "Alkes Diagnostik", "Alkes Habis Pakai" }));

        lblKadaluarsa.setText("Tgl Kadaluarsa");

        dcKadaluarsa.setDateFormatString("yyyy-MM-dd");

        lblSatuan.setText("Satuan");

        cmbSatuan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Strip", "Box", "Botol", "Tube", "Pcs", "Unit" }));

        lblStok.setText("Stok");

        lblHarga.setText("Harga (Rp)");

        lblKeterangan.setText("Keterangan");

        txtKeterangan.setColumns(20);
        txtKeterangan.setLineWrap(true);
        txtKeterangan.setRows(3);
        txtKeterangan.setWrapStyleWord(true);
        jScrollPane2.setViewportView(txtKeterangan);

        javax.swing.GroupLayout panelInputLayout = new javax.swing.GroupLayout(panelInput);
        panelInput.setLayout(panelInputLayout);
        panelInputLayout.setHorizontalGroup(
            panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelInputLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblKode)
                    .addComponent(lblNama)
                    .addComponent(lblJenis)
                    .addComponent(lblKategori)
                    .addComponent(lblKadaluarsa)
                    .addComponent(lblSatuan)
                    .addComponent(lblStok)
                    .addComponent(lblHarga)
                    .addComponent(lblKeterangan))
                .addGap(18, 18, 18)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtKodeObat)
                    .addComponent(txtNamaObat)
                    .addComponent(cmbKategori, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(dcKadaluarsa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbSatuan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtStok)
                    .addComponent(txtHarga)
                    .addGroup(panelInputLayout.createSequentialGroup()
                        .addComponent(rbObat)
                        .addGap(18, 18, 18)
                        .addComponent(rbAlkes)
                        .addGap(0, 25, Short.MAX_VALUE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(12, 12, 12))
        );
        panelInputLayout.setVerticalGroup(
            panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelInputLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKode)
                    .addComponent(txtKodeObat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNama)
                    .addComponent(txtNamaObat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblJenis)
                    .addComponent(rbObat)
                    .addComponent(rbAlkes))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKategori)
                    .addComponent(cmbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblKadaluarsa)
                    .addComponent(dcKadaluarsa, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSatuan)
                    .addComponent(cmbSatuan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblStok)
                    .addComponent(txtStok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHarga)
                    .addComponent(txtHarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblKeterangan)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        txtCari.setToolTipText("Cari berdasarkan kode, nama, jenis, atau kategori...");

        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        btnCetak.setText("Cetak");
        btnCetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCetakActionPerformed(evt);
            }
        });

        tblObat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Kode Obat", "Nama Obat/Alkes", "Jenis", "Kategori", "Tgl Kadaluarsa", "Satuan", "Stok", "Harga", "Keterangan"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblObat);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(panelInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtCari, javax.swing.GroupLayout.DEFAULT_SIZE, 165, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCetak, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1))
                .addGap(15, 15, 15))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSimpan)
                            .addComponent(btnUbah)
                            .addComponent(btnHapus)
                            .addComponent(btnReset)
                            .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCari)
                            .addComponent(btnCetak))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 405, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        if (!validasiInput()) return;

        int konfirmasi = JOptionPane.showConfirmDialog(this,
            "Simpan data obat/alkes '" + txtNamaObat.getText().trim() + "'?",
            "Konfirmasi Simpan", JOptionPane.YES_NO_OPTION);
        if (konfirmasi != JOptionPane.YES_OPTION) return;

        try {
            Connection conn = KoneksiDB.getKoneksi();
            if (conn == null) return;
            String sql = "INSERT INTO tb_obat (kode_obat, nama_obat, jenis_produk, kategori, tgl_kadaluarsa, satuan, stok, harga, keterangan) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtKodeObat.getText().trim());
            pst.setString(2, txtNamaObat.getText().trim());
            pst.setString(3, getJenisProduk());
            pst.setString(4, cmbKategori.getSelectedItem().toString());
            pst.setString(5, getTanggalKadaluarsa());
            pst.setString(6, cmbSatuan.getSelectedItem().toString());
            pst.setInt(7, Integer.parseInt(txtStok.getText().trim()));
            pst.setDouble(8, parseHarga(txtHarga.getText()));
            pst.setString(9, txtKeterangan.getText().trim());
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data Obat/Alkes berhasil disimpan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            tampilData("");
            resetForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan data (Kode Obat mungkin sudah terdaftar): " + e.getMessage(), "Error Simpan", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void tblObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblObatMouseClicked
        int baris = tblObat.getSelectedRow();
        if (baris != -1) {
            txtKodeObat.setText(modelTabel.getValueAt(baris, 0).toString());
            txtKodeObat.setEditable(false);
            txtNamaObat.setText(modelTabel.getValueAt(baris, 1).toString());

            String jenis = modelTabel.getValueAt(baris, 2).toString();
            if ("Obat".equalsIgnoreCase(jenis)) {
                rbObat.setSelected(true);
            } else {
                rbAlkes.setSelected(true);
            }

            cmbKategori.setSelectedItem(modelTabel.getValueAt(baris, 3).toString());

            try {
                dcKadaluarsa.setDate(new SimpleDateFormat("yyyy-MM-dd")
                    .parse(modelTabel.getValueAt(baris, 4).toString()));
            } catch (ParseException e) {
                dcKadaluarsa.setDate(null);
            }

            cmbSatuan.setSelectedItem(modelTabel.getValueAt(baris, 5).toString());
            txtStok.setText(modelTabel.getValueAt(baris, 6).toString());
            txtHarga.setText(modelTabel.getValueAt(baris, 7).toString().replace(".", ""));
            txtKeterangan.setText(modelTabel.getValueAt(baris, 8).toString());
        }
    }//GEN-LAST:event_tblObatMouseClicked

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        if (txtKodeObat.isEditable()) {
            JOptionPane.showMessageDialog(this, "Silakan pilih/klik data pada tabel terlebih dahulu sebelum mengubah!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!validasiInput()) return;

        int konfirmasi = JOptionPane.showConfirmDialog(this,
            "Ubah data obat/alkes dengan kode '" + txtKodeObat.getText().trim() + "'?",
            "Konfirmasi Ubah", JOptionPane.YES_NO_OPTION);
        if (konfirmasi != JOptionPane.YES_OPTION) return;

        try {
            Connection conn = KoneksiDB.getKoneksi();
            if (conn == null) return;
            String sql = "UPDATE tb_obat SET nama_obat=?, jenis_produk=?, kategori=?, tgl_kadaluarsa=?, satuan=?, stok=?, harga=?, keterangan=? WHERE kode_obat=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtNamaObat.getText().trim());
            pst.setString(2, getJenisProduk());
            pst.setString(3, cmbKategori.getSelectedItem().toString());
            pst.setString(4, getTanggalKadaluarsa());
            pst.setString(5, cmbSatuan.getSelectedItem().toString());
            pst.setInt(6, Integer.parseInt(txtStok.getText().trim()));
            pst.setDouble(7, parseHarga(txtHarga.getText()));
            pst.setString(8, txtKeterangan.getText().trim());
            pst.setString(9, txtKodeObat.getText().trim());
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data berhasil diperbarui!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            tampilData("");
            resetForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal mengubah data: " + e.getMessage(), "Error Ubah", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        if (txtKodeObat.isEditable()) {
            JOptionPane.showMessageDialog(this, "Pilih data pada tabel yang akan dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(this,
            "Apakah Anda yakin ingin menghapus data '" + txtNamaObat.getText().trim() + "'?",
            "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            try {
                Connection conn = KoneksiDB.getKoneksi();
                if (conn == null) return;
                String sql = "DELETE FROM tb_obat WHERE kode_obat=?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, txtKodeObat.getText().trim());
                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, "Data berhasil dihapus!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                tampilData("");
                resetForm();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data: " + e.getMessage(), "Error Hapus", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        resetForm();
        txtCari.setText("");
        tampilData("");
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        tampilData(txtCari.getText().trim());
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
        try {
            Connection conn = KoneksiDB.getKoneksi();
            if (conn == null) return;
            JasperReport laporan;

            InputStream jasper = getClass().getResourceAsStream("/report/LaporanObat.jasper");
            if (jasper != null) {
                laporan = (JasperReport) JRLoader.loadObject(jasper);
            } else {
                InputStream jrxml = getClass().getResourceAsStream("/report/LaporanObat.jrxml");
                if (jrxml == null) {
                    JOptionPane.showMessageDialog(this,
                        "File LaporanObat.jrxml tidak ditemukan di package report!",
                        "Error Laporan", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                laporan = JasperCompileManager.compileReport(jrxml);
                File folder = new File("src/report");
                if (folder.isDirectory()) {
                    JRSaver.saveObject(laporan, new File(folder, "LaporanObat.jasper"));
                }
            }

            JasperPrint jp = JasperFillManager.fillReport(laporan, null, conn);
            JasperViewer.viewReport(jp, false);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mencetak laporan: " + e.getMessage(), "Error Cetak", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnCetakActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup bgJenisProduk;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnCetak;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cmbKategori;
    private javax.swing.JComboBox<String> cmbSatuan;
    private com.toedter.calendar.JDateChooser dcKadaluarsa;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblHarga;
    private javax.swing.JLabel lblJenis;
    private javax.swing.JLabel lblKadaluarsa;
    private javax.swing.JLabel lblKategori;
    private javax.swing.JLabel lblKeterangan;
    private javax.swing.JLabel lblKode;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblSatuan;
    private javax.swing.JLabel lblStok;
    private javax.swing.JPanel panelInput;
    private javax.swing.JRadioButton rbAlkes;
    private javax.swing.JRadioButton rbObat;
    private javax.swing.JTable tblObat;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtHarga;
    private javax.swing.JTextArea txtKeterangan;
    private javax.swing.JTextField txtKodeObat;
    private javax.swing.JTextField txtNamaObat;
    private javax.swing.JTextField txtStok;
    // End of variables declaration//GEN-END:variables
}
