package Ed;

import java.lang.reflect.Field;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s extends C2986p implements Function1<Field, A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f1791a = new s();

    public s() {
        super(1, A.class, "<init>", "<init>(Ljava/lang/reflect/Field;)V", 0);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final A invoke(Field field) {
        Field p10 = field;
        Intrinsics.checkNotNullParameter(p10, "p0");
        return new A(p10);
    }
}
