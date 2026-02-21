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



import info.gridworld.grid.Location;
import info.gridworld.actor.*;
import java.lang.Math; 
import java.awt.Color;

/**
 * A <code>Rock</code> is an actor that does nothing. It is commonly used to
 * block other actors from moving. <br />
 * The API of this class is testable on the AP CS A and AB exams.
 */

public class Stone extends Rock
{

	private int lifetime; 
	private static final int THRESHOLD = 3; 
    /**
     * Constructs a black rock.
     */
    public Stone (){
	  lifetime = (int)(Math.random()*200 +1); 
	  setColor(null);
   
   }
   
    public Stone (int lif){
	  lifetime = lif; 
	  setColor(null);
   
   }

    public void act(){
	   if (lifetime < THRESHOLD){
		 setColor(Color.GREEN);
	   }
	   if (lifetime == 0){
		 
		   Boulder b = new Boulder(); 
		   Location loc = this.getLocation();
		   b.putSelfInGrid(this.getGrid(), loc);
	   }
	   lifetime--;
   }
}
