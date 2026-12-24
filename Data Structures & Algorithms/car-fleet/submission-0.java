class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;

        double[][] temp = new double[n][2];
        for(int i = 0;i<n;i++){
            double arrivalTime = (double) (target - position[i])/speed[i];
            temp[i][0] = (double) position[i];
            temp[i][1] = arrivalTime;
        }

        Arrays.sort(temp, (a, b) -> Double.compare(b[0], a[0]));

        double max = temp[0][1];
        int ans = 1;

        for(int i = 1;i<n;i++){
            if(temp[i][1] <= max){
                continue;
            }
            else{
                max = temp[i][1];
                ans++;
            }
        }

        return ans;

    }
}
