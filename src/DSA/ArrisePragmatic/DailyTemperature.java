package DSA.ArrisePragmatic;

import java.util.Scanner;
import java.util.Stack;

public class DailyTemperature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] result = dailyTemperature(arr);

        for(int i=0;i<n;i++){
            System.out.print(result[i] + " ");
        }
    }

    public static int[] dailyTemperature(int[] temprature) {
        int n = temprature.length;

        int[] res = new int[n];

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && temprature[i] > temprature[stack.peek()]) {
                int prevIndex = stack.pop();
                res[prevIndex] = i - prevIndex;
            }
            stack.push(i);
        }
        return res;
    }
}
