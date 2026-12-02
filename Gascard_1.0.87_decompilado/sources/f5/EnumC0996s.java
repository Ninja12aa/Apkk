package f5;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0996s {
    TOP_OVERLAYS("SystemUiOverlay.top"),
    BOTTOM_OVERLAYS("SystemUiOverlay.bottom");

    private String encodedName;

    EnumC0996s(String str) {
        this.encodedName = str;
    }

    public static EnumC0996s a(String str) {
        for (EnumC0996s enumC0996s : values()) {
            if (enumC0996s.encodedName.equals(str)) {
                return enumC0996s;
            }
        }
        throw new NoSuchFieldException(AbstractC0025m0.C("No such SystemUiOverlay: ", str));
    }
}
