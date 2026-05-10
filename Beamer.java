public class Beamer extends Item
{
    private Room aChargedRoom;

    public Beamer(
        String pName,
        String pDescription,
        String pLongDescription,
        int pWeight
    )
    {
        super(pName, pDescription, pLongDescription, pWeight);

        this.aChargedRoom = null;
    }

    public void charge(Room pRoom)
    {
        this.aChargedRoom = pRoom;
    }

    public Room getChargedRoom()
    {
        return this.aChargedRoom;
    }

    public boolean isCharged()
    {
        return this.aChargedRoom != null;
    }

    public void clearCharge()
    {
        this.aChargedRoom = null;
    }
}