package com.google.protobuf;

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class s0 extends u0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11395b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s0(Unsafe unsafe, int i9) {
        super(unsafe);
        this.f11395b = i9;
    }

    @Override // com.google.protobuf.u0
    public final boolean c(Object obj, long j9) {
        switch (this.f11395b) {
            case 0:
                if (v0.f11407g) {
                    if (v0.h(obj, j9) == 0) {
                    }
                } else if (v0.i(obj, j9) == 0) {
                }
                break;
            default:
                if (v0.f11407g) {
                    if (v0.h(obj, j9) == 0) {
                    }
                } else if (v0.i(obj, j9) == 0) {
                }
                break;
        }
        return false;
    }

    @Override // com.google.protobuf.u0
    public final byte d(Object obj, long j9) {
        switch (this.f11395b) {
            case 0:
                if (!v0.f11407g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!v0.f11407g) {
                    break;
                } else {
                    break;
                }
        }
        return v0.i(obj, j9);
    }

    @Override // com.google.protobuf.u0
    public final double e(Object obj, long j9) {
        switch (this.f11395b) {
        }
        return Double.longBitsToDouble(h(obj, j9));
    }

    @Override // com.google.protobuf.u0
    public final float f(Object obj, long j9) {
        switch (this.f11395b) {
        }
        return Float.intBitsToFloat(g(obj, j9));
    }

    @Override // com.google.protobuf.u0
    public final void k(Object obj, long j9, boolean z8) {
        switch (this.f11395b) {
            case 0:
                if (!v0.f11407g) {
                    v0.m(obj, j9, z8 ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    v0.l(obj, j9, z8 ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!v0.f11407g) {
                    v0.m(obj, j9, z8 ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    v0.l(obj, j9, z8 ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // com.google.protobuf.u0
    public final void l(Object obj, long j9, byte b9) {
        switch (this.f11395b) {
            case 0:
                if (!v0.f11407g) {
                    v0.m(obj, j9, b9);
                    break;
                } else {
                    v0.l(obj, j9, b9);
                    break;
                }
            default:
                if (!v0.f11407g) {
                    v0.m(obj, j9, b9);
                    break;
                } else {
                    v0.l(obj, j9, b9);
                    break;
                }
        }
    }

    @Override // com.google.protobuf.u0
    public final void m(Object obj, long j9, double d4) {
        switch (this.f11395b) {
            case 0:
                p(obj, j9, Double.doubleToLongBits(d4));
                break;
            default:
                p(obj, j9, Double.doubleToLongBits(d4));
                break;
        }
    }

    @Override // com.google.protobuf.u0
    public final void n(Object obj, long j9, float f9) {
        switch (this.f11395b) {
            case 0:
                o(j9, obj, Float.floatToIntBits(f9));
                break;
            default:
                o(j9, obj, Float.floatToIntBits(f9));
                break;
        }
    }

    @Override // com.google.protobuf.u0
    public final boolean s() {
        switch (this.f11395b) {
        }
        return false;
    }
}
