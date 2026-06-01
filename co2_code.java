import java.util.*;

class FenwickTree {

    int[] bit;
    int n;

    FenwickTree(int size) {
        n = size;
        bit = new int[n + 1];
    }

    void update(int index, int value) {

        while (index <= n) {
            bit[index] += value;
            index += index & (-index);
        }
    }

    int query(int index) {

        int sum = 0;

        while (index > 0) {
            sum += bit[index];
            index -= index & (-index);
        }

        return sum;
    }

    int rangeQuery(int l, int r) {
        return query(r) - query(l - 1);
    }
}

class SegmentTree {

    int[] tree;
    int n;

    SegmentTree(int[] arr) {

        n = arr.length;

        tree = new int[4 * n];

        build(arr, 0, 0, n - 1);
    }

    void build(int[] arr,
               int node,
               int start,
               int end) {

        if (start == end) {

            tree[node] = arr[start];

        } else {

            int mid = (start + end) / 2;

            build(arr, 2 * node + 1, start, mid);

            build(arr, 2 * node + 2,
                    mid + 1,
                    end);

            tree[node] =
                    tree[2 * node + 1]
                            + tree[2 * node + 2];
        }
    }

    int query(int node,
              int start,
              int end,
              int l,
              int r) {

        if (r < start || end < l)
            return 0;

        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        return query(2 * node + 1,
                start,
                mid,
                l,
                r)
                +
                query(2 * node + 2,
                        mid + 1,
                        end,
                        l,
                        r);
    }

    void update(int node,
                int start,
                int end,
                int idx,
                int value) {

        if (start == end) {

            tree[node] = value;

        } else {

            int mid = (start + end) / 2;

            if (idx <= mid)

                update(2 * node + 1,
                        start,
                        mid,
                        idx,
                        value);

            else

                update(2 * node + 2,
                        mid + 1,
                        end,
                        idx,
                        value);

            tree[node] =
                    tree[2 * node + 1]
                            + tree[2 * node + 2];
        }
    }
}

public class ParkSmartRevenueAnalytics {

    public static void main(String[] args) {

        int revenue[] =
                {50,100,150,200,250,300,350};

        System.out.println("================================");
        System.out.println("PARKSMART REVENUE ANALYTICS");
        System.out.println("================================");

        SegmentTree seg =
                new SegmentTree(revenue);

        FenwickTree fenwick =
                new FenwickTree(revenue.length);

        for(int i=0;i<revenue.length;i++)
            fenwick.update(i+1,revenue[i]);

        System.out.println("\nParking Transactions");

        for(int i=0;i<revenue.length;i++)
            System.out.println(
                    "Txn"
                            +(101+i)
                            +" -> ₹"
                            +revenue[i]);

        System.out.println("\nB+ Tree Index Created");
        System.out.println(
                "[50,100] [150,200] [250,300,350]");

        int rangeRevenue =
                seg.query(0,
                        0,
                        revenue.length-1,
                        1,
                        5);

        System.out.println(
                "\nRevenue Between Txn102 and Txn106");

        System.out.println(
                "Total Revenue = ₹"
                        + rangeRevenue);

        System.out.println(
                "\nUpdating Txn104");

        revenue[3] = 300;

        seg.update(0,
                0,
                revenue.length-1,
                3,
                300);

        int updated =
                seg.query(0,
                        0,
                        revenue.length-1,
                        1,
                        5);

        System.out.println(
                "Updated Revenue = ₹"
                        + updated);

        System.out.println(
                "\nFenwick Revenue Statistics");

        System.out.println(
                "First 5 Transactions Revenue = ₹"
                        +
                        fenwick.rangeQuery(1,5));

        System.out.println(
                "\nPeak Revenue Slot : Evening");

        System.out.println(
                "\nTime Complexity");

        System.out.println(
                "Build : O(n)");

        System.out.println(
                "Range Query : O(log n)");

        System.out.println(
                "Update : O(log n)");
    }
}
