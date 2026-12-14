package reto1.plaiaundi;

import java.util.Scanner;

/**
 * Aplicación de consola del festival de cine de Donosti (74 edición).
 * <p>
 * Permite iniciar sesión con un usuario y una contraseña y, una vez dentro,
 * consultar las películas y sus horarios, comprar entradas y acceder al
 * apartado de prensa, que solo está disponible para usuarios acreditados.
 * </p>
 * <p>
 * Los datos (usuarios, contraseñas, películas, horas y acreditaciones de
 * prensa) se guardan en arrays paralelos definidos en el propio código: la
 * posición {@code i} de un array se corresponde con la posición {@code i} de
 * su pareja. De momento el programa no se conecta a la base de datos.
 * </p>
 *
 * @author Grupo 2 (Reto Zinemaldi)
 */
public class Reto1Grupo2 {

	/**
	 * Punto de entrada de la aplicación. Ejecuta todo el programa por consola.
	 * <p>
	 * Flujo general:
	 * </p>
	 * <ol>
	 * <li>Inicio de sesión: pide usuario y contraseña y se repite hasta que
	 * ambos sean correctos.</li>
	 * <li>Menú principal: ver películas, ver horarios, comprar entrada, apartado
	 * prensa o salir.</li>
	 * <li>Compra de entrada: elección de película, hora y número de entradas,
	 * con cálculo del coste (12,95 € por entrada) y resumen por pantalla. La
	 * compra no se guarda.</li>
	 * <li>Apartado prensa: submenú informativo solo para usuarios acreditados
	 * (array {@code Prensa}).</li>
	 * </ol>
	 * <p>
	 * El programa termina al elegir la opción «Salir» del menú principal.
	 * </p>
	 *
	 * @param args argumentos de línea de comandos (no se utilizan)
	 */
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		String[] Peliculas = {"Turbo", "Rapuncel", "Viernes 13", "Dune 3"};
		String[] Horas = {"12:00", "17:00", "19:00", "22:00"};
		String[] Usuarios = {"Mikel97", "Julen08", "Aritz05", "Ivan03"};
		int[] Contras = {1997, 2008, 2005, 2003};
		boolean[] Prensa = {true, true, true, false};
		String nombre = "";
		int cont = 0;
		int posUsu;
		int op2 = 0;
		int volver = 0;
		boolean accesoOk;		
		int opPrensa;
		String peliselc = "";
		String horapeli = "";
		int opPeli;
		int opHora;
		int entrada;
		double coste;
		String costeTxt = "";
		int m;
		
