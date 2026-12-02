package j$.util.stream;

import java.util.function.LongBinaryOperator;

/* renamed from: j$.util.stream.p0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1297p0 implements LongBinaryOperator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11246a;

    @Override // java.util.function.LongBinaryOperator
    public final long applyAsLong(long j, long j6) {
        switch (this.f11246a) {
            case 0:
                return Math.min(j, j6);
            case 1:
                return Math.max(j, j6);
            default:
                return j + j6;
        }
    }
}
