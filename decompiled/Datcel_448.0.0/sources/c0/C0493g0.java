package c0;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: c0.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0493g0 {

    /* renamed from: a, reason: collision with root package name */
    public final Z7.d f9631a = new Z7.d();

    /* renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.G f9632b = new androidx.lifecycle.G(1);

    /* renamed from: c, reason: collision with root package name */
    public final L5.c f9633c = new L5.c((I7.p) new C0491f0(2, null));

    public C0493g0(String str) {
    }

    public final Integer a() {
        return new Integer(((AtomicInteger) this.f9632b.f9048b).get());
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0054, code lost:
    
        if (r9.c(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(I7.l lVar, B7.c cVar) {
        C0487d0 c0487d0;
        A7.a aVar;
        int i9;
        Z7.d dVar;
        Throwable th;
        Z7.a aVar2;
        Object invoke;
        try {
            if (cVar instanceof C0487d0) {
                c0487d0 = (C0487d0) cVar;
                int i10 = c0487d0.f9614e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0487d0.f9614e = i10 - Integer.MIN_VALUE;
                    Object obj = c0487d0.f9612c;
                    aVar = A7.a.f168a;
                    i9 = c0487d0.f9614e;
                    if (i9 != 0) {
                        p8.a.B(obj);
                        c0487d0.f9610a = lVar;
                        dVar = this.f9631a;
                        c0487d0.f9611b = dVar;
                        c0487d0.f9614e = 1;
                    } else {
                        if (i9 != 1) {
                            if (i9 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            aVar2 = (Z7.a) c0487d0.f9610a;
                            try {
                                p8.a.B(obj);
                                ((Z7.d) aVar2).e(null);
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                ((Z7.d) aVar2).e(null);
                                throw th;
                            }
                        }
                        Z7.d dVar2 = c0487d0.f9611b;
                        I7.l lVar2 = (I7.l) c0487d0.f9610a;
                        p8.a.B(obj);
                        dVar = dVar2;
                        lVar = lVar2;
                    }
                    c0487d0.f9610a = dVar;
                    c0487d0.f9611b = null;
                    c0487d0.f9614e = 2;
                    invoke = lVar.invoke(c0487d0);
                    if (invoke != aVar) {
                        Z7.d dVar3 = dVar;
                        obj = invoke;
                        aVar2 = dVar3;
                        ((Z7.d) aVar2).e(null);
                        return obj;
                    }
                    return aVar;
                }
            }
            c0487d0.f9610a = dVar;
            c0487d0.f9611b = null;
            c0487d0.f9614e = 2;
            invoke = lVar.invoke(c0487d0);
            if (invoke != aVar) {
            }
            return aVar;
        } catch (Throwable th3) {
            Z7.d dVar4 = dVar;
            th = th3;
            aVar2 = dVar4;
            ((Z7.d) aVar2).e(null);
            throw th;
        }
        c0487d0 = new C0487d0(this, cVar);
        Object obj2 = c0487d0.f9612c;
        aVar = A7.a.f168a;
        i9 = c0487d0.f9614e;
        if (i9 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(I7.p pVar, B7.c cVar) {
        C0489e0 c0489e0;
        int i9;
        Z7.d dVar;
        Throwable th;
        boolean z8;
        if (cVar instanceof C0489e0) {
            c0489e0 = (C0489e0) cVar;
            int i10 = c0489e0.f9623e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0489e0.f9623e = i10 - Integer.MIN_VALUE;
                Object obj = c0489e0.f9621c;
                Object obj2 = A7.a.f168a;
                i9 = c0489e0.f9623e;
                if (i9 != 0) {
                    p8.a.B(obj);
                    Z7.d dVar2 = this.f9631a;
                    boolean d4 = dVar2.d();
                    try {
                        Object valueOf = Boolean.valueOf(d4);
                        c0489e0.f9619a = dVar2;
                        c0489e0.f9620b = d4;
                        c0489e0.f9623e = 1;
                        Object invoke = pVar.invoke(valueOf, c0489e0);
                        if (invoke == obj2) {
                            return obj2;
                        }
                        dVar = dVar2;
                        obj = invoke;
                        z8 = d4;
                    } catch (Throwable th2) {
                        dVar = dVar2;
                        th = th2;
                        z8 = d4;
                        if (z8) {
                            dVar.e(null);
                        }
                        throw th;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z8 = c0489e0.f9620b;
                    dVar = c0489e0.f9619a;
                    try {
                        p8.a.B(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z8) {
                        }
                        throw th;
                    }
                }
                if (z8) {
                    dVar.e(null);
                }
                return obj;
            }
        }
        c0489e0 = new C0489e0(this, cVar);
        Object obj3 = c0489e0.f9621c;
        Object obj22 = A7.a.f168a;
        i9 = c0489e0.f9623e;
        if (i9 != 0) {
        }
        if (z8) {
        }
        return obj3;
    }
}
