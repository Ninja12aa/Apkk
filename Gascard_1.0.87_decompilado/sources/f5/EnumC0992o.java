package f5;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0992o {
    PORTRAIT_UP("DeviceOrientation.portraitUp"),
    PORTRAIT_DOWN("DeviceOrientation.portraitDown"),
    LANDSCAPE_LEFT("DeviceOrientation.landscapeLeft"),
    LANDSCAPE_RIGHT("DeviceOrientation.landscapeRight");

    private String encodedName;

    EnumC0992o(String str) {
        this.encodedName = str;
    }

    public static EnumC0992o a(String str) {
        for (EnumC0992o enumC0992o : values()) {
            if (enumC0992o.encodedName.equals(str)) {
                return enumC0992o;
            }
        }
        throw new NoSuchFieldException(AbstractC0025m0.C("No such DeviceOrientation: ", str));
    }
}
