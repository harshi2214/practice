public class searchRight {
    public static int searchRightBound(int[]a,int key){
        int low=0,high=a.length-1,index=-1;
        while(low<=high){
            int mid = (low+high)/2;
            if(a[mid]==key){
                index=mid;
                low=mid+1;
            }
            else if(key<a[mid]){
                high=mid-1;
            }
            else{
                low=mid+1;z
            }
        }
        return index;
    }
    
}
