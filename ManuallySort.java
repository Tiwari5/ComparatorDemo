import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
class myComparator implements Comparator<String>{
    @Override
    public int compare(String o1, String o2) {
        return o1.length() - o2.length();
    }
}
class demoComparator implements Comparator<Integer>{
    @Override
    public int compare(Integer o1, Integer o2) {
        //yeh ascending order mein sort karega
        return o1 - o2;
    }
}
public class ManuallySort {
    public static void main(String[] args){
        List<String> list = new ArrayList<>();
        list.add("Bye");
        list.add("Baby");
        list.add("ok");
        list.add("Mango");
        list.sort(new myComparator());
       // list.sort((s1,s2) -> s1.length() - s2.length()); // for  print in ascending order
        System.out.println(list);
        List<Integer> list2 = new ArrayList<>();
        list2.add(5);
        list2.add(1);
        list2.add(3);
        list2.add(4);
        list2.add(2);
        list2.sort(new demoComparator());
      //  list2.sort((o1,o2) -> o2 - o1); // for print in Descending order and it is lambda function
        System.out.println(list2);
    }
}
