import java.util.HashMap;

public class ItemList
{
    private HashMap<String, Item> aItems;

    public ItemList()
    {
        this.aItems = new HashMap<>();
    }
    
    public void addItem(Item pItem)
    {
        this.aItems.put(pItem.getName().toLowerCase(), pItem);
    } 
    
    public Item removeItem(String pName)
    {
        return this.aItems.remove(pName.toLowerCase());
    } 
    
    public Item getItem(String pName)
    {
        return this.aItems.get(pName.toLowerCase());
    }
    
    public String getItemString()
    {
        if (this.aItems.isEmpty()){
            return "Items: none";
        }
        String vResult = "Items: ";

        for (Item vItem : this.aItems.values()) {
            vResult += vItem.getName() + " ";
        }

        return vResult;
    }
}