package T7;

import R2.C;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class j extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6569a;

    /* renamed from: b, reason: collision with root package name */
    public int f6570b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C f6571c;

    /* renamed from: d, reason: collision with root package name */
    public C f6572d;

    /* renamed from: e, reason: collision with root package name */
    public e f6573e;

    /* renamed from: f, reason: collision with root package name */
    public U7.m f6574f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(C c3, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.f6571c = c3;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f6569a = obj;
        this.f6570b |= Integer.MIN_VALUE;
        return this.f6571c.E(null, this);
    }
}
