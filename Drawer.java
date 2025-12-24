package dsaa.lab01;

public class Drawer {
	private static void drawLine(int n, char ch) {
		// TODO
		for (int i = 0; i < n; i++) { // bu fonksiyon her satıra n sayıda ch (hangi karakter parametre olarak
										// verilirse) yazdırıyor
			System.out.print(ch);
		}

	}

	public static void drawPyramid(int n) {
		// TODO

		int width = 2 * n - 1; // Piramitin en altındaki karakter sayısını veriyor (total karakter). Bunu
								// bilmeden kaç tane nokta kaç tane X koyucaz bilemeyiz.
		int num_dots; // noktaların sayısını tutması için değişken
		int num_ch; // X'lerin sayısını tutması için değişken

		for (int i = 1; i <= n; i++) {
			num_ch = 2 * i - 1; // X'lerin sayısını her satırda bu şekilde belirliyoruz burada i kaçıncı satır
								// olduğunu gösteriyor
			num_dots = width - num_ch; // X'ler dışında kalan yerler nokta olacağından bu da noktaların sayısı
			drawLine(num_dots / 2, '.'); // bu işlemden sonra X'in solunda kalan noktalar yazılır
			drawLine(num_ch, 'X'); // Xler yazılır
			drawLine(num_dots / 2, '.'); // Xlerin sağında kalan noktalar yazılır
			System.out.println(); // en son alt satıra geçmek için
		}
	}

	public static void drawChristmassTree(int n) {
		// TODO

		int width = 2 * n - 1; // aynı mantık total karakter sayısını belirledik

		for (int i = 1; i < n; i++) { // bu kaç tane alt alta piramit olacağının sayısı - 1 çünkü en alttaki piramiti
										// direkt drawPyramid fonksiyonuyla yazdırıyorum

			for (int row = 1; row <= i; row++) { // bu da piramitin kaç satırlı olduğuna göre loop.
				int num_ch = 2 * row - 1;
				int num_dots = width - num_ch;

				drawLine(num_dots / 2, '.');
				drawLine(num_ch, 'X');
				drawLine(num_dots / 2, '.');
				System.out.println();
			}

		}
		drawPyramid(n);

	}

}
