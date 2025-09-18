package aplicacion;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrincipalCuenta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Cuenta> cuentas = new ArrayList<>();
        int actual = -1; 

        System.out.println("======================================");
        System.out.println("        Menu principal de Cuenta      ");
        System.out.println("======================================");

        boolean salir = false;
        while (!salir) {
            System.out.println("\nMenú principal");
            System.out.println("1) Crear Cuenta");
            System.out.println("2) Listar Cuentas");
            System.out.println("3) Seleccionar Cuenta actual");
            System.out.println("4) Ver saldo actual de la cuenta");
            System.out.println("5) Depositar");
            System.out.println("6) Retirar");
            System.out.println("7) Cambiar nombre de la cuenta");
            System.out.println("8) Consultar código de la cuenta");
            System.out.println("9) Consultar Estado (toString)");
            System.out.println("10) Consultar cantidad de cuentas creadas");
            System.out.println("11) Salir");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            switch (op) {
                case "1": { 
                    System.out.print("Nombre de la cuenta: ");
                    String nombre = sc.nextLine().trim();
                    System.out.print("Saldo de la cuenta: ");
                    String c = sc.nextLine().trim();

                    double saldo;
                    try {
                        saldo = Double.parseDouble(c);
                    } catch (NumberFormatException e) {
                        System.out.println("Saldo inválido. Intente de nuevo.");
                        break;
                    }

                    if (saldo == 0) {
                        System.out.println("No indicó un saldo inicial distinto de cero, la cuenta no fue creada.");
                        break;
                    }

                    Cuenta r;
                    if (nombre.isEmpty()) {
                        r = new Cuenta(saldo);
                    } else {
                        r = new Cuenta(nombre, saldo);
                    }
                    cuentas.add(r);
                    actual = cuentas.size() - 1; 
                    System.out.println("Cuenta creada y seleccionada (índice " + actual + ").");
                    break;
                }

                case "2": { 
                    if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas creadas.");
                    } else {
                        System.out.println("Índice | Nombre                | Saldo");
                        for (int i = 0; i < cuentas.size(); i++) {
                            Cuenta r = cuentas.get(i);
                            System.out.printf("%6d | %-20s | %.2f%n",
                                              i,
                                              r.getNombreCuentaHabiente(),
                                              r.getSaldo());
                        }
                    }
                    break;
                }

                case "3": { 
                    if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas creadas.");
                        break;
                    }
                    System.out.print("Índice de la cuenta a seleccionar: ");
                    String idxS = sc.nextLine().trim();
                    try {
                        int idx = Integer.parseInt(idxS);
                        if (idx >= 0 && idx < cuentas.size()) {
                            actual = idx;
                            System.out.println("Cuenta índice " + actual + " seleccionada.");
                        } else {
                            System.out.println("Índice fuera de rango.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Índice inválido.");
                    }
                    break;
                }

                case "4": { 
                    if (cuentas.isEmpty() || actual < 0) {
                        System.out.println("Debe crear y seleccionar una cuenta primero.");
                    } else {
                        System.out.println("El saldo de la cuenta es: " + cuentas.get(actual).getSaldo());
                    }
                    break;
                }

                case "5": { 
                    if (cuentas.isEmpty() || actual < 0) {
                        System.out.println("Debe crear y seleccionar una cuenta primero.");
                    } else {
                        System.out.print("Indique cuánto desea depositar: ");
                        String r = sc.nextLine().trim();
                        try {
                            double monto = Double.parseDouble(r);
                            double nuevoSaldo = cuentas.get(actual).depositar(monto);
                            System.out.println("Depósito realizado. Saldo actual: " + nuevoSaldo);
                        } catch (NumberFormatException e) {
                            System.out.println("Monto inválido.");
                        }
                    }
                    break;
                }

                case "6": { 
                    if (cuentas.isEmpty() || actual < 0) {
                        System.out.println("Debe crear y seleccionar una cuenta primero.");
                    } else {
                        System.out.print("Indique cuánto desea retirar: ");
                        String r = sc.nextLine().trim();
                        try {
                            double monto = Double.parseDouble(r);
                            double saldoAntes = cuentas.get(actual).getSaldo();
                            double saldoDespues = cuentas.get(actual).retirar(monto);
                            if (saldoAntes == saldoDespues) {
                                System.out.println("Fondos insuficientes: no se realizó el retiro.");
                            } else {
                                System.out.println("Retiro exitoso. Saldo actual: " + saldoDespues);
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Monto inválido.");
                        }
                    }
                    break;
                }

                case "7": { 
                    if (cuentas.isEmpty() || actual < 0) {
                        System.out.println("Debe crear y seleccionar una cuenta primero.");
                    } else {
                        System.out.print("Indique el nuevo nombre de la cuenta: ");
                        String r = sc.nextLine().trim();
                        cuentas.get(actual).setNombreCuentaHabiente(r);
                        System.out.println("El nombre fue actualizado exitosamente.");
                    }
                    break;
                }

                case "8": { 
                    if (cuentas.isEmpty() || actual < 0) {
                        System.out.println("Debe crear y seleccionar una cuenta primero.");
                        break;
                    }
                    System.out.println("Código de la cuenta: " + cuentas.get(actual).getCodCuenta());
                    break;
                }

                case "9": { 
                    if (cuentas.isEmpty() || actual < 0) {
                        System.out.println("Debe crear y seleccionar una cuenta primero.");
                        break;
                    }
                    System.out.println(cuentas.get(actual).toString());
                    break;
                }

                case "10": { 
                    System.out.println("La cantidad de cuentas creadas es: " + Cuenta.getCantidadCuentasCreadas());
                    break;
                }

                case "11": {
                    salir = true;
                    System.out.println("¡Hasta luego!");
                    break;
                }

                default:
                    System.out.println("Opción inválida.");
            }
        }
        sc.close();
    }
}
