package com.google.crypto.tink.shaded.protobuf;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r0 extends t0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7062b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r0(Unsafe unsafe, int i6) {
        super(unsafe);
        this.f7062b = i6;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final boolean c(long j, Object obj) {
        switch (this.f7062b) {
            case 0:
                if (u0.f7072g) {
                    if (u0.h(j, obj) == 0) {
                        return false;
                    }
                } else if (u0.i(j, obj) == 0) {
                    return false;
                }
                return true;
            default:
                if (u0.f7072g) {
                    if (u0.h(j, obj) == 0) {
                        return false;
                    }
                } else if (u0.i(j, obj) == 0) {
                    return false;
                }
                return true;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final byte d(long j, Object obj) {
        switch (this.f7062b) {
            case 0:
                if (u0.f7072g) {
                    return u0.h(j, obj);
                }
                return u0.i(j, obj);
            default:
                if (u0.f7072g) {
                    return u0.h(j, obj);
                }
                return u0.i(j, obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final double e(long j, Object obj) {
        switch (this.f7062b) {
            case 0:
                return Double.longBitsToDouble(h(j, obj));
            default:
                return Double.longBitsToDouble(h(j, obj));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final float f(long j, Object obj) {
        switch (this.f7062b) {
            case 0:
                return Float.intBitsToFloat(g(j, obj));
            default:
                return Float.intBitsToFloat(g(j, obj));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final void k(Object obj, long j, boolean z3) {
        switch (this.f7062b) {
            case 0:
                if (u0.f7072g) {
                    u0.l(obj, j, z3 ? (byte) 1 : (byte) 0);
                    return;
                } else {
                    u0.m(obj, j, z3 ? (byte) 1 : (byte) 0);
                    return;
                }
            default:
                if (u0.f7072g) {
                    u0.l(obj, j, z3 ? (byte) 1 : (byte) 0);
                    return;
                } else {
                    u0.m(obj, j, z3 ? (byte) 1 : (byte) 0);
                    return;
                }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final void l(Object obj, long j, byte b6) {
        switch (this.f7062b) {
            case 0:
                if (u0.f7072g) {
                    u0.l(obj, j, b6);
                    return;
                } else {
                    u0.m(obj, j, b6);
                    return;
                }
            default:
                if (u0.f7072g) {
                    u0.l(obj, j, b6);
                    return;
                } else {
                    u0.m(obj, j, b6);
                    return;
                }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final void m(Object obj, long j, double d6) {
        switch (this.f7062b) {
            case 0:
                p(obj, j, Double.doubleToLongBits(d6));
                return;
            default:
                p(obj, j, Double.doubleToLongBits(d6));
                return;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final void n(Object obj, long j, float f2) {
        switch (this.f7062b) {
            case 0:
                o(Float.floatToIntBits(f2), j, obj);
                return;
            default:
                o(Float.floatToIntBits(f2), j, obj);
                return;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final boolean s() {
        switch (this.f7062b) {
            case 0:
                return false;
            default:
                return false;
        }
    }
}
