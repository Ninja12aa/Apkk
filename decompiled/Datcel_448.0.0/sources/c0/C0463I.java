package c0;

import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0463I extends B7.i implements I7.l {

    /* renamed from: a, reason: collision with root package name */
    public Object f9521a;

    /* renamed from: b, reason: collision with root package name */
    public int f9522b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0468N f9523c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7.k f9524d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B7.i f9525e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0463I(C0468N c0468n, z7.k kVar, I7.p pVar, InterfaceC1572f interfaceC1572f) {
        super(1, interfaceC1572f);
        this.f9523c = c0468n;
        this.f9524d = kVar;
        this.f9525e = (B7.i) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B7.i, I7.p] */
    @Override // B7.a
    public final InterfaceC1572f create(InterfaceC1572f interfaceC1572f) {
        return new C0463I(this.f9523c, this.f9524d, this.f9525e, interfaceC1572f);
    }

    @Override // I7.l
    public final Object invoke(Object obj) {
        return ((C0463I) create((InterfaceC1572f) obj)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004c, code lost:
    
        if (r9 == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0034, code lost:
    
        if (r9 == r0) goto L29;
     */
    /* JADX WARN: Type inference failed for: r6v0, types: [B7.i, I7.p] */
    @Override // B7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0484c c0484c;
        A7.a aVar = A7.a.f168a;
        int i9 = this.f9522b;
        C0468N c0468n = this.f9523c;
        if (i9 == 0) {
            p8.a.B(obj);
            this.f9522b = 1;
            obj = C0468N.f(c0468n, true, this);
        } else {
            if (i9 != 1) {
                if (i9 != 2) {
                    if (i9 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj2 = this.f9521a;
                    p8.a.B(obj);
                    return obj2;
                }
                c0484c = (C0484c) this.f9521a;
                p8.a.B(obj);
                Object obj3 = c0484c.f9602b;
                if ((obj3 != null ? obj3.hashCode() : 0) != c0484c.f9603c) {
                    throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                }
                if (!kotlin.jvm.internal.k.a(c0484c.f9602b, obj)) {
                    this.f9521a = obj;
                    this.f9522b = 3;
                    if (c0468n.j(obj, true, this) == aVar) {
                        return aVar;
                    }
                }
                return obj;
            }
            p8.a.B(obj);
        }
        c0484c = (C0484c) obj;
        C0462H c0462h = new C0462H(this.f9525e, c0484c, null);
        this.f9521a = c0484c;
        this.f9522b = 2;
        obj = Q7.E.x(this.f9524d, c0462h, this);
    }
}
