package W5;

import P5.r;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f extends i {

    /* renamed from: Q, reason: collision with root package name */
    public static final f f5009Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [W5.i, P5.r, W5.f] */
    static {
        int i6 = l.f5017c;
        int i7 = l.f5018d;
        long j = l.f5019e;
        String str = l.f5015a;
        ?? rVar = new r();
        rVar.f5011M = new d(i6, i7, j, str);
        f5009Q = rVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // P5.r
    public final String toString() {
        return "Dispatchers.Default";
    }
}
