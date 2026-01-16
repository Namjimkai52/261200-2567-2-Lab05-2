import java.time.LocalDate;

public class User {
    protected String name;
    protected LocalDate dob;
    public User(){
        this.name = null;
        this.dob = LocalDate.now();

    }
    public User(String name, int year, int month , int date){
        this.name = name;
        this.dob = LocalDate.of(year,month,date);

    }
    public String getName(){
        return name;

    }
    public LocalDate getDob(){
        return dob;

    }
    public void displayInfo(){
        System.out.println("Name | " + name);
        System.out.println("Birthday | " + dob);
    }
    public void setName(){
        this.name = name;
    }
    public void setDob(){
        this.dob = dob;
    }

    public boolean isBirthday() {
        LocalDate today = LocalDate.now();
        return today.getMonth() == dob.getMonth() &&
                today.getDayOfMonth() == dob.getDayOfMonth();
    }
    public void displayHappyBirthday() {
        if(isBirthday())
            System.out.println("Happy birthday " + this.name + "!");
    }
}
