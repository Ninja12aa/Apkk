package N0;

import e3.AbstractC0924c;
import e3.j;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d {
    private static final /* synthetic */ d[] $VALUES;
    public static final d AES256_SIV;
    private final String mDeterministicAeadKeyTemplateName = "AES256_SIV";

    static {
        d dVar = new d();
        AES256_SIV = dVar;
        $VALUES = new d[]{dVar};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    public final j a() {
        return AbstractC0924c.a(this.mDeterministicAeadKeyTemplateName);
    }
}
