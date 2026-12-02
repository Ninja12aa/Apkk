package j$.util.stream;

import java.util.function.LongFunction;

/* renamed from: j$.util.stream.r0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1306r0 implements LongFunction {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11256a;

    public /* synthetic */ C1306r0(int i6) {
        this.f11256a = i6;
    }

    @Override // java.util.function.LongFunction
    public final Object apply(long j) {
        switch (this.f11256a) {
            case 0:
                return Long.valueOf(j);
            case 1:
                return N1.q(j);
            case 2:
                return N1.z(j);
            default:
                return N1.B(j);
        }
    }
}
