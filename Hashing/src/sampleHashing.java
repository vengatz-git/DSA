public class sampleHashing {

private static void hashing(int[] num) {
    int[] arr  = new int[7];
    for(int i=0; i < num.length; i++) {
        arr[num[i]]++;
    }

    for(int i=0; i < arr.length; i++) {
        if(arr[i] > 0) {
            System.out.println(i +" -> " + arr[i]);
            System.out.println("git working");
        }
    }
}


    public static void main(String[] args) {
        int[] num = {1,2,3,2,3,4,3,4,3,2,3};
        hashing(num);
    }
}
