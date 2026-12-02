package U1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: U1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0615e {
    NONE(null),
    ONLY_ME("only_me"),
    FRIENDS("friends"),
    EVERYONE("everyone");

    private final String nativeProtocolAudience;

    EnumC0615e(String str) {
        this.nativeProtocolAudience = str;
    }

    public final String a() {
        return this.nativeProtocolAudience;
    }
}
