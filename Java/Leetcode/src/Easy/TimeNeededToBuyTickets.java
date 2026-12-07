package Easy;

public class TimeNeededToBuyTickets {

    public int timeRequiredToBuy(int[] tickets, int k) {

        int target = tickets[k];
        int count = 0;

        for (int i = 0; i < tickets.length; i++) {
            // k 앞(k 포함)은 매 바퀴 k보다 먼저 사므로 최대 target장.
            // k 뒤는 마지막 바퀴에서 k가 끝나 차례가 오지 않으므로 최대 target - 1장.
            int limit = (i <= k)? target: target - 1;
            count += Math.min(tickets[i], limit);
        }

        return count;
    }

    public static void main(String[] args) {

        TimeNeededToBuyTickets solution = new TimeNeededToBuyTickets();

        System.out.println(solution.timeRequiredToBuy(new int[]{2, 3, 2}, 2));
        System.out.println(solution.timeRequiredToBuy(new int[]{5, 1, 1, 1}, 0));
    }

}
