/* 
 * AP(r) Computer Science GridWorld Case Study:
 * Copyright(c) 2005-2006 Cay S. Horstmann (http://horstmann.com)
 *
 * This code is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation.
 *
 * This code is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * @author Cay Horstmann
 */


import info.gridworld.actor.*;
import info.gridworld.grid.Grid;
import info.gridworld.grid.Location;
import java.lang.Math; 
import java.awt.Color;

/**
 * An <code>Kaboom</code> is an entity with a color and direction that can act.
 * <br />
 * The API of this class is testable on the AP CS A and AB exams.
 */
public class Boulder extends Actor
{
	private int lifetime; 
	private static final int THRESHOLD = 3; 
    
   public Boulder (){
	  lifetime = (int)(Math.random()*200 +1); 
	  setColor(null);
   
   }
   
    public Boulder (int lif){
	  lifetime = lif; 
	  setColor(null);
   
   }
   
   public void act(){
	   if (lifetime < THRESHOLD){
		 setColor(Color.RED);
	   }
	   if (lifetime == 0){
		 
		   Kaboom k = new Kaboom(); 
		   Location loc = this.getLocation();
		   k.putSelfInGrid(this.getGrid(), loc);
	   }
	   lifetime--;
   }
   
}
