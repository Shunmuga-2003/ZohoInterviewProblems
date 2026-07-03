package Zoho;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MeetingRoomProblem {
    public static void main(String[] args) {
        List<List<Integer>> list = List.of(
                new ArrayList<>(List.of(9, 10, 5)),
                new ArrayList<>(List.of(9, 12, 3)),
                new ArrayList<>(List.of(11, 13, 4))
        );
        int[][] array = list.stream()
                .map(inner -> inner.stream().mapToInt(Integer::intValue).toArray())
                .toArray(int[][]::new);
        System.out.println(Arrays.deepToString(array));
        System.out.println(meetingDesign(array));
    }

    public static int meetingDesign(int[][] array) {
        int noOfRooms = 1;
        List<Meeting> meetingList = new ArrayList<>();
        for (int[] arr : array) {
            int start = arr[0];
            int end = arr[1];
            meetingList.add(new Meeting(start, end));
        }
        meetingList.sort((a, b) -> a.startTime - b.startTime);
        int previousEndTime = meetingList.get(0).endTime;
        for (int i = 1; i < meetingList.size(); i++) {
            if (meetingList.get(i).startTime < previousEndTime) {
                noOfRooms++;
            } else {
                previousEndTime = meetingList.get(i).endTime; // update only on reuse
            }
        }
        return noOfRooms;
    }
}

class Meeting {
    int startTime;
    int endTime;

    public Meeting(int startTime, int endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }
}