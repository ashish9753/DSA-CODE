class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> result = new ArrayList<>();
        int col = 1;
        for(int i = 0; i<numRows; i++){
            List<Integer> temp = new ArrayList<>();
            for(int j = 0; j<col; j++){
                if(j == 0 || j == col-1){
                    temp.add(1);
                }
                else{
                    int val = result.get(i-1).get(j-1) + result.get(i-1).get(j);
                    temp.add(val);
                }
            }
            result.add(new ArrayList<>(temp));
            col++;
        }
        return result;
    }
}