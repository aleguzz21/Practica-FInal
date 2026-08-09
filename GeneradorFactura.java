/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicafinal;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class GeneradorFactura {

    public static void crearPDF(String cliente, String rnc, DefaultTableModel modeloTabla, double totalGeneral) {
        Document documento = new Document();

        try {
            String nombreArchivo = "Factura_" + System.currentTimeMillis() + ".pdf";
            PdfWriter.getInstance(documento, new FileOutputStream(nombreArchivo));
            documento.open();

            // 1. Estilos de Fuentes
            Font fuenteTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, BaseColor.DARK_GRAY);
            Font fuenteEncabezado = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, BaseColor.WHITE);
            Font fuenteTexto = FontFactory.getFont(FontFactory.HELVETICA, 9, BaseColor.BLACK);
            Font fuenteNegrita = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, BaseColor.BLACK);

            // 2. Encabezado con Tabla (Logo a la izquierda, Título a la derecha)
            PdfPTable tablaEncabezado = new PdfPTable(2);
            tablaEncabezado.setWidthPercentage(100);
            tablaEncabezado.setWidths(new float[]{30f, 70f});

            // Celda Logo
            PdfPCell celdaLogo = new PdfPCell();
            celdaLogo.setBorder(PdfPCell.NO_BORDER);
            celdaLogo.setPadding(0);

            Image logo = obtenerImagenLogo();
            if (logo != null) {
                // Escala optimizada para imagen cuadrada (110x110)
                logo.scaleToFit(110, 110);
                logo.setAlignment(Element.ALIGN_LEFT);
                celdaLogo.addElement(logo);
            } else {
                celdaLogo.addElement(new Phrase("A&V SOLUTIONS", fuenteNegrita));
            }
            tablaEncabezado.addCell(celdaLogo);

            // Celda Título
            PdfPCell celdaTitulo = new PdfPCell();
            celdaTitulo.setBorder(PdfPCell.NO_BORDER);
            celdaTitulo.setVerticalAlignment(Element.ALIGN_MIDDLE);

            Paragraph titulo = new Paragraph("A&V SOLUTIONS\nFACTURA DE VENTA", fuenteTitulo);
            titulo.setAlignment(Element.ALIGN_RIGHT);
            celdaTitulo.addElement(titulo);

            tablaEncabezado.addCell(celdaTitulo);

            documento.add(tablaEncabezado);

            // Espacio separador
            Paragraph espacio = new Paragraph("\n");
            espacio.setSpacingAfter(5);
            documento.add(espacio);

            // 3. Datos del Cliente
            Paragraph datosCliente = new Paragraph();
            datosCliente.setFont(fuenteTexto);
            datosCliente.add("Cliente / Razón Social: " + cliente + "\n");
            datosCliente.add("RNC / Identificación: " + rnc + "\n");
            datosCliente.add("Fecha de Emisión: " + java.time.LocalDate.now() + "\n\n");
            datosCliente.setSpacingAfter(10);
            documento.add(datosCliente);

            // 4. Tabla de Productos (7 columnas)
            PdfPTable tabla = new PdfPTable(7);
            tabla.setWidthPercentage(100);
            tabla.setWidths(new float[]{8f, 18f, 22f, 16f, 14f, 8f, 14f});

            String[] columnas = {"ID", "RNC", "Sistema", "Tiempo", "Precio U.", "Cant.", "SubTotal"};
            for (String col : columnas) {
                PdfPCell cell = new PdfPCell(new Phrase(col, fuenteEncabezado));
                cell.setBackgroundColor(new BaseColor(0, 102, 0));
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell.setPadding(6);
                tabla.addCell(cell);
            }

            DecimalFormat df = new DecimalFormat("#,##0.00", new DecimalFormatSymbols(Locale.US));

            for (int i = 0; i < modeloTabla.getRowCount(); i++) {
                tabla.addCell(new Phrase(modeloTabla.getValueAt(i, 0).toString(), fuenteTexto));
                tabla.addCell(new Phrase(modeloTabla.getValueAt(i, 1).toString(), fuenteTexto));
                tabla.addCell(new Phrase(modeloTabla.getValueAt(i, 2).toString(), fuenteTexto));
                tabla.addCell(new Phrase(modeloTabla.getValueAt(i, 3).toString(), fuenteTexto));

                double pUnit = Double.parseDouble(modeloTabla.getValueAt(i, 4).toString().replace(",", "."));
                int cant = Integer.parseInt(modeloTabla.getValueAt(i, 5).toString());
                double sub = Double.parseDouble(modeloTabla.getValueAt(i, 6).toString().replace(",", "."));

                tabla.addCell(new Phrase(df.format(pUnit), fuenteTexto));
                tabla.addCell(new Phrase(String.valueOf(cant), fuenteTexto));
                tabla.addCell(new Phrase(df.format(sub), fuenteTexto));
            }

            documento.add(tabla);

            // 5. Totales (SubTotal, ITBIS y Total General)
            double itbis = totalGeneral * 0.18;
            double totalConITBIS = totalGeneral + itbis;

            Paragraph totales = new Paragraph(
                    "\nSubTotal: $" + df.format(totalGeneral)
                    + "\nITBIS (18%): $" + df.format(itbis)
                    + "\nTotal General: $" + df.format(totalConITBIS),
                    fuenteNegrita
            );
            totales.setAlignment(Element.ALIGN_RIGHT);
            documento.add(totales);

            documento.close();
            JOptionPane.showMessageDialog(null, "Factura PDF generada con exito \nArchivo: " + nombreArchivo);

        } catch (DocumentException | IOException e) {
            JOptionPane.showMessageDialog(null, "Error al generar el PDF: " + e.getMessage());
        }
    }

    // Método multi-ruta actualizado para buscar LogoA&VSolutions
    private static Image obtenerImagenLogo() {
        String[] nombresImagenes = {
            "LogoA&VSolutions.jpeg",
            "LogoA&VSolutions.png",
            "LogoA&VSolutions.jpg",
            "logo A&V Solutions 2.png"
        };

        for (String nombre : nombresImagenes) {
            String[] rutas = {
                nombre,
                "src/practicafinal/" + nombre,
                "src/" + nombre
            };

            for (String ruta : rutas) {
                File f = new File(ruta);
                if (f.exists()) {
                    try {
                        return Image.getInstance(ruta);
                    } catch (Exception ignored) {
                    }
                }
            }

            try {
                java.net.URL url = GeneradorFactura.class.getResource("/practicafinal/" + nombre);
                if (url != null) {
                    return Image.getInstance(url);
                }
            } catch (Exception ignored) {
            }
        }

        return null;
    }
}
