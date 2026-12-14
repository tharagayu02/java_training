public class Even {
    public static void main(String args[]){
        int nums[]={12,435,26,6,5234,4,18};
        int count=0;
        for(int i:nums){
            int digicount=0;
            while(i>0){
                digicount++;
                i/=10;
            }
            if(digicount%2==0){
                count++;
            }
        }
        System.out.println(count);
    }
}
