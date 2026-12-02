package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import B.AbstractC0025m0;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class B0 implements J0 {

    /* renamed from: a, reason: collision with root package name */
    public final J f6703a;

    /* renamed from: b, reason: collision with root package name */
    public final C0826c0 f6704b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f6705c;

    public B0(C0826c0 c0826c0, J j) {
        C0826c0 c0826c02 = Y.f6788a;
        this.f6704b = c0826c0;
        this.f6705c = j instanceof AbstractC0831e0;
        this.f6703a = j;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0
    public final Object a() {
        J j = this.f6703a;
        if (j instanceof AbstractC0837h0) {
            return (AbstractC0837h0) ((AbstractC0837h0) j).m(4, null);
        }
        return ((AbstractC0829d0) ((AbstractC0837h0) j).m(5, null)).d();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0
    public final void b(Object obj) {
        this.f6704b.getClass();
        O0 o02 = ((AbstractC0837h0) obj).zzc;
        if (o02.f6763e) {
            o02.f6763e = false;
        }
        C0826c0 c0826c0 = Y.f6788a;
        ((AbstractC0831e0) obj).zzb.d();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0
    public final int c(J j) {
        O0 o02 = ((AbstractC0837h0) j).zzc;
        int i6 = o02.f6762d;
        if (i6 == -1) {
            i6 = 0;
            for (int i7 = 0; i7 < o02.f6759a; i7++) {
                int i8 = o02.f6760b[i7] >>> 3;
                T t6 = (T) o02.f6761c[i7];
                int r6 = U.r(8);
                int r7 = U.r(i8) + U.r(16);
                int r8 = U.r(24);
                int g6 = t6.g();
                i6 += r6 + r6 + r7 + AbstractC0025m0.a(g6, g6, r8);
            }
            o02.f6762d = i6;
        }
        if (this.f6705c) {
            L0 l02 = ((AbstractC0831e0) j).zzb.f6790a;
            int i9 = l02.f6742L;
            int i10 = 0;
            for (int i11 = 0; i11 < i9; i11++) {
                i10 += Z.i(l02.c(i11));
            }
            Iterator it = l02.a().iterator();
            while (it.hasNext()) {
                i10 += Z.i((Map.Entry) it.next());
            }
            return i6 + i10;
        }
        return i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0098 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Object obj, byte[] bArr, int i6, int i7, M m6) {
        AbstractC0837h0 abstractC0837h0 = (AbstractC0837h0) obj;
        O0 o02 = abstractC0837h0.zzc;
        if (o02 == O0.f6758f) {
            o02 = O0.b();
            abstractC0837h0.zzc = o02;
        }
        O0 o03 = o02;
        AbstractC0831e0 abstractC0831e0 = (AbstractC0831e0) obj;
        Z z3 = abstractC0831e0.zzb;
        if (z3.f6791b) {
            abstractC0831e0.zzb = z3.clone();
        }
        while (i6 < i7) {
            int j = N.j(bArr, i6, m6);
            int i8 = m6.f6747a;
            X x6 = m6.f6750d;
            J j6 = this.f6703a;
            if (i8 != 11) {
                if ((i8 & 7) == 2) {
                    x6.getClass();
                    i6 = N.i(i8, bArr, j, i7, o03, m6);
                } else {
                    i6 = N.p(i8, bArr, j, i7, m6);
                }
            } else {
                int i9 = i7;
                M m7 = m6;
                int i10 = 0;
                T t6 = null;
                while (true) {
                    if (j < i9) {
                        int j7 = N.j(bArr, j, m7);
                        int i11 = m7.f6747a;
                        int i12 = i11 >>> 3;
                        int i13 = i11 & 7;
                        if (i12 != 2) {
                            if (i12 == 3 && i13 == 2) {
                                j = N.a(bArr, j7, m7);
                                t6 = (T) m7.f6749c;
                            }
                            if (i11 == 12) {
                                j = N.p(i11, bArr, j7, i9, m7);
                            } else {
                                i6 = j7;
                                break;
                            }
                        } else if (i13 == 0) {
                            j = N.j(bArr, j7, m7);
                            i10 = m7.f6747a;
                            x6.getClass();
                        } else if (i11 == 12) {
                        }
                    } else {
                        i6 = j;
                        break;
                    }
                }
                if (t6 != null) {
                    o03.c((i10 << 3) | 2, t6);
                }
                i7 = i9;
                m6 = m7;
            }
        }
        if (i6 == i7) {
        } else {
            throw new IOException("Failed to parse the message.");
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0
    public final void e(Object obj, Object obj2) {
        K0.q(obj, obj2);
        if (this.f6705c) {
            C0826c0 c0826c0 = Y.f6788a;
            K0.p(obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0
    public final boolean f(AbstractC0837h0 abstractC0837h0, AbstractC0837h0 abstractC0837h02) {
        if (!abstractC0837h0.zzc.equals(abstractC0837h02.zzc)) {
            return false;
        }
        if (this.f6705c) {
            return ((AbstractC0831e0) abstractC0837h0).zzb.equals(((AbstractC0831e0) abstractC0837h02).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0
    public final int g(AbstractC0837h0 abstractC0837h0) {
        int hashCode = abstractC0837h0.zzc.hashCode();
        if (this.f6705c) {
            return ((AbstractC0831e0) abstractC0837h0).zzb.f6790a.hashCode() + (hashCode * 53);
        }
        return hashCode;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0
    public final boolean h(Object obj) {
        return ((AbstractC0831e0) obj).zzb.f();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0
    public final void i(Object obj, C0862u0 c0862u0) {
        Iterator c6 = ((AbstractC0831e0) obj).zzb.c();
        if (!c6.hasNext()) {
            O0 o02 = ((AbstractC0837h0) obj).zzc;
            for (int i6 = 0; i6 < o02.f6759a; i6++) {
                int i7 = o02.f6760b[i6] >>> 3;
                Object obj2 = o02.f6761c[i6];
                U u6 = (U) c0862u0.f6906a;
                if (obj2 instanceof T) {
                    u6.F(11);
                    u6.E(2, i7);
                    u6.v(3, (T) obj2);
                    u6.F(12);
                } else {
                    u6.F(11);
                    u6.E(2, i7);
                    u6.F(26);
                    AbstractC0837h0 abstractC0837h0 = (AbstractC0837h0) ((J) obj2);
                    u6.F(abstractC0837h0.c());
                    abstractC0837h0.l(u6);
                    u6.F(12);
                }
            }
            return;
        }
        ((AbstractC0833f0) ((Map.Entry) c6.next()).getKey()).getClass();
        throw null;
    }
}
