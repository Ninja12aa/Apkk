package Kd;

import Md.j;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.v0;
import p394yd.InterfaceC3366d;
import p394yd.Y;

/* JADX INFO: loaded from: classes3.dex */
public class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f4402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y f4403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f4404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p0 f4405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f4406e;

    public b(c cVar, Y y10, a aVar, p0 p0Var, j jVar) {
        this.f4402a = cVar;
        this.f4403b = y10;
        this.f4404c = aVar;
        this.f4405d = p0Var;
        this.f4406e = jVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        v0 v0Var = this.f4402a.f4410d;
        InterfaceC3366d interfaceC3366dQ = this.f4405d.q();
        p174kotlin.reflect.jvm.internal.impl.types.Y yU = interfaceC3366dQ != null ? interfaceC3366dQ.u() : null;
        a aVar = this.f4404c;
        aVar.getClass();
        return v0Var.b(this.f4403b, a.e(a.e(aVar, null, false, null, yU, 31), null, this.f4406e.s(), null, null, 59));
    }
}
