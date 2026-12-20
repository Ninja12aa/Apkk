package p174kotlin.reflect;

import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TypesJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class q extends C2986p implements Function1<Class<?>, Class<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f32933a = new q();

    public q() {
        super(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Class<?> invoke(Class<?> cls) {
        Class<?> p10 = cls;
        Intrinsics.checkNotNullParameter(p10, "p0");
        return p10.getComponentType();
    }
}
