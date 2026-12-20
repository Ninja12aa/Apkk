package p362wd;

import java.util.LinkedHashSet;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.F;
import p174kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: compiled from: SpecialJvmAnnotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f36916a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final LinkedHashSet f36917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final p174kotlin.reflect.jvm.internal.impl.name.b f36918c;

    static {
        List<c> listG = p.g(F.f31592a, F.f31599h, F.f31600i, F.f31594c, F.f31595d, F.f31597f);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        kotlin.reflect.jvm.internal.impl.name.b.a aVar = p174kotlin.reflect.jvm.internal.impl.name.b.f32384d;
        for (c cVar : listG) {
            aVar.getClass();
            linkedHashSet.add(kotlin.reflect.jvm.internal.impl.name.b.a.b(cVar));
        }
        f36917b = linkedHashSet;
        kotlin.reflect.jvm.internal.impl.name.b.a aVar2 = p174kotlin.reflect.jvm.internal.impl.name.b.f32384d;
        c REPEATABLE_ANNOTATION = F.f31598g;
        Intrinsics.checkNotNullExpressionValue(REPEATABLE_ANNOTATION, "REPEATABLE_ANNOTATION");
        aVar2.getClass();
        f36918c = kotlin.reflect.jvm.internal.impl.name.b.a.b(REPEATABLE_ANNOTATION);
    }

    private b() {
    }
}
