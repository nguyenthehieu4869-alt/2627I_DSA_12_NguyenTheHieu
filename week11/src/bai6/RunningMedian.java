package bai6;

import java.util.*;

public class RunningMedian {

    static class Node implements Comparable<Node> {
        int val;
        int id;

        Node(int val, int id) {
            this.val = val;
            this.id = id;
        }

        @Override
        public int compareTo(Node other) {
            if (this.val != other.val) {
                return Integer.compare(this.val, other.val);
            }
            return Integer.compare(this.id, other.id);
        }
    }

    public static List<Double> runningMedian(List<Integer> a) {
        List<Double> medians = new ArrayList<>();
        TreeSet<Node> tree = new TreeSet<>();
        Node leftMed = null;
        Node rightMed = null;

        for (int i = 0; i < a.size(); i++) {
            Node curr = new Node(a.get(i), i);
            tree.add(curr);

            if (i == 0) {
                leftMed = curr;
                rightMed = curr;
            } else if (i % 2 == 1) {
                if (curr.compareTo(leftMed) < 0) {
                    leftMed = tree.lower(leftMed);
                } else {
                    rightMed = tree.higher(rightMed);
                }
            } else {
                if (curr.compareTo(leftMed) < 0) {
                    rightMed = leftMed;
                } else if (curr.compareTo(rightMed) > 0) {
                    leftMed = rightMed;
                } else {
                    leftMed = curr;
                    rightMed = curr;
                }
            }

            medians.add((leftMed.val + rightMed.val) / 2.0);
        }

        return medians;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        if (scan.hasNextInt()) {
            int n = scan.nextInt();
            List<Integer> a = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                a.add(scan.nextInt());
            }
            List<Double> result = runningMedian(a);
            for (double m : result) {
                System.out.printf(Locale.US, "%.1f%n", m);
            }
        }
        scan.close();
    }
}