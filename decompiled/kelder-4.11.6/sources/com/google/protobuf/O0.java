package com.google.protobuf;

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class O0 extends Q0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8288b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O0(Unsafe unsafe, int i5) {
        super(unsafe);
        this.f8288b = i5;
    }

    @Override // com.google.protobuf.Q0
    public final void c(long j, long j6, byte[] bArr) {
        switch (this.f8288b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.protobuf.Q0
    public final boolean d(long j, Object obj) {
        switch (this.f8288b) {
            case 0:
                if (R0.f8297h) {
                    if (R0.h(j, obj) == 0) {
                    }
                } else if (R0.i(j, obj) == 0) {
                }
                break;
            default:
                if (R0.f8297h) {
                    if (R0.h(j, obj) == 0) {
                    }
                } else if (R0.i(j, obj) == 0) {
                }
                break;
        }
        return false;
    }

    @Override // com.google.protobuf.Q0
    public final byte e(long j) {
        switch (this.f8288b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.protobuf.Q0
    public final byte f(long j, Object obj) {
        switch (this.f8288b) {
            case 0:
                if (!R0.f8297h) {
                    break;
                } else {
                    break;
                }
            default:
                if (!R0.f8297h) {
                    break;
                } else {
                    break;
                }
        }
        return R0.i(j, obj);
    }

    @Override // com.google.protobuf.Q0
    public final double g(long j, Object obj) {
        switch (this.f8288b) {
        }
        return Double.longBitsToDouble(j(j, obj));
    }

    @Override // com.google.protobuf.Q0
    public final float h(long j, Object obj) {
        switch (this.f8288b) {
        }
        return Float.intBitsToFloat(i(j, obj));
    }

    @Override // com.google.protobuf.Q0
    public final void m(Object obj, long j, boolean z2) {
        switch (this.f8288b) {
            case 0:
                if (!R0.f8297h) {
                    R0.m(obj, j, z2 ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    R0.l(obj, j, z2 ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!R0.f8297h) {
                    R0.m(obj, j, z2 ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    R0.l(obj, j, z2 ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // com.google.protobuf.Q0
    public final void n(Object obj, long j, byte b2) {
        switch (this.f8288b) {
            case 0:
                if (!R0.f8297h) {
                    R0.m(obj, j, b2);
                    break;
                } else {
                    R0.l(obj, j, b2);
                    break;
                }
            default:
                if (!R0.f8297h) {
                    R0.m(obj, j, b2);
                    break;
                } else {
                    R0.l(obj, j, b2);
                    break;
                }
        }
    }

    @Override // com.google.protobuf.Q0
    public final void o(Object obj, long j, double d4) {
        switch (this.f8288b) {
            case 0:
                r(obj, j, Double.doubleToLongBits(d4));
                break;
            default:
                r(obj, j, Double.doubleToLongBits(d4));
                break;
        }
    }

    @Override // com.google.protobuf.Q0
    public final void p(Object obj, long j, float f6) {
        switch (this.f8288b) {
            case 0:
                q(obj, j, Float.floatToIntBits(f6));
                break;
            default:
                q(obj, j, Float.floatToIntBits(f6));
                break;
        }
    }

    @Override // com.google.protobuf.Q0
    public final boolean u() {
        switch (this.f8288b) {
        }
        return false;
    }
}
