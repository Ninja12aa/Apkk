package p409zd;

import java.util.Map;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p378xd.j;
import p394yd.T;

/* JADX INFO: compiled from: BuiltInAnnotationDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final j f38364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c f38365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Map<f, g<?>> f38366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Object f38367d;

    /* JADX WARN: Multi-variable type inference failed */
    public k(@NotNull j builtIns, @NotNull c fqName, @NotNull Map<f, ? extends g<?>> allValueArguments, boolean z10) {
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(allValueArguments, "allValueArguments");
        this.f38364a = builtIns;
        this.f38365b = fqName;
        this.f38366c = allValueArguments;
        this.f38367d = m.a(LazyThreadSafetyMode.PUBLICATION, new j(this));
    }

    public /* synthetic */ k(j jVar, c cVar, Map map, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar, cVar, map, (i10 & 8) != 0 ? false : z10);
    }

    @Override // p409zd.c
    @NotNull
    public final Map<f, g<?>> a() {
        return this.f38366c;
    }

    @Override // p409zd.c
    @NotNull
    public final c d() {
        return this.f38365b;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p409zd.c
    @NotNull
    public final P getType() {
        Object value = this.f38367d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (P) value;
    }

    @Override // p409zd.c
    @NotNull
    public final T j() {
        T.a NO_SOURCE = T.f38018a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }
}
