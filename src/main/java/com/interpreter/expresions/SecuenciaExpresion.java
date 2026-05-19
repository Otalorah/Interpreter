package com.interpreter.expresions;

import java.util.List;

import com.interpreter.context.Robot;

public class SecuenciaExpresion extends InstruccionExpresion {
   private List<InstruccionExpresion> instrucciones;

   public SecuenciaExpresion(List<InstruccionExpresion> instrucciones) {
      this.instrucciones = instrucciones;
   }

   @Override
   public void ejecutar(Robot robot) {
      for (InstruccionExpresion instruccion : instrucciones) {
         instruccion.ejecutar(robot);
      }
   }
}