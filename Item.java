
/**
 * Décrivez votre classe Item ici.
 *
 * @author (votre nom)
 * @version (un numéro de version ou une date)
 */
public class Item
{
    // variables d'instance - remplacez l'exemple qui suit par le vôtre
    private String aName;
    private String aShortDescription;
    private String aLongDescription;
    private int aValue;

    /**
     * Constructeur d'objets de classe Item
     */
    public Item(String pName, String pShortDescription, String pLongDescription, int pValue)
    {
        this.aName = pName;
        this.aShortDescription = pShortDescription;
        this.aLongDescription = pLongDescription;
        this.aValue = pValue;
    }
    
    public String getName(){
        return aName;
    }
    
    public String getDescription(){
        return aShortDescription;
    }
    
    public int getValue(){
        return aValue;
    }
    
    public String getLongDescription()
    {
        return this.aName + ":\n" + this.aShortDescription + ":\n" +  this.aLongDescription + " (weight : " + this.aValue + ")";
    }
    
}