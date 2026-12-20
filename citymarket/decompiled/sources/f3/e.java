package f3;

/* loaded from: classes.dex */
public abstract class e {
    private static short a(String str) {
        if (str.equals("1db606f2-af09-4cf9-a3b5-b481519d28f6")) {
            return (short) 2;
        }
        if (str.equals("c9584656-94b6-4ccd-890f-332d11fc2c25")) {
            return (short) 3;
        }
        if (str.equals("9bdcc055-174e-4af6-96cb-a2ceef6c5f09")) {
            return (short) 5;
        }
        if (str.equals("15cf49b5-fc38-4899-91b5-395d02d79889") || str.equals("d82625fd-5892-40b0-99c9-5c8559c197fc")) {
            return (short) 4;
        }
        if (str.equals("c163e562-42c6-4158-ad83-5b21a14cf30e")) {
            return (short) 6;
        }
        if (str.equals("a7e6cce5-1171-49e9-a6a0-07f137eedc07")) {
            return (short) 9;
        }
        if (str.equals("84a12160-f59b-4ad7-a683-ea4481ac23e9")) {
            return (short) 1;
        }
        if (str.equals("2a9e9aba-d2de-4801-ae7f-5e3819222daf")) {
            return (short) 7;
        }
        if (str.equals("926a06b9-3417-4ab4-9f8c-09c2f626bb1c")) {
            return (short) 8;
        }
        return str.equals("00000000-0000-0000-0000-000000000000") ? (short) 10 : (short) 0;
    }

    public static short b(String str) {
        if (str == null || str.length() <= 37) {
            return (short) 0;
        }
        return a(str.substring(0, 36));
    }
}
