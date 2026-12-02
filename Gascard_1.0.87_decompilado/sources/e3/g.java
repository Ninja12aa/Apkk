package e3;

import B0.AbstractC0050m;
import com.google.crypto.tink.shaded.protobuf.A;
import com.google.crypto.tink.shaded.protobuf.AbstractC0873a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import com.google.crypto.tink.shaded.protobuf.C0879g;
import com.google.crypto.tink.shaded.protobuf.C0884l;
import com.google.crypto.tink.shaded.protobuf.G;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import l3.w;
import q3.A0;
import q3.C1611u0;
import q3.C1615w0;
import q3.E0;
import q3.EnumC1613v0;
import q3.EnumC1617x0;
import q3.F0;
import q3.G0;
import q3.H0;
import q3.X0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: c, reason: collision with root package name */
    public static final g f7325c;

    /* renamed from: d, reason: collision with root package name */
    public static final g f7326d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f7327e;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7328a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7329b;

    static {
        int i6 = 0;
        f7325c = new g(i6, "ENABLED");
        f7326d = new g(i6, "DISABLED");
        f7327e = new g(i6, "DESTROYED");
    }

    public /* synthetic */ g(int i6, Object obj) {
        this.f7328a = i6;
        this.f7329b = obj;
    }

    public synchronized void a(A0 a02) {
        G0 b6;
        synchronized (this) {
            b6 = b(s.e(a02), a02.A());
        }
        E0 e02 = (E0) this.f7329b;
        e02.e();
        H0.x((H0) e02.f7077L, b6);
    }

    public synchronized G0 b(C1615w0 c1615w0, X0 x02) {
        int a6;
        synchronized (this) {
            a6 = w.a();
            while (d(a6)) {
                a6 = w.a();
            }
        }
        return (G0) r1.b();
        if (x02 != X0.UNKNOWN_PREFIX) {
            F0 F6 = G0.F();
            F6.e();
            G0.w((G0) F6.f7077L, c1615w0);
            F6.e();
            G0.z((G0) F6.f7077L, a6);
            EnumC1617x0 enumC1617x0 = EnumC1617x0.ENABLED;
            F6.e();
            G0.y((G0) F6.f7077L, enumC1617x0);
            F6.e();
            G0.x((G0) F6.f7077L, x02);
            return (G0) F6.b();
        }
        throw new GeneralSecurityException("unknown output prefix type");
    }

    public synchronized m c() {
        return m.H((H0) ((E0) this.f7329b).b());
    }

    public synchronized boolean d(int i6) {
        Iterator it = Collections.unmodifiableList(((H0) ((E0) this.f7329b).f7077L).A()).iterator();
        while (it.hasNext()) {
            if (((G0) it.next()).B() == i6) {
                return true;
            }
        }
        return false;
    }

    public C1615w0 e(AbstractC0880h abstractC0880h) {
        l3.e eVar = (l3.e) this.f7329b;
        try {
            AbstractC0050m e5 = eVar.e();
            AbstractC0873a l4 = e5.l(abstractC0880h);
            e5.n(l4);
            AbstractC0873a b6 = e5.b(l4);
            C1611u0 D4 = C1615w0.D();
            String c6 = eVar.c();
            D4.e();
            C1615w0.w((C1615w0) D4.f7077L, c6);
            try {
                int b7 = ((A) b6).b(null);
                byte[] bArr = new byte[b7];
                C0884l c0884l = new C0884l(bArr, b7);
                b6.f(c0884l);
                if (c0884l.f7046c - c0884l.f7047d == 0) {
                    C0879g c0879g = new C0879g(bArr);
                    D4.e();
                    C1615w0.x((C1615w0) D4.f7077L, c0879g);
                    EnumC1613v0 f2 = eVar.f();
                    D4.e();
                    C1615w0.y((C1615w0) D4.f7077L, f2);
                    return (C1615w0) D4.b();
                }
                throw new IllegalStateException("Did not write as much data as expected.");
            } catch (IOException e6) {
                throw new RuntimeException(b6.c("ByteString"), e6);
            }
        } catch (G e7) {
            throw new GeneralSecurityException("Unexpected proto", e7);
        }
    }

    public String toString() {
        switch (this.f7328a) {
            case 0:
                return (String) this.f7329b;
            default:
                return super.toString();
        }
    }

    public g(l3.e eVar, Class cls) {
        this.f7328a = 2;
        if (!((Map) eVar.f11505c).keySet().contains(cls) && !Void.class.equals(cls)) {
            throw new IllegalArgumentException("Given internalKeyMananger " + eVar.toString() + " does not support primitive class " + cls.getName());
        }
        this.f7329b = eVar;
    }
}
