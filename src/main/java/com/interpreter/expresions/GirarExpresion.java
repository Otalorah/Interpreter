package com.interpreter.expresions;

import com.interpreter.context.Robot;

public class GirarExpresion extends InstruccionExpresion {
   private String direccionGiro; // "IZQUIERDA" o "DERECHA"

   public GirarExpresion(String direccionGiro) {
      this.direccionGiro = direccionGiro;
   }

   @Override
   public void ejecutar(Robot robot) {
      robot.girar(direccionGiro);
   }
}