package platform;


class Solution {
    public String reverseVowels(String s) {
        char arr[] = s.toCharArray();
        int left =0;
        int right = arr.length -1;
        while(left<right){
            if("aeiouAEIOU".indexOf(arr[left])==-1){
                left++;
            }
            else if("aeiouAEIOU".indexOf(arr[right])==-1){
                right--;
            }
            else{
                char temp =arr[left];
                arr[left]=arr[right];
                arr[right]=temp;

                left++;
                right--;
            }
        }

        return new String(arr);
    }
}


public class Reverse_vowels_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Solution sc =new Solution();
		String re= sc.reverseVowels("yasin");
		System.out.println(re);
	}

}
