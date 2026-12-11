package C0;

import X2.AbstractC0323t;

/* loaded from: classes.dex */
public final class G extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public Throwable f517S;

    /* renamed from: T, reason: collision with root package name */
    public int f518T;

    /* renamed from: U, reason: collision with root package name */
    public /* synthetic */ boolean f519U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ T f520V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f521W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(T t3, int i5, I4.f fVar) {
        super(2, fVar);
        this.f520V = t3;
        this.f521W = i5;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        G g2 = new G(this.f520V, this.f521W, fVar);
        g2.f519U = ((Boolean) obj).booleanValue();
        return g2;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((G) create(bool, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        int i5;
        boolean z2;
        B0 b02;
        boolean z6;
        J4.a aVar = J4.a.f2168S;
        boolean z7 = this.f518T;
        T t3 = this.f520V;
        try {
        } catch (Throwable th2) {
            if (z7 != 0) {
                InterfaceC0049f0 g2 = t3.g();
                this.f517S = th2;
                this.f519U = z7;
                this.f518T = 2;
                Object a3 = g2.a(this);
                if (a3 != aVar) {
                    z2 = z7;
                    th = th2;
                    obj = a3;
                }
            } else {
                boolean z8 = z7;
                th = th2;
                i5 = this.f521W;
                z2 = z8;
            }
        }
        if (z7 == 0) {
            AbstractC0323t.b(obj);
            boolean z9 = this.f519U;
            this.f519U = z9;
            this.f518T = 1;
            obj = T.f(t3, z9, this);
            z7 = z9;
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (z7 != 1) {
                if (z7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z2 = this.f519U;
                th = this.f517S;
                AbstractC0323t.b(obj);
                i5 = ((Number) obj).intValue();
                s0 s0Var = new s0(i5, th);
                z6 = z2;
                b02 = s0Var;
                return new F4.h(b02, Boolean.valueOf(z6));
            }
            boolean z10 = this.f519U;
            AbstractC0323t.b(obj);
            z7 = z10;
        }
        b02 = (B0) obj;
        z6 = z7;
        return new F4.h(b02, Boolean.valueOf(z6));
    }
}
