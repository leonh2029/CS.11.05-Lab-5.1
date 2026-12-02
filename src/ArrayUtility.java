import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

public class ArrayUtility {

    public static void print(int[] array) {
        for(int a : array){
            System.out.print(a+" ");
        }
        System.out.println();
    }

    public static int sum(int[] array) {
        int sum=0;
        for(int a : array){
            sum+=a;
        }
        return sum;
    }

    public static double average(int[] array) {
        return (double) sum(array)/array.length;
    }

    public static int minimum(int[] array) {
        int mini=Integer.MAX_VALUE;
        for(int a : array){
            mini=(mini<a)?mini:a;
        }
        return mini;
    }

    public static int maximum(int[] array) {
        int maxi=Integer.MIN_VALUE;
        for(int a : array){
            maxi=(maxi>a)?maxi:a;
        }
        return maxi;
    }

    public static int evenCount(int[] array) {
        int evenCount=0;
        for(int a : array){
            if(a%2==0){
                evenCount++;
            }
        }
        return evenCount;
    }

    public static int[] reverseOne(int[] array) {
        int len=array.length;
        int[] newArray=new int[len];
        for(int i=0;i<len;i++){
            newArray[i]=array[len-i-1];
        }
        return newArray;
    }

    public static void reverseTwo(int[] array) {
        int[] newArray=reverseOne(array);
        System.arraycopy(newArray, 0, array, 0, array.length);
    }

    public static boolean linearSearchInt(int[] array, int num) {
        for(int a: array){
            if(a==num) return true;
        }
        return false;
    }

    public static boolean linearSearchString(String[] array, String str) {
        for(String a: array){
            if(a.equals(str)) return true;
        }
        return false;
    }

    public static void multiplyByTwo(int[] array) {
        for(int i=0;i<array.length;i++){
            array[i]*=2;
        }
    }

    public static void multiplyByN(int[] array, int n) {
        for(int i=0;i<array.length;i++){
            array[i]*=n;
        }
    }

    public static String toString(int[] array) {
        String newString="";
        for(int a : array){
            newString+=a;
        }
        return newString;
    }

    public static boolean twoSum(int[] array, int num) {
        //Two pointers method!!!
        Integer[] integerArray= IntStream.of(array).boxed().toArray(Integer[]::new);
        ArrayList<Integer> arrayList = new ArrayList<>(List.of(integerArray));
        Collections.sort(arrayList);
        array=arrayList.stream().mapToInt(Integer::intValue).toArray();
        int l=0,r=array.length-1;
        while(l<r){
            int sum=array[l]+array[r];
            if(sum>num){
                r--;
            }
            else if(sum<num){
                l++;
            }
            else{
                return true;
            }
        }
        return false;
    }

    public static void shiftRight(int[] array) {
        int length=array.length;
        int[] newArray=new int[length];
        for(int i=0;i<length;i++){
            int newIndex=(i+1)%length;
            newArray[newIndex]=array[i];
        }
        System.arraycopy(newArray, 0, array, 0, length);
    }

    public static void shiftLeft(int[] array) {
        int length=array.length;
        int[] newArray=new int[length];
        for(int i=0;i<length;i++){
            int newIndex=(i-1+length)%length;
            newArray[newIndex]=array[i];
        }
        System.arraycopy(newArray, 0, array, 0, length);
    }

    public static void shiftRightNTimes(int[] array, int n) {
        int length=array.length;
        int[] newArray=new int[length];
        for(int i=0;i<length;i++){
            int newIndex=(i+n)%length;
            newArray[newIndex]=array[i];
        }
        System.arraycopy(newArray, 0, array, 0, length);
    }

    public static void shiftLeftNTimes(int[] array, int n) {
        int length=array.length;
        int[] newArray=new int[length];
        for(int i=0;i<length;i++){
            int newIndex=((i-n)%length+length)%length;
            newArray[newIndex]=array[i];
        }
        System.arraycopy(newArray, 0, array, 0, length);
    }


}
