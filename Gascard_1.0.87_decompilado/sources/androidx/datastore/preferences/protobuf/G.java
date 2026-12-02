package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G {
    public static C a(long j, Object obj) {
        int i6;
        C c6 = (C) p0.f5955c.h(j, obj);
        if (!((AbstractC0679b) c6).f5879H) {
            a0 a0Var = (a0) c6;
            int i7 = a0Var.f5878M;
            if (i7 == 0) {
                i6 = 10;
            } else {
                i6 = i7 * 2;
            }
            a0 f2 = a0Var.f(i6);
            p0.o(j, obj, f2);
            return f2;
        }
        return c6;
    }
}
