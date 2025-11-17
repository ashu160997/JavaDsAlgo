import java.util.*;

import java.util.ArrayList;
import java.util.List;

class Firstclass {

    public static void merge(int arr[],int idx1,int mid,int idx2)
    {
        int[] res=new int[idx2-idx1+1];
        int i=idx1;
        int j=mid;
        int k=0;

        while(i<=mid && j<=idx2)
        {
            if(arr[i]<arr[j])
            {
                res[k++]=arr[i];
                i++;
            }
            else
            {
                res[k++]=arr[j];
                j++;
            }
        }
        while(i<=mid)
        {
            res[k++]=arr[i++];
        }
        while(i<=idx2)
        {
            res[k++]=arr[j++];
        }

        for(int l=0;l<res.length;l++)
        {
            arr[idx1+l]=res[l];
        }


    }

    public static void mergesort(int arr[],int i,int j)
    {
        if(i>=j)
        {
            return;
        }
        int mid=i+(j-i)/2;
        mergesort(arr, i, mid);
        mergesort(arr, mid+1, j);
        merge(arr,i,mid,j);

    }

    public static void saveBoard(List<List<String>> arr_List, char[][] board) {
        String res = "";
        List<String> l1;

        for (int i = 0; i < board.length; i++) {
            res = "";
            for (int j = 0; j < board.length; j++) {
                res = res + board[i][j];
            }
            l1.add(res);
        }
        arr_List.add(l1);
    }

