package j$.util.stream;

import java.util.function.IntBinaryOperator;

/* renamed from: j$.util.stream.c0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1232c0 implements IntBinaryOperator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11129a;

    @Override // java.util.function.IntBinaryOperator
    public final int applyAsInt(int i6, int i7) {
        switch (this.f11129a) {
            case 0:
                return Math.min(i6, i7);
            case 1:
                return i6 + i7;
            default:
                return Math.max(i6, i7);
        }
    }
}
