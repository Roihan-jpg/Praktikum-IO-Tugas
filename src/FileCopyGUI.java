import java.io.*;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class FileCopyGUI {
    public static void main(String[] args) {
        JFileChooser fileChooser = new JFileChooser();

        // 1. Memunculkan Dialog untuk Memilih File Input (Sumber)
        JOptionPane.showMessageDialog(null, "Klik OK untuk memilih file sumber yang akan di-copy.");
        int resultInput = fileChooser.showOpenDialog(null);
        
        if (resultInput != JFileChooser.APPROVE_OPTION) {
            JOptionPane.showMessageDialog(null, "Proses dibatalkan.");
            return; 
        }
        File sourceFile = fileChooser.getSelectedFile();

        // 2. Memunculkan Dialog untuk Menentukan File Output (Tujuan)
        JOptionPane.showMessageDialog(null, "Klik OK untuk memilih lokasi dan nama file hasil copy (Output).");
        int resultOutput = fileChooser.showSaveDialog(null);
        
        if (resultOutput != JFileChooser.APPROVE_OPTION) {
            JOptionPane.showMessageDialog(null, "Proses dibatalkan.");
            return;
        }
        File destFile = fileChooser.getSelectedFile();

        // 3. Proses Copy File Byte per Byte
        try (InputStream input = new FileInputStream(sourceFile);
             OutputStream output = new FileOutputStream(destFile)) {

            int data;
            while ((data = input.read()) != -1) {
                output.write(data);
            }
            
            JOptionPane.showMessageDialog(null, "Berhasil meng-copy file!\nDari: " + sourceFile.getName() + "\nKe: " + destFile.getName());

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}