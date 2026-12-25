class Solution {
    public int mostBooked(int n, int[][] meetings) {
        Arrays.sort(meetings,(a,b)->a[0] - b[0]);
        int[] count = new int[n];
        long[] endTimeOfRooms = new long[n];

        for(int i = 0; i<meetings.length; i++){
            int startTimeOfMeeting = meetings[i][0];
            int endTimeOfMeeting = meetings[i][1];

            int minEndTimeRoomIdx = 0;
            boolean isRoomAllocated = false;
            for(int rooms = 0; rooms<n; rooms++){
                if(startTimeOfMeeting >= endTimeOfRooms[rooms]){
                    endTimeOfRooms[rooms] = endTimeOfMeeting;
                    count[rooms]++;
                    isRoomAllocated = true;
                    break;
                }
                if(endTimeOfRooms[rooms] < endTimeOfRooms[minEndTimeRoomIdx]){
                    minEndTimeRoomIdx = rooms;
                }
            }
                if(!isRoomAllocated){
                    endTimeOfRooms[minEndTimeRoomIdx] = endTimeOfRooms[minEndTimeRoomIdx] + endTimeOfMeeting - startTimeOfMeeting;
                    count[minEndTimeRoomIdx]++;
                }
            }
            int maxRoomCountIdx = 0;
            for(int i = 0 ; i<n; i++){
                if(count[i] > count[maxRoomCountIdx]){
                    maxRoomCountIdx = i;
                }
            }
            return maxRoomCountIdx;
        }
    }