    public static boolean IsSafe(char[][] board, int row, int col) {
        // horizontal check
        for (int i = 0; i < board.length; i++) {
            if (board[row][i] == 'Q') {
                return false;
            }
        }
        // vertical check
        for (int i = 0; i < board.length; i++) {
            if (board[i][row] == 'Q') {
                return false;
            }
        }
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        for (int i = row, j = col; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        for (int i = row, j = col; i < board.length && j >= 0; i++, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        for (int i = row, j = col; i < board.length && j < board.length; i++, j++) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        return true;

    }

    public static void helper_fn(List<List<String>> arr_List, char[][] board, int col) {
        if (col == board.length) {
            saveBoard(arr_List, board);
        }

        for (int i = 0; i < board.length; i++) {
            System.out.println("checking for row " + i + " column " + col);
            if (IsSafe(board, i, col)) {
                System.out.println("row " + i + " column " + col + " is safe");
                board[i][col] = 'Q';
                helper_fn(arr_List, board, col + 1);
                board[i][col] = '.';
            }
        }
    }

    public static List<List<String>> Nqueen(int n) {
        List<List<String>> all_List = new ArrayList<>();
        char[][] board = new char[n][n];
        helper_fn(all_List, board, 0);

        return all_List;

    }

    public static int callguests(int n) {
        if (n <= 1) {
            return 1;
        }

        // single
        int call_single = callguests(n - 1);

        // pair
        int call_doubl = (n - 1) * callguests(n - 2);

        return call_single + call_doubl;
    }

    public static int numberOftiles(int n, int m) {
        if (n == m) {
            return 2;
        }
        if (n < m) {
            return 1;
        }

        return numberOftiles(n - m, m) + numberOftiles(n - 1, m);
    }

    public static int countPath(int i, int j, int m, int n) {
        if (i == m || j == n) {
            return 0;
        }
        if (i == m - 1 && j == n - 1) {
            return 1;
        }

        return countPath(i + 1, j, m, n) + countPath(i, j + 1, m, n);

    }

    public static void permutation_str(String str, String perm) {
        if (str.length() == 0) {
            System.out.println(perm);
            return;
        }

        for (int i = 0; i < str.length(); i++) {
            char curr = str.charAt(i);
            String str1 = str.substring(0, i) + str.substring(i + 1);
            permutation_str(str1, perm + curr);
        }

    }

    public static void substring_of_str(String str, int index, String res) {
        if (index == str.length()) {
            System.out.println(res);
            return;
        }
        char curr = str.charAt(index);
        substring_of_str(str, index + 1, res + curr);
        substring_of_str(str, index + 1, res);
    }

    public static void printReverse(String str, int index) {
        if (index == 0) {
            System.out.println(str.charAt(index));
            return;
        }
        System.out.print(str.charAt(index));
        printReverse(str, index - 1);

    }

    public static void removeDuplicate(String str) {
        int n = str.length();
        String res = "";

        boolean arr[] = new boolean[26];

        for (int i = 0; i < 26; i++)
            arr[i] = false;

        for (int i = 0; i < n; i++) {
            if (arr[str.charAt(i) - 'a'] == false) {
                arr[str.charAt(i) - 'a'] = true;
                res = res + str.charAt(i);
            }
        }

        System.out.println(res);

    }

    public static void towerOfHanoi(int n, String src, String helper, String dest) {
        if (n == 1) {
            System.out.println("Transfering disk " + n + " from " + src + " to " + dest);
            return;
        }

        towerOfHanoi(n - 1, src, dest, helper);
        System.out.println("Transfering disk " + n + " from " + src + " to " + dest);
        towerOfHanoi(n - 1, helper, src, dest);

    }

    public static void bubbleSort(int arr[]) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int k = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = k;
                }
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void selectionSort(int arr[]) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int k = i;
            for (int j = i; j < n; j++) {
                if (arr[j] < arr[k]) {
                    k = j;
                }
            }
            int res = arr[k];
            arr[k] = arr[i];
            arr[i] = res;
        }
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void insertionSort(int arr[]) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int curr = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > curr) {
                j--;
            }

        }
    }

    public static int getBit(int n, int k) {
        int a = 1;
        a = a << (k - 1);

        a = a & n;

        if (a == 0) {
            return 0;
        } else
            return 1;

    }

    public static int setBit(int n, int k) {
        int a = 1;
        a = a << (k - 1);

        a = a | n;

        return a;

    }

    public static int setBit1(int n, int k) {
        int a = 1;
        a = a << (k - 1);

        a = ~(a);
        a = a & n;

        return a;

    }

    public static void main(String args[]) {
        // Scanner sc = new Scanner(System.in);

        // if (a % 2 == 0) {
        // System.out.println("This is a even number");
        // } else {
        // System.out.println("This is a odd number");
        // }

        // for(int i=0;i<10;i++)
        // {
        // System.out.println(i);
        // }

        int n = 4;
        int m = 4;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if ((i == 0) || (i == n - 1) || (j == 0) || (j == m - 1)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }

            }
            System.out.println();
        }

        // *
        // **
        // ***
        // ****
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = n; i >= 1; i--) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = 0; i < 0; i++) {
            System.out.println("hello world");
        }

        // int[][] marks = new int[3][3];

        // for (int i = 0; i < 3; i++) {
        // for (int j = 0; j < 3; j++) {
        // marks[i][j] = sc.nextInt();
        // }
        // }
        // for (int i = 0; i < 3; i++) {
        // for (int j = 0; j < 3; j++) {
        // System.out.print(marks[i][j]);
        // System.out.print(" ");
        // }
        // System.out.println();
        // }
        // System.out.println(getBit(5, 3));

        // int arr[]={2,334,11,4,9,90};
        // bubbleSort(arr);

        int arr[] = { 2, 334, 11, 4, 9, 90 };
        selectionSort(arr);

        towerOfHanoi(3, "S", "H", "D");

        printReverse("neha", 3);
        removeDuplicate("aashutosh");

        substring_of_str("ashutosh", 0, "");

        System.out.println("printing permutation of gullu");
        permutation_str("aditee", "");

        System.out.println(countPath(0, 0, 3, 3));

        System.out.println(numberOftiles(8, 3));

        System.out.println("call guest problem");
        System.out.println(callguests(6));

        List<List<String>> arr1 = Nqueen(4);
        System.out.println("total number of list is " + arr1.size());
        for (int i = 0; i < arr1.size(); i++) {
            for (int j = 0; j < arr1.get(i).size(); j++) {
                System.out.println(arr1.get(i).get(j));
            }
        }

        int arr_s[]={2,87,3,4,2,3,45,987};
        mergesort(arr_s, 0, arr.length-1);
    }
}