class Solution {
    public int[] asteroidCollision(int[] a) {
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < a.length; i++) {

            if (st.isEmpty()) {
                st.push(a[i]);
                continue;
            }
            if (a[i] < 0) {

                while (!st.isEmpty()) {
                    if (st.peek() < 0) {
                        st.add(a[i]);
                        break;
                    } else if (Math.abs(a[i]) > st.peek()) {
                        st.pop();
                        if(st.isEmpty()) {
                            st.push(a[i]);
                            break;
                        }
                    } else if(Math.abs(a[i]) == st.peek()) {
                        st.pop();
                        break;
                    }
                    else {
                        break;
                    }
                }
            } else {
                st.push(a[i]);
            }
        }

        int[] arr = new int[st.size()];
        int i = 0;
        for (int ele : st) {
            arr[i] = ele;
            i++;
        }
        return arr;
    }
}