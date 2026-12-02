package U1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public enum J {
    FACEBOOK("facebook"),
    INSTAGRAM("instagram");

    public static final I Companion = new Object();
    private final String targetApp;

    J(String str) {
        this.targetApp = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.targetApp;
    }
}
