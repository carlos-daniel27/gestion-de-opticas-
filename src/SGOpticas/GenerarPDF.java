package SGOpticas;

import com.itextpdf.text.Document;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import javax.swing.JOptionPane;

public class GenerarPDF {

    public static void main(String[] args) {
        try {
            // Crea un nuevo documento PDF
            Document document = new Document();

            // Especifica la ruta del archivo PDF
            PdfWriter.getInstance(document, new FileOutputStream("historial.pdf"));

            // Abre el documento
            document.open(); 

            // Crea una tabla de 2 columnas
            PdfPTable tabla = new PdfPTable(2);
            tabla.setWidthPercentage(100); // Ajusta el ancho de la tabla al 100% del ancho de la página

            // Agrega el logo izquierdo
            String imagePath = GenerarPDF.class.getResource("/Icon/logo.1.png").getPath();
            Image logo = Image.getInstance(imagePath);
            logo.scaleToFit(100, 100); // Ajusta el tamaño del logo
            PdfPCell celdaLogoIzquierdo = new PdfPCell(logo, true); // Crea una celda para el logo
            celdaLogoIzquierdo.setHorizontalAlignment(PdfPCell.ALIGN_LEFT); // Alinea el logo a la izquierda
            tabla.addCell(celdaLogoIzquierdo);

            // Agrega el logo derecho
            String imagePath2 = GenerarPDF.class.getResource("/Icon/010love_113710.png").getPath();
            Image logo2 = Image.getInstance(imagePath2);
            logo2.scaleToFit(100, 100); // Ajusta el tamaño del logo
            PdfPCell celdaLogoDerecho = new PdfPCell(logo2, true); // Crea una celda para el logo
            celdaLogoDerecho.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT); // Alinea el logo a la derecha
            tabla.addCell(celdaLogoDerecho);

            // Agrega la tabla al documento
            document.add(tabla);

            // Agrega un título
            Paragraph titulo = new Paragraph("Historial Médico");
            titulo.setAlignment(Paragraph.ALIGN_CENTER); // Centra el título
            document.add(titulo);

            // Agrega un espacio
            document.add(new Paragraph("\n"));

            // Agrega contenido de ejemplo
            document.add(new Paragraph("Nombre del paciente: "));
            document.add(new Paragraph("Fecha de nacimiento: "));
            
            // Cierra el documento
            document.close();

            // Muestra un mensaje de éxito al usuario
            JOptionPane.showMessageDialog(null, "El PDF se ha generado correctamente.", "Información", JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException ex) {
            // Maneja la excepción de forma más robusta
            JOptionPane.showMessageDialog(null, "Error al generar el PDF: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            // Maneja otras excepciones
            JOptionPane.showMessageDialog(null, "Error al generar el PDF: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}