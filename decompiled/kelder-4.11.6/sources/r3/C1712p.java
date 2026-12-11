package r3;

import Y2.AbstractC0474m0;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* renamed from: r3.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1712p extends AbstractC0474m0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f11674a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f11675b;

    /* renamed from: c, reason: collision with root package name */
    public static final long f11676c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f11677d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f11678e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f11679f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e6) {
                throw new RuntimeException("Could not initialize intrinsics", e6.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new C1711o());
        }
        try {
            f11676c = unsafe.objectFieldOffset(r.class.getDeclaredField("U"));
            f11675b = unsafe.objectFieldOffset(r.class.getDeclaredField("T"));
            f11677d = unsafe.objectFieldOffset(r.class.getDeclaredField("S"));
            f11678e = unsafe.objectFieldOffset(C1713q.class.getDeclaredField("a"));
            f11679f = unsafe.objectFieldOffset(C1713q.class.getDeclaredField("b"));
            f11674a = unsafe;
        } catch (NoSuchFieldException e7) {
            throw new RuntimeException(e7);
        }
    }

    @Override // Y2.AbstractC0474m0
    public final boolean a(r rVar, C1703g c1703g, C1703g c1703g2) {
        return AbstractC1709m.a(f11674a, rVar, f11675b, c1703g, c1703g2);
    }

    @Override // Y2.AbstractC0474m0
    public final boolean b(r rVar, Object obj, Object obj2) {
        return AbstractC1710n.a(f11674a, rVar, f11677d, obj, obj2);
    }

    @Override // Y2.AbstractC0474m0
    public final boolean c(r rVar, C1713q c1713q, C1713q c1713q2) {
        return AbstractC1708l.a(f11674a, rVar, f11676c, c1713q, c1713q2);
    }

    @Override // Y2.AbstractC0474m0
    public final C1703g d(r rVar) {
        C1703g c1703g;
        C1703g c1703g2 = C1703g.f11668d;
        do {
            c1703g = rVar.f11688T;
            if (c1703g2 == c1703g) {
                break;
            }
        } while (!a(rVar, c1703g, c1703g2));
        return c1703g;
    }

    @Override // Y2.AbstractC0474m0
    public final C1713q e(r rVar) {
        C1713q c1713q;
        C1713q c1713q2 = C1713q.f11680c;
        do {
            c1713q = rVar.f11689U;
            if (c1713q2 == c1713q) {
                break;
            }
        } while (!c(rVar, c1713q, c1713q2));
        return c1713q;
    }

    @Override // Y2.AbstractC0474m0
    public final void f(C1713q c1713q, C1713q c1713q2) {
        f11674a.putObject(c1713q, f11679f, c1713q2);
    }

    @Override // Y2.AbstractC0474m0
    public final void g(C1713q c1713q, Thread thread) {
        f11674a.putObject(c1713q, f11678e, thread);
    }
}
