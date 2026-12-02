package f5;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0994q {
    CLICK("SystemSoundType.click"),
    TICK("SystemSoundType.tick"),
    ALERT("SystemSoundType.alert");

    private final String encodedName;

    EnumC0994q(String str) {
        this.encodedName = str;
    }

    public static EnumC0994q a(String str) {
        for (EnumC0994q enumC0994q : values()) {
            if (enumC0994q.encodedName.equals(str)) {
                return enumC0994q;
            }
        }
        throw new NoSuchFieldException(AbstractC0025m0.C("No such SoundType: ", str));
    }
}
