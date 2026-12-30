import java.util.*;
import java.io.*;

public class Main {
    static int N,M;
    static int[] array;
    static int max = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());

        M = Integer.parseInt(st.nextToken());

        array = new int[N];

        st = new StringTokenizer(br.readLine());

        for(int i=0; i<N; i++)
        {
            array[i] = Integer.parseInt(st.nextToken());

            max = Math.max(max, array[i]);
        }

        Arrays.sort(array);

        int left =0;
        int right = max;
        int mid =0;

        while(left < right)
        {
            mid = (left + right)/2;

            if(tree(mid) < M)
            {
                right = mid;
            }
            else
            {
                left = mid+1;
            }
        }

        bw.write(Integer.toString(right-1));
        bw.flush();
        bw.close();
    }

    static long tree(int n)
    {
        int left = 0;
        int right = N;

        int mid =0;

        while(left < right)
        {
            mid = (left+right)/2;

            if(array[mid] > n)
            {
                right = mid;
            }
            else
            {
                left = mid+1;
            }
        }
        long temp =0;

        for(int i=right; i<N; i++)
        {
            temp += array[i]-n;
        }

        return temp;
    }
}
