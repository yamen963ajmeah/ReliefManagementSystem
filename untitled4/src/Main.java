import java.util.*;

public class Main {

    static Map<String, Operator> ops = new HashMap<>();
    public static int execute(String A,int B,int C){
        Operator p =ops.get(A);
        if(A=="+"||A=="-"||A=="/"||A=="*"||A=="Max"){
        return p.reciveTwoNumber(B,C) ;}
        else{
            System.out.println("this not a operation");
            return 0;
        }
    }

    public static void main(String[] args) {

        ops.put("+", (a, b) -> a + b);
        ops.put("-", (a, b) -> a - b);
        ops.put("*", (a, b) -> a * b);
        ops.put("/", (a, b) -> a / b);
        ops.put("Max",Math::max);
        
       /* System.out.println(ops.get("+").reciveTwoNumber(8, 2));
        System.out.println(ops.get("-").reciveTwoNumber(5, 10));
        System.out.println(ops.get("*").reciveTwoNumber(4, 2));
        System.out.println(ops.get("/").reciveTwoNumber(4, 2));
        System.out.println(ops.get("Max").reciveTwoNumber(4, 2));*/

        System.out.println(execute("*",2,3));
        System.out.println(execute("/",6,2));
        System.out.println(execute("+",4,3));
        System.out.println(execute("-",10,5));
        System.out.println(execute("Max",7,50));
        System.out.println(execute("=",2,3));
        }
    }