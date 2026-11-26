package fp.dam.java;

import java.util.ArrayList;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

	static ArrayList<String> m1(String cadena) {
		ArrayList<String> lista = new ArrayList<>();
		int i = 0;
		while(i<cadena.length()) {
			int rep = i;
			while ((rep < cadena.length()) && (cadena.charAt(rep) == cadena.charAt(i))) {
				rep++;
			}
			if(rep>=2) {
				lista.add(cadena.substring(i,rep));
			}
			i = rep;
		}
		
		return lista;

	}

	static ArrayList<String> m2(String cadena) {
		ArrayList<String> lista = new ArrayList<>();
		Pattern p = Pattern.compile("(.)\1+");
		Matcher m = p.matcher(cadena);
		while (m.find()) {
			lista.add(m.group());
		}
		return lista;
	}
	
	static Integer m3a(int[][] m) {
		if(m.length<3 || m[0].length<3)
			return null;
		int max = 0;
		for(int i = 0; i<m.length-3;i++) {
			for(int j = 0; j<m[0].length-3;j++) {
				int suma = 0;
				for(int k = i; k<i+3;k++) {
					for(int l = j; l <j+3; l++) {
						suma += m[k][l];
					}
				}
				if(suma>max) {
					max = suma;
				}
			}
		}
		return max;
	}

	static int[][] m3b(int tipoTablero){
		int fil;
		int col;
		int minas;
		switch (tipoTablero) {
			case 1:
				fil = 8;
				col = 8;
				minas = 10;
				break;
			case 2:
				fil = 16;
				col = 16;
				minas = 40;
				break;
			case 3:
				fil = 16;
				col = 30;
				minas = 99;
				break;
			default:
				return null;	
		}
		
		int[][] tablero = new int[fil][col];
		
		Random r = new Random();
		int contadorMinas = 0;
		
		while(contadorMinas<minas) {
			int mina = tablero[r.nextInt(fil)][r.nextInt(col)];
			if(mina != -1) {
				mina = -1;
				contadorMinas++;
			}
		}
		for(int i = 0; i<fil;i++) {
			for(int j = 0; j<col;j++) {
				if (tablero[i][j] != -1) {
					int suma = 0;
					for (int k = i - 1; k <= i + 1; k++) {
						for (int l = j - 1; l <= j + 1; l++) {
							suma++;
						}
					}
					tablero[i][j] = suma;
				}
			}
		 }
		return tablero;
		
	}
}
