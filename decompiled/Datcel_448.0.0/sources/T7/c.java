package T7;

import b2.C0431j;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class c extends U7.e {

    /* renamed from: d, reason: collision with root package name */
    public final C0431j f6551d;

    /* renamed from: e, reason: collision with root package name */
    public final C0431j f6552e;

    public c(C0431j c0431j, z7.k kVar, int i9, S7.a aVar) {
        super(kVar, i9, aVar);
        this.f6551d = c0431j;
        this.f6552e = c0431j;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // U7.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(S7.r rVar, InterfaceC1572f interfaceC1572f) {
        b bVar;
        int i9;
        if (interfaceC1572f instanceof b) {
            bVar = (b) interfaceC1572f;
            int i10 = bVar.f6550d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f6550d = i10 - Integer.MIN_VALUE;
                Object obj = bVar.f6548b;
                A7.a aVar = A7.a.f168a;
                i9 = bVar.f6550d;
                C1502k c1502k = C1502k.f17666a;
                if (i9 != 0) {
                    p8.a.B(obj);
                    bVar.f6547a = rVar;
                    bVar.f6550d = 1;
                    Object invoke = this.f6551d.invoke(rVar, bVar);
                    if (invoke != aVar) {
                        invoke = c1502k;
                    }
                    if (invoke == aVar) {
                        return aVar;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    rVar = bVar.f6547a;
                    p8.a.B(obj);
                }
                if (((S7.q) rVar).f6350d.r()) {
                    throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
                }
                return c1502k;
            }
        }
        bVar = new b(this, (B7.c) interfaceC1572f);
        Object obj2 = bVar.f6548b;
        A7.a aVar2 = A7.a.f168a;
        i9 = bVar.f6550d;
        C1502k c1502k2 = C1502k.f17666a;
        if (i9 != 0) {
        }
        if (((S7.q) rVar).f6350d.r()) {
        }
    }

    @Override // U7.e
    public final U7.e b(z7.k kVar, int i9, S7.a aVar) {
        return new c(this.f6552e, kVar, i9, aVar);
    }

    @Override // U7.e
    public final String toString() {
        return "block[" + this.f6551d + "] -> " + super.toString();
    }
}
