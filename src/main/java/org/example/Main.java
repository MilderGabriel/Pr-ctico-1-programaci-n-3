package org.example;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.ArrayList;
import java.util.Random;

public class Main {
    static Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        ArrayList<Carta> cartas = crearMazo();
        mezclador(cartas);
        calcularCartas(cartas);


    }
    public static ArrayList<Carta> crearMazo (){
        ArrayList<Carta> cartas = new ArrayList<>();
        for(int i = 0, j = 1; i<=51; i++, j++){
            String numero = String.valueOf(j);
            String palo;
            if(j == 1){
                numero = "A";
            }else if(j == 11){
                numero = "J";
            }else if(j == 12){
                numero = "Q";
            }else if(j == 13){
                numero = "K";
                j = 0;
            }
            if(i < 13){
                palo = "Diamantes";
            }else if(i < 26){
                palo = "Treboles";
            }else if(i < 39){
                palo = "Corazones";
            }else{
                palo = "Espadas";
            }
            Carta carta = new Carta(numero,palo,i);
            cartas.add(carta);
        }
        return cartas;
    }
    public static void mezclador(ArrayList<Carta> cartas){
            Random rand = new Random();
            for(int i = 0; i < cartas.size(); i++){
                int nuevapos = rand.nextInt(cartas.size());
                Carta temp = cartas.get(i);
                cartas.set(i, cartas.get(nuevapos));
                cartas.set(nuevapos, temp);
            }
    }
    public static void calcularCartas(ArrayList<Carta> cartas){
            int min = 52;
            int max = 0;
            int suma = 0;
            for(int i = 0; i < cartas.size(); i++){
                Carta carta = cartas.get(i);
                int posicionorg = carta.getPosicion();
                int posicionact = i+1;
                int distancia =Math.abs(posicionorg - posicionact);
                if(distancia < min){
                    min = distancia;
                }if(distancia > max){
                    max = distancia;
                }
            suma += distancia;
            }
            double promedio = (double) suma / cartas.size();
            logger.info("Promedio de cartas: {}", String.format("%.1f", promedio));
            logger.info("La mayor distancia de posiciones es: " + max);
            logger.info("La menor distancia de posiciones es: " + min);
    }
}
