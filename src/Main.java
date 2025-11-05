import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Student a = new Student(2025014, "이민규", 20, true);
        Student b = new Student(2021011, "홍길동", 80, true);
        Student c = new Student(2025014, "이민규", 20, true);


        students.add(a);
        students.add(b);
        students.add(a);

        System.out.println(students);

        HashSet<Student> set = new HashSet<>();
        set.add(a);
        set.add(b);
        set.add(a);
        System.out.println(set);


        HashMap<Integer, Student> map = new HashMap();
        map.put(2025014, a);
        map.put(2025014, b);
        map.put(2025014, c);

        students.addAll(map.values());
        System.out.println(students);

        students.clone();
        System.out.println(students);

        int size = students.size();
        System.out.println(size);

        students.contains(a);
        students.contains(b);
        System.out.println(students);

        students.isEmpty();
        System.out.println(students);

        students.remove(0);
        students.remove(b);
        students.clear();
        System.out.println(students);

    }
}

class Student{
    int no;
    String name;
    int age;
    boolean isMale;

    public Student(int no, String name, int age, boolean isMale) {
        this.no = no;
        this.name = name;
        this.age = age;
        this.isMale = isMale;
    }

    public String toString(){
        return "no:" + no + ", name:" + name + ", age:" + age + ", isMale:" + isMale;
    }
}