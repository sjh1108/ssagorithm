import java.util.*;
import java.io.*;

public class Main {
    static int N,M;
    static int[] array;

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
        }

        Arrays.sort(array);

        for(int i=0; i<M; i++)
        {
            st = new StringTokenizer(br.readLine());

            int start = Integer.parseInt(st.nextToken());
            int end = Integer.parseInt(st.nextToken());

            bw.write(Integer.toString(search(start,end)) + "\n");
        }

        //bw.write(Integer.toString(bfs()));
        bw.flush();
        bw.close();
    }

    static int search(int start, int end)
    {
        int left = 0;
        int right = N;
        int mid = 0;

        int lower = 0;
        int upper = 0;

        while(left < right)
        {
            mid = (left+right)/2;

            if(array[mid] >= start)
            {
                right = mid;
            }
            else
            {
                left = mid+1;
            }
        }

        lower = left;
        left = 0;
        right = N;

        while(left<right)
        {
            mid = (left+right)/2;

            if(array[mid] > end)
            {
                right = mid;
            }
            else
            {
                left = mid+1;
            }
        }

        upper = left;
        return upper - lower;
    }
}
