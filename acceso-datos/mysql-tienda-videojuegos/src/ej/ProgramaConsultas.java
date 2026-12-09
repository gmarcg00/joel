package ej;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Objects;
import java.util.Scanner;

public class ProgramaConsultas {

	private static Scanner escaner;
	private static Boolean activo = true;
	private static Connection connect;

	public static void main(String[] args) {
		if(Objects.isNull(crearConexion())) {
			System.out.println("Error al establecer la conexion con la base de datos");
			System.exit(0);
		} else {
			abrirMenu();
		}

	}

	private static Connection crearConexion() {
		EstablecerConexion conexion = new EstablecerConexion();
		connect = conexion.conectar();
		return connect;
	}

	private static void abrirMenu() {
		escaner = new Scanner(System.in);
		while (activo) {
			System.out.println("-	-	-	-	-	-	-	-	-	-");
			System.out.println("Elige una de las siguientes opciones");
			System.out.println("1. ListarJuegos");
			System.out.println("2. BuscarJuego");
			System.out.println("3. Filtrar Juego");
			System.out.println("4. Insertar Juego");
			System.out.println("5. Modificar Juego");
			System.out.println("6. Eliminar Juego");
			System.out.println("7. Resumen Plataformas");
			System.out.println("8. Gasto Clientes");
			System.out.println("9. Juegos Mas Vendidos");
			System.out.println("10. Registrar Venta");
			System.out.println("11. Salir de la base de datos");
			System.out.println("-	-	-	-	-	-	-	-	-	-");

			int eleccion = Integer.parseInt(escaner.nextLine());
			opcionElegida(eleccion);
			escaner.nextLine();
		}
	}

