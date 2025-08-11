public class Employee {
    String name;
    int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public boolean equals(Object o){
        if (this == o)
            return true;
        if(!(o instanceof Employee))
            return false;
        Employee e = (Employee) o;
        return id == e.id && name.equals(e.name);
    }

    public int hashCode(){
        return id*31+name.hashCode();
    }

    public String toString(){
        return "{ Employee details: " + name;
    }
}
