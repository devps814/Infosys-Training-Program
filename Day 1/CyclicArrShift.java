import java.util.*;
class CyclicArrShift{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("arr elements :" );
        int[] arr = new int[n];
        for (int i = 0; i < n ; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("start element :" );
        int start = sc.nextInt();
        System.out.println("direction :" );
        String dir = sc.next();
        int temp = 0;
        int sum = 0;
        int[] res = newArray(arr, start, dir);
        for (int i = 0; i < res.length ; i++){
            temp = temp ^ res[i];
            sum += temp;
        }
        System.out.println(sum);

    }
    public static int[] newArray(int[] arr , int start , String dir){
        int n = arr.length;
        int[] res = new int[n];
        for (int i = 0; i < n ; i++){
            if (dir.equals("right")){
                res[i] = arr[(start + i) % n ];
            }
            else{
                res[i] = arr[(start -i + n)% n];
            }
        }
        return res;
    }
}