	private static void opcionElegida(int eleccion) {
		try {
			switch (eleccion) {
				case 1:
					System.out.println("Has elegido la opcion 1 (ListarJuegos)");
					opcionListarJuegos();
					break;
				case 2:
					System.out.println("Has elegido la opcion 2");
					opcionBuscarJuego();
					break;
				case 3:
					System.out.println("Has elegido la opcion 3");
					opcionFiltrarJuego();
					break;
				case 4:
					System.out.println("Has elegido la opcion 4");
					opcionInsertarJuegos();
					break;
				case 5:
					System.out.println("Has elegido la opcion 5");
					opcionModificarPrecio();
					break;
				case 6:
					System.out.println("Has elegido la opcion 6");
					opcionEliminarJuego();
					break;
				case 7:
					System.out.println("Has elegido la opcion 7");
					opcionResumenPlataformas();
					break;
				case 8:
					System.out.println("Has elegido la opcion 8");

					break;
				case 9:
					System.out.println("Has elegido la opcion 9");

					break;
				case 10:
					System.out.println("Has elegido la opcion 10");

					break;
				case 11:
					System.out.println("Has elegido la opcion 10");
					OpcionSalirPrograma();
					break;
				default:
					System.out.println("Opcion no reconocida");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (NumberFormatException i) {
			System.out.print("Error: se ha introducido un valor erroneo");
		}catch (JuegoExistenteException u) {
			System.out.print("Error: se ha introducido un valor erroneo");
		}
	}

	private static void opcionListarJuegos() throws SQLException {
		Statement sentencia = connect.createStatement();
		String consulta = "SELECT id,titulo,precio,stock FROM juego";
		ResultSet resultado = sentencia.executeQuery(consulta);
		while(resultado.next()) {
			System.out.println("Id: " + resultado.getInt("id") + "| Titulo: " + resultado.getString("titulo") + "| Precio Total: " + resultado.getDouble("precio") + "| Stock: " + resultado.getInt("stock"));
		}
		resultado.close();
		sentencia.close();
	}

	private static void opcionBuscarJuego() throws SQLException {
		System.out.println("Inserte ID del juego");
		int numero = escaner.nextInt();
		Statement sentencia = connect.createStatement();
		String consulta = "SELECT * FROM juego WHERE id =" + numero;
		ResultSet resultado = sentencia.executeQuery(consulta);
		if(resultado.next()) {
			System.out.println("Id: " + resultado.getInt("id") + "| Titulo: " + resultado.getString("titulo") + "| Plataforma Id: " + resultado.getInt("plataforma_id")  + "| Precio Total: " + resultado.getDouble("precio") + "| Stock: " + resultado.getInt("stock"));
		} else {
			System.out.println("No existe el juego asociado con el ID introducido: " + numero);
		}
		resultado.close();
		sentencia.close();
	}


	private static void opcionFiltrarJuego() throws SQLException {
		System.out.println("Inserte el precio maximo del juego");
		Double precio = Double.parseDouble(escaner.nextLine());

		System.out.println("Inserte el nombre de la plataforma del juego");
		String plataforma = escaner.nextLine();

		Statement sentencia = connect.createStatement();
		String consulta = "SELECT juego.id,juego.titulo,juego.precio,juego.stock,juego.plataforma_id FROM juego INNER JOIN plataforma ON juego.plataforma_id = plataforma.id WHERE juego.precio <= " + precio + " AND plataforma.nombre = " + "'" + plataforma + "'" + " AND juego.stock > 0 " + " ORDER BY juego.precio ASC";
		ResultSet resultado = sentencia.executeQuery(consulta);

		while(resultado.next()) {
			System.out.println("Id: " + resultado.getInt("id") + "| Titulo: " + resultado.getString("titulo") + "| Plataforma Id: " + resultado.getInt("plataforma_id")  + "| Precio Total: " + resultado.getDouble("precio") + "| Stock: " + resultado.getInt("stock"));
		}
		resultado.close();
		sentencia.close();
	}


	private static void opcionInsertarJuegos() throws SQLException,JuegoExistenteException {
		Statement sentencia = connect.createStatement();
		String consulta = "";
		ResultSet resultado;

		System.out.println("Inserte el ID del juego");
		int id = Integer.parseInt(escaner.nextLine());

		consulta = "SELECT * FROM juego WHERE juego.id = " + id;
		resultado = sentencia.executeQuery(consulta);
		if(resultado.next()) {
			System.out.println("El ID introducido ya esta asignado a un juego");
		} else {
			System.out.println("Inserte el titulo del juego");
			String titulo = escaner.nextLine();
			System.out.println("Inserte el ID de la plataforma del juego");
			int idPlataforma = Integer.parseInt(escaner.nextLine());

			consulta = "SELECT * FROM plataforma WHERE plataforma.id = " + idPlataforma;
			resultado = sentencia.executeQuery(consulta);
			if(!resultado.next()) {
				System.out.println("El ID de plataforma introducido no existe");
			} else {
				System.out.println("Inserte el PRECIO del juego");
				Double precio = Double.parseDouble(escaner.nextLine());
				if(precio <= 0) {
					System.out.println("El precio debe ser superior a 0");
				} else {
					System.out.println("Inserte el STOCK del juego");
					int stock = Integer.parseInt(escaner.nextLine());
					if (stock <= 0) {
						System.out.println("El stock debe ser superior a 0");
					} else {
						consulta = "Insert into juego (id,titulo,plataforma_id,precio,stock) values(?,?,?,?,?)";
						PreparedStatement insercion = connect.prepareStatement(consulta);
						insercion.setInt(1, id);
						insercion.setString(2, titulo);
						insercion.setInt(3, idPlataforma);
						insercion.setDouble(4, precio);
						insercion.setInt(5, stock);
						int resultadoSentencia = insercion.executeUpdate();

						if(resultadoSentencia == 1) {
							System.out.println("Insercion completada con exito");
							insercion.getFetchSize();
						} else {
							System.out.println("Fallo en la insercion");
						}
						insercion.close();
						resultado.close();
						sentencia.close();
					}
				}

			}
		}
	}

	private static void opcionModificarPrecio() throws SQLException {
		Statement sentencia = connect.createStatement();
		String consulta = "";
		ResultSet resultado;

		System.out.println("Inserte el ID del juego");
		int id = Integer.parseInt(escaner.nextLine());

		consulta = "SELECT * FROM juego WHERE juego.id = " + id;
		resultado = sentencia.executeQuery(consulta);
		if(!resultado.next()) {
			System.out.println("El ID introducido no existe");
		} else {
			System.out.println("Inserte el nuevo precio juego | Actual: " + resultado.getDouble("precio"));
			Double precio = Double.parseDouble(escaner.nextLine());
			if(precio <= 0) {
				System.out.println("El precio debe ser superior a 0");
			} else {
				consulta = "UPDATE juego SET precio = ? WHERE id = ?";
				PreparedStatement actualizacion = connect.prepareStatement(consulta);
				actualizacion.setDouble(1, precio);
			    actualizacion.setInt(2, id);
			    int filas = actualizacion.executeUpdate();
			    if(filas > 1) {
			    	System.out.println("Precio actualizado");
			    } else {
			    	System.out.println("No se pudo actualizar el precio");
			    }
			    actualizacion.close();
				resultado.close();
				sentencia.close();
			}
		}

	}

	private static void opcionInsertarJuegosV2() throws SQLException, JuegoExistenteException {
		Statement sentencia = connect.createStatement();
		String consulta = "";
		ResultSet resultado;
		int id=1;
		if(buscarJuegoPorId()) {
			System.out.println("El ID introducido ya esta asignado a un juego");
			throw new JuegoExistenteException("El ID introducido ya esta asignado a un juego");
		}

		System.out.println("Inserte el titulo del juego");
		String titulo = escaner.nextLine();
		System.out.println("Inserte el ID de la plataforma del juego");
		int idPlataforma = Integer.parseInt(escaner.nextLine());

		consulta = "SELECT * FROM plataforma WHERE plataforma.id = " + idPlataforma;
		resultado = sentencia.executeQuery(consulta);
		if(!resultado.next()) {
			System.out.println("El ID de plataforma introducido no existe");
			return;
		}
		System.out.println("Inserte el PRECIO del juego");
		Double precio = Double.parseDouble(escaner.nextLine());
		if(precio <= 0) {
			System.out.println("El precio debe ser superior a 0");
		} else {
			System.out.println("Inserte el STOCK del juego");
			int stock = Integer.parseInt(escaner.nextLine());
			if (stock <= 0) {
				System.out.println("El stock debe ser superior a 0");
			} else {
				consulta = "Insert into juego (id,titulo,plataforma_id,precio,stock) values(?,?,?,?,?)";
				PreparedStatement insercion = connect.prepareStatement(consulta);
				insercion.setInt(1, id);
				insercion.setString(2, titulo);
				insercion.setInt(3, idPlataforma);
				insercion.setDouble(4, precio);
				insercion.setInt(5, stock);
				int resultadoSentencia = insercion.executeUpdate();

				if(resultadoSentencia == 1) {
					System.out.println("Insercion completada con exito");
					insercion.getFetchSize();
				} else {
					System.out.println("Fallo en la insercion");
				}
				insercion.close();
				resultado.close();
				sentencia.close();
			}
		}
	}

	private static boolean buscarJuegoPorId() throws SQLException {
		boolean existe;
		System.out.println("Inserte ID del juego");
		int numero = escaner.nextInt();
		Statement sentencia = connect.createStatement();
		String consulta = "SELECT * FROM juego WHERE id =" + numero;
		ResultSet resultado = sentencia.executeQuery(consulta);
		if(resultado.next()) {
			System.out.println("Id: " + resultado.getInt("id") + "| Titulo: " + resultado.getString("titulo") + "| Plataforma Id: " + resultado.getInt("plataforma_id")  + "| Precio Total: " + resultado.getDouble("precio") + "| Stock: " + resultado.getInt("stock"));
			existe = true;
		} else {
			System.out.println("No existe el juego asociado con el ID introducido: " + numero);
			existe = false;
		}
		resultado.close();
		sentencia.close();
		return existe;
	}

	private static void opcionEliminarJuego() throws SQLException {
		Statement sentencia = connect.createStatement();
		String consulta = "";
		ResultSet resultado;

		System.out.println("Inserte el ID del juego");
		int id = Integer.parseInt(escaner.nextLine());
		consulta = "SELECT * FROM juego WHERE juego.id = " + id;
		resultado = sentencia.executeQuery(consulta);
		if(!resultado.next()) {
			System.out.println("El ID introducido no existe");
		} else {
			consulta = "SELECT cliente.id, cliente.nombre, venta.id AS id_venta, juego.titulo, venta.cantidad, venta.precio_unitario, venta.fecha FROM cliente INNER JOIN venta ON cliente.id = venta.cliente_id INNER JOIN juego ON venta.juego_id = juego.id WHERE cliente.id = " + id;
			resultado = sentencia.executeQuery(consulta);
			if(resultado.next()) {
				System.out.println("Existen ventas relacionadas a este ID");
			} else {
				consulta = "DELETE FROM cliente WHERE id = ?";
				PreparedStatement eliminar = connect.prepareStatement(consulta);
				eliminar.setInt(1, id);
				int filas = eliminar.executeUpdate();
				if(filas > 1) {
			    	System.out.println("ID Eliminado");
			    } else {
			    	System.out.println("No se pudo actualizar el precio");
			    }
				eliminar.close();
				resultado.close();
				sentencia.close();
			}

		}

	}

	private static void opcionResumenPlataformas() throws SQLException {
		Statement sentencia = connect.createStatement();
		String consulta = "SELECT plataforma.nombre, COUNT(juego.id) AS numero_juegos, COALESCE(SUM(juego.stock), 0) AS stock_total FROM plataforma LEFT JOIN juego ON plataforma.id = juego.plataforma_id GROUP BY plataforma.id, plataforma.nombre ORDER BY plataforma.id";

		PreparedStatement mostrar = connect.prepareStatement(consulta);
		ResultSet resultado = mostrar.executeQuery();

		while (resultado.next()) {
		    String nombre = resultado.getString("nombre");
		    int numeroJuegos = resultado.getInt("numero_juegos");
		    int stockTotal = resultado.getInt("stock_total");

		    System.out.println("Plataforma: " + nombre);
		    System.out.println("Número de juegos: " + numeroJuegos);
		    System.out.println("Stock total: " + stockTotal);
		}
	}

	private static void OpcionSalirPrograma() {
		System.out.println("¿Quieres salir de la aplicación? (S/N)");
		String opcion = escaner.nextLine().toUpperCase();

		if (opcion.equals("S")) {
		    System.exit(0);
		}
	}

}
