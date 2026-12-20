package Jd;

import Md.InterfaceC0894a;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p394yd.C3379q;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3385x;

/* JADX INFO: renamed from: Jd.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0856h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0858j f3986a;

    public C0856h(C0858j c0858j) {
        this.f3986a = c0858j;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        p174kotlin.reflect.j<Object>[] jVarArr = C0858j.f3988i;
        C0858j c0858j = this.f3986a;
        p174kotlin.reflect.jvm.internal.impl.name.c cVarD = c0858j.d();
        InterfaceC0894a interfaceC0894a = c0858j.f3990b;
        if (cVarD == null) {
            return p093fe.i.c(ErrorTypeKind.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, interfaceC0894a.toString());
        }
        p174kotlin.reflect.jvm.internal.impl.builtins.jvm.d dVar = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.d.f31536a;
        Id.k kVar = c0858j.f3989a;
        InterfaceC3364b interfaceC3364bC = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.d.c(dVar, cVarD, kVar.f3236a.f3216o.p());
        if (interfaceC3364bC == null) {
            Ed.u uVarW = interfaceC0894a.w();
            Id.d dVar2 = kVar.f3236a;
            interfaceC3364bC = dVar2.f3212k.a(uVarW);
            if (interfaceC3364bC == null) {
                InterfaceC3385x interfaceC3385x = dVar2.f3216o;
                p174kotlin.reflect.jvm.internal.impl.name.b.f32384d.getClass();
                interfaceC3364bC = C3379q.c(interfaceC3385x, kotlin.reflect.jvm.internal.impl.name.b.a.b(cVarD), dVar2.f3205d.c().f16813l);
            }
        }
        return interfaceC3364bC.u();
    }
}
