package c0;

/* renamed from: c0.L, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0466L extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.q f9533a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f9534b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0468N f9535c;

    /* renamed from: d, reason: collision with root package name */
    public int f9536d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0466L(C0468N c0468n, B7.c cVar) {
        super(cVar);
        this.f9535c = c0468n;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f9534b = obj;
        this.f9536d |= Integer.MIN_VALUE;
        return this.f9535c.j(null, false, this);
    }
}
