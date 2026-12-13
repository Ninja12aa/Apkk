package c0;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0485c0 extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public C0465K f9604a;

    /* renamed from: b, reason: collision with root package name */
    public int f9605b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J5.B f9606c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0485c0(J5.B b9, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f9606c = b9;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new C0485c0(this.f9606c, interfaceC1572f);
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0485c0) create((Q7.C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00aa, code lost:
    
        if (r3 != S7.e.f6331n) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ac, code lost:
    
        r13 = Q7.E.k(a.AbstractC0345a.m(r17));
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b4, code lost:
    
        r3 = r8.z(r9, r10, r11, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b8, code lost:
    
        if (r3 != r4) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ba, code lost:
    
        r13.a(r9, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0149, code lost:
    
        r3 = r13.q();
        r4 = A7.a.f168a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0157, code lost:
    
        if (r3 != r0) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bf, code lost:
    
        if (r3 != r6) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c7, code lost:
    
        if (r11 >= r8.o()) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c9, code lost:
    
        r9.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d0, code lost:
    
        r3 = (S7.k) r7.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00df, code lost:
    
        if (r8.q(r14.get(r8), true) == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ee, code lost:
    
        r11 = r15.getAndIncrement(r8);
        r6 = S7.e.f6321b;
        r9 = r11 / r6;
        r6 = (int) (r11 % r6);
        r18 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0100, code lost:
    
        if (r3.f7152c == r9) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0102, code lost:
    
        r4 = r8.k(r9, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0106, code lost:
    
        if (r4 != null) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x010b, code lost:
    
        r9 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0110, code lost:
    
        r3 = r8.z(r9, r6, r11, r13);
        r4 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0117, code lost:
    
        if (r3 != S7.e.m) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x011f, code lost:
    
        if (r3 != S7.e.f6332o) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0127, code lost:
    
        if (r11 >= r8.o()) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0129, code lost:
    
        r4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x012c, code lost:
    
        r5 = r18;
        r3 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0132, code lost:
    
        if (r3 == S7.e.f6331n) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0134, code lost:
    
        r4.a();
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0138, code lost:
    
        r13.y(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0143, code lost:
    
        throw new java.lang.IllegalStateException(r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0119, code lost:
    
        r13.a(r4, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0108, code lost:
    
        r5 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x010e, code lost:
    
        r9 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00e1, code lost:
    
        r13.resumeWith(p8.a.e(r8.m()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0144, code lost:
    
        r9.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0147, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00cd, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0150, code lost:
    
        r13.x();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0153, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0154, code lost:
    
        r9.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0184 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0166 -> B:6:0x0168). Please report as a decompilation issue!!! */
    @Override // B7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        J5.B b9;
        Object obj2;
        C0465K c0465k;
        J5.B b10;
        S7.c cVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        Object obj3 = A7.a.f168a;
        int i9 = this.f9605b;
        boolean z8 = true;
        J5.B b11 = this.f9606c;
        if (i9 == 0) {
            p8.a.B(obj);
            if (((AtomicInteger) ((androidx.lifecycle.G) b11.f3833e).f9048b).get() <= 0) {
                throw new IllegalStateException("Check failed.");
            }
            Q7.E.g(((Q7.C) b11.f3830b).a());
            c0465k = (C0465K) b11.f3831c;
            cVar = (S7.c) b11.f3832d;
            this.f9604a = c0465k;
            this.f9605b = z8 ? 1 : 0;
            cVar.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = S7.c.f6314t;
            S7.k kVar = (S7.k) atomicReferenceFieldUpdater.get(cVar);
            while (true) {
                atomicLongFieldUpdater = S7.c.f6309b;
                if (!cVar.q(atomicLongFieldUpdater.get(cVar), z8)) {
                }
                b11 = b9;
                z8 = true;
            }
            return obj3;
        }
        if (i9 == 1) {
            c0465k = this.f9604a;
            p8.a.B(obj);
            obj2 = obj;
            b9 = b11;
            this.f9604a = null;
            this.f9605b = 2;
            if (c0465k.invoke(obj2, this) != obj3) {
                b10 = b9;
                if (((AtomicInteger) ((androidx.lifecycle.G) b10.f3833e).f9048b).decrementAndGet() != 0) {
                }
            }
            return obj3;
        }
        if (i9 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p8.a.B(obj);
        b10 = b11;
        if (((AtomicInteger) ((androidx.lifecycle.G) b10.f3833e).f9048b).decrementAndGet() != 0) {
            return C1502k.f17666a;
        }
        b11 = b10;
        z8 = true;
        Q7.E.g(((Q7.C) b11.f3830b).a());
        c0465k = (C0465K) b11.f3831c;
        cVar = (S7.c) b11.f3832d;
        this.f9604a = c0465k;
        this.f9605b = z8 ? 1 : 0;
        cVar.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = S7.c.f6314t;
        S7.k kVar2 = (S7.k) atomicReferenceFieldUpdater2.get(cVar);
        while (true) {
            atomicLongFieldUpdater = S7.c.f6309b;
            if (!cVar.q(atomicLongFieldUpdater.get(cVar), z8)) {
                Throwable m = cVar.m();
                int i10 = V7.u.f7153a;
                throw m;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = S7.c.f6310c;
            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(cVar);
            b9 = b11;
            long j9 = S7.e.f6321b;
            long j10 = andIncrement / j9;
            int i11 = (int) (andIncrement % j9);
            if (kVar2.f7152c != j10) {
                S7.k k2 = cVar.k(j10, kVar2);
                if (k2 == null) {
                    continue;
                    b11 = b9;
                    z8 = true;
                } else {
                    kVar2 = k2;
                }
            }
            obj2 = cVar.z(kVar2, i11, andIncrement, null);
            Object obj4 = S7.e.m;
            String str = "unexpected";
            if (obj2 == obj4) {
                throw new IllegalStateException("unexpected");
            }
            Object obj5 = S7.e.f6332o;
            if (obj2 != obj5) {
                break;
            }
            if (andIncrement < cVar.o()) {
                kVar2.a();
            }
            b11 = b9;
            z8 = true;
        }
        return obj3;
    }
}
