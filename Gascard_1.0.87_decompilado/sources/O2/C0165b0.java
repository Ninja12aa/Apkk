package O2;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0165b0 extends AbstractC0300o5 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f2758a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f2759b;

    /* renamed from: c, reason: collision with root package name */
    public static final long f2760c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f2761d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f2762e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f2763f;

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.security.PrivilegedExceptionAction] */
    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e5) {
                throw new RuntimeException("Could not initialize intrinsics", e5.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged((PrivilegedExceptionAction) new Object());
        }
        try {
            f2760c = unsafe.objectFieldOffset(AbstractC0185d0.class.getDeclaredField("M"));
            f2759b = unsafe.objectFieldOffset(AbstractC0185d0.class.getDeclaredField("L"));
            f2761d = unsafe.objectFieldOffset(AbstractC0185d0.class.getDeclaredField("H"));
            f2762e = unsafe.objectFieldOffset(C0175c0.class.getDeclaredField("a"));
            f2763f = unsafe.objectFieldOffset(C0175c0.class.getDeclaredField("b"));
            f2758a = unsafe;
        } catch (NoSuchFieldException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // O2.AbstractC0300o5
    public final V a(AbstractC0185d0 abstractC0185d0) {
        V v6;
        V v7 = V.f2661d;
        do {
            v6 = abstractC0185d0.f2785L;
            if (v7 == v6) {
                break;
            }
        } while (!e(abstractC0185d0, v6, v7));
        return v6;
    }

    @Override // O2.AbstractC0300o5
    public final C0175c0 b(AbstractC0185d0 abstractC0185d0) {
        C0175c0 c0175c0;
        C0175c0 c0175c02 = C0175c0.f2768c;
        do {
            c0175c0 = abstractC0185d0.f2786M;
            if (c0175c02 == c0175c0) {
                break;
            }
        } while (!g(abstractC0185d0, c0175c0, c0175c02));
        return c0175c0;
    }

    @Override // O2.AbstractC0300o5
    public final void c(C0175c0 c0175c0, C0175c0 c0175c02) {
        f2758a.putObject(c0175c0, f2763f, c0175c02);
    }

    @Override // O2.AbstractC0300o5
    public final void d(C0175c0 c0175c0, Thread thread) {
        f2758a.putObject(c0175c0, f2762e, thread);
    }

    @Override // O2.AbstractC0300o5
    public final boolean e(AbstractC0185d0 abstractC0185d0, V v6, V v7) {
        return AbstractC0205f0.a(f2758a, abstractC0185d0, f2759b, v6, v7);
    }

    @Override // O2.AbstractC0300o5
    public final boolean f(AbstractC0185d0 abstractC0185d0, Object obj, Object obj2) {
        return AbstractC0205f0.a(f2758a, abstractC0185d0, f2761d, obj, obj2);
    }

    @Override // O2.AbstractC0300o5
    public final boolean g(AbstractC0185d0 abstractC0185d0, C0175c0 c0175c0, C0175c0 c0175c02) {
        return AbstractC0205f0.a(f2758a, abstractC0185d0, f2760c, c0175c0, c0175c02);
    }
}
