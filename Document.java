package dsaa.lab01; // Paket tanımlaması

import java.util.Scanner; // Scanner sınıfını içe aktararak kullanıcıdan veya dosyadan giriş alabiliriz.

public class Document {
    
    // Belirtilen isimle bir belgeyi yükleyen metod
    public static void loadDocument(String name, Scanner scan) {
        while (scan.hasNextLine()) { // Girişten satır alabileceğimiz sürece devam eder
            String line = scan.nextLine().toLowerCase(); // Satırı küçük harfe çevirerek alır

            if (line.equals("eod")) { // Eğer satır "eod" ise, işlemi durdurur (End Of Document)
                break;
            }

            String[] words = line.split(" "); // Satırı boşluklardan ayırarak kelimelere böler

            for (String word : words) { // Kelimeleri tek tek kontrol eder
                if (word.startsWith("link=")) { // Eğer kelime "link=" ile başlıyorsa
                    
                    String identifier = word.substring(5); // "link=" ifadesinden sonraki kısmı alır
                    
                    if (correctLink(identifier)) { // Eğer identifier geçerliyse
                        System.out.println(identifier.toLowerCase()); // Küçük harf olarak ekrana yazdırır
                    }
                }
            }
        }
    }

    // Girilen linkin geçerli olup olmadığını kontrol eden metod
    public static boolean correctLink(String link) {
        if (link.isEmpty() || (!Character.isLetter(link.charAt(0)))) { // Eğer link boşsa veya ilk karakteri harf değilse geçersizdir
            return false;
        }

        for (char c : link.toCharArray()) { // Linkin karakterlerini tek tek kontrol eder
            if (!Character.isLetterOrDigit(c) && c != '_') { // Eğer karakter harf, rakam veya '_' değilse geçersizdir
                return false;
            }
        }

        return true; // Yukarıdaki kontrolleri geçen link geçerlidir
    }
}
