package C0;

import java.io.FileOutputStream;

/* renamed from: C0.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0043c0 extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public FileOutputStream f617S;

    /* renamed from: T, reason: collision with root package name */
    public FileOutputStream f618T;

    /* renamed from: U, reason: collision with root package name */
    public /* synthetic */ Object f619U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ C0045d0 f620V;

    /* renamed from: W, reason: collision with root package name */
    public int f621W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0043c0(C0045d0 c0045d0, K4.c cVar) {
        super(cVar);
        this.f620V = c0045d0;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f619U = obj;
        this.f621W |= Integer.MIN_VALUE;
        return this.f620V.b(null, this);
    }
}
