package aliensarray.lucii7vel.listen2j;

public abstract class Event{

    public final void throwEvent(){
        ReactionEngine.handleEvent(this);
    }

}
