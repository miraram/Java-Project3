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
import java.util.ArrayList;

/**
 * A <code>Coyote</code> is an actor The Coyote drops Stones
 * as he wanders around the grid. He moves in straight lines, 
 * but stops every couple steps to drop a
 * stone and change direction.  <br />
 * The API of this class is testable on the AP CS A and AB exams.
 */

public class Coyote extends Critter
{

   private int lifetime; // lifetime of actor
   private static final int THRESHOLD = 3; // threshhold of actor
   private static final int[] directions = {0, 45, 90, 135, 180, 225, 270, 315}; // possible directions
   private int counter = 0; // index for number of steps taken
   private int sleepCounter = 5; // index for number of steps that need to be skipped (actor is sleeping)
   private boolean changeDirection = false; // boolean to help with conditional statements
   // 8 values --> need a random value from 0 to 7 inclusive
    /**
     * Constructs a coyote .
     */
    public Coyote (){
     int index = (int)(Math.random()* 8);
     this.setDirection(directions[index]); 
     setColor(null);
   
   }
   public void processActors(ArrayList<Actor> actors) {

   }

    /**
     * Gets a list of possible locations for the next move. These locations must
     * be valid in the grid of this critter. Implemented to return the empty
     * neighboring locations. Override this method in subclasses to look
     * elsewhere for move locations.<br />
     * Postcondition: The state of all actors is unchanged.
     * @return a list of possible locations for the next move
     */
    public ArrayList<Location> getMoveLocations()
    {
      ArrayList<Location> result = new ArrayList<>();
      Location next = this.getLocation().getAdjacentLocation(getDirection());
      result.add(next);

      return result;

    }


    /**
     * overrides Critter's makeMove - here is what it does: The Coyote walks in his current 
     * direction one cell at a time until he meets another Actor or 
     * bumps into the edge of the grid or walks 5 cells in a row, whichever comes first. If he walks into a 
     * Boulder, the Boulder explodes (replaced by a Kaboom), and the Coyote is removed from the 
     * grid. the Coyote waits for 5 steps (sleeps). If he 
     * had walked into the wall, he picks a new direction at random, then repeats the part above. If he had 
     * not walked into a wall, he puts a Stone in an adjacent open cell, picks another direction at 
     * random, and repeats the part above. (This prevents the Coyote from boxing himself in with Stones and 
     * the edge of the grid.)
     * @param loc the location to move to
     */
    public void makeMove(Location loc)
    {

      int index = (int)(Math.random()* 8);
      if ( getGrid().isValid(loc)){
         if (counter < 5) {
            Actor nextActor = getGrid().get(loc);
            if (nextActor instanceof Boulder) {
               Kaboom k = new Kaboom();
               k.putSelfInGrid(this.getGrid(), loc);
               this.removeSelfFromGrid();
               counter = 0;
               sleepCounter = 5;
               return;
            } else if (nextActor != null) {
				 counter = 0;
                 sleepCounter = 5;
			} else {
               if(!changeDirection) {
                  super.makeMove(loc);
                  counter++;
               } else {
				  if (!getGrid().isValid(loc)){
				  dropStoneInRandomAdjacentLocation(); 
				  } 
                  this.setDirection(directions[index]);

                  counter = 0;
                  sleepCounter = 5;
               }
               changeDirection = false;
            }
         }else {

            sleepCounter--;
            if (sleepCounter == 0) {
               counter = 0;
               sleepCounter = 5;
               changeDirection = true;
            }
         }
      } else {
         sleepCounter--;
            if (sleepCounter == 0) {
               counter = 0;
               sleepCounter = 5;
               changeDirection = false;
               if (!getGrid().isValid(loc)){
				  dropStoneInRandomAdjacentLocation(); 
			   }
               this.setDirection(directions[index]);

            }


      }
    }

	/**
     * this method gets a random direction that is not the same as the current direction
     * @param direction - the original direction
     * @return int - the new random direction to set the object to 
     */
    private int getNewDirection(int direction) {
       int x = 0;
       for (int i=0;i<directions.length;i++){
          if (directions[i] != direction) {
             x = directions[i];
         }
      }
      return x;
   }
   /**
     * this drops a stone in a random adjacent location - this method is called
     * when the object is done sleeping and not next to a wall
     */
   public void dropStoneInRandomAdjacentLocation(){
	   ArrayList<Location> possLocs = getGrid().getEmptyAdjacentLocations(getLocation());
	   int rand = (int)((Math.random())*possLocs.size()); 
	   Stone s = new Stone();
       s.putSelfInGrid(this.getGrid(), possLocs.get(rand));
               
   }
}
