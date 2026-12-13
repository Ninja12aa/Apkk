package T7;

import c0.C0508q;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class i implements d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y6.f f6567a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0508q f6568b;

    public i(Y6.f fVar, C0508q c0508q) {
        this.f6567a = fVar;
        this.f6568b = c0508q;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // T7.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E(e eVar, InterfaceC1572f interfaceC1572f) {
        h hVar;
        A7.a aVar;
        int i9;
        i iVar;
        v vVar;
        C0508q c0508q;
        U7.m mVar;
        Throwable th;
        U7.m mVar2;
        C0508q c0508q2;
        try {
            if (interfaceC1572f instanceof h) {
                hVar = (h) interfaceC1572f;
                int i10 = hVar.f6563b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    hVar.f6563b = i10 - Integer.MIN_VALUE;
                    Object obj = hVar.f6562a;
                    aVar = A7.a.f168a;
                    i9 = hVar.f6563b;
                    if (i9 != 0) {
                        p8.a.B(obj);
                        try {
                            Y6.f fVar = this.f6567a;
                            hVar.f6565d = this;
                            hVar.f6566e = eVar;
                            hVar.f6563b = 1;
                            if (fVar.E(eVar, hVar) != aVar) {
                                iVar = this;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            iVar = this;
                            vVar = new v(th);
                            c0508q = iVar.f6568b;
                            hVar.f6565d = th;
                            hVar.f6566e = null;
                            hVar.f6563b = 2;
                            if (t.a(vVar, c0508q, th, hVar) != aVar) {
                                return aVar;
                            }
                            throw th;
                        }
                        return aVar;
                    }
                    if (i9 != 1) {
                        if (i9 == 2) {
                            Throwable th3 = (Throwable) hVar.f6565d;
                            p8.a.B(obj);
                            throw th3;
                        }
                        if (i9 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mVar2 = (U7.m) hVar.f6565d;
                        try {
                            p8.a.B(obj);
                            mVar2.releaseIntercepted();
                            return C1502k.f17666a;
                        } catch (Throwable th4) {
                            th = th4;
                            mVar2.releaseIntercepted();
                            throw th;
                        }
                    }
                    eVar = hVar.f6566e;
                    iVar = (i) hVar.f6565d;
                    try {
                        p8.a.B(obj);
                    } catch (Throwable th5) {
                        th = th5;
                        vVar = new v(th);
                        c0508q = iVar.f6568b;
                        hVar.f6565d = th;
                        hVar.f6566e = null;
                        hVar.f6563b = 2;
                        if (t.a(vVar, c0508q, th, hVar) != aVar) {
                        }
                    }
                    mVar = new U7.m(eVar, hVar.getContext());
                    c0508q2 = iVar.f6568b;
                    hVar.f6565d = mVar;
                    hVar.f6566e = null;
                    hVar.f6563b = 3;
                    if (c0508q2.b(mVar, null, hVar) != aVar) {
                        mVar2 = mVar;
                        mVar2.releaseIntercepted();
                        return C1502k.f17666a;
                    }
                    return aVar;
                }
            }
            c0508q2 = iVar.f6568b;
            hVar.f6565d = mVar;
            hVar.f6566e = null;
            hVar.f6563b = 3;
            if (c0508q2.b(mVar, null, hVar) != aVar) {
            }
            return aVar;
        } catch (Throwable th6) {
            th = th6;
            mVar2 = mVar;
            mVar2.releaseIntercepted();
            throw th;
        }
        hVar = new h(this, interfaceC1572f);
        Object obj2 = hVar.f6562a;
        aVar = A7.a.f168a;
        i9 = hVar.f6563b;
        if (i9 != 0) {
        }
        mVar = new U7.m(eVar, hVar.getContext());
    }
}
