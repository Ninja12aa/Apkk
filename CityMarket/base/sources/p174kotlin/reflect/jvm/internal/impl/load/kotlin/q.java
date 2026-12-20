package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p046ce.C1509h;
import p046ce.InterfaceC1510i;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p220ne.c;

/* JADX INFO: compiled from: JavaClassDataFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements InterfaceC1510i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final v f31812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p f31813b;

    public q(@NotNull v kotlinClassFinder, @NotNull p deserializedDescriptorResolver) {
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        this.f31812a = kotlinClassFinder;
        this.f31813b = deserializedDescriptorResolver;
    }

    @Override // p046ce.InterfaceC1510i
    @Nullable
    public final C1509h a(@NotNull b classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        p pVar = this.f31813b;
        x xVarA = w.a(this.f31812a, classId, c.a(pVar.c().f16804c));
        if (xVarA == null) {
            return null;
        }
        xVarA.f().equals(classId);
        return pVar.f(xVarA);
    }
}
