package f5;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.P, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0975P {
    CHARACTERS("TextCapitalization.characters"),
    WORDS("TextCapitalization.words"),
    SENTENCES("TextCapitalization.sentences"),
    NONE("TextCapitalization.none");

    private final String encodedName;

    EnumC0975P(String str) {
        this.encodedName = str;
    }

    public static EnumC0975P a(String str) {
        for (EnumC0975P enumC0975P : values()) {
            if (enumC0975P.encodedName.equals(str)) {
                return enumC0975P;
            }
        }
        throw new NoSuchFieldException(AbstractC0025m0.C("No such TextCapitalization: ", str));
    }
}
