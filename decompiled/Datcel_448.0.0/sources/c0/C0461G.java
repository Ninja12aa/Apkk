package c0;

import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0461G extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public int f9516a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0468N f9517b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0461G(C0468N c0468n, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f9517b = c0468n;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new C0461G(this.f9517b, interfaceC1572f);
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0461G) create((Q7.C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r6 == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003a, code lost:
    
        if (r4.h(r5) == r0) goto L22;
     */
    @Override // B7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f9516a;
        C0468N c0468n = this.f9517b;
        try {
            if (i9 == 0) {
                p8.a.B(obj);
                if (c0468n.f9551u.t() instanceof C0478Y) {
                    return c0468n.f9551u.t();
                }
                this.f9516a = 1;
            } else {
                if (i9 != 1) {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p8.a.B(obj);
                    return (AbstractC0495h0) obj;
                }
                p8.a.B(obj);
            }
            this.f9516a = 2;
            obj = C0468N.e(c0468n, false, this);
        } catch (Throwable th) {
            return new C0481a0(th, -1);
        }
    }
}
