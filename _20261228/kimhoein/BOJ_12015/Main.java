import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st; // = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(br.readLine());

        //st = new StringTokenizer(br.readLine());

        int[] array = new int[N];

        st = new StringTokenizer(br.readLine());

        int size = 0;

        for(int i=0; i < N; i++)
        {
            int n = Integer.parseInt(st.nextToken());
            if(size == 0 || array[size-1] < n)
            {
                array[size++] = n;
            }
            else
            {

                int left = 0;
                int right = size;

                while(left < right)
                {
                    //System.out.println(left + " " + right);
                    int mid = (left + right) / 2;
                    if(n <= array[mid])
                    {
                        right = mid;
                    }
                    else
                    {
                        left = mid+1;
                    }
                }

                array[right] = n;
            }
        }

        bw.write(Integer.toString(size));
        bw.flush();
        bw.close();
    }
}
