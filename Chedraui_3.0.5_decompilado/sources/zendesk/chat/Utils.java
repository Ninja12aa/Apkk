package zendesk.chat;

import java.util.Random;

/* loaded from: classes3.dex */
final class Utils {
    private static final Random random = new Random();

    private Utils() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String randomId() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 22; i++) {
            int nextInt = random.nextInt(36);
            if (nextInt < 10) {
                sb.append(nextInt);
            } else {
                sb.append((char) ((nextInt - 10) + 97));
            }
        }
        return sb.toString();
    }
}
