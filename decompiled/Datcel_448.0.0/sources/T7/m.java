package T7;

import R2.C;
import p7.C1089m;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class m extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6584a;

    /* renamed from: b, reason: collision with root package name */
    public int f6585b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C f6586c;

    /* renamed from: d, reason: collision with root package name */
    public C1089m f6587d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(C c3, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.f6586c = c3;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f6584a = obj;
        this.f6585b |= Integer.MIN_VALUE;
        return this.f6586c.E(null, this);
    }
}
