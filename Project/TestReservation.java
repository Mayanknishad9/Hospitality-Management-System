package Project;

// Date rule checks, no database needed: java -cp out Project.TestReservation
public class TestReservation {
    public static void main(String[] args) {
        check(Reservation.parseDate(" 2028-02-29 ").toString().equals("2028-02-29"), "leap day, trimmed");
        rejects(() -> Reservation.parseDate("2026-02-31"), "impossible date");
        rejects(() -> Reservation.parseDate("31-12-2026"), "wrong format");

        Reservation.checkStay(Reservation.parseDate("2026-12-31"), Reservation.parseDate("2027-01-01"));
        rejects(() -> Reservation.checkStay(Reservation.parseDate("2026-05-10"), Reservation.parseDate("2026-05-10")), "zero nights");
        rejects(() -> Reservation.checkStay(Reservation.parseDate("2026-05-10"), Reservation.parseDate("2026-05-09")), "check-out before check-in");

        System.out.println("All reservation date checks passed.");
    }

    private static void check(boolean ok, String name) {
        if (!ok) throw new AssertionError(name);
    }

    private static void rejects(Runnable action, String name) {
        try {
            action.run();
        } catch (RuntimeException expected) {
            return;
        }
        throw new AssertionError("not rejected: " + name);
    }
}
