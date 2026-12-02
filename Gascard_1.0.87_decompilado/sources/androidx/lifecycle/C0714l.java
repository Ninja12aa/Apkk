package androidx.lifecycle;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.lifecycle.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0714l {
    public static EnumC0716n a(EnumC0717o enumC0717o) {
        G5.i.f("state", enumC0717o);
        int i6 = AbstractC0713k.f6049a[enumC0717o.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 5) {
                    return null;
                }
                return EnumC0716n.ON_CREATE;
            }
            return EnumC0716n.ON_RESUME;
        }
        return EnumC0716n.ON_START;
    }
}
