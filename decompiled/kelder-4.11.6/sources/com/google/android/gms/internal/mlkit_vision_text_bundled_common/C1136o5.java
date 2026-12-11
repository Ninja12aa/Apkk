package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.o5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1136o5 {

    /* renamed from: c, reason: collision with root package name */
    public static final C1136o5 f7935c = new C1136o5(0);

    /* renamed from: a, reason: collision with root package name */
    public final C1025a6 f7936a = new C1025a6();

    /* renamed from: b, reason: collision with root package name */
    public boolean f7937b;

    public C1136o5() {
    }

    public static int a(EnumC1113l6 enumC1113l6, int i5, Object obj) {
        int c6;
        int b2;
        int b4 = C1104k5.b(i5 << 3);
        if (enumC1113l6 == EnumC1113l6.f7907W) {
            Charset charset = F5.f7706a;
            b4 += b4;
        }
        EnumC1121m6 enumC1121m6 = EnumC1121m6.f7920S;
        int i6 = 4;
        switch (enumC1113l6.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i6 = 8;
                return b4 + i6;
            case 1:
                ((Float) obj).getClass();
                return b4 + i6;
            case 2:
                i6 = C1104k5.c(((Long) obj).longValue());
                return b4 + i6;
            case 3:
                i6 = C1104k5.c(((Long) obj).longValue());
                return b4 + i6;
            case 4:
                i6 = C1104k5.c(((Integer) obj).intValue());
                return b4 + i6;
            case 5:
                ((Long) obj).getClass();
                i6 = 8;
                return b4 + i6;
            case 6:
                ((Integer) obj).getClass();
                return b4 + i6;
            case 7:
                ((Boolean) obj).getClass();
                i6 = 1;
                return b4 + i6;
            case 8:
                if (!(obj instanceof AbstractC1096j5)) {
                    i6 = C1104k5.a((String) obj);
                    return b4 + i6;
                }
                c6 = ((AbstractC1096j5) obj).c();
                b2 = C1104k5.b(c6);
                i6 = b2 + c6;
                return b4 + i6;
            case 9:
                i6 = ((AbstractC1208y5) ((AbstractC1032b5) obj)).j();
                return b4 + i6;
            case 10:
                c6 = ((AbstractC1208y5) ((AbstractC1032b5) obj)).j();
                b2 = C1104k5.b(c6);
                i6 = b2 + c6;
                return b4 + i6;
            case 11:
                if (obj instanceof AbstractC1096j5) {
                    c6 = ((AbstractC1096j5) obj).c();
                    b2 = C1104k5.b(c6);
                } else {
                    c6 = ((byte[]) obj).length;
                    b2 = C1104k5.b(c6);
                }
                i6 = b2 + c6;
                return b4 + i6;
            case 12:
                i6 = C1104k5.b(((Integer) obj).intValue());
                return b4 + i6;
            case 13:
                i6 = C1104k5.c(((Integer) obj).intValue());
                return b4 + i6;
            case 14:
                ((Integer) obj).getClass();
                return b4 + i6;
            case 15:
                ((Long) obj).getClass();
                i6 = 8;
                return b4 + i6;
            case 16:
                int intValue = ((Integer) obj).intValue();
                i6 = C1104k5.b((intValue >> 31) ^ (intValue + intValue));
                return b4 + i6;
            case 17:
                long longValue = ((Long) obj).longValue();
                i6 = C1104k5.c((longValue >> 63) ^ (longValue + longValue));
                return b4 + i6;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static void f(C1104k5 c1104k5, EnumC1113l6 enumC1113l6, int i5, Object obj) {
        if (enumC1113l6 == EnumC1113l6.f7907W) {
            Charset charset = F5.f7706a;
            c1104k5.n(i5, 3);
            ((AbstractC1208y5) ((AbstractC1032b5) obj)).h(c1104k5);
            c1104k5.n(i5, 4);
            return;
        }
        c1104k5.n(i5, enumC1113l6.f7911T);
        EnumC1121m6 enumC1121m6 = EnumC1121m6.f7920S;
        switch (enumC1113l6.ordinal()) {
            case 0:
                c1104k5.j(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                c1104k5.h(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                c1104k5.r(((Long) obj).longValue());
                break;
            case 3:
                c1104k5.r(((Long) obj).longValue());
                break;
            case 4:
                c1104k5.l(((Integer) obj).intValue());
                break;
            case 5:
                c1104k5.j(((Long) obj).longValue());
                break;
            case 6:
                c1104k5.h(((Integer) obj).intValue());
                break;
            case 7:
                c1104k5.d(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof AbstractC1096j5)) {
                    c1104k5.m((String) obj);
                    break;
                } else {
                    c1104k5.f((AbstractC1096j5) obj);
                    break;
                }
            case 9:
                ((AbstractC1208y5) ((AbstractC1032b5) obj)).h(c1104k5);
                break;
            case 10:
                AbstractC1208y5 abstractC1208y5 = (AbstractC1208y5) ((AbstractC1032b5) obj);
                c1104k5.p(abstractC1208y5.j());
                abstractC1208y5.h(c1104k5);
                break;
            case 11:
                if (!(obj instanceof AbstractC1096j5)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    c1104k5.p(length);
                    c1104k5.e(bArr, length);
                    break;
                } else {
                    c1104k5.f((AbstractC1096j5) obj);
                    break;
                }
            case 12:
                c1104k5.p(((Integer) obj).intValue());
                break;
            case 13:
                c1104k5.l(((Integer) obj).intValue());
                break;
            case 14:
                c1104k5.h(((Integer) obj).intValue());
                break;
            case 15:
                c1104k5.j(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                c1104k5.p((intValue >> 31) ^ (intValue + intValue));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                c1104k5.r((longValue >> 63) ^ (longValue + longValue));
                break;
        }
    }

    public static boolean i(Map.Entry entry) {
        throw null;
    }

    public static final int j(Map.Entry entry) {
        entry.getValue();
        throw null;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C1136o5 clone() {
        C1136o5 c1136o5 = new C1136o5();
        C1025a6 c1025a6 = this.f7936a;
        int i5 = c1025a6.f7798T;
        for (int i6 = 0; i6 < i5; i6++) {
            C1033b6 c6 = c1025a6.c(i6);
            c1136o5.e((AbstractC1194w5) c6.f7838S, c6.f7839T);
        }
        for (Map.Entry entry : c1025a6.a()) {
            c1136o5.e((AbstractC1194w5) entry.getKey(), entry.getValue());
        }
        return c1136o5;
    }

    public final Iterator c() {
        C1025a6 c1025a6 = this.f7936a;
        return c1025a6.isEmpty() ? Collections.emptyIterator() : ((androidx.datastore.preferences.protobuf.d0) c1025a6.entrySet()).iterator();
    }

    public final void d() {
        if (this.f7937b) {
            return;
        }
        C1025a6 c1025a6 = this.f7936a;
        int i5 = c1025a6.f7798T;
        for (int i6 = 0; i6 < i5; i6++) {
            Object obj = c1025a6.c(i6).f7839T;
            if (obj instanceof AbstractC1208y5) {
                AbstractC1208y5 abstractC1208y5 = (AbstractC1208y5) obj;
                abstractC1208y5.getClass();
                U5.f7778c.a(abstractC1208y5.getClass()).f(abstractC1208y5);
                abstractC1208y5.c();
            }
        }
        if (!c1025a6.f7800V) {
            for (int i7 = 0; i7 < c1025a6.f7798T; i7++) {
                ((AbstractC1194w5) c1025a6.c(i7).f7838S).getClass();
            }
            Iterator it = c1025a6.a().iterator();
            while (it.hasNext()) {
                ((AbstractC1194w5) ((Map.Entry) it.next()).getKey()).getClass();
            }
        }
        if (!c1025a6.f7800V) {
            c1025a6.f7799U = c1025a6.f7799U.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c1025a6.f7799U);
            c1025a6.f7802X = c1025a6.f7802X.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c1025a6.f7802X);
            c1025a6.f7800V = true;
        }
        this.f7937b = true;
    }

    public final void e(AbstractC1194w5 abstractC1194w5, Object obj) {
        abstractC1194w5.getClass();
        Charset charset = F5.f7706a;
        obj.getClass();
        EnumC1113l6 enumC1113l6 = EnumC1113l6.f7905U;
        EnumC1121m6 enumC1121m6 = EnumC1121m6.f7920S;
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1136o5) {
            return this.f7936a.equals(((C1136o5) obj).f7936a);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0030, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g() {
        /*
            r5 = this;
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.a6 r0 = r5.f7936a
            int r1 = r0.f7798T
            r2 = 0
            r3 = r2
        L6:
            if (r3 >= r1) goto L16
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.b6 r4 = r0.c(r3)
            boolean r4 = i(r4)
            if (r4 != 0) goto L13
            goto L30
        L13:
            int r3 = r3 + 1
            goto L6
        L16:
            java.util.Set r0 = r0.a()
            java.util.Iterator r0 = r0.iterator()
        L1e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L31
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            boolean r1 = i(r1)
            if (r1 != 0) goto L1e
        L30:
            return r2
        L31:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1136o5.g():boolean");
    }

    public final void h(Map.Entry entry) {
        AbstractC1194w5 abstractC1194w5 = (AbstractC1194w5) entry.getKey();
        entry.getValue();
        abstractC1194w5.getClass();
        throw null;
    }

    public final int hashCode() {
        return this.f7936a.hashCode();
    }

    public C1136o5(int i5) {
        d();
        d();
    }
}
