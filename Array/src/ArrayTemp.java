import java.util.Arrays;//inimport natin ang Arrays

public class ArrayTemp {//class name ito
    public static void main(String[] args){//ito naman ang main method
        double []temp = new double[5];//nag declare tayo ng 1D with 5 index
        temp[0] = 32.5;//nilagay natin ang temperature sa index 0
        temp[1] = 34.0;//nilagay natin ang temperature sa index 1
        temp[2] = 31.8;//nilagay natin ang temperature sa index 2
        temp[3] = 33.2;//nilagay natin ang temperature sa index 3
        temp[4] = 35.1;//nilagay natin ang temperature sa index 4
        for (int i = 0; i < temp.length; i++){//ito naman ang loop natin
            System.out.println("Day " + (i + 1)+ (":") + temp[i]);//piniprint natin ang temperature day 1-5
        }
        temp[2] = 32.0;//pinalitan natin ang temperature ng index 2
        System.out.println("Updated Day 3:" + temp[2]);//prinint natin ang updated na temeperature ng day 3
    }
}