package c0;

/* renamed from: c0.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0483b0 extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public J5.B f9597a;

    /* renamed from: b, reason: collision with root package name */
    public Z7.a f9598b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9599c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ J5.B f9600d;

    /* renamed from: e, reason: collision with root package name */
    public int f9601e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0483b0(J5.B b9, B7.c cVar) {
        super(cVar);
        this.f9600d = b9;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f9599c = obj;
        this.f9601e |= Integer.MIN_VALUE;
        return this.f9600d.B(this);
    }
}
