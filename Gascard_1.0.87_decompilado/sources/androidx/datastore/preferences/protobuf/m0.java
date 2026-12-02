package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m0 extends o0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5941b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m0(Unsafe unsafe, int i6) {
        super(unsafe);
        this.f5941b = i6;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final boolean c(long j, Object obj) {
        switch (this.f5941b) {
            case 0:
                if (p0.f5959g) {
                    return p0.b(j, obj);
                }
                return p0.c(j, obj);
            default:
                if (p0.f5959g) {
                    return p0.b(j, obj);
                }
                return p0.c(j, obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final double d(long j, Object obj) {
        switch (this.f5941b) {
            case 0:
                return Double.longBitsToDouble(g(j, obj));
            default:
                return Double.longBitsToDouble(g(j, obj));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final float e(long j, Object obj) {
        switch (this.f5941b) {
            case 0:
                return Float.intBitsToFloat(f(j, obj));
            default:
                return Float.intBitsToFloat(f(j, obj));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final void j(Object obj, long j, boolean z3) {
        switch (this.f5941b) {
            case 0:
                if (p0.f5959g) {
                    p0.k(obj, j, z3 ? (byte) 1 : (byte) 0);
                    return;
                } else {
                    p0.l(obj, j, z3 ? (byte) 1 : (byte) 0);
                    return;
                }
            default:
                if (p0.f5959g) {
                    p0.k(obj, j, z3 ? (byte) 1 : (byte) 0);
                    return;
                } else {
                    p0.l(obj, j, z3 ? (byte) 1 : (byte) 0);
                    return;
                }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final void k(Object obj, long j, byte b6) {
        switch (this.f5941b) {
            case 0:
                if (p0.f5959g) {
                    p0.k(obj, j, b6);
                    return;
                } else {
                    p0.l(obj, j, b6);
                    return;
                }
            default:
                if (p0.f5959g) {
                    p0.k(obj, j, b6);
                    return;
                } else {
                    p0.l(obj, j, b6);
                    return;
                }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final void l(Object obj, long j, double d6) {
        switch (this.f5941b) {
            case 0:
                o(obj, j, Double.doubleToLongBits(d6));
                return;
            default:
                o(obj, j, Double.doubleToLongBits(d6));
                return;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final void m(Object obj, long j, float f2) {
        switch (this.f5941b) {
            case 0:
                n(Float.floatToIntBits(f2), j, obj);
                return;
            default:
                n(Float.floatToIntBits(f2), j, obj);
                return;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final boolean r() {
        switch (this.f5941b) {
            case 0:
                return false;
            default:
                return false;
        }
    }
}
