
import java.util.*;

public class App {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {

        while (true) {

            System.out.println("══════ C A T A L O G O ═══════\n");
            System.out.println(" 1.Motos");
            System.out.println(" 2.Carros");
            System.out.println("\n════════════════════════════");
            System.err.print("Opción: ");
            String op = sc.next();
            sc.nextLine();

            switch (op) {
                case "1":
                    System.out.println("\n══════ M O T O ═══════\n");
                    System.out.println("1. BMW CE 04");
                    System.out.println("2. BMW R 1250 GS");
                    System.err.print("Opción: ");
                    String SubOp = sc.next();
                    sc.nextLine();
                    System.out.println("══════════════════");

                    switch (SubOp) {
                        case "1":
                            limpiarConsola();
                            System.out.println();
                            System.out.println("═══ BMW CE 04 ═══");

                            Catalogo Moto = new Catalogo();
                            Moto.TipoDeMotor = "Eléctrica";
                            Moto.Color = "Blanco";
                            Moto.Modelo = "CE 04";
                            Moto.mostrarInfo();
                            Moto.verFotos();

                            System.out.println("══════════════════");
                            System.out.println();

                            System.out.println("══════  C E  0 4 ═══════\n");
                            System.out.println(" 1.Obtener Especificaciones");
                            System.out.println(" 2.Cotizar");
                            System.out.println(" 3.Ver Disponibilidad");
                            System.out.println("\n════════════════════════════");
                            System.err.print("Opción: ");
                            String bmwCE = sc.next();
                            sc.nextLine();
                            System.out.println("\n════════════════════════════");

                            switch (bmwCE) {
                                case "1":
                                    limpiarConsola();
                                    moto CE = new moto();
                                    CE.Potencia = "~20 hp (15 kW) nominal (≈ 42 hp máximo)";
                                    CE.Peso = 231;
                                    CE.Precio = 12000;
                                    CE.ObternerEsp();
                                    break;
                                case "2":
                                    limpiarConsola();
                                    moto CECot = new moto();
                                    CECot.Cotizar();

                                    break;
                                case "3":
                                    limpiarConsola();
                                    moto CeDisp = new moto();
                                    CeDisp.dispo = false;
                                    CeDisp.VerDisponibilidad();

                                    break;

                                default:
                                    break;
                            }

                            break;

                        case "2":
                            limpiarConsola();
                            System.out.println();
                            System.out.println("═══ BMW R 1250 GS ═══");
                            Catalogo Moto2 = new Catalogo();
                            Moto2.TipoDeMotor = "Gasolina";
                            Moto2.Color = "Negro";
                            Moto2.Modelo = "R 1250 GS";
                            Moto2.mostrarInfo();
                            Moto2.verFotos();

                            System.out.println("══════════════════");
                            System.out.println();

                            System.out.println("══════  C E  0 4 ═══════\n");
                            System.out.println(" 1.Obtener Especificaciones");
                            System.out.println(" 2.Cotizar");
                            System.out.println(" 3.Ver Disponibilidad");
                            System.out.println("\n════════════════════════════");
                            System.err.print("Opción: ");
                            String bmwr1250 = sc.next();
                            sc.nextLine();
                            System.out.println("\n════════════════════════════");

                            switch (bmwr1250) {
                                case "1":
                                    limpiarConsola();
                                    moto CE = new moto();
                                    CE.Potencia = "136 CV (≈ 136 hp).";
                                    CE.Peso = 249;
                                    CE.Precio = 18000;
                                    CE.ObternerEsp();
                                    break;
                                case "2":
                                    limpiarConsola();
                                    moto CECot = new moto();
                                    CECot.Cotizar();

                                    break;
                                case "3":
                                    limpiarConsola();
                                    moto CeDisp = new moto();
                                    CeDisp.dispo = true;
                                    CeDisp.VerDisponibilidad();

                                    break;

                                default:
                                    break;
                            }

                            break;

                        default:
                            break;
                    }

                    break;

                case "2":

                    System.out.println("\n══════  C A R R O ═══════\n");
                    System.out.println("1. BMW X5");
                    System.out.println("2. BMW i7");
                    System.err.print("Opción: ");
                    String CarroOp = sc.next();
                    sc.nextLine();
                    System.out.println("══════════════════");

                    switch (CarroOp) {
                        case "1":
                            limpiarConsola();
                            System.out.println();
                            System.out.println("═══ BMW X5 ═══");
                            Catalogo Carro = new Catalogo();
                            Carro.TipoDeMotor = "Hibrido";
                            Carro.Color = "Azul";
                            Carro.Modelo = "x5";
                            Carro.mostrarInfo();
                            Carro.verFotos();
                            System.out.println("══════════════════");
                            System.out.println();

                            System.out.println("══════  B M W   X 5 ═══════\n");
                            System.out.println(" 1.Obtener Especificaciones");
                            System.out.println(" 2.Cotizar");
                            System.out.println(" 3.Ver Disponibilidad");
                            System.out.println("\n════════════════════════════");
                            System.err.print("Opción: ");
                            String bmwX5 = sc.next();
                            sc.nextLine();
                            System.out.println("\n════════════════════════════");

                            switch (bmwX5) {
                                case "1":
                                    limpiarConsola();
                                    Carro X5 = new Carro();
                                    X5.Categoria = "SUV";
                                    X5.IDCOCHE = "X5-001";
                                    X5.precio = 85000;
                                    X5.ObternerEsp();
                                    break;
                                case "2":
                                    limpiarConsola();
                                    Carro X5cot = new Carro();
                                    X5cot.Cotizar();

                                    break;
                                case "3":
                                    limpiarConsola();
                                    Carro X5Disp = new Carro();
                                    X5Disp.dispo = true;
                                    X5Disp.VerDisponibilidad();

                                    break;

                                default:
                                    break;
                            }

                            break;

                        case "2":
                            limpiarConsola();
                            System.out.println();
                            System.out.println("═══ BMW i7 ═══");
                            Catalogo Carro2 = new Catalogo();
                            Carro2.TipoDeMotor = "Gasolina";
                            Carro2.Color = "Beige";
                            Carro2.Modelo = "i7";
                            Carro2.mostrarInfo();
                            Carro2.verFotos();
                            
                            System.out.println("══════════════════");
                            System.out.println();

                            System.out.println("══════  B M W   i 7 ═══════\n");
                            System.out.println(" 1.Obtener Especificaciones");
                            System.out.println(" 2.Cotizar");
                            System.out.println(" 3.Ver Disponibilidad");
                            System.out.println("\n════════════════════════════");
                            System.err.print("Opción: ");
                            String bmwi7 = sc.next();
                            sc.nextLine();
                            System.out.println("\n════════════════════════════");

                            switch (bmwi7) {
                                case "1":
                                    limpiarConsola();
                                    Carro i7 = new Carro();
                                    i7.Categoria = "Sedán Eléctrico de Lujo";
                                    i7.IDCOCHE = "i7-006";
                                    i7.precio = 120000;
                                    i7.ObternerEsp();
                                    break;
                                case "2":
                                    limpiarConsola();
                                    Carro i7cot = new Carro();
                                    i7cot.Cotizar();
                                    break;
                                case "3":
                                    limpiarConsola();
                                    Carro i7Disp = new Carro();
                                    i7Disp.dispo = false;
                                    i7Disp.VerDisponibilidad();

                                    break;

                                default:
                                    break;
                            }
                            break;

                        default:
                            break;
                    }

                default:
                    break;
            }

        }

    }

