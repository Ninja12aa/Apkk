package C4;

import N4.W;
import N4.X;
import N4.Y;
import N4.b0;
import N4.d0;
import N4.e0;
import N4.f0;
import N4.g0;
import N4.r0;
import com.google.crypto.tink.internal.w;
import com.google.crypto.tink.shaded.protobuf.AbstractC0585a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0607x;
import com.google.crypto.tink.shaded.protobuf.C0592h;
import com.google.crypto.tink.shaded.protobuf.C0596l;
import com.google.crypto.tink.shaded.protobuf.D;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Iterator;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: c, reason: collision with root package name */
    public static final f f1088c;

    /* renamed from: d, reason: collision with root package name */
    public static final f f1089d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f1090e;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1091a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1092b;

    static {
        int i9 = 0;
        f1088c = new f("ENABLED", i9);
        f1089d = new f("DISABLED", i9);
        f1090e = new f("DESTROYED", i9);
    }

    public /* synthetic */ f(Object obj, int i9) {
        this.f1091a = i9;
        this.f1092b = obj;
    }

    public synchronized void a(b0 b0Var) {
        f0 b9;
        synchronized (this) {
            b9 = b(o.e(b0Var), b0Var.A());
        }
        d0 d0Var = (d0) this.f1092b;
        d0Var.e();
        g0.x((g0) d0Var.f10919b, b9);
    }

    public synchronized f0 b(Y y8, r0 r0Var) {
        int a2;
        synchronized (this) {
            a2 = w.a();
            while (d(a2)) {
                a2 = w.a();
            }
        }
        return (f0) r1.b();
        if (r0Var == r0.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException("unknown output prefix type");
        }
        e0 F5 = f0.F();
        F5.e();
        f0.w((f0) F5.f10919b, y8);
        F5.e();
        f0.z((f0) F5.f10919b, a2);
        F5.e();
        f0.y((f0) F5.f10919b);
        F5.e();
        f0.x((f0) F5.f10919b, r0Var);
        return (f0) F5.b();
    }

    public synchronized s3.k c() {
        return s3.k.A((g0) ((d0) this.f1092b).b());
    }

    public synchronized boolean d(int i9) {
        Iterator it = Collections.unmodifiableList(((g0) ((d0) this.f1092b).f10919b).A()).iterator();
        while (it.hasNext()) {
            if (((f0) it.next()).B() == i9) {
                return true;
            }
        }
        return false;
    }

    public Y e(AbstractC0593i abstractC0593i) {
        com.google.crypto.tink.internal.h hVar = (com.google.crypto.tink.internal.h) this.f1092b;
        try {
            com.google.crypto.tink.internal.g d4 = hVar.d();
            AbstractC0585a g2 = d4.g(abstractC0593i);
            d4.k(g2);
            AbstractC0585a a2 = d4.a(g2);
            W D8 = Y.D();
            String b9 = hVar.b();
            D8.e();
            Y.w((Y) D8.f10919b, b9);
            try {
                int b10 = ((AbstractC0607x) a2).b(null);
                byte[] bArr = new byte[b10];
                C0596l c0596l = new C0596l(bArr, b10);
                a2.f(c0596l);
                if (c0596l.f10893e - c0596l.f10894f != 0) {
                    throw new IllegalStateException("Did not write as much data as expected.");
                }
                C0592h c0592h = new C0592h(bArr);
                D8.e();
                Y.x((Y) D8.f10919b, c0592h);
                X e9 = hVar.e();
                D8.e();
                Y.y((Y) D8.f10919b, e9);
                return (Y) D8.b();
            } catch (IOException e10) {
                throw new RuntimeException(a2.c("ByteString"), e10);
            }
        } catch (D e11) {
            throw new GeneralSecurityException("Unexpected proto", e11);
        }
    }

    public String toString() {
        switch (this.f1091a) {
            case 0:
                return (String) this.f1092b;
            default:
                return super.toString();
        }
    }

    public f(com.google.crypto.tink.internal.h hVar, Class cls) {
        this.f1091a = 2;
        if (!hVar.f10759b.keySet().contains(cls) && !Void.class.equals(cls)) {
            throw new IllegalArgumentException(AbstractC1330t.e("Given internalKeyMananger ", hVar.toString(), " does not support primitive class ", cls.getName()));
        }
        this.f1092b = hVar;
    }
}
