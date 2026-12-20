package Id;

import Jd.f0;
import Md.x;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.InterfaceC3369g;

/* JADX INFO: loaded from: classes3.dex */
public class l implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f3240a;

    public l(m mVar) {
        this.f3240a = mVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        x typeParameter = (x) obj;
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        m typeParameterResolver = this.f3240a;
        Integer num = (Integer) typeParameterResolver.f3244d.get(typeParameter);
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        k kVar = typeParameterResolver.f3241a;
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        Intrinsics.checkNotNullParameter(typeParameterResolver, "typeParameterResolver");
        k kVar2 = new k(kVar.f3236a, typeParameterResolver, kVar.f3238c);
        InterfaceC3369g interfaceC3369g = typeParameterResolver.f3242b;
        return new f0(c.b(kVar2, interfaceC3369g.getAnnotations()), typeParameter, typeParameterResolver.f3243c + iIntValue, interfaceC3369g);
    }
}
