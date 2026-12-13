package c0;

/* renamed from: c0.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0517z extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public C0468N f9704a;

    /* renamed from: b, reason: collision with root package name */
    public int f9705b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9706c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0468N f9707d;

    /* renamed from: e, reason: collision with root package name */
    public int f9708e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0517z(C0468N c0468n, B7.c cVar) {
        super(cVar);
        this.f9707d = c0468n;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f9706c = obj;
        this.f9708e |= Integer.MIN_VALUE;
        return this.f9707d.h(this);
    }
}