		do {
			System.out.println("=== EL CINE NOS ENCUENTRA ===");
			System.out.println("~Sea bienvenido a la 74 edicion del festival de cine de Donosti~");
			System.out.println("Descubre lo mejor del cine iniciando sesion con su usuario y contraseña");
			posUsu = -1;
			m = 0;
			System.out.println("Escribe el usuario");
			nombre = sc.next();
			System.out.println("Escribe la contraseña");
			cont = sc.nextInt();
			while (m < Usuarios.length && posUsu == -1) {
				if (nombre.equals(Usuarios[m])) {
					posUsu = m;
				}
				m++;
			}
			accesoOk = posUsu != -1 && cont == Contras[posUsu];
			
			if (accesoOk) {
				
				// MENU PRINCIPAL
				do {
					System.out.println(" ==== MENU ==== ");
					System.out.println("1.Ver Peliculas Disponibles");
					System.out.println("2.Horario de las Peliculas");
					System.out.println("3.Comprar Entrada");
					System.out.println("4.Apartado Prensa");
					System.out.println("5.Salir");
					System.out.println("==============");
					System.out.println("Elige una opcion");
					op2 = sc.nextInt();
					switch (op2) {
					
					case 1:
						do {
							System.out.println("Estas son las Peliculas que estan disponibles: ");
							for (int i=0; i<Peliculas.length; i++)
								System.out.print("= " + Peliculas[i] + " = ");
							System.out.println("");
							System.out.println("0. Volver al menu inicial");
							volver = sc.nextInt();
						} 
						while (volver != 0);
						break;

					case 2:
						do {
							System.out.println("Este es el horario de las peliculas:");
							for (int k = 0; k < Horas.length; k++) {
								System.out.print("= " + Horas[k] + " = ");
							}
							System.out.println("");
							System.out.println("0. Volver al menu inicial");
							volver = sc.nextInt();
						} 
						while (volver != 0);
						break;
					case 3:
						do {
							// menu peliculas
							do {
								System.out.println("=== COMPRA TU ENTRADA ===");
								System.out.println("Elige la pelicula:");
								for (int j=0; j < Peliculas.length; j++) {
									System.out.println((j+1) + ". " + Peliculas[j]);
								}
								System.out.println("0. Volver al menu inicial");
								opPeli = sc.nextInt();
									if (opPeli < 0 || opPeli > Peliculas.length) {
										System.out.println("ERROR");
										System.out.println("Introduzca un valor correcto");
									}
							} 
							while (opPeli < 0 || opPeli > Peliculas.length);

							if (opPeli == 0) {
								volver = 0;
							} 
							else {
								peliselc = Peliculas[opPeli-1];

								// sesión
								do {
									System.out.println("==== " + peliselc + " ====");
									System.out.println("Elige la hora:");
									for (int k = 0; k < Horas.length; k++) {
										System.out.println((k + 1) + ". " + Horas[k]);
									}
									opHora = sc.nextInt();
									if (opHora < 1 || opHora > Horas.length) {
										System.out.println("ERROR");
								        System.out.println("Introduzca una hora valida por favor");
									}
								}
								while (opHora < 1 || opHora > Horas.length);
								horapeli = Horas[opHora -1];
																
								// Cantidad entradas
								do {
									System.out.println("¿Cuantas entradas quieres para las " + horapeli + "?");
									entrada = sc.nextInt();
									if (entrada < 1) {
										System.out.println("ERROR");
										System.out.println("Introduzca al menos una entrada");
									}
								}
								while (entrada < 1);
								coste = entrada * 12.95;
								costeTxt = String.format("%.2f", coste);

								// Resumen	
								System.out.println("Resumen de compra:");
								if (entrada == 1) {
								    System.out.println(entrada + " entrada para " + peliselc + " a las " + horapeli + ", por " + costeTxt + "€");
								}
								else {
								    System.out.println(entrada + " entradas para " + peliselc + " a las " + horapeli + ", por " + costeTxt + "€");
								}
								System.out.println("Gracias por su compra.");
								System.out.println("");

								do {
									System.out.println("Escribe 0 para volver al menu inicial o 1 para comprar mas entradas");
									volver = sc.nextInt();
									if (volver != 0 && volver != 1) {
										System.out.println("ERROR");
										System.out.println("Introduzca 0 o 1");
									}
								}
								while (volver != 0 && volver != 1);
							}
						}
						while (volver != 0);
						break;
					case 4:
						// PRENSA
						System.out.println("=== APARTADO PRENSA ===");
						System.out.println("~Este apartado es exclusivo para acreditados en prensa~");
						
						if (Prensa[posUsu]) {
							do {
								System.out.println("==== PRENSA ====");
								System.out.println("1.Ruedas de prensa");
								System.out.println("2.Photocall");
								System.out.println("3.Alfombra roja");
								System.out.println("4.Mas info");
								System.out.println("5.Volver al menu inicial");
								System.out.println("==============");
								System.out.println("Elige una opcion");
								opPrensa = sc.nextInt();

								switch (opPrensa) {
								case 1:
									do {
										System.out.println("=== HORARIOS Y LUGAR ===");
										System.out.println("11/10-12:00-> Sala 1");
										System.out.println("11/10-20:00-> Sala 1");
										System.out.println("13/10-13:00-> Sala 3");
										System.out.println("14/10-16:00-> Sala 2");
										System.out.println(" ");
										System.out.println("1. Volver al menu prensa");
										System.out.println("2. Volver al menu inicial");
										volver = sc.nextInt();
									}
									while (volver != 1 && volver != 2);
									if (volver == 2) {
										opPrensa = 5;
									}
									break;
								case 2:
									do {
										System.out.println("=== PHOTOCALL ===");
										System.out.println("El photocall solo estara disponible para nuevos estrenos");
										System.out.println("=== HORARIOS Y LUGAR ===");
										System.out.println("11/10-13:00-> Velodromo");
										System.out.println("11/10-18:00-> Terraza Kursaal");
										System.out.println("12/10-16:30-> Terraza Kursaal");
										System.out.println("14/10-17:00-> Ayuntamiento");
										System.out.println("");
										System.out.println("1. Volver al menu prensa");
										System.out.println("2. Volver al menu inicial");
										volver = sc.nextInt();
									}
									while (volver != 1 && volver != 2);
									if (volver == 2) {
										opPrensa = 5;
									}
									break;

								case 3:
									do {
										System.out.println("=== ALFOMBRA ROJA ===");
										System.out.println("Lunes a Jueves de 16:00 a 18:00");
										System.out.println("Viernes a Domingo de 10:00 a 12:00 y de 17:00 a 19:00");
										System.out.println("");
										System.out.println("1. Volver al menu prensa");
										System.out.println("2. Volver al menu inicial");
										volver = sc.nextInt();
									}
									while (volver != 1 && volver != 2);
									if (volver == 2) {
										opPrensa = 5;
									}
									break;

								case 4:
									do {
										System.out.println("=== MAS INFORMACION ===");
										System.out.println("Solo podran acceder los medios con acreditacion");
										System.out.println("Las fotos solo se podran publicar con el permiso de nuestro equipo");
										System.out.println("");
										System.out.println("1. Volver al menu prensa");
										System.out.println("2. Volver al menu inicial");
										volver = sc.nextInt();
									}
									while (volver != 1 && volver != 2);
									if (volver == 2) {
										opPrensa = 5;
									}
									break;

								case 5:
									System.out.println("Volviendo al menu inicial...");
									break;

								default:
									System.out.println("ERROR");
									System.out.println("Introduce del 1 al 5");
									do {
										System.out.println("Escribe 0 para continuar");
										volver = sc.nextInt();
									} while (volver != 0);
									break;
								}
							}
							while (opPrensa != 5);

						}
						else {
							System.out.println("");
							System.out.println("No tienes acceso al apartado prensa");
							System.out.println("");
							do {
								System.out.println("Escribe 0 para continuar");
								volver = sc.nextInt();
							}
							while (volver != 0);
						}
						break;
					case 5:
						
						// SALIR
						System.out.println("Saliendo del programa...");
						break;

					default:
						System.out.println("ERROR");
						System.out.println("Introduce del 1 al 5");
						do {
							System.out.println("Escribe 0 para continuar");
							volver = sc.nextInt();
						}
						while (volver != 0);
						break;
					}
				}
				while (op2 != 5);
			}
			else {
				if (posUsu == -1) {
					System.out.println("El usuario es incorrecto");
				}
				else {
					System.out.println("La contraseña es incorrecta");
				}
				System.out.println("");
				do {
					System.out.println("Escribe 0 para continuar");
					volver = sc.nextInt();
				}
				while (volver != 0);
			}
		}
		while (!accesoOk);
		sc.close();
	}
}