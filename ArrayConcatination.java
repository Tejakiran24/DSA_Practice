public class ArrayConcatination {
    public static void main(String[] args)
    {
        String arr1[]={"Teja","kumar"};
        String arr2[]={"kiran"};
        String[] arr3=new String[arr1.length+arr2.length];
        for(int i=0;i<arr1.length;i++)
        {
            arr3[i]=arr1[i];
        }
        for (int i=0;i<arr2.length;i++)
        {
            arr3[arr1.length+i]=arr2[i];
        }
        
    
    }
}
