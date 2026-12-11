package C0;

import java.io.FileInputStream;

/* loaded from: classes.dex */
public final class U extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public Object f582S;

    /* renamed from: T, reason: collision with root package name */
    public FileInputStream f583T;

    /* renamed from: U, reason: collision with root package name */
    public /* synthetic */ Object f584U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ V f585V;

    /* renamed from: W, reason: collision with root package name */
    public int f586W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(V v3, K4.c cVar) {
        super(cVar);
        this.f585V = v3;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f584U = obj;
        this.f586W |= Integer.MIN_VALUE;
        return V.a(this.f585V, this);
    }
}
