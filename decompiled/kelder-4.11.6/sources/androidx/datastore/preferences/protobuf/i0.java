package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class i0 extends k0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5740b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i0(Unsafe unsafe, int i5) {
        super(unsafe);
        this.f5740b = i5;
    }

    @Override // androidx.datastore.preferences.protobuf.k0
    public final boolean c(long j, Object obj) {
        switch (this.f5740b) {
            case 0:
                if (!l0.f5764g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!l0.f5764g) {
                    break;
                } else {
                    break;
                }
        }
        return l0.c(j, obj);
    }

    @Override // androidx.datastore.preferences.protobuf.k0
    public final double d(long j, Object obj) {
        switch (this.f5740b) {
        }
        return Double.longBitsToDouble(g(j, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.k0
    public final float e(long j, Object obj) {
        switch (this.f5740b) {
        }
        return Float.intBitsToFloat(f(j, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.k0
    public final void j(Object obj, long j, boolean z2) {
        switch (this.f5740b) {
            case 0:
                if (!l0.f5764g) {
                    l0.l(obj, j, z2 ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    l0.k(obj, j, z2 ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!l0.f5764g) {
                    l0.l(obj, j, z2 ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    l0.k(obj, j, z2 ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.k0
    public final void k(Object obj, long j, byte b2) {
        switch (this.f5740b) {
            case 0:
                if (!l0.f5764g) {
                    l0.l(obj, j, b2);
                    break;
                } else {
                    l0.k(obj, j, b2);
                    break;
                }
            default:
                if (!l0.f5764g) {
                    l0.l(obj, j, b2);
                    break;
                } else {
                    l0.k(obj, j, b2);
                    break;
                }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.k0
    public final void l(Object obj, long j, double d4) {
        switch (this.f5740b) {
            case 0:
                o(obj, j, Double.doubleToLongBits(d4));
                break;
            default:
                o(obj, j, Double.doubleToLongBits(d4));
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.k0
    public final void m(Object obj, long j, float f6) {
        switch (this.f5740b) {
            case 0:
                n(obj, j, Float.floatToIntBits(f6));
                break;
            default:
                n(obj, j, Float.floatToIntBits(f6));
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.k0
    public final boolean r() {
        switch (this.f5740b) {
        }
        return false;
    }
}
