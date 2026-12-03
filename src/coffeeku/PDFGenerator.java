package coffeeku;

import com.itextpdf.text.Document;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.pdf.PdfWriter;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import java.io.File;
import java.io.FileOutputStream;

public class PDFGenerator {

    public static void simpanPDF(String isiStruk, int nomor) {

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Simpan Struk CoffeeKu");

        chooser.setSelectedFile(
                new File("Struk_CoffeeKu_" + nomor + ".pdf")
        );

        int pilihan = chooser.showSaveDialog(null);

        if (pilihan != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();

        if (!file.getName().toLowerCase().endsWith(".pdf")) {
            file = new File(file.getAbsolutePath() + ".pdf");
        }

        Document document = new Document(PageSize.A6);

        try {
            PdfWriter.getInstance(
                    document,
                    new FileOutputStream(file)
            );

            document.open();

            Font font = FontFactory.getFont(
                    FontFactory.COURIER,
                    9
            );

            document.add(new Paragraph(isiStruk, font));

            document.close();

            JOptionPane.showMessageDialog(
                    null,
                    "Struk PDF berhasil disimpan!\n"
                    + file.getAbsolutePath()
            );

        } catch (Exception e) {

            if (document.isOpen()) {
                document.close();
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Gagal membuat PDF: " + e.getMessage()
            );
        }
    }
}
