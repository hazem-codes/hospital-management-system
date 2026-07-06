public class Patient {
    private int id;
    private String name;
    private int age;
    private String disease;
    private String priority;

    public Patient(int id, String name, int age, String disease, String priority) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.priority = priority;
    }

    public int getId()           { return id; }
    public String getName()      { return name; }
    public int getAge()          { return age; }
    public String getDisease()   { return disease; }
    public String getPriority()  { return priority; }

    public void setName(String name)         { this.name = name; }
    public void setAge(int age)              { this.age = age; }
    public void setDisease(String disease)   { this.disease = disease; }
    public void setPriority(String priority) { this.priority = priority; }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Age: " + age
             + " | Disease: " + disease + " | Priority: " + priority;
    }
}