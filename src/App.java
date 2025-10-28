public class App {
    public static void main(String[] args) throws Exception {
        int numDia1 = 0;
        int numDia2 = 0;
        boolean pase;
        int hora1 = 0;
        int hora2 = 0;
        String dia1;
        String dia2;
        int total1;
        int total2;
        do {
            System.out.println("Por favor, introduzca la primera hora.");

            do {
                pase = true;
                dia1 = System.console().readLine("Día: ").toLowerCase();
                switch (dia1) {
                    case "lunes" -> numDia1 = 0;
                    case "martes" -> numDia1 = 1;
                    case "miercoles", "miércoles" -> numDia1 = 2;
                    case "jueves" -> numDia1 = 3;
                    case "viernes" -> numDia1 = 4;
                    case "sábado", "sabado" -> numDia1 = 5;
                    case "domingo" -> numDia1 = 6;
                    default -> {
                        System.out.println("""
                                No se ha introducido correctamente el día de la semana.
                                Los días válidos son: lunes, martes, miércoles, jueves, viernes, sábado y domingo.
                                """);
                        pase = false;
                    }
                }
            } while (pase == false);

            do {
                try {
                    pase = false;
                    hora1 = Integer.parseInt(System.console().readLine("Hora: "));
                    if (hora1 >= 0 && hora1 <= 23) {
                        pase = true;
                    } else {
                        System.out.println("""
                                No se ha introducido correctamente la hora del día.
                                Las horas válidas están entre 0 y 23
                                """);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Introduce un valor válido");
                } catch (Exception e) {
                    System.out.println("Ha ocurrido un error inesperado");
                }

            } while (pase == false);

            System.out.println("Por favor, introduzca la segunda hora.");

            do {
                pase = true;
                dia2 = System.console().readLine("Día: ").toLowerCase();
                switch (dia2) {
                    case "lunes" -> numDia2 = 0;
                    case "martes" -> numDia2 = 1;
                    case "miercoles", "miércoles" -> numDia2 = 2;
                    case "jueves" -> numDia2 = 3;
                    case "viernes" -> numDia2 = 4;
                    case "sábado", "sabado" -> numDia2 = 5;
                    case "domingo" -> numDia2 = 6;
                    default -> {
                        System.out.println("""
                                No se ha introducido correctamente el día de la semana.
                                Los días válidos son: lunes, martes, miércoles, jueves, viernes, sábado y domingo.
                                """);
                        pase = false;
                    }
                }
            } while (pase == false);

            do {
                try {
                    pase = false;
                    hora2 = Integer.parseInt(System.console().readLine("Hora: "));
                    if (hora2 >= 0 && hora2 <= 23) {
                        pase = true;
                    } else {
                        System.out.println("""
                                No se ha introducido correctamente la hora del día.
                                Las horas válidas están entre 0 y 23
                                """);
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Introduce un valor válido");
                } catch (Exception e) {
                    System.out.println("Ha ocurrido un error inesperado");
                }

            } while (pase == false);

            total1 = numDia1 * 24 + hora1;
            total2 = numDia2 * 24 + hora2;

            if (total1 > total2) {
                System.out.println("El segundo día debe ser posterior al primero");
                pase = false;
            }

        } while (pase == false);

        System.out.printf("Entre las %d:00h del %s y las %d:00h del %s hay %d hora/s.", hora1, dia1, hora2, dia2,
                total2 - total1);
    }
}
