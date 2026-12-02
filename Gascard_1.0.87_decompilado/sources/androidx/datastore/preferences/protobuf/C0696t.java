package androidx.datastore.preferences.protobuf;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.datastore.preferences.protobuf.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0696t {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f5966c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final e0 f5967a = e0.f();

    /* renamed from: b, reason: collision with root package name */
    public boolean f5968b;

    static {
        new C0696t(0);
    }

    public C0696t() {
    }

    public static void b(C0691n c0691n, x0 x0Var, int i6, Object obj) {
        if (x0Var == x0.GROUP) {
            c0691n.B(i6, 3);
            ((AbstractC0678a) obj).b(c0691n);
            c0691n.B(i6, 4);
            return;
        }
        c0691n.B(i6, x0Var.b());
        switch (AbstractC0695s.f5964b[x0Var.ordinal()]) {
            case 1:
                c0691n.v(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 2:
                c0691n.t(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 3:
                c0691n.F(((Long) obj).longValue());
                return;
            case 4:
                c0691n.F(((Long) obj).longValue());
                return;
            case 5:
                c0691n.x(((Integer) obj).intValue());
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                c0691n.v(((Long) obj).longValue());
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                c0691n.t(((Integer) obj).intValue());
                return;
            case 8:
                c0691n.n(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 9:
                ((AbstractC0678a) obj).b(c0691n);
                return;
            case 10:
                AbstractC0678a abstractC0678a = (AbstractC0678a) obj;
                c0691n.getClass();
                c0691n.D(((B) abstractC0678a).a(null));
                abstractC0678a.b(c0691n);
                return;
            case 11:
                if (obj instanceof C0684g) {
                    c0691n.r((C0684g) obj);
                    return;
                } else {
                    c0691n.A((String) obj);
                    return;
                }
            case 12:
                if (obj instanceof C0684g) {
                    c0691n.r((C0684g) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                c0691n.D(length);
                c0691n.o(bArr, 0, length);
                return;
            case 13:
                c0691n.D(((Integer) obj).intValue());
                return;
            case 14:
                c0691n.t(((Integer) obj).intValue());
                return;
            case 15:
                c0691n.v(((Long) obj).longValue());
                return;
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                int intValue = ((Integer) obj).intValue();
                c0691n.D((intValue >> 31) ^ (intValue << 1));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                c0691n.F((longValue >> 63) ^ (longValue << 1));
                return;
            case 18:
                c0691n.x(((Integer) obj).intValue());
                return;
            default:
                return;
        }
    }

    public final void a() {
        Map unmodifiableMap;
        Map unmodifiableMap2;
        if (this.f5968b) {
            return;
        }
        e0 e0Var = this.f5967a;
        int size = e0Var.f5895H.size();
        for (int i6 = 0; i6 < size; i6++) {
            Map.Entry c6 = e0Var.c(i6);
            if (c6.getValue() instanceof B) {
                B b6 = (B) c6.getValue();
                b6.getClass();
                Z z3 = Z.f5873c;
                z3.getClass();
                z3.a(b6.getClass()).b(b6);
                b6.h();
            }
        }
        if (!e0Var.f5897M) {
            if (e0Var.f5895H.size() <= 0) {
                Iterator it = e0Var.d().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    throw new ClassCastException();
                }
            } else {
                e0Var.c(0).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!e0Var.f5897M) {
            if (e0Var.f5896L.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = Collections.unmodifiableMap(e0Var.f5896L);
            }
            e0Var.f5896L = unmodifiableMap;
            if (e0Var.f5899X.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = Collections.unmodifiableMap(e0Var.f5899X);
            }
            e0Var.f5899X = unmodifiableMap2;
            e0Var.f5897M = true;
        }
        this.f5968b = true;
    }

    public final Object clone() {
        C0696t c0696t = new C0696t();
        e0 e0Var = this.f5967a;
        if (e0Var.f5895H.size() <= 0) {
            Iterator it = e0Var.d().iterator();
            if (!it.hasNext()) {
                return c0696t;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() == null) {
                entry.getValue();
                throw null;
            }
            throw new ClassCastException();
        }
        Map.Entry c6 = e0Var.c(0);
        if (c6.getKey() == null) {
            c6.getValue();
            throw null;
        }
        throw new ClassCastException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0696t)) {
            return false;
        }
        return this.f5967a.equals(((C0696t) obj).f5967a);
    }

    public final int hashCode() {
        return this.f5967a.hashCode();
    }

    public C0696t(int i6) {
        a();
        a();
    }
}
