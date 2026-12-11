package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0636t {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f5784c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final a0 f5785a = a0.f();

    /* renamed from: b, reason: collision with root package name */
    public boolean f5786b;

    static {
        new C0636t(0);
    }

    public C0636t() {
    }

    public static void b(C0632o c0632o, t0 t0Var, int i5, Object obj) {
        if (t0Var == t0.f5788V) {
            c0632o.B(i5, 3);
            ((AbstractC0618a) obj).b(c0632o);
            c0632o.B(i5, 4);
        }
        c0632o.B(i5, t0Var.f5792T);
        switch (t0Var.ordinal()) {
            case 0:
                c0632o.v(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                c0632o.t(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                c0632o.F(((Long) obj).longValue());
                break;
            case 3:
                c0632o.F(((Long) obj).longValue());
                break;
            case 4:
                c0632o.x(((Integer) obj).intValue());
                break;
            case 5:
                c0632o.v(((Long) obj).longValue());
                break;
            case 6:
                c0632o.t(((Integer) obj).intValue());
                break;
            case 7:
                c0632o.n(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof AbstractC0626i)) {
                    c0632o.A((String) obj);
                    break;
                } else {
                    c0632o.r((AbstractC0626i) obj);
                    break;
                }
            case 9:
                ((AbstractC0618a) obj).b(c0632o);
                break;
            case 10:
                AbstractC0618a abstractC0618a = (AbstractC0618a) obj;
                c0632o.getClass();
                c0632o.D(((AbstractC0641y) abstractC0618a).a(null));
                abstractC0618a.b(c0632o);
                break;
            case 11:
                if (!(obj instanceof AbstractC0626i)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    c0632o.D(length);
                    c0632o.o(bArr, 0, length);
                    break;
                } else {
                    c0632o.r((AbstractC0626i) obj);
                    break;
                }
            case 12:
                c0632o.D(((Integer) obj).intValue());
                break;
            case 13:
                c0632o.x(((Integer) obj).intValue());
                break;
            case 14:
                c0632o.t(((Integer) obj).intValue());
                break;
            case 15:
                c0632o.v(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                c0632o.D((intValue >> 31) ^ (intValue << 1));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                c0632o.F((longValue >> 63) ^ (longValue << 1));
                break;
        }
    }

    public final void a() {
        if (this.f5786b) {
            return;
        }
        a0 a0Var = this.f5785a;
        int size = a0Var.f5705S.size();
        for (int i5 = 0; i5 < size; i5++) {
            Map.Entry c6 = a0Var.c(i5);
            if (c6.getValue() instanceof AbstractC0641y) {
                AbstractC0641y abstractC0641y = (AbstractC0641y) c6.getValue();
                abstractC0641y.getClass();
                V v3 = V.f5691c;
                v3.getClass();
                v3.a(abstractC0641y.getClass()).b(abstractC0641y);
                abstractC0641y.h();
            }
        }
        if (!a0Var.f5707U) {
            if (a0Var.f5705S.size() > 0) {
                a0Var.c(0).getKey().getClass();
                throw new ClassCastException();
            }
            Iterator it = a0Var.d().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!a0Var.f5707U) {
            a0Var.f5706T = a0Var.f5706T.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(a0Var.f5706T);
            a0Var.f5709W = a0Var.f5709W.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(a0Var.f5709W);
            a0Var.f5707U = true;
        }
        this.f5786b = true;
    }

    public final Object clone() {
        C0636t c0636t = new C0636t();
        a0 a0Var = this.f5785a;
        if (a0Var.f5705S.size() > 0) {
            Map.Entry c6 = a0Var.c(0);
            if (c6.getKey() != null) {
                throw new ClassCastException();
            }
            c6.getValue();
            throw null;
        }
        Iterator it = a0Var.d().iterator();
        if (!it.hasNext()) {
            return c0636t;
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
        if (obj instanceof C0636t) {
            return this.f5785a.equals(((C0636t) obj).f5785a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5785a.hashCode();
    }

    public C0636t(int i5) {
        a();
        a();
    }
}
