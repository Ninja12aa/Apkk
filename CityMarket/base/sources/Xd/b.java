package Xd;

import Ed.u;
import Hd.k;
import Id.j;
import Jd.F;
import Jd.I;
import Md.g;
import Zd.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;

/* JADX INFO: compiled from: JavaDescriptorResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final j f9848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final k f9849b;

    public b(@NotNull j packageFragmentProvider, @NotNull k javaResolverCache) {
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.checkNotNullParameter(javaResolverCache, "javaResolverCache");
        this.f9848a = packageFragmentProvider;
        this.f9849b = javaResolverCache;
    }

    @Nullable
    public final InterfaceC3364b a(@NotNull g javaClass) {
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        p174kotlin.reflect.jvm.internal.impl.name.c cVarD = javaClass.d();
        if (cVarD != null && LightClassOriginKind.SOURCE == null) {
            ((k.a) this.f9849b).getClass();
            return null;
        }
        u uVarQ = javaClass.q();
        if (uVarQ != null) {
            InterfaceC3364b interfaceC3364bA = a(uVarQ);
            l lVarY0 = interfaceC3364bA != null ? interfaceC3364bA.y0() : null;
            InterfaceC3366d interfaceC3366dF = lVarY0 != null ? lVarY0.f(javaClass.getName(), NoLookupLocation.FROM_JAVA_LOADER) : null;
            if (interfaceC3366dF instanceof InterfaceC3364b) {
                return (InterfaceC3364b) interfaceC3366dF;
            }
            return null;
        }
        if (cVarD == null) {
            return null;
        }
        F f10 = (F) CollectionsKt.firstOrNull(this.f9848a.a(cVarD.b()));
        if (f10 == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(javaClass, "jClass");
        I i10 = f10.f3904k.f3981d;
        i10.getClass();
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        return i10.v(javaClass.getName(), javaClass);
    }
}
