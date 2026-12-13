package c0;

import java.io.FileInputStream;

/* renamed from: c0.O, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0469O extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public Object f9556a;

    /* renamed from: b, reason: collision with root package name */
    public FileInputStream f9557b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9558c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0470P f9559d;

    /* renamed from: e, reason: collision with root package name */
    public int f9560e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0469O(C0470P c0470p, B7.c cVar) {
        super(cVar);
        this.f9559d = c0470p;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f9558c = obj;
        this.f9560e |= Integer.MIN_VALUE;
        return C0470P.a(this.f9559d, this);
    }
}