    public static void limpiarConsola() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

}

// ------------------------------
class Catalogo {
    String TipoDeMotor;
    String Color;
    String Modelo;

    public void mostrarInfo() {

        System.out.println("Tipo de motor " + TipoDeMotor);
        System.out.println("Color:" + Color);
        System.out.println("Modelo: " + Modelo);
        System.err.println();

    }

    public void ordenar() {
        System.out.println("-- ᴏʀᴅᴇɴᴀʀ -- \n- Tipo de Motor \n- Año \n- Tipo De Auto");
        System.out.println("-------");
    }

    public void verFotos() {
        System.out.println("-------\n");
        System.out.println("𝘴𝘦 𝘷𝘦𝘳𝘪𝘢 𝘶𝘯𝘢 𝘧𝘰𝘵𝘰");
        System.out.println("-------\n");
    }

}

class moto {
    String Potencia;
    int Peso;
    int Precio;
    boolean dispo;

    public void ObternerEsp() {
        System.out.println("Potencia " + Potencia);
        System.out.println("Peso:" + Peso + " Kg");
        System.out.println("Precio: " + Precio + " USD");
        System.err.println();
    }

    public void Cotizar() {
        System.out.println();
        System.out.println("════════════════════════");
        System.out.println("      Cotizando...");
        System.out.println("════════════════════════");
        System.out.println();
    }

    public void VerDisponibilidad() {
        System.out.println();
        System.out.println("════════════════════════");
        System.out.println("Hay disponibilidad " + dispo);
        System.out.println("════════════════════════");
        System.out.println();

    }

}

class Carro {
    String IDCOCHE;
    String Categoria;
    int precio;
    boolean dispo;

    public void ObternerEsp() {
        System.out.println("Id coche " + IDCOCHE);
        System.out.println("Categoria:" + Categoria);
        System.out.println("Precio: " + precio);
        System.err.println();
    }

    public void Cotizar() {
        System.out.println();
        System.out.println("══════════════════");
        System.out.println("Cotizando...");
        System.out.println("══════════════════");
        System.out.println();
    }

    public void VerDisponibilidad() {
        System.out.println();
        System.out.println("════════════════════════");
        System.out.println("Hay disponibilidad " + dispo);
        System.out.println("════════════════════════");
        System.out.println();

    }

}