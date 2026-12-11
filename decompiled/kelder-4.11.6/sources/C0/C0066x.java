package C0;

/* renamed from: C0.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0066x extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public C0046e f744S;

    /* renamed from: T, reason: collision with root package name */
    public int f745T;

    /* renamed from: U, reason: collision with root package name */
    public /* synthetic */ Object f746U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ T f747V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0066x(T t3, I4.f fVar) {
        super(2, fVar);
        this.f747V = t3;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        C0066x c0066x = new C0066x(this.f747V, fVar);
        c0066x.f746U = obj;
        return c0066x;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0066x) create((f5.f) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        if (r4.emit(r12, r11) == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0079, code lost:
    
        if ((r1 instanceof C0.C0047e0) != false) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c8  */
    @Override // K4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.C0066x.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
