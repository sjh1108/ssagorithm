import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N;

        N = Integer.parseInt(st.nextToken());

        int[] array = new int[N];

        st = new StringTokenizer(br.readLine());

        for(int i=0; i<N; i++)
        {
            int n = Integer.parseInt(st.nextToken());
            array[i] = n;
        }

        Arrays.sort(array);

        int temp = Integer.MAX_VALUE;
        int a = 0;
        int b = 0;
        int start = 0;
        int end = N-1;

        while(start < end)
        {
            //System.out.println(array[start] + " " + array[end] + " " + start + " " + end);

            if(temp > Math.abs(array[start] + array[end]))
            {
                temp = Math.abs(array[start] + array[end]);
                a = array[start];
                b = array[end];
            }

            if(array[start] + array[end] > 0)
            {
                end--;
            }
            else
            {
                start++;
            }
        }

        bw.write(Integer.toString(a) + " " + Integer.toString(b));
        bw.flush();
        bw.close();

    }

}
