package c0;

import java.io.FileOutputStream;

/* renamed from: c0.W, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0476W extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public FileOutputStream f9586a;

    /* renamed from: b, reason: collision with root package name */
    public FileOutputStream f9587b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9588c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0477X f9589d;

    /* renamed from: e, reason: collision with root package name */
    public int f9590e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0476W(C0477X c0477x, B7.c cVar) {
        super(cVar);
        this.f9589d = c0477x;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f9588c = obj;
        this.f9590e |= Integer.MIN_VALUE;
        return this.f9589d.b(null, this);
    }
}
