import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());

        long[] array_ink = new long[N];
        long[] array_viscosity = new long[N];
        int[] answer = new int[N];

        st = new StringTokenizer(br.readLine());

        for(int i=0; i<N; i++)
        {
            array_ink[i] = Long.parseLong(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());

        for(int i=0; i<N; i++)
        {
            array_viscosity[i] = Long.parseLong(st.nextToken());
        }

        for(int i=0; i<N; i++)
        {
            int left = i;
            int right = N;
            int mid =0;

            while(left < right)
            {
                mid = (left+right)/2;

                if(array_ink[i] < array_viscosity[mid])
                {
                    right = mid;
                }
                else
                {
                    left = mid+1;
                }
            }

            //answer[i] = N-1-left;
            bw.write(Integer.toString(left-i-1) + " ");
        }

        //bw.write(Integer.toString(bfs()));
        bw.flush();
        bw.close();
    }
}
