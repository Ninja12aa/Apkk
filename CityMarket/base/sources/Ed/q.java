package Ed;

import java.lang.reflect.Constructor;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q extends C2986p implements Function1<Constructor<?>, x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f1789a = new q();

    public q() {
        super(1, x.class, "<init>", "<init>(Ljava/lang/reflect/Constructor;)V", 0);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final x invoke(Constructor<?> constructor) {
        Constructor<?> p10 = constructor;
        Intrinsics.checkNotNullParameter(p10, "p0");
        return new x(p10);
    }
}
