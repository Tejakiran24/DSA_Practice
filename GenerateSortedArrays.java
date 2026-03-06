public class GenerateSortedArrays {

    static void generate(int[] A, int[] B, int i, int j,
                         int[] result, int len, boolean pickFromA) {

        if (!pickFromA) {
            for (int k = 0; k < len; k++) {
                System.out.print(result[k] + " ");
            }
            System.out.println();
        }
        

        if (pickFromA) {
            for (int x = i; x < A.length; x++) {
                if (len == 0 || A[x] > result[len - 1]) {
                    result[len] = A[x];
                    generate(A, B, x + 1, j, result, len + 1, false);
                }
            }
        } else {
            for (int y = j; y < B.length; y++) {
                if (B[y] > result[len - 1]) {
                    result[len] = B[y];
                    generate(A, B, i, y + 1, result, len + 1, true);
                }
            }
        }
    }

    public static void main(String[] args) {

        int[] A = {10, 15, 25};
        int[] B = {1, 5, 20, 30};

        int[] result = new int[A.length + B.length];

        generate(A, B, 0, 0, result, 0, true);
    }
}
