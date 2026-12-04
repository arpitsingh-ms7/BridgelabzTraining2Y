public class RoundRobinScheduling {
    static class Process {
        int pid, burst, remaining, priority, completion; Process next;
        Process(int p, int b, int pr) { pid = p; burst = b; remaining = b; priority = pr; }
        public String toString() { return "P" + pid + "(rem=" + remaining + ", prio=" + priority + ")"; }
    }

    private Process head, tail; private int size;

    public void addProcess(int pid, int burst, int priority) { // at the end
        Process p = new Process(pid, burst, priority);
        if (head == null) { head = tail = p; p.next = p; }
        else { tail.next = p; p.next = head; tail = p; }
        size++;
    }

    public boolean remove(int pid) {
        if (head == null) return false;
        Process prev = tail, cur = head;
        for (int i = 0; i < size; i++) {
            if (cur.pid == pid) {
                if (size == 1) head = tail = null;
                else { prev.next = cur.next; if (cur == head) head = cur.next; if (cur == tail) tail = prev; }
                size--; return true;
            }
            prev = cur; cur = cur.next;
        }
        return false;
    }

    private void displayQueue() {
        if (head == null) { System.out.println("  Queue: (empty)"); return; }
        StringBuilder sb = new StringBuilder("  Queue: ");
        Process t = head;
        do { sb.append(t).append(" -> "); t = t.next; } while (t != head);
        System.out.println(sb.append("(back to head)"));
    }

    // All processes assumed to arrive at time 0.
    public void simulate(int quantum) {
        int n = size, time = 0, round = 1;
        double totalWait = 0, totalTat = 0;
        Process cur = head;
        System.out.println("Time quantum = " + quantum);
        while (size > 0) {
            int inRound = size;
            for (int i = 0; i < inRound && size > 0; i++) {
                Process p = cur, nxt = cur.next;
                int run = Math.min(quantum, p.remaining);
                time += run; p.remaining -= run;
                System.out.println("  t=" + time + ": ran P" + p.pid + " for " + run);
                if (p.remaining == 0) {
                    p.completion = time;
                    int tat = time, wait = tat - p.burst;
                    totalTat += tat; totalWait += wait;
                    System.out.println("  P" + p.pid + " finished: TAT=" + tat + ", Waiting=" + wait);
                    remove(p.pid);
                }
                cur = nxt;
            }
            System.out.println("After round " + round++ + ":"); displayQueue();
        }
        System.out.printf("Average Waiting Time    = %.2f%n", totalWait / n);
        System.out.printf("Average Turn-Around Time = %.2f%n", totalTat / n);
    }

    public static void main(String[] args) {
        RoundRobinScheduling rr = new RoundRobinScheduling();
        rr.addProcess(1, 10, 2);
        rr.addProcess(2, 5, 1);
        rr.addProcess(3, 8, 3);
        rr.simulate(3);
    }
}
