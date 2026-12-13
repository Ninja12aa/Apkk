package c0;

import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0511t extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public C0484c f9680a;

    /* renamed from: b, reason: collision with root package name */
    public int f9681b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9682c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0468N f9683d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0511t(C0468N c0468n, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f9683d = c0468n;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        C0511t c0511t = new C0511t(this.f9683d, interfaceC1572f);
        c0511t.f9682c = obj;
        return c0511t;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0511t) create((T7.e) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        if (r4.a(r12, r11) == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0079, code lost:
    
        if ((r1 instanceof c0.C0478Y) != false) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c9  */
    @Override // B7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        T7.e eVar;
        AbstractC0495h0 abstractC0495h0;
        A7.a aVar = A7.a.f168a;
        int i9 = this.f9681b;
        C1502k c1502k = C1502k.f17666a;
        C0468N c0468n = this.f9683d;
        if (i9 == 0) {
            p8.a.B(obj);
            T7.e eVar2 = (T7.e) this.f9682c;
            this.f9682c = eVar2;
            this.f9681b = 1;
            Object x8 = Q7.E.x(c0468n.f9546c.a(), new C0461G(c0468n, null), this);
            if (x8 != aVar) {
                eVar = eVar2;
                obj = x8;
            }
        }
        if (i9 != 1) {
            if (i9 != 2) {
                if (i9 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p8.a.B(obj);
                return c1502k;
            }
            abstractC0495h0 = this.f9680a;
            eVar = (T7.e) this.f9682c;
            p8.a.B(obj);
            int i10 = 4;
            int i11 = 3;
            T7.i iVar = new T7.i(new Y6.f(new R2.C(i11, new R2.C(i10, new R2.C(2, new C0505n(c0468n, null), (T7.s) c0468n.f9551u.f8461b), new C0506o(2, null)), new C0507p(abstractC0495h0, null)), 7), new C0508q(c0468n, (InterfaceC1572f) null));
            this.f9682c = null;
            this.f9680a = null;
            this.f9681b = 3;
            if (!(eVar instanceof T7.v)) {
                throw ((T7.v) eVar).f6612a;
            }
            Object E8 = iVar.E(eVar, this);
            if (E8 != aVar) {
                E8 = c1502k;
            }
            return E8 == aVar ? aVar : c1502k;
        }
        T7.e eVar3 = (T7.e) this.f9682c;
        p8.a.B(obj);
        eVar = eVar3;
        abstractC0495h0 = (AbstractC0495h0) obj;
        if (abstractC0495h0 instanceof C0484c) {
            Object obj2 = ((C0484c) abstractC0495h0).f9602b;
            this.f9682c = eVar;
            this.f9680a = (C0484c) abstractC0495h0;
            this.f9681b = 2;
        } else {
            if (abstractC0495h0 instanceof C0497i0) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            if (abstractC0495h0 instanceof C0481a0) {
                throw ((C0481a0) abstractC0495h0).f9596b;
            }
        }
        int i102 = 4;
        int i112 = 3;
        T7.i iVar2 = new T7.i(new Y6.f(new R2.C(i112, new R2.C(i102, new R2.C(2, new C0505n(c0468n, null), (T7.s) c0468n.f9551u.f8461b), new C0506o(2, null)), new C0507p(abstractC0495h0, null)), 7), new C0508q(c0468n, (InterfaceC1572f) null));
        this.f9682c = null;
        this.f9680a = null;
        this.f9681b = 3;
        if (!(eVar instanceof T7.v)) {
        }
    }
}
