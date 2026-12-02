package f5;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0995r {
    LEAN_BACK("SystemUiMode.leanBack"),
    IMMERSIVE("SystemUiMode.immersive"),
    IMMERSIVE_STICKY("SystemUiMode.immersiveSticky"),
    EDGE_TO_EDGE("SystemUiMode.edgeToEdge");

    private String encodedName;

    EnumC0995r(String str) {
        this.encodedName = str;
    }

    public static EnumC0995r a(String str) {
        for (EnumC0995r enumC0995r : values()) {
            if (enumC0995r.encodedName.equals(str)) {
                return enumC0995r;
            }
        }
        throw new NoSuchFieldException(AbstractC0025m0.C("No such SystemUiMode: ", str));
    }
}
