package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class AppBanco {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Cliente cliente1 = new Cliente("alex", "perez");
        Cliente cliente2 = new Cliente("pablo", "perez");
        System.out.println(cliente1);
        System.out.println(cliente2);
        ArrayList<Cliente> listacliente = new ArrayList<>();
        ArrayList<Cuenta> listacuenta = new ArrayList<>();
        System.out.println("MENU PRINCIPAL");
        System.out.println("[1] Mantenimiento de clientes");
        System.out.println("[2] Mantenimiento de cuentas");
        System.out.println("[x] Salir");

        char opcion = sc.nextLine().charAt(0);

        switch (opcion) {
            case '1':
                System.out.println("CLIENTES");
                System.out.println("[1] Altas");
                System.out.println("[2] Bajas");
                System.out.println("[3] Listado de clientes");
                System.out.println("[4] Modificaciones" );
                System.out.println("[x] volver al menu principal");
                char opcion_ = sc.nextLine().charAt(0);

                switch (opcion_) {
                    case '1':
                        System.out.println("introduce el nombre del nuevo clietne");
                        String nombre = sc.nextLine();
                        System.out.println("introduce el apellido del nuevo cliente");
                        String apellidos = sc.nextLine();
                        Cliente nuevo = new Cliente(nombre, apellidos);
                        listacliente.add(nuevo);
                        break;

                    case '2':
                        System.out.println("introducir el nombre del cliente a eliminar");
                        String nombreliminar = sc.nextLine();
                        System.out.println("introduce el apellido");
                        String apellidoeliminar = sc.nextLine();;
                        for (Cliente cliente_ : listacliente){
                              if (cliente_.getNombre().equalsIgnoreCase(nombreliminar) && cliente_.getApellidos().equalsIgnoreCase(apellidoeliminar)){
                                  listacliente.remove(cliente_);
                              }
                        }
                        break;
                    case '3':
                        System.out.println("listado de clientes");
                        System.out.print("id");
                        System.out.print("nombre");
                        System.out.print("apellidos");
                        for (Cliente cliente : listacliente){
                            System.out.print(cliente.getId()+" "+cliente.getNombre()+" "+cliente.getApellidos());
                        }
                        break;
                    case '4':
                        System.out.println("Listado de clientes ");
                        for (Cliente cliente_ : listacliente){
                            System.out.println(cliente_);
                        }
                        System.out.println("¿Que cliente quieres modificar");
                        int numerocliente = sc.nextInt();
                        for (Cliente clientee : listacliente){
                            if (clientee.getId()==numerocliente){
                                System.out.println("El cliente a modificar es: "+clientee.getNombre());
                            }
                        }
                        break;
                    default:
                        System.out.println("ninguna de la opciones son correctas");

                }
            case '2':
                System.out.println("CUENTAS");
                System.out.println("[1] Consultar cuentas clietne");
                System.out.println("[2] Ver al menu principal");
                System.out.println("[x] volver al menu principal");

                System.out.println("elegir opcion");
                char opcionn= sc.nextLine().charAt(0);
                switch (opcionn){
                    case '1':
                        System.out.println("cuentas de la sucursal");
                        System.out.println("introduce el nombre a buscar");
                        String nombre_ = sc.nextLine();
                        System.out.println("introduce los apellidos");
                        String apellidos_  = sc.nextLine();
                        for (Cuenta cuenta : listacuenta) {
                            if (cuenta.getTitular().getNombre().equalsIgnoreCase(nombre_)&&cuenta.getTitular().getApellidos().equalsIgnoreCase(apellidos_)){
                                System.out.println("cuenta asociada a "+cuenta.getIban()+" - "+cuenta.getTitular().getNombre()+" "+cuenta.getTitular().getApellidos()+" "+cuenta.getSaldo());
                                System.out.println("MENU CUENTAS");
                                System.out.println("[1] Ingresar");
                                System.out.println("[2] pagar");
                                System.out.println("[3] en rojos");
                                System.out.println("[4] consultar saldo");
                                System.out.println("[5] ver datos del titular");
                                System.out.println("[6] crear nueva cuenta");
                                System.out.println("[x] volver al menu principal ");
                                char opcion_cuent = sc.nextLine().charAt(0);
                                switch (opcion_cuent) {
                                    case '1':
                                        System.out.println("introduce el iban");
                                        String iban = sc.nextLine();
                                        for (Cuenta cuenta_ : listacuenta){
                                            if (cuenta_.getIban().equalsIgnoreCase(iban)){
                                                System.out.println("introduce la cantidad a ingresar");
                                                int cantidad = sc.nextInt();
                                                double dinero = cantidad+cuenta_.getSaldo();
                                                cuenta_.setSaldo(dinero);
                                            }
                                        }

                                        break;
                                    case '2':
                                        System.out.println("introduce el iban");
                                        iban = sc.nextLine();
                                       for (Cuenta cuenta_ : listacuenta) {
                                           if (cuenta_.getIban().equalsIgnoreCase(iban)){
                                               System.out.println("introduce la cantidad a pagar");
                                               double cantidad = sc.nextDouble();
                                               double cantidad_pagar = cuenta_.getSaldo()-cantidad;
                                               cuenta_.setSaldo(cantidad_pagar);
                                           }
                                       }
                                       break;

                                    case '3':
                                        System.out.println("introduce el iban");
                                        iban = sc.nextLine();
                                        for (Cuenta cuenta_ : listacuenta) {
                                            if (cuenta_.getSaldo()<0){
                                                System.out.println("el saldo es negativo "+cuenta_.getSaldo());

                                            }else {
                                                System.out.println(" el saldo es positivo "+cuenta_.getSaldo());

                                            }
                                        }

                                        break;
                                    case '4':

                                }
                            }
                        }


                }

        }

    }

}
