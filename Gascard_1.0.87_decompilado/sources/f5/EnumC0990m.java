package f5;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0990m {
    LIGHT("Brightness.light"),
    DARK("Brightness.dark");

    private String encodedName;

    EnumC0990m(String str) {
        this.encodedName = str;
    }

    public static EnumC0990m a(String str) {
        for (EnumC0990m enumC0990m : values()) {
            if (enumC0990m.encodedName.equals(str)) {
                return enumC0990m;
            }
        }
        throw new NoSuchFieldException(AbstractC0025m0.C("No such Brightness: ", str));
    }
}
