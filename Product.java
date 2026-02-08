import java.util.Objects;

public class Product {
    private String ID;
    private String name;
    private String description;
    private Double cost;

    public Product(String ID, String name, String description, Double cost) {
        this.ID = ID;
        this.name = name;
        this.description = description;
        this.cost = cost;
    }

    public String getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Double getCost() {
        return cost;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    @Override
    public String toString() {
        return "Product{" +
                "ID='" + ID + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", cost=" + cost +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(getID(), product.getID()) && Objects.equals(getName(), product.getName()) && Objects.equals(getDescription(), product.getDescription()) && Objects.equals(getCost(), product.getCost());
    }
    public String toCSV(){
        return ID + ", " + name + ", " + description  + ", " + cost;
    }
    public String toJSON(){
        String DQ = "\"";
        return "{"
                + DQ + "ID" + DQ + ":" + DQ + ID + DQ + ","
                + DQ + "Name" + DQ + ":" + DQ + name + DQ + ","
                + DQ + "Description" + DQ + ":" + DQ + description + DQ + ","
                + DQ + "Cost" + DQ + ":" + cost
                + "}";
    }
    public String toXML(){
        String retString = "";
        retString = "<Product>";
        retString += "<ID>" + this.ID + "</ID>";
        retString += "<Name>" + this.name + "</Name>";
        retString += "<Description>" + this.description + "</Description>";
        retString += "<Cost>" + this.cost + "</Cost></Product>";
        return retString;
    }

}
