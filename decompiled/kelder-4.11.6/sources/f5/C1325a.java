package f5;

import C0.C0065w;

/* renamed from: f5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1325a extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public g5.i f8829S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f8830T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C0065w f8831U;

    /* renamed from: V, reason: collision with root package name */
    public int f8832V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1325a(C0065w c0065w, I4.f fVar) {
        super(fVar);
        this.f8831U = c0065w;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f8830T = obj;
        this.f8832V |= Integer.MIN_VALUE;
        return this.f8831U.collect(null, this);
    }
}
