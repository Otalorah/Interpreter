package com.interpreter.expresions;

import com.interpreter.context.Robot;

public class RepetirExpresion extends InstruccionExpresion {
   private int veces;
   private InstruccionExpresion operacion;

   public RepetirExpresion(int veces, java.util.List<InstruccionExpresion> instruccionesInternas) {
      this.veces = veces;
      this.operacion = new SecuenciaExpresion(instruccionesInternas);
   }

   @Override
   public void ejecutar(Robot robot) {
      System.out.println("--- Iniciando bucle REPETIR " + veces + " veces ---");
      for (int i = 0; i < veces; i++) {
         operacion.ejecutar(robot);
      }
      System.out.println("--- Fin del bucle REPETIR ---");
   }
}