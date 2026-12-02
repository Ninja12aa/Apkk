package N0;

import e3.AbstractC0924c;
import e3.j;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {
    private static final /* synthetic */ e[] $VALUES;
    public static final e AES256_GCM;
    private final String mAeadKeyTemplateName = "AES256_GCM";

    static {
        e eVar = new e();
        AES256_GCM = eVar;
        $VALUES = new e[]{eVar};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }

    public final j a() {
        return AbstractC0924c.a(this.mAeadKeyTemplateName);
    }
}
