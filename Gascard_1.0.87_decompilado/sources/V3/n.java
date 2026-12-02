package V3;

import a4.C0673b;
import a4.C0675d;
import a4.EnumC0674c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n extends S3.D {

    /* renamed from: b, reason: collision with root package name */
    public static final l f4621b = new l(0, new n(S3.C.LAZILY_PARSED_NUMBER));

    /* renamed from: a, reason: collision with root package name */
    public final S3.C f4622a;

    public n(S3.C c6) {
        this.f4622a = c6;
    }

    @Override // S3.D
    public final Object a(C0673b c0673b) {
        EnumC0674c R3 = c0673b.R();
        int i6 = m.f4620a[R3.ordinal()];
        if (i6 != 1) {
            if (i6 != 2 && i6 != 3) {
                throw new RuntimeException("Expecting number, got: " + R3 + "; at path " + c0673b.o());
            }
            return this.f4622a.a(c0673b);
        }
        c0673b.N();
        return null;
    }

    @Override // S3.D
    public final void b(C0675d c0675d, Object obj) {
        c0675d.N((Number) obj);
    }
}
