package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* renamed from: com.google.protobuf.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1265z {

    /* renamed from: a, reason: collision with root package name */
    public final C0 f8431a = new C0(16);

    /* renamed from: b, reason: collision with root package name */
    public boolean f8432b;

    static {
        new C1265z(0);
    }

    public C1265z() {
    }

    public static int a(Z0 z02, int i5, Object obj) {
        int serializedSize;
        int E5;
        int i6 = 1;
        int D5 = AbstractC1251s.D(i5);
        if (z02 == Z0.f8317W) {
            D5 *= 2;
        }
        switch (z02.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                Logger logger = AbstractC1251s.f8409d;
                i6 = 8;
                return i6 + D5;
            case 1:
                ((Float) obj).getClass();
                Logger logger2 = AbstractC1251s.f8409d;
                i6 = 4;
                return i6 + D5;
            case 2:
                i6 = AbstractC1251s.F(((Long) obj).longValue());
                return i6 + D5;
            case 3:
                i6 = AbstractC1251s.F(((Long) obj).longValue());
                return i6 + D5;
            case 4:
                i6 = AbstractC1251s.B(((Integer) obj).intValue());
                return i6 + D5;
            case 5:
                ((Long) obj).getClass();
                Logger logger3 = AbstractC1251s.f8409d;
                i6 = 8;
                return i6 + D5;
            case 6:
                ((Integer) obj).getClass();
                Logger logger4 = AbstractC1251s.f8409d;
                i6 = 4;
                return i6 + D5;
            case 7:
                ((Boolean) obj).getClass();
                Logger logger5 = AbstractC1251s.f8409d;
                return i6 + D5;
            case 8:
                i6 = obj instanceof AbstractC1236k ? AbstractC1251s.A((AbstractC1236k) obj) : AbstractC1251s.C((String) obj);
                return i6 + D5;
            case 9:
                Logger logger6 = AbstractC1251s.f8409d;
                i6 = ((InterfaceC1245o0) obj).getSerializedSize();
                return i6 + D5;
            case 10:
                Logger logger7 = AbstractC1251s.f8409d;
                serializedSize = ((InterfaceC1245o0) obj).getSerializedSize();
                E5 = AbstractC1251s.E(serializedSize);
                i6 = E5 + serializedSize;
                return i6 + D5;
            case 11:
                if (obj instanceof AbstractC1236k) {
                    i6 = AbstractC1251s.A((AbstractC1236k) obj);
                    return i6 + D5;
                }
                Logger logger8 = AbstractC1251s.f8409d;
                serializedSize = ((byte[]) obj).length;
                E5 = AbstractC1251s.E(serializedSize);
                i6 = E5 + serializedSize;
                return i6 + D5;
            case 12:
                i6 = AbstractC1251s.E(((Integer) obj).intValue());
                return i6 + D5;
            case 13:
                i6 = obj instanceof M ? AbstractC1251s.B(((M) obj).getNumber()) : AbstractC1251s.B(((Integer) obj).intValue());
                return i6 + D5;
            case 14:
                ((Integer) obj).getClass();
                Logger logger9 = AbstractC1251s.f8409d;
                i6 = 4;
                return i6 + D5;
            case 15:
                ((Long) obj).getClass();
                Logger logger10 = AbstractC1251s.f8409d;
                i6 = 8;
                return i6 + D5;
            case 16:
                int intValue = ((Integer) obj).intValue();
                i6 = AbstractC1251s.E((intValue >> 31) ^ (intValue << 1));
                return i6 + D5;
            case 17:
                long longValue = ((Long) obj).longValue();
                i6 = AbstractC1251s.F((longValue >> 63) ^ (longValue << 1));
                return i6 + D5;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0016, code lost:
    
        if ((r4 instanceof com.google.protobuf.InterfaceC1245o0) == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r4 instanceof com.google.protobuf.M) == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if ((r4 instanceof byte[]) == false) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void d(com.google.protobuf.F r3, java.lang.Object r4) {
        /*
            com.google.protobuf.Z0 r0 = r3.f8260T
            java.nio.charset.Charset r1 = com.google.protobuf.V.f8300a
            r4.getClass()
            com.google.protobuf.a1 r0 = r0.f8320S
            int r0 = r0.ordinal()
            r1 = 1
            r2 = 0
            switch(r0) {
                case 0: goto L3a;
                case 1: goto L37;
                case 2: goto L34;
                case 3: goto L31;
                case 4: goto L2e;
                case 5: goto L2b;
                case 6: goto L22;
                case 7: goto L19;
                case 8: goto L14;
                default: goto L12;
            }
        L12:
            r1 = r2
            goto L3c
        L14:
            boolean r0 = r4 instanceof com.google.protobuf.InterfaceC1245o0
            if (r0 != 0) goto L3c
            goto L12
        L19:
            boolean r0 = r4 instanceof java.lang.Integer
            if (r0 != 0) goto L3c
            boolean r0 = r4 instanceof com.google.protobuf.M
            if (r0 == 0) goto L12
            goto L3c
        L22:
            boolean r0 = r4 instanceof com.google.protobuf.AbstractC1236k
            if (r0 != 0) goto L3c
            boolean r0 = r4 instanceof byte[]
            if (r0 == 0) goto L12
            goto L3c
        L2b:
            boolean r1 = r4 instanceof java.lang.String
            goto L3c
        L2e:
            boolean r1 = r4 instanceof java.lang.Boolean
            goto L3c
        L31:
            boolean r1 = r4 instanceof java.lang.Double
            goto L3c
        L34:
            boolean r1 = r4 instanceof java.lang.Float
            goto L3c
        L37:
            boolean r1 = r4 instanceof java.lang.Long
            goto L3c
        L3a:
            boolean r1 = r4 instanceof java.lang.Integer
        L3c:
            if (r1 == 0) goto L3f
            return
        L3f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r1 = r3.f8259S
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.google.protobuf.Z0 r3 = r3.f8260T
            com.google.protobuf.a1 r3 = r3.f8320S
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            java.lang.Object[] r3 = new java.lang.Object[]{r1, r3, r4}
            java.lang.String r4 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C1265z.d(com.google.protobuf.F, java.lang.Object):void");
    }

    public static void e(AbstractC1251s abstractC1251s, Z0 z02, int i5, Object obj) {
        if (z02 == Z0.f8317W) {
            abstractC1251s.W(i5, 3);
            ((InterfaceC1245o0) obj).writeTo(abstractC1251s);
            abstractC1251s.W(i5, 4);
        }
        abstractC1251s.W(i5, z02.f8321T);
        switch (z02.ordinal()) {
            case 0:
                abstractC1251s.P(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                abstractC1251s.N(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                abstractC1251s.a0(((Long) obj).longValue());
                break;
            case 3:
                abstractC1251s.a0(((Long) obj).longValue());
                break;
            case 4:
                abstractC1251s.R(((Integer) obj).intValue());
                break;
            case 5:
                abstractC1251s.P(((Long) obj).longValue());
                break;
            case 6:
                abstractC1251s.N(((Integer) obj).intValue());
                break;
            case 7:
                abstractC1251s.H(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof AbstractC1236k)) {
                    abstractC1251s.V((String) obj);
                    break;
                } else {
                    abstractC1251s.L((AbstractC1236k) obj);
                    break;
                }
            case 9:
                ((InterfaceC1245o0) obj).writeTo(abstractC1251s);
                break;
            case 10:
                abstractC1251s.T((InterfaceC1245o0) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC1236k)) {
                    byte[] bArr = (byte[]) obj;
                    abstractC1251s.J(bArr, bArr.length);
                    break;
                } else {
                    abstractC1251s.L((AbstractC1236k) obj);
                    break;
                }
            case 12:
                abstractC1251s.Y(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof M)) {
                    abstractC1251s.R(((Integer) obj).intValue());
                    break;
                } else {
                    abstractC1251s.R(((M) obj).getNumber());
                    break;
                }
            case 14:
                abstractC1251s.N(((Integer) obj).intValue());
                break;
            case 15:
                abstractC1251s.P(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                abstractC1251s.Y((intValue >> 31) ^ (intValue << 1));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                abstractC1251s.a0((longValue >> 63) ^ (longValue << 1));
                break;
        }
    }

    public final void b() {
        C0 c02;
        if (this.f8432b) {
            return;
        }
        int i5 = 0;
        while (true) {
            c02 = this.f8431a;
            if (i5 >= c02.f8254T.size()) {
                break;
            }
            Map.Entry c6 = c02.c(i5);
            if (c6.getValue() instanceof I) {
                ((I) c6.getValue()).makeImmutable();
            }
            i5++;
        }
        if (!c02.f8256V) {
            for (int i6 = 0; i6 < c02.f8254T.size(); i6++) {
                Map.Entry c7 = c02.c(i6);
                if (((F) c7.getKey()).f8261U) {
                    c7.setValue(Collections.unmodifiableList((List) c7.getValue()));
                }
            }
            for (Map.Entry entry : c02.d()) {
                if (((F) entry.getKey()).f8261U) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        if (!c02.f8256V) {
            c02.f8255U = c02.f8255U.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c02.f8255U);
            c02.f8258X = c02.f8258X.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c02.f8258X);
            c02.f8256V = true;
        }
        this.f8432b = true;
    }

    public final void c(F f6, Object obj) {
        if (!f6.f8261U) {
            d(f6, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                d(f6, it.next());
            }
            obj = arrayList;
        }
        this.f8431a.put(f6, obj);
    }

    public final Object clone() {
        C0 c02;
        C1265z c1265z = new C1265z();
        int i5 = 0;
        while (true) {
            c02 = this.f8431a;
            if (i5 >= c02.f8254T.size()) {
                break;
            }
            Map.Entry c6 = c02.c(i5);
            c1265z.c((F) c6.getKey(), c6.getValue());
            i5++;
        }
        for (Map.Entry entry : c02.d()) {
            c1265z.c((F) entry.getKey(), entry.getValue());
        }
        return c1265z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1265z) {
            return this.f8431a.equals(((C1265z) obj).f8431a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8431a.hashCode();
    }

    public C1265z(int i5) {
        b();
        b();
    }
}
