package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class h0 extends j0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8955b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h0(Unsafe unsafe, int i9) {
        super(unsafe);
        this.f8955b = i9;
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final boolean c(Object obj, long j9) {
        switch (this.f8955b) {
            case 0:
                if (!k0.f8981g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!k0.f8981g) {
                    break;
                } else {
                    break;
                }
        }
        return k0.c(obj, j9);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final double d(Object obj, long j9) {
        switch (this.f8955b) {
        }
        return Double.longBitsToDouble(g(obj, j9));
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final float e(Object obj, long j9) {
        switch (this.f8955b) {
        }
        return Float.intBitsToFloat(f(obj, j9));
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final void j(Object obj, long j9, boolean z8) {
        switch (this.f8955b) {
            case 0:
                if (!k0.f8981g) {
                    k0.l(obj, j9, z8 ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    k0.k(obj, j9, z8 ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!k0.f8981g) {
                    k0.l(obj, j9, z8 ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    k0.k(obj, j9, z8 ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final void k(Object obj, long j9, byte b9) {
        switch (this.f8955b) {
            case 0:
                if (!k0.f8981g) {
                    k0.l(obj, j9, b9);
                    break;
                } else {
                    k0.k(obj, j9, b9);
                    break;
                }
            default:
                if (!k0.f8981g) {
                    k0.l(obj, j9, b9);
                    break;
                } else {
                    k0.k(obj, j9, b9);
                    break;
                }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final void l(Object obj, long j9, double d4) {
        switch (this.f8955b) {
            case 0:
                o(obj, j9, Double.doubleToLongBits(d4));
                break;
            default:
                o(obj, j9, Double.doubleToLongBits(d4));
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final void m(Object obj, long j9, float f9) {
        switch (this.f8955b) {
            case 0:
                n(j9, obj, Float.floatToIntBits(f9));
                break;
            default:
                n(j9, obj, Float.floatToIntBits(f9));
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final boolean r() {
        switch (this.f8955b) {
        }
        return false;
    }
}
