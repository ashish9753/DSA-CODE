class Solution {
    public boolean backspaceCompare(String s, String t) {
        int deleteCount = 0;
        String s1 = "";
        int i = s.length()-1; 
        

        while(i>=0){

            if(s.charAt(i)== '#'){
                deleteCount++;
                i--;
            }
            else{
                if(deleteCount > 0){
                    while(i >= 0 && deleteCount > 0){
                        if(s.charAt(i) == '#'){
                            deleteCount++;
                            i--;
                        }
                        else{
                            deleteCount--;
                            i--;
                        }
                    }
                }
                else{
                    if(i >= 0){
                        s1 += s.charAt(i);
                        i--;
                    }
                }
                
            }

        }


        deleteCount = 0;
        String s2 = "";
        i = t.length()-1; 

        while(i>=0){

            if(t.charAt(i)== '#'){
                deleteCount++;
                i--;
            }
            else{
                if(deleteCount > 0){
                    while(i >= 0 && deleteCount > 0){
                        if(t.charAt(i) == '#'){
                            deleteCount++;
                            i--;
                        }
                        else{
                            deleteCount--;
                            i--;
                        }
                    }
                }
                else{
                    if(i >= 0){
                        s2 += t.charAt(i);
                        i--;
                    }
                }
                
            }

        }


        return s1.equals(s2);
        
    }
}