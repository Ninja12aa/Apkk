package T7;

import p7.C1089m;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class n extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public C1089m f6588a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f6589b;

    /* renamed from: c, reason: collision with root package name */
    public int f6590c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1089m f6591d;

    /* renamed from: e, reason: collision with root package name */
    public Object f6592e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(C1089m c1089m, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.f6591d = c1089m;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f6589b = obj;
        this.f6590c |= Integer.MIN_VALUE;
        return this.f6591d.a(null, this);
    }
}
