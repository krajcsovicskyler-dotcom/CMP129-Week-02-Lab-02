public class Person {
    private String name;
    private int age;
    private String email;

    public String getName()
    {
        return this.name;
    }//ends getName

    public void setName(String name)
    {
        this.name = name;
    }//ends setName

    public int getAge()
    {
        return this.age;
    }//engs getAge

    public void setAge(int age)
    {
        this.age = age;
    }//ends setAge

    public String getEmail()
    {
        return this.email;
    }//ends getEmail

    public void setEmail(String email)
    {
        this.email = email;
    }//ends setEmail

    public void displayInfo()
    {
        System.out.println("Personal Information\n-----------------\nName: " + this.name + "\nAge: " + this.age + "\nEmail: " + this.email);
    }//ends displayInfo

}//ends class
