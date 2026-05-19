package com.interpreter;

import java.util.List;

import com.interpreter.context.Robot;
import com.interpreter.expresions.GirarExpresion;
import com.interpreter.expresions.AvanzarExpresion;
import com.interpreter.expresions.RepetirExpresion;
import com.interpreter.expresions.SecuenciaExpresion;
import com.interpreter.expresions.InstruccionExpresion;

public class Main {
   public static void main(String[] args) {
      // Creamos el contexto
      Robot miRobot = new Robot();

      // Queremos interpretar la instrucción lógica equivalente a:
      // AVANZAR 5; GIRAR DERECHA; REPETIR 2 [ AVANZAR 2; GIRAR IZQUIERDA ]
      
      InstruccionExpresion arbolSintactico = new SecuenciaExpresion(List.of(
         new AvanzarExpresion(5),
         new GirarExpresion("DERECHA"),
         new RepetirExpresion(2, List.of(
               new AvanzarExpresion(2),
               new GirarExpresion("IZQUIERDA")
         ))
      ));

      // El cliente inicia la interpretación pasándole el contexto
      System.out.println("Iniciando ejecución de comandos en el Robot...");
      arbolSintactico.ejecutar(miRobot);
      System.out.println("Posición final: (" + miRobot.getX() + ", " + miRobot.getY() + ")");
   }
}