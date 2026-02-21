import info.gridworld.grid.BoundedGrid;
import info.gridworld.grid.Location;
import info.gridworld.actor.ActorWorld;
import info.gridworld.actor.Actor;
import info.gridworld.actor.Rock;
import info.gridworld.actor.Flower;

public class CoyoteRunner
{
    public static void main(String[] args)
    {
        BoundedGrid<Actor> mygrid = new BoundedGrid<Actor>(10,10);
        ActorWorld world = new ActorWorld(mygrid);
		Coyote c = new Coyote();
		c.setDirection(Location.NORTHWEST);
        world.add(new Location(0, 0), new Coyote());
		world.add(new Location(4, 6), c);
		world.add(new Location(3, 5), new Boulder());
		world.add(new Location(4, 6), new Coyote());
		
		
        world.show();
    }
}
