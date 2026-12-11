package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0803d0 {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f7286c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final P0 f7287a = new P0();

    /* renamed from: b, reason: collision with root package name */
    public boolean f7288b;

    static {
        new C0803d0(0);
    }

    public C0803d0() {
    }

    public static void b(AbstractC0773a0 abstractC0773a0, EnumC0784b1 enumC0784b1, int i5, Object obj) {
        if (enumC0784b1 == EnumC0784b1.f7251V) {
            abstractC0773a0.r(i5, 3);
            ((AbstractC0863j0) ((M) obj)).f(abstractC0773a0);
            abstractC0773a0.r(i5, 4);
            return;
        }
        abstractC0773a0.r(i5, enumC0784b1.f7255T);
        EnumC0794c1 enumC0794c1 = EnumC0794c1.f7265S;
        switch (enumC0784b1.ordinal()) {
            case 0:
                abstractC0773a0.I(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                abstractC0773a0.G(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                abstractC0773a0.H(((Long) obj).longValue());
                break;
            case 3:
                abstractC0773a0.H(((Long) obj).longValue());
                break;
            case 4:
                abstractC0773a0.E(((Integer) obj).intValue());
                break;
            case 5:
                abstractC0773a0.I(((Long) obj).longValue());
                break;
            case 6:
                abstractC0773a0.G(((Integer) obj).intValue());
                break;
            case 7:
                abstractC0773a0.D(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof U)) {
                    abstractC0773a0.J((String) obj);
                    break;
                } else {
                    abstractC0773a0.A((U) obj);
                    break;
                }
            case 9:
                ((AbstractC0863j0) ((M) obj)).f(abstractC0773a0);
                break;
            case 10:
                abstractC0773a0.C((M) obj);
                break;
            case 11:
                if (!(obj instanceof U)) {
                    byte[] bArr = (byte[]) obj;
                    abstractC0773a0.B(bArr, bArr.length);
                    break;
                } else {
                    abstractC0773a0.A((U) obj);
                    break;
                }
            case 12:
                abstractC0773a0.F(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof InterfaceC0883l0)) {
                    abstractC0773a0.E(((Integer) obj).intValue());
                    break;
                } else {
                    abstractC0773a0.E(((InterfaceC0883l0) obj).zza());
                    break;
                }
            case 14:
                abstractC0773a0.G(((Integer) obj).intValue());
                break;
            case 15:
                abstractC0773a0.I(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                abstractC0773a0.F((intValue >> 31) ^ (intValue + intValue));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                abstractC0773a0.H((longValue >> 63) ^ (longValue + longValue));
                break;
        }
    }

    public final void a() {
        if (this.f7288b) {
            return;
        }
        P0 p0 = this.f7287a;
        int i5 = p0.f7066T;
        for (int i6 = 0; i6 < i5; i6++) {
            Object obj = p0.a(i6).f7086T;
            if (obj instanceof AbstractC0863j0) {
                AbstractC0863j0 abstractC0863j0 = (AbstractC0863j0) obj;
                abstractC0863j0.getClass();
                K0.f7001c.a(abstractC0863j0.getClass()).g(abstractC0863j0);
                abstractC0863j0.h();
            }
        }
        Iterator it = p0.b().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof AbstractC0863j0) {
                AbstractC0863j0 abstractC0863j02 = (AbstractC0863j0) value;
                abstractC0863j02.getClass();
                K0.f7001c.a(abstractC0863j02.getClass()).g(abstractC0863j02);
                abstractC0863j02.h();
            }
        }
        if (!p0.f7068V) {
            if (p0.f7066T > 0) {
                p0.a(0).f7085S.getClass();
                throw new ClassCastException();
            }
            Iterator it2 = p0.b().iterator();
            if (it2.hasNext()) {
                ((Map.Entry) it2.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!p0.f7068V) {
            p0.f7067U = p0.f7067U.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(p0.f7067U);
            p0.f7070X = p0.f7070X.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(p0.f7070X);
            p0.f7068V = true;
        }
        this.f7288b = true;
    }

    public final Object clone() {
        C0803d0 c0803d0 = new C0803d0();
        P0 p0 = this.f7287a;
        if (p0.f7066T > 0) {
            Q0 a3 = p0.a(0);
            if (a3.f7085S != null) {
                throw new ClassCastException();
            }
            Object obj = a3.f7086T;
            throw null;
        }
        Iterator it = p0.b().iterator();
        if (!it.hasNext()) {
            return c0803d0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            throw new ClassCastException();
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0803d0) {
            return this.f7287a.equals(((C0803d0) obj).f7287a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7287a.hashCode();
    }

    public C0803d0(int i5) {
        a();
        a();
    }
}
