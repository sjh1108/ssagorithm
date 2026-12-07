import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N, S;

        N = Integer.parseInt(st.nextToken());
        S = Integer.parseInt(st.nextToken());

        int[] array = new int[N];

        st = new StringTokenizer(br.readLine());

        int start_index = 0, end_index = 0, length = Integer.MAX_VALUE;
        int temp = 0;

        for (int i = 0; i < N; i++) {
            array[i] = Integer.parseInt(st.nextToken());

            temp += array[i];
            end_index = i;

            while (temp >= S) {
                if (length > end_index - start_index) {
                    length = end_index - start_index;
                }

                temp -= array[start_index];
                start_index++;
            }
        }

        if (length == Integer.MAX_VALUE) bw.write("0");
        else bw.write(Integer.toString(length + 1));

        bw.flush();
        bw.close();
    }
}
