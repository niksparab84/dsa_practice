package org.nikhil.examples.string_problems;

/**
 * Furthest Point From Origin
 * You are given a string moves of length n consisting only of characters 'L', 'R', and '_'. The string represents your movement on a number line starting from the origin 0.
 * In the ith move, you can choose one of the following directions:
 * move to the left if moves[i] = 'L' or moves[i] = '_'
 * move to the right if moves[i] = 'R' or moves[i] = '_'
 * Return the distance from the origin of the furthest point you can get to after n moves.
 * Example 1: Input: String moves = "L_RL__R";
 * Output: 3
 * Explanation: The furthest point we can reach from the origin 0 is point -3 through the following sequence of moves "LLRLLLR".
 * Example 2: Input: String moves = "_R__LL_";
 * Output: 5
 * Explanation: The furthest point we can reach from the origin 0 is point -5 through the following sequence of moves "LRLLLLL".
 * Example 3: Input: String moves = "_______";
 * Output: 7
 * Explanation: The furthest point we can reach from the origin 0 is point 7 through the following sequence of moves "RRRRRRR".
 */

public class FurthestPointFromOrigin {

    public static int furthestDistanceFromOrigin(String moves) {
        int leftMoves = 0;
        int rightMoves = 0;
        int underscoreMoves = 0;

        for (char move : moves.toCharArray()) {
            if (move == 'L') {
                leftMoves++;
            } else if (move == 'R') {
                rightMoves++;
            } else if (move == '_') {
                underscoreMoves++;
            }
        }

        // The furthest distance from the origin is the sum of left moves, right moves, and underscore moves
        return Math.abs(leftMoves - rightMoves) + underscoreMoves;
    }

    public static void main(String[] args) {
        System.out.println(furthestDistanceFromOrigin("L_RL__R")); // Output: 3
        System.out.println(furthestDistanceFromOrigin("_R__LL_")); // Output: 5
        System.out.println(furthestDistanceFromOrigin("_______")); // Output: 7
    }
}
