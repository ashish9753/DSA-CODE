class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> q = new PriorityQueue<>(Collections.reverseOrder());

        for(int i: stones){
            q.add(i);
        }

        while(q.size() > 1){
            int x = q.poll();
            int y = q.poll();

            int temp = x-y;

            if(temp > 0){
                q.add(temp);
            }
        }

        if(q.isEmpty()) return 0;
        return q.poll();
    }
}