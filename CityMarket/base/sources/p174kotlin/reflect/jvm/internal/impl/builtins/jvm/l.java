package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.functions.Function0;
import p409zd.f;
import p409zd.g;
import p409zd.k;

/* JADX INFO: loaded from: classes3.dex */
public class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JvmBuiltInsCustomizer f31555a;

    public l(JvmBuiltInsCustomizer jvmBuiltInsCustomizer) {
        this.f31555a = jvmBuiltInsCustomizer;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        k kVarA = f.a(this.f31555a.f31505a.p(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", "", "WARNING", true);
        g.a aVar = g.f38359k3;
        List listC = C2979o.c(kVarA);
        aVar.getClass();
        return g.a.a(listC);
    }
}
