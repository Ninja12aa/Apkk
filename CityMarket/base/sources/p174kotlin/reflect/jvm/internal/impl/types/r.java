package p174kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import p173ke.n;
import p173ke.y;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.K;
import p174kotlin.reflect.c;
import p174kotlin.reflect.j;
import p409zd.g;

/* JADX INFO: compiled from: AnnotationsTypeAttribute.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ j<Object>[] f32830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final n f32831b;

    static {
        B b10 = new B(r.class, "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;", 1);
        K k10 = J.f31221a;
        f32830a = new j[]{k10.f(b10)};
        o0.a aVar = o0.f32825b;
        c kClass = k10.b(C3059q.class);
        aVar.getClass();
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        String keyQualifiedName = kClass.p();
        Intrinsics.c(keyQualifiedName);
        Intrinsics.checkNotNullParameter(keyQualifiedName, "keyQualifiedName");
        f32831b = new n(aVar.b(aVar.f31172a, keyQualifiedName, new y(aVar)));
    }

    @NotNull
    public static final g a(@NotNull o0 o0Var) {
        g gVar;
        Intrinsics.checkNotNullParameter(o0Var, "<this>");
        Intrinsics.checkNotNullParameter(o0Var, "<this>");
        C3059q c3059q = (C3059q) f32831b.a(o0Var, f32830a[0]);
        if (c3059q != null && (gVar = c3059q.f32827a) != null) {
            return gVar;
        }
        g.f38359k3.getClass();
        return g.a.f38361b;
    }
}
