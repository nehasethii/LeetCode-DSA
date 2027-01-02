class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secLargest = -1;
        for(char ch : s.toCharArray()){
            if(ch >= '0' && ch <= '9'){
                int num = ch - '0';
                if(largest == -1){
                    largest = num;
                }
                else{
                    if(num > largest){
                        secLargest = largest;
                        largest = num;
                    }
                    else if(num != largest && num > secLargest){
                        secLargest = num;
                    }
                }
            }
        }
        return secLargest;
    }
}