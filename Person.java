import java.util.Objects;

public class Person {
    private String IDNum;
    private String firstName;
    private String lastname;
    private String title;
    private int YOB;

    // Constructor


    public Person(String IDNum, String firstName, String lastname, String title, int YOB) {
        this.IDNum = IDNum;
        this.firstName = firstName;
        this.lastname = lastname;
        this.title = title;
        this.YOB = YOB;
    }

    public String getIDNum() {
        return IDNum;
    }

    public void setIDNum(String IDNum) {
        this.IDNum = IDNum;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYOB() {
        return YOB;
    }

    public void setYOB(int YOB) {
        this.YOB = YOB;
    }

    @Override
    public String toString() {
        return "Person{" +
                "IDNum='" + IDNum + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastname='" + lastname + '\'' +
                ", title='" + title + '\'' +
                ", YOB=" + YOB +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return getYOB() == person.getYOB() && Objects.equals(getIDNum(), person.getIDNum()) && Objects.equals(getFirstName(), person.getFirstName()) && Objects.equals(getLastname(), person.getLastname()) && Objects.equals(getTitle(), person.getTitle());
    }

    public String toCSV(){
        return IDNum + ", " + firstName + ", " + lastname + ", " + title  + ", " + YOB;
    }

    public String toJSON(){
        String DQ = "\"";
        return "{"
                + DQ + "IDNum" + DQ + ":" + DQ + IDNum + DQ + ","
                + DQ + "firstName" + DQ + ":" + DQ + firstName + DQ + ","
                + DQ + "lastName" + DQ + ":" + DQ + lastname + DQ + ","
                + DQ + "title" + DQ + ":" + DQ + title + DQ + ","
                + DQ + "YOB" + DQ + ":" + YOB
                + "}";
    }

    public String toXML(){
        String retString = "";
        retString = "<Person>";
        retString += "<IDNum>" + this.IDNum + "</IDNum>";
        retString += "<firstName>" + this.firstName + "</firstName>";
        retString += "<lastName>" + this.lastname + "</lastName>";
        retString += "<title>" + this.title + "</title>";
        retString += "<YOB>" + this.YOB + "</YOB></Person>";
        return retString;
    }
    public String fullName() {
        return firstName + " " + lastname;
    }
    public String formalName() {
        return title + " " + fullName();
    }
    public int getAge() {
        int currentYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
        return currentYear - YOB;
    }
    public int getAge(int year) {
        return year - YOB;
    }


}
