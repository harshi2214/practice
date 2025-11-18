public class binarysearch{
    public static void main(String[] args) {
        int a[]={2,4,6,8,9};
        int res = binarySearch(a,8);
        System.out.println(res);
    }
    public static binarySearc(int a[] , int key){
        int low=0; high =a.length-1;int mid=-1;
        while(low<=high){
            mid =(low+high)/2;
            if(a[mid]==key){
                return mid;
            }
        else if(key<a[mid]){
            high=mid-1;
        }
        else low=mid+1;
        }
    }
    return mid;
}