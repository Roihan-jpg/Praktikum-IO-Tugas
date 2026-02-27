import java.io.*;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class VowelCounter {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        
        JOptionPane.showMessageDialog(null, "Klik OK untuk memilih file teks (.txt) yang akan dihitung huruf vokalnya.");

        // Membuka dialog pemilihan file
        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            
            int countA = 0, countI = 0, countU = 0, countE = 0, countO = 0;

            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                int c;
                while ((c = reader.read()) != -1) {
                    char ch = Character.toLowerCase((char) c);
                    
                    if (ch == 'a') countA++;
                    else if (ch == 'i') countI++;
                    else if (ch == 'u') countU++;
                    else if (ch == 'e') countE++;
                    else if (ch == 'o') countO++;
                }

                String hasil = "Jumlah Huruf Vokal dalam file [" + file.getName() + "]:\n\n"
                             + "A : " + countA + "\n"
                             + "I : " + countI + "\n"
                             + "U : " + countU + "\n"
                             + "E : " + countE + "\n"
                             + "O : " + countO + "\n"
                             + "--------------------\n"
                             + "Total Vokal : " + (countA + countI + countU + countE + countO);

                JOptionPane.showMessageDialog(null, hasil, "Hasil Perhitungan", JOptionPane.INFORMATION_MESSAGE);
                System.out.println(hasil);

            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Gagal membaca file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            System.out.println("Anda batal memilih file.");
        }
    }
}