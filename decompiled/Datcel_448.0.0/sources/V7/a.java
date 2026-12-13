package V7;

import Q7.A;
import Q7.B;
import Q7.B0;
import Q7.C0;
import Q7.C0242v;
import Q7.E;
import Q7.G0;
import Q7.InterfaceC0226g0;
import Q7.X;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x7.C1498g;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: c, reason: collision with root package name */
    public static final v f7114c;

    /* renamed from: d, reason: collision with root package name */
    public static final v f7115d;

    /* renamed from: a, reason: collision with root package name */
    public static final v f7112a = new v("NO_DECISION", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final v f7113b = new v("CLOSED", 0);

    /* renamed from: e, reason: collision with root package name */
    public static final v f7116e = new v("CONDITION_FALSE", 0);

    /* renamed from: f, reason: collision with root package name */
    public static final v f7117f = new v("NO_THREAD_ELEMENTS", 0);

    static {
        int i9 = 0;
        f7114c = new v("UNDEFINED", i9);
        f7115d = new v("REUSABLE_CLAIMED", i9);
    }

    public static final Object a(t tVar, long j9, I7.p pVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (tVar.f7152c >= j9 && !tVar.d()) {
                return tVar;
            }
            Object obj = d.f7120a.get(tVar);
            v vVar = f7113b;
            if (obj == vVar) {
                return vVar;
            }
            t tVar2 = (t) ((d) obj);
            if (tVar2 == null) {
                tVar2 = (t) pVar.invoke(Long.valueOf(tVar.f7152c + 1), tVar);
                do {
                    atomicReferenceFieldUpdater = d.f7120a;
                    if (atomicReferenceFieldUpdater.compareAndSet(tVar, null, tVar2)) {
                        if (tVar.d()) {
                            tVar.e();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(tVar) == null);
            }
            tVar = tVar2;
        }
    }

    public static final t b(Object obj) {
        if (obj != f7113b) {
            return (t) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final void c(Throwable th, z7.k kVar) {
        Throwable runtimeException;
        Iterator it = f.f7123a.iterator();
        while (it.hasNext()) {
            try {
                ((R7.b) it.next()).c(th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    android.support.v4.media.session.b.a(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            android.support.v4.media.session.b.a(th, new g(kVar));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    public static final boolean d(Object obj) {
        return obj == f7113b;
    }

    public static final Object e(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void f(z7.k kVar, Object obj) {
        if (obj == f7117f) {
            return;
        }
        if (!(obj instanceof z)) {
            Object fold = kVar.fold(null, x.f7158c);
            kotlin.jvm.internal.k.d(fold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            U4.e.n(fold);
            throw null;
        }
        z zVar = (z) obj;
        B0[] b0Arr = zVar.f7164b;
        int length = b0Arr.length - 1;
        if (length < 0) {
            return;
        }
        B0 b02 = b0Arr[length];
        kotlin.jvm.internal.k.c(null);
        Object obj2 = zVar.f7163a[length];
        throw null;
    }

    public static final void g(Object obj, InterfaceC1572f interfaceC1572f) {
        if (!(interfaceC1572f instanceof h)) {
            interfaceC1572f.resumeWith(obj);
            return;
        }
        h hVar = (h) interfaceC1572f;
        Throwable a2 = C1498g.a(obj);
        Object c0242v = a2 == null ? obj : new C0242v(a2, false);
        B7.c cVar = hVar.f7127e;
        cVar.getContext();
        A a4 = hVar.f7126d;
        if (a4.d()) {
            hVar.f7128f = c0242v;
            hVar.f5528c = 1;
            a4.c(cVar.getContext(), hVar);
            return;
        }
        X a6 = C0.a();
        if (a6.f5545c >= 4294967296L) {
            hVar.f7128f = c0242v;
            hVar.f5528c = 1;
            y7.e eVar = a6.f5547e;
            if (eVar == null) {
                eVar = new y7.e();
                a6.f5547e = eVar;
            }
            eVar.addLast(hVar);
            return;
        }
        a6.g(true);
        try {
            InterfaceC0226g0 interfaceC0226g0 = (InterfaceC0226g0) cVar.getContext().get(B.f5504b);
            if (interfaceC0226g0 == null || interfaceC0226g0.isActive()) {
                Object obj2 = hVar.f7129t;
                z7.k context = cVar.getContext();
                Object l = l(context, obj2);
                G0 w9 = l != f7117f ? E.w(cVar, context, l) : null;
                try {
                    cVar.resumeWith(obj);
                } finally {
                    if (w9 == null || w9.R()) {
                        f(context, l);
                    }
                }
            } else {
                CancellationException cancellationException = interfaceC0226g0.getCancellationException();
                hVar.b(c0242v, cancellationException);
                hVar.resumeWith(p8.a.e(cancellationException));
            }
            while (a6.i()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long i(String str, long j9, long j10, long j11) {
        String str2;
        Long l;
        int i9;
        int i10;
        int i11;
        int i12 = w.f7156a;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j9;
        }
        int length = str2.length();
        if (length != 0) {
            int i13 = 0;
            char charAt = str2.charAt(0);
            long j12 = -9223372036854775807L;
            if (kotlin.jvm.internal.k.h(charAt, 48) < 0) {
                if (length != 1) {
                    if (charAt == '+') {
                        i9 = 0;
                        i13 = 1;
                        boolean z8 = true;
                        long j13 = 0;
                        long j14 = -256204778801521550L;
                        while (i13 < length) {
                            boolean z9 = z8;
                            int digit = Character.digit((int) str2.charAt(i13), 10);
                            if (digit >= 0) {
                                if (j13 >= j14) {
                                    i10 = length;
                                    i11 = i13;
                                } else if (j14 == -256204778801521550L) {
                                    i10 = length;
                                    i11 = i13;
                                    j14 = j12 / 10;
                                    if (j13 < j14) {
                                    }
                                }
                                long j15 = j13 * 10;
                                long j16 = digit;
                                if (j15 >= j12 + j16) {
                                    j13 = j15 - j16;
                                    i13 = i11 + 1;
                                    z8 = z9;
                                    length = i10;
                                }
                            }
                        }
                        if (i9 == 0) {
                            j13 = -j13;
                        }
                        l = Long.valueOf(j13);
                        if (l == null) {
                            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
                        }
                        long longValue = l.longValue();
                        if (j10 <= longValue && longValue <= j11) {
                            return longValue;
                        }
                        throw new IllegalStateException(("System property '" + str + "' should be in range " + j10 + ".." + j11 + ", but is '" + longValue + '\'').toString());
                    }
                    if (charAt == '-') {
                        j12 = Long.MIN_VALUE;
                        i13 = 1;
                    }
                }
            }
            i9 = i13;
            boolean z82 = true;
            long j132 = 0;
            long j142 = -256204778801521550L;
            while (i13 < length) {
            }
            if (i9 == 0) {
            }
            l = Long.valueOf(j132);
            if (l == null) {
            }
        }
        l = null;
        if (l == null) {
        }
    }

    public static int j(int i9, int i10, String str) {
        return (int) i(str, i9, 1, (i10 & 8) != 0 ? com.google.android.gms.common.api.f.API_PRIORITY_OTHER : 2097150);
    }

    public static final Object k(z7.k kVar) {
        Object fold = kVar.fold(0, x.f7157b);
        kotlin.jvm.internal.k.c(fold);
        return fold;
    }

    public static final Object l(z7.k kVar, Object obj) {
        if (obj == null) {
            obj = k(kVar);
        }
        if (obj == 0) {
            return f7117f;
        }
        if (obj instanceof Integer) {
            return kVar.fold(new z(((Number) obj).intValue(), kVar), x.f7159d);
        }
        U4.e.n(obj);
        throw null;
    }
}
