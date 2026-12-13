package com.google.crypto.tink.shaded.protobuf;

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class m0 extends o0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10895b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m0(Unsafe unsafe, int i9) {
        super(unsafe);
        this.f10895b = i9;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final boolean c(Object obj, long j9) {
        switch (this.f10895b) {
            case 0:
                if (p0.f10906g) {
                    if (p0.h(obj, j9) == 0) {
                    }
                } else if (p0.i(obj, j9) == 0) {
                }
                break;
            default:
                if (p0.f10906g) {
                    if (p0.h(obj, j9) == 0) {
                    }
                } else if (p0.i(obj, j9) == 0) {
                }
                break;
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final byte d(Object obj, long j9) {
        switch (this.f10895b) {
            case 0:
                if (!p0.f10906g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!p0.f10906g) {
                    break;
                } else {
                    break;
                }
        }
        return p0.i(obj, j9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final double e(Object obj, long j9) {
        switch (this.f10895b) {
        }
        return Double.longBitsToDouble(h(obj, j9));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final float f(Object obj, long j9) {
        switch (this.f10895b) {
        }
        return Float.intBitsToFloat(g(obj, j9));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final void k(Object obj, long j9, boolean z8) {
        switch (this.f10895b) {
            case 0:
                if (!p0.f10906g) {
                    p0.m(obj, j9, z8 ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    p0.l(obj, j9, z8 ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!p0.f10906g) {
                    p0.m(obj, j9, z8 ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    p0.l(obj, j9, z8 ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final void l(Object obj, long j9, byte b9) {
        switch (this.f10895b) {
            case 0:
                if (!p0.f10906g) {
                    p0.m(obj, j9, b9);
                    break;
                } else {
                    p0.l(obj, j9, b9);
                    break;
                }
            default:
                if (!p0.f10906g) {
                    p0.m(obj, j9, b9);
                    break;
                } else {
                    p0.l(obj, j9, b9);
                    break;
                }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final void m(Object obj, long j9, double d4) {
        switch (this.f10895b) {
            case 0:
                p(obj, j9, Double.doubleToLongBits(d4));
                break;
            default:
                p(obj, j9, Double.doubleToLongBits(d4));
                break;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final void n(Object obj, long j9, float f9) {
        switch (this.f10895b) {
            case 0:
                o(j9, obj, Float.floatToIntBits(f9));
                break;
            default:
                o(j9, obj, Float.floatToIntBits(f9));
                break;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final boolean s() {
        switch (this.f10895b) {
        }
        return false;
    }
}
