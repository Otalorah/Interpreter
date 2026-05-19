package com.interpreter.expresions;

import com.interpreter.context.Robot;

public class AvanzarExpresion extends InstruccionExpresion {
   private int pasos;

   public AvanzarExpresion(int pasos) {
      this.pasos = pasos;
   }

   @Override
   public void ejecutar(Robot robot) {
      robot.avanzar(pasos);
   }
}