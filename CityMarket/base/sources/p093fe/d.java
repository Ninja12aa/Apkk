package p093fe;

import java.util.Collection;
import java.util.List;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import p378xd.j;
import p394yd.C3384w;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3371i;
import p394yd.InterfaceC3385x;
import p394yd.J;
import p409zd.g;

/* JADX INFO: compiled from: ErrorModuleDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements InterfaceC3385x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f27403a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final f f27404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final EmptyList f27405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final SynchronizedLazyImpl f27406d;

    static {
        f fVarL = f.l(ErrorEntity.ERROR_MODULE.getDebugText());
        Intrinsics.checkNotNullExpressionValue(fVarL, "special(...)");
        f27404b = fVarL;
        f27405c = EmptyList.f31207a;
        EmptySet emptySet = EmptySet.f31178a;
        f27406d = m.b(c.f27402a);
    }

    private d() {
    }

    @Override // p394yd.InterfaceC3385x
    @NotNull
    public final J N(@NotNull c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        throw new IllegalStateException("Should not be called!");
    }

    @Override // p394yd.InterfaceC3385x
    public final boolean Q(@NotNull InterfaceC3385x targetModule) {
        Intrinsics.checkNotNullParameter(targetModule, "targetModule");
        return false;
    }

    @Override // p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC3369g G0() {
        return this;
    }

    @Override // p394yd.InterfaceC3369g
    @Nullable
    public final InterfaceC3369g e() {
        return null;
    }

    @Override // p409zd.a
    @NotNull
    public final g getAnnotations() {
        g.f38359k3.getClass();
        return g.a.f38361b;
    }

    @Override // p394yd.InterfaceC3369g
    @NotNull
    public final f getName() {
        return f27404b;
    }

    @Override // p394yd.InterfaceC3385x
    @NotNull
    public final j p() {
        return (j) f27406d.getValue();
    }

    @Override // p394yd.InterfaceC3385x
    @NotNull
    public final Collection<c> r(@NotNull c fqName, @NotNull Function1<? super f, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return EmptyList.f31207a;
    }

    @Override // p394yd.InterfaceC3385x
    @NotNull
    public final List<InterfaceC3385x> t0() {
        return f27405c;
    }

    @Override // p394yd.InterfaceC3369g
    @Nullable
    public final <R, D> R x(@NotNull InterfaceC3371i<R, D> visitor, D d10) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        return null;
    }

    @Override // p394yd.InterfaceC3385x
    @Nullable
    public final <T> T y(@NotNull C3384w<T> capability) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        return null;
    }
}
