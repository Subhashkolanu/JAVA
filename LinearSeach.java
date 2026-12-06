public class LinearSeach {
    public static void main(String[] args){
        int arr[] = {1,3,4,1,15,58,6,785,351};
        int found = -1;
        int key = 351;
        for(int i=0;i<arr.length;i++){
            if(arr[i] == key){
                found = i;
                break;
            }
        }
        if(found!=-1) System.out.println("Found at index : " +found);
        else System.out.println("Not found");
    }
}
