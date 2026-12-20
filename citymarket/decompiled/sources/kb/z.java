package kb;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class z {

    /* renamed from: c, reason: collision with root package name */
    private static final int f30295c;

    /* renamed from: d, reason: collision with root package name */
    private static final AtomicReference[] f30296d;

    /* renamed from: e, reason: collision with root package name */
    public static final z f30297e = new z();

    /* renamed from: a, reason: collision with root package name */
    private static final int f30293a = 65536;

    /* renamed from: b, reason: collision with root package name */
    private static final y f30294b = new y(new byte[0], 0, 0, false, false);

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f30295c = highestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i10 = 0; i10 < highestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference();
        }
        f30296d = atomicReferenceArr;
    }

    private z() {
    }

    private final AtomicReference a() {
        Thread currentThread = Thread.currentThread();
        aa.k.e(currentThread, "Thread.currentThread()");
        return f30296d[(int) (currentThread.getId() & (f30295c - 1))];
    }

    public static final void b(y yVar) {
        aa.k.f(yVar, "segment");
        if (!(yVar.f30291f == null && yVar.f30292g == null)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (yVar.f30289d) {
            return;
        }
        AtomicReference a10 = f30297e.a();
        y yVar2 = (y) a10.get();
        if (yVar2 == f30294b) {
            return;
        }
        int i10 = yVar2 != null ? yVar2.f30288c : 0;
        if (i10 >= f30293a) {
            return;
        }
        yVar.f30291f = yVar2;
        yVar.f30287b = 0;
        yVar.f30288c = i10 + 8192;
        if (com.fasterxml.jackson.core.sym.a.a(a10, yVar2, yVar)) {
            return;
        }
        yVar.f30291f = null;
    }

    public static final y c() {
        AtomicReference a10 = f30297e.a();
        y yVar = f30294b;
        y yVar2 = (y) a10.getAndSet(yVar);
        if (yVar2 == yVar) {
            return new y();
        }
        if (yVar2 == null) {
            a10.set(null);
            return new y();
        }
        a10.set(yVar2.f30291f);
        yVar2.f30291f = null;
        yVar2.f30288c = 0;
        return yVar2;
    }
}
