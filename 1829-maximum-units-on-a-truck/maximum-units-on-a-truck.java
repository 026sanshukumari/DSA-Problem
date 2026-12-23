class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes, (a,b) -> b[1] - a[1]);
        int totalUnit = 0;
        for(int[] box : boxTypes){
            int nobox = box[0];
            int unitbox = box[1];
            int take = Math.min(truckSize, nobox);
            totalUnit += take * unitbox;
            truckSize -= take;
            if(truckSize == 0) break;
        }
        return totalUnit;
    }
}