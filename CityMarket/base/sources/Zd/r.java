package Zd;

import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.K;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.M;

/* JADX INFO: compiled from: StaticScopeForKotlinEnum.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class r extends m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ p174kotlin.reflect.j<Object>[] f10417f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC3364b f10418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i f10420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i f10421e;

    static {
        B b10 = new B(r.class, "functions", "getFunctions()Ljava/util/List;", 0);
        K k10 = J.f31221a;
        f10417f = new p174kotlin.reflect.j[]{k10.f(b10), android.support.v4.media.session.c.p(r.class, "properties", "getProperties()Ljava/util/List;", 0, k10)};
    }

    public r(@NotNull p174kotlin.reflect.jvm.internal.impl.storage.n storageManager, @NotNull InterfaceC3364b containingClass, boolean z10) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingClass, "containingClass");
        this.f10418b = containingClass;
        this.f10419c = z10;
        containingClass.f();
        ClassKind classKind = ClassKind.CLASS;
        this.f10420d = storageManager.e(new p(this));
        this.f10421e = storageManager.e(new q(this));
    }

    @Override // Zd.m, Zd.l
    @NotNull
    public final Collection b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        List list = (List) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f10421e, f10417f[1]);
        p220ne.k kVar = new p220ne.k();
        for (Object obj : list) {
            if (Intrinsics.a(((M) obj).getName(), name)) {
                kVar.add(obj);
            }
        }
        return kVar;
    }

    @Override // Zd.m, Zd.o
    public final Collection d(d kindFilter, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        p174kotlin.reflect.j<Object>[] jVarArr = f10417f;
        return CollectionsKt.V((List) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f10421e, jVarArr[1]), (List) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f10420d, jVarArr[0]));
    }

    @Override // Zd.m, Zd.o
    public final InterfaceC3366d f(p174kotlin.reflect.jvm.internal.impl.name.f name, Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return null;
    }

    @Override // Zd.m, Zd.l
    public final Collection g(p174kotlin.reflect.jvm.internal.impl.name.f name, Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        List list = (List) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f10420d, f10417f[0]);
        p220ne.k kVar = new p220ne.k();
        for (Object obj : list) {
            if (Intrinsics.a(((p174kotlin.reflect.jvm.internal.impl.descriptors.g) obj).getName(), name)) {
                kVar.add(obj);
            }
        }
        return kVar;
    }
}
