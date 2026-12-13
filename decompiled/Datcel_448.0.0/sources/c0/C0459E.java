package c0;

import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0459E extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public Object f9506a;

    /* renamed from: b, reason: collision with root package name */
    public int f9507b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f9508c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0468N f9509d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9510e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0459E(C0468N c0468n, int i9, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f9509d = c0468n;
        this.f9510e = i9;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        C0459E c0459e = new C0459E(this.f9509d, this.f9510e, interfaceC1572f);
        c0459e.f9508c = ((Boolean) obj).booleanValue();
        return c0459e;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C0459E) create(bool, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x002f, code lost:
    
        if (r7 == r0) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0055  */
    @Override // B7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z8;
        Object obj2;
        int i9;
        A7.a aVar = A7.a.f168a;
        int i10 = this.f9507b;
        C0468N c0468n = this.f9509d;
        if (i10 == 0) {
            p8.a.B(obj);
            z8 = this.f9508c;
            this.f9508c = z8;
            this.f9507b = 1;
            obj = c0468n.i(this);
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f9506a;
                p8.a.B(obj);
                i9 = ((Number) obj).intValue();
                return new C0484c(obj2, obj2 != null ? obj2.hashCode() : 0, i9);
            }
            z8 = this.f9508c;
            p8.a.B(obj);
        }
        if (!z8) {
            obj2 = obj;
            i9 = this.f9510e;
            return new C0484c(obj2, obj2 != null ? obj2.hashCode() : 0, i9);
        }
        C0493g0 g2 = c0468n.g();
        this.f9506a = obj;
        this.f9507b = 2;
        Integer a2 = g2.a();
        if (a2 != aVar) {
            obj2 = obj;
            obj = a2;
            i9 = ((Number) obj).intValue();
            return new C0484c(obj2, obj2 != null ? obj2.hashCode() : 0, i9);
        }
        return aVar;
    }
}
