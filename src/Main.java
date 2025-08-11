import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LinkedList<String> tasks = new LinkedList<>();
        tasks.add("Write report");
        tasks.add("Email Client");
        tasks.addFirst("Attend meeting");
        System.out.println(tasks);


        HashSet<String> countries = new HashSet<>();
        countries.add("India");
        countries.add("USA");
        countries.add("India");
        System.out.println(countries);


        PriorityQueue<Integer> pq= new PriorityQueue<>();
        pq.add(30);
        pq.add(10);
        pq.add(20);
        while(!pq.isEmpty())
        {
            System.out.println(pq.poll());
        }



        ArrayDeque<String>adq=new ArrayDeque<>();
        adq.add("First");
        adq.addLast("Second");
        adq.addFirst("Zero");
        System.out.println(adq);

        HashMap<Integer,String> map=new HashMap<>();
        map.put(101, "Rahul");
        map.put(102, "teju");
        System.out.println(map.get(101));

        HashSet<Employee> emp=new HashSet<>();
        emp.add(new Employee("Amit", 101));
        emp.add(new Employee("Anurag", 102));
        emp.add(new Employee("Anurag", 102));
        System.out.println(emp.size());
        System.out.println(emp);


    }
}