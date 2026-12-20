package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;
import p174kotlin.Pair;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p409zd.f;
import p409zd.g;
import p409zd.k;

/* JADX INFO: loaded from: classes3.dex */
public class m implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JvmBuiltInsCustomizer f31556a;

    public m(JvmBuiltInsCustomizer jvmBuiltInsCustomizer) {
        this.f31556a = jvmBuiltInsCustomizer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Pair pair = (Pair) obj;
        j<Object>[] jVarArr = JvmBuiltInsCustomizer.f31504i;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String str = (String) pair.f31174a;
        String str2 = (String) pair.f31175b;
        k kVarA = f.a(this.f31556a.f31505a.p(), androidx.camera.camera2.pipe.internal.j.n("'", str, "()' member of List is redundant in Kotlin and might be removed soon. Please use '", str2, "()' stdlib extension instead"), androidx.camera.camera2.pipe.internal.j.l(str2, "()"), "HIDDEN", false);
        g.a aVar = g.f38359k3;
        List listC = C2979o.c(kVarA);
        aVar.getClass();
        return g.a.a(listC);
    }
}
