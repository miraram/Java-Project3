import info.gridworld.actor.Actor;
import info.gridworld.actor.Critter;
import info.gridworld.grid.Location;


import java.util.ArrayList;

/**An RR runs in a straight line
 * three cells at a time or when it runs into an actor 
 * or the edge of the grid, whichever comes first.
 * The API of this class is testable on the AP CS A and AB exams.
 */
public class RR extends Critter {
	
	/** constructs an RR
	 */
    public RR(){
        setDirection(Location.NORTH);
        setColor( null);
    }
	/** processActors is overrided from the critter method to now do nothing
	 * @param arraylist of actors produced by getActors method
	 */
    public void processActors(ArrayList<Actor> actors) {

    }
	/** overrided getMoveLocations from critter . The RR gets all possible 
	 * locations to move that form a clear path (empty cells) between him 
	 * and his destination up to 3 cells away in a compass direction (north, northeast, etc). An RR can 
	 * bump” into Boulders and Coyotes, which means an RR can land on their locations. An RR never 
	 * “bumps” into Stones, SickCoyotes, or Kabooms and always chooses empty locations short of 
	 * running into those actors or off the grid.
	 * @return the location arraylist of possible locations to move to 
	 */
    public ArrayList<Location> getMoveLocations() {
        ArrayList<Location> result = new ArrayList<>();
        int crtDirection = getDirection();
        int dirs[] = {Location.NORTH, Location.NORTHEAST, Location.EAST,Location.SOUTHEAST, Location.SOUTH, Location.SOUTHWEST, Location.WEST, Location.NORTHWEST};

        for (int i=0;i<dirs.length;i++){
            crtDirection = dirs[i];
            Location adjacentLoc1 = this.getLocation().getAdjacentLocation(crtDirection);
            Location adjacentLoc2 = adjacentLoc1.getAdjacentLocation(crtDirection);
            Location adjacentLoc3 = adjacentLoc2.getAdjacentLocation(crtDirection);
            if (getGrid().isValid(adjacentLoc1) && getGrid().get(adjacentLoc1)==null){

                if ( getGrid().isValid(adjacentLoc2) && getGrid().get(adjacentLoc2)==null) {

                    if (getGrid().isValid(adjacentLoc3) && getGrid().get(adjacentLoc3) == null) {
                        result.add(adjacentLoc3);
                    }
                }
            }

        }

        if (result.size()==0){
            for (int i=0;i<dirs.length;i++){
                crtDirection = dirs[i];
                Location adjacentLoc1 = this.getLocation().getAdjacentLocation(crtDirection);
                Location adjacentLoc2 = adjacentLoc1.getAdjacentLocation(crtDirection);
                Location adjacentLoc3 = adjacentLoc2.getAdjacentLocation(crtDirection);
                if (getGrid().isValid(adjacentLoc1) && getGrid().get(adjacentLoc1)==null){

                    if ( getGrid().isValid(adjacentLoc2) && getGrid().get(adjacentLoc2)==null) {

                        if (getGrid().isValid(adjacentLoc3) && getGrid().get(adjacentLoc3) !=null && isValidBump(getGrid().get(adjacentLoc3))) {
                            result.add(adjacentLoc3);
                        }
                    }
                }
            }

        }
        return result;
    }
	/** overrided getMoveLocations from critter . When an RR lands on a Boulder, the Boulder explodes and RR goes bye-bye. In effect, the 
	 * Boulder is replaced with a Kaboom and the RR is removed from the grid. 
	 * When an RR lands on a Coyote, the RR “hurts” the Coyote and bumps him off his cell. This 
	 * means the Coyote is removed from the grid, the RR is moved into the Coyote’s location, and a 
	 * new SickCoyote is placed in a random adjacent empty cell. (The SickCoyote will eventually 
	 * replace itself with a “well” Coyote.)
	 * @return the location arraylist of possible locations to move to 
	 */
    public void makeMove(Location loc) {
        if (getGrid().get(loc) instanceof Coyote){
            ArrayList<Location> emptyCells = getGrid().getEmptyAdjacentLocations(loc);
            super.makeMove(loc);
            new SickCoyote().putSelfInGrid(getGrid(), emptyCells.get(0));
        } else if (getGrid().get(loc) instanceof Boulder) {
            new Kaboom().putSelfInGrid(getGrid(), loc);
            this.removeSelfFromGrid();
        } else {
            super.makeMove(loc);
        }

    }
    
	/** this is helper method to check if an actor falls into the category of can be bumped
	 * used to check if it is ok to bump actor object
	 * @return the location arraylist of possible locations to move to 
	 */
    private boolean isValidBump(Actor a){
        boolean res=false;
        if (a instanceof Boulder || a instanceof Coyote){
            res = true;
        } else if (a instanceof Stone || a instanceof SickCoyote || a instanceof Kaboom){
            res = false;
        }
        return res;
    }

}
