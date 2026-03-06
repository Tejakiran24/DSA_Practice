public class longesttsubarr {
    public static void main(String[] args) {
        {
            int[] arr={2,3,4,5,6};
            int left=0,k=7;
            int cursum=0;
            int maxLength=0;
        for(int i=0;i<arr.length;i++)
        {
            cursum +=arr[i];
            while (cursum >k && left<=i)
            {
                cursum -= arr[left];
                left++;
            }
            maxLength = Math.max(maxLength, i-left+1);
        }
        System.out.println(maxLength);
        }
    }
}
