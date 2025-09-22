import com.itextpdf.text.Document;
import com.itextpdf.text.Image;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;

public class TestGenerarPDF {

    public static void main(String[] args) {
        try {
            // Crea un nuevo documento PDF
            Document document = new Document();

            // Especifica la ruta del archivo PDF
            PdfWriter.getInstance(document, new FileOutputStream("test_logo.pdf"));

            // Abre el documento
            document.open(); 

            // Agrega el logo
            String imagePath = TestGenerarPDF.class.getResource("/Icon/logo.1.png").getPath();
            Image logo = Image.getInstance(imagePath);
            logo.scaleToFit(100, 100);
            document.add(logo);

            // Cierra el documento
            document.close();
        } catch (Exception ex) {
            System.err.println("Error al generar el PDF: " + ex.getMessage());
            ex.printStackTrace(); // Imprime el error completo
        }
    }
}