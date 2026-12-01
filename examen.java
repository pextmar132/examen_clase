public class Cine {
    public static double calcularPrecio(int edad, boolean estudiante) {                        double precio = 10;
                        if (edad < 0 || edad > 120) {                                        return -1;                                }
                        if (edad < 12) {                                         precio = 5;                               } else if (edad >= 65) {                                       precio = 6;                              } else if (estudiante) {                                        precio = 8;                         }
        return precio;            }
    public static void main(String[] args) {      
           double resultado = calcularPrecio(20, true);        
           System.out.println(resultado);               }
} 