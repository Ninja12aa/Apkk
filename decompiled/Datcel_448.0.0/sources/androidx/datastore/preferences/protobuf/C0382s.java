package androidx.datastore.preferences.protobuf;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;

/* renamed from: androidx.datastore.preferences.protobuf.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0382s {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f9001c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Z f9002a = Z.f();

    /* renamed from: b, reason: collision with root package name */
    public boolean f9003b;

    static {
        new C0382s(0);
    }

    public C0382s() {
    }

    public static void b(C0378n c0378n, s0 s0Var, int i9, Object obj) {
        if (s0Var == s0.f9005d) {
            c0378n.e0(i9, 3);
            ((AbstractC0365a) obj).b(c0378n);
            c0378n.e0(i9, 4);
        }
        c0378n.e0(i9, s0Var.f9009b);
        switch (s0Var.ordinal()) {
            case 0:
                c0378n.Y(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                c0378n.W(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                c0378n.i0(((Long) obj).longValue());
                break;
            case 3:
                c0378n.i0(((Long) obj).longValue());
                break;
            case 4:
                c0378n.a0(((Integer) obj).intValue());
                break;
            case 5:
                c0378n.Y(((Long) obj).longValue());
                break;
            case 6:
                c0378n.W(((Integer) obj).intValue());
                break;
            case 7:
                c0378n.Q(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof AbstractC0373i)) {
                    c0378n.d0((String) obj);
                    break;
                } else {
                    c0378n.U((AbstractC0373i) obj);
                    break;
                }
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                ((AbstractC0365a) obj).b(c0378n);
                break;
            case 10:
                AbstractC0365a abstractC0365a = (AbstractC0365a) obj;
                c0378n.getClass();
                c0378n.g0(((AbstractC0387x) abstractC0365a).a(null));
                abstractC0365a.b(c0378n);
                break;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                if (!(obj instanceof AbstractC0373i)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    c0378n.g0(length);
                    c0378n.R(bArr, 0, length);
                    break;
                } else {
                    c0378n.U((AbstractC0373i) obj);
                    break;
                }
            case 12:
                c0378n.g0(((Integer) obj).intValue());
                break;
            case 13:
                c0378n.a0(((Integer) obj).intValue());
                break;
            case 14:
                c0378n.W(((Integer) obj).intValue());
                break;
            case 15:
                c0378n.Y(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                c0378n.g0((intValue >> 31) ^ (intValue << 1));
                break;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                long longValue = ((Long) obj).longValue();
                c0378n.i0((longValue >> 63) ^ (longValue << 1));
                break;
        }
    }

    public final void a() {
        if (this.f9003b) {
            return;
        }
        Z z8 = this.f9002a;
        int size = z8.f8923a.size();
        for (int i9 = 0; i9 < size; i9++) {
            Map.Entry c3 = z8.c(i9);
            if (c3.getValue() instanceof AbstractC0387x) {
                AbstractC0387x abstractC0387x = (AbstractC0387x) c3.getValue();
                abstractC0387x.getClass();
                U u6 = U.f8909c;
                u6.getClass();
                u6.a(abstractC0387x.getClass()).b(abstractC0387x);
                abstractC0387x.h();
            }
        }
        if (!z8.f8925c) {
            if (z8.f8923a.size() > 0) {
                z8.c(0).getKey().getClass();
                throw new ClassCastException();
            }
            Iterator it = z8.d().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!z8.f8925c) {
            z8.f8924b = z8.f8924b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(z8.f8924b);
            z8.f8927e = z8.f8927e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(z8.f8927e);
            z8.f8925c = true;
        }
        this.f9003b = true;
    }

    public final Object clone() {
        C0382s c0382s = new C0382s();
        Z z8 = this.f9002a;
        if (z8.f8923a.size() > 0) {
            Map.Entry c3 = z8.c(0);
            if (c3.getKey() != null) {
                throw new ClassCastException();
            }
            c3.getValue();
            throw null;
        }
        Iterator it = z8.d().iterator();
        if (!it.hasNext()) {
            return c0382s;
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
        if (obj instanceof C0382s) {
            return this.f9002a.equals(((C0382s) obj).f9002a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9002a.hashCode();
    }

    public C0382s(int i9) {
        a();
        a();
    }
}
