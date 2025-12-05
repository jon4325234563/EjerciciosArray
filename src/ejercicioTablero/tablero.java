package ejercicioTablero;

import java.util.Scanner;

public class tablero {
	private static Scanner teclado = new Scanner (System.in);
	public static void main(String[] args) {
		int ejeX = 0;
		int ejeY = 0;
		int cont = 16;
		int numeroAciertos = 0;
		String lineaHorizontal = "  +---+---+---+---+---+";
		int opcion = 0;
		String tablero [][] = new String [5][5];
		tablero = new String[][] 
		{{"S" , "S" , "F" , "F" , " "},
		 {" " , " " , "S" , "S" , " "},
		 {" " , "D" , " " , " " , " "},
		 {" " , "D" , " " , "F" , "F"},
		 {" " , "D" , " " , " " , " "}
		 };

		String tableroMostrar [][] = new String [5][5];
		tableroMostrar = new String[][] 
		{{" " , " " , " " , " " , " "},
		 {" " , " " , " " , " " , " "},
		 {" " , " " , " " , " " , " "},
		 {" " , " " , " " , " " , " "},
		 {" " , " " , " " , " " , " "}
		 };
	
		do {
			System.out.println("    0   1   2   3   4");
			System.out.println(lineaHorizontal);
			
			for (int fila=0; fila < tableroMostrar.length; fila ++) {
				System.out.print((fila+0)+ " ");
				
				for (int col=0; col < tableroMostrar[0].length; col++) {
					System.out.printf("| %s ", tableroMostrar[fila][col]);	
					
				}
				System.out.println("|");
				System.out.println(lineaHorizontal);
			}
			
			System.out.println("Tienes " + cont + " intentos restantes.");
			System.out.println("Introduce coordenada X: ( 0 - 4 ) ");
			teclado.nextInt();
			teclado.nextLine();

			do {
				if (ejeY > 4 || ejeY < 0) {
					
					System.out.println("Introduce un numero valido.");
					System.out.println("Introduce coordenada X: ( 0 - 4 ) ");
					ejeX= teclado.nextInt();
					teclado.nextLine();
				}
				
			} while (ejeX > 4 || ejeX < 0);
			

			System.out.println("Introduce coordenada Y: ( 0 - 4 ) ");
			ejeY = teclado.nextInt();
			teclado.nextLine();
			do {
				
				if (ejeY > 4 || ejeY < 0) {
					
					System.out.println("Introduce un numero valido.");
					System.out.println("Introduce coordenada Y: ( 0 - 4 ) ");
					ejeY= teclado.nextInt();
					teclado.nextLine();
				}
				
			} while (ejeX > 4 || ejeX < 0);
			
			if (tablero[ejeX][ejeY].equals("S")){
				System.out.println("Submarino tocado");
				numeroAciertos++;
				tableroMostrar[ejeX][ejeY] = "S";
		
			}else if (tablero[ejeX][ejeY].equals("D")) {
				System.out.println("Destructor tocado");
				numeroAciertos++;
				tableroMostrar[ejeX][ejeY] = "D";
				
			}else if (tablero[ejeX][ejeY].equals("F")) {
				System.out.println("Fragata tocada");
				numeroAciertos++;
				tableroMostrar[ejeX][ejeY] = "F";
				
			}else {
				System.out.println("Agua");
			}
			cont--;

		}while (cont == 0 || numeroAciertos<11);
		
		System.out.println("Quieres jugar de nuevo? ");
		System.out.println("1: Si 2: No");
		opcion = teclado.nextInt();
		
		switch (opcion) {
		case 1: 
			jugarDeNuevo(cont);
			break;	
		case 0: 
			teclado.close();
			System.out.println("Hasta la Proxima");
			break;
		default: 
			System.out.println("Introduce un numero valido.");
		}
		
		
			
	}
	private static void jugarDeNuevo(int cont) {
		// TODO Auto-generated method stub
		cont = 0;
		main(null);
	}
}

	