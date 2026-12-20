package Ed;

import java.lang.reflect.Method;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t extends C2986p implements Function1<Method, D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f1792a = new t();

    public t() {
        super(1, D.class, "<init>", "<init>(Ljava/lang/reflect/Method;)V", 0);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final D invoke(Method method) {
        Method p10 = method;
        Intrinsics.checkNotNullParameter(p10, "p0");
        return new D(p10);
    }
}
