class Solution {
    public int countSeniors(String[] details) {

        int count = 0;
        
        for(String str : details){
            String str1 = str.substring(11, 13);
            
            int age = 0;

            age = (age * 10) + (str1.charAt(0) - '0');
            age = (age * 10) + (str1.charAt(1) - '0');

            if(age> 60) count++;
        }

        return count;
    }
}