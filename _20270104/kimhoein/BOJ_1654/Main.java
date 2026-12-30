import java.util.*;
import java.io.*;

public class Main {
    static int N,M;
    static long[] array;
    static long max = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());

        M = Integer.parseInt(st.nextToken());

        array = new long[N];

        for(int i=0; i<N; i++)
        {
            array[i] = Long.parseLong(br.readLine());

            max = Math.max(max, array[i]);
        }

        long left =1;
        long right = max+1;
        long mid = 0;

        //System.out.println(left + " " + right);

        while(left < right)
        {
            mid = (left+right)/2;
            //System.out.println("mid : " + mid);
            if(M > lan_count(mid))
            {
                right = mid;
            }
            else
            {
                left = mid+1;
            }
        }

        bw.write(Long.toString(right-1));
        bw.flush();
        bw.close();
    }

    static long lan_count(long mid)
    {
        int count=0;

        for(int i=0; i<N; i++)
        {
            count += array[i]/mid;
        }
        return count;
    }
}
