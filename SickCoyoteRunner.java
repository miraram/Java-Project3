import info.gridworld.grid.BoundedGrid;
import info.gridworld.grid.Location;
import info.gridworld.actor.ActorWorld;
import info.gridworld.actor.Actor;
import info.gridworld.actor.Rock;
import info.gridworld.actor.Flower;

public class SickCoyoteRunner
{
    public static void main(String[] args)
    {
        BoundedGrid<Actor> mygrid = new BoundedGrid<Actor>(5,5);
        ActorWorld world = new ActorWorld(mygrid);
    
        world.add(new Location(0, 0), new SickCoyote());
		world.add(new Location(1, 3), new SickCoyote());
		world.add(new Location(2, 1), new SickCoyote());
		world.add(new Location(4, 4), new SickCoyote());
		
        world.show();
    }
}
