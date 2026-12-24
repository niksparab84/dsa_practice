package org.nikhil.examples.sliding_window;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/meeting-rooms-ii
 */
public class MeetingRoomSlotBooking {

    public int minMeetingRooms(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);

        int rooms = 0;
        int end = 0;
        for (int start : starts) {
            if (start < ends[end]) {
                rooms++;   // every room is busy, open a new one
            } else {
                end++;     // a meeting has finished, reuse its room
            }
        }
        return rooms;
    }
}
