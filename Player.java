import java.util.ArrayList;

public class Player
{
    private Room aCurrentRoom;
    private ArrayList<Item> aInventory;
    private ItemList aItems;
    private int aMaxValue;
    private int aMovesLeft;
    private int aMaxMoves;
    public Player(Room pStartRoom)
    {
        this.aCurrentRoom = pStartRoom;
        this.aInventory = new ArrayList<Item>();
        this.aItems = new ItemList();
        this.aMaxValue = 10;
        this.aMaxMoves = 25;
        this.aMovesLeft = this.aMaxMoves;
    }

    public Room getCurrentRoom()
    {
        return this.aCurrentRoom;
    }

    public void setCurrentRoom(Room pRoom)
    {
        this.aCurrentRoom = pRoom;
    }

    public void addItem(Item pItem)
    {
        this.aItems.addItem(pItem);
    }

    public Item removeItem(String pName)
    {
        return this.aItems.removeItem(pName);
    }

    public boolean hasItem(String pName)
    {
        for(Item item : this.aInventory)
        {
            if(item.getName().equalsIgnoreCase(pName))
                return true;
        }

        return false;
    }

    public Item getItem(String pName)
    {
        return this.aItems.getItem(pName);
    }

    public int getTotalValue()
    {
        int vValue= 0;

        for(Item item : this.aInventory)
        {
            vValue += item.getValue();
        }

        return vValue;
    }

    public int getMaxValue()
    {
        return this.aMaxValue;
    }

    public void setMaxValue(int pNewMax)
    {
        this.aMaxValue = pNewMax;
    }   
    
    public String getInventoryString()
    {
        return this.aItems.getItemString();
    }
    
    public void addMoves(int pMoves)
    {
        this.aMovesLeft += pMoves;
    }
    
    public void decreaseMoves()
    {
        this.aMovesLeft--;
    }
    
    public int getMovesLeft()
    {
        return this.aMovesLeft;
    }   
    
    public boolean hasMovesLeft()
    {
        return this.aMovesLeft > 0;
    }
}