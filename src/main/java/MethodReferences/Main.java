package MethodReferences;


//Implementation for Constructor type method references with more than 2 arguments.
public class Main {
    public static void main(String[] args) {
        TriFunction<Integer,Integer,Integer,SimpleInterest> siProvider = SimpleInterest::new;
        SimpleInterest obj1=siProvider.apply(10000,8,2);
        SimpleInterest obj2=siProvider.apply(40000,9,3);
        System.out.println("Simple interest:");
        System.out.println(obj1.siCalc());
        System.out.println(obj2.siCalc());

        TriFunction<Integer,Integer,Integer,Marks> marksProvider = Marks::new;
        Marks m1= marksProvider.apply(88,78,98);
        Marks m2= marksProvider.apply(65,87,87);
        System.out.println("Total marks");
        System.out.println("marks 1: " + m1.totalMarks());
        System.out.println("marks 2: " + m2.totalMarks());
    }
}
