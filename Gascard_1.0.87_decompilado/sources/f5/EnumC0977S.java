package f5;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.S, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0977S {
    TEXT("TextInputType.text"),
    DATETIME("TextInputType.datetime"),
    NAME("TextInputType.name"),
    POSTAL_ADDRESS("TextInputType.address"),
    NUMBER("TextInputType.number"),
    PHONE("TextInputType.phone"),
    MULTILINE("TextInputType.multiline"),
    EMAIL_ADDRESS("TextInputType.emailAddress"),
    URL("TextInputType.url"),
    VISIBLE_PASSWORD("TextInputType.visiblePassword"),
    NONE("TextInputType.none"),
    WEB_SEARCH("TextInputType.webSearch"),
    TWITTER("TextInputType.twitter");

    private final String encodedName;

    EnumC0977S(String str) {
        this.encodedName = str;
    }

    public static EnumC0977S a(String str) {
        for (EnumC0977S enumC0977S : values()) {
            if (enumC0977S.encodedName.equals(str)) {
                return enumC0977S;
            }
        }
        throw new NoSuchFieldException(AbstractC0025m0.C("No such TextInputType: ", str));
    }
}
