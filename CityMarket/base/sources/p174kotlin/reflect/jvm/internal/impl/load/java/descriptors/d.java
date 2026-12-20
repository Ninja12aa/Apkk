package p174kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.g;
import p394yd.InterfaceC3364b;
import p394yd.M;

/* JADX INFO: compiled from: JavaForKotlinOverridePropertyDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends e {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    @NotNull
    public final g f31663D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    @Nullable
    public final g f31664E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    @NotNull
    public final M f31665F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull InterfaceC3364b ownerDescriptor, @NotNull g getterMethod, @Nullable g gVar, @NotNull M overriddenProperty) {
        super(ownerDescriptor, zd.g.a.f38361b, getterMethod.l(), getterMethod.getVisibility(), gVar != null, overriddenProperty.getName(), getterMethod.j(), null, CallableMemberDescriptor.Kind.DECLARATION, false, null);
        Intrinsics.checkNotNullParameter(ownerDescriptor, "ownerDescriptor");
        Intrinsics.checkNotNullParameter(getterMethod, "getterMethod");
        Intrinsics.checkNotNullParameter(overriddenProperty, "overriddenProperty");
        p409zd.g.f38359k3.getClass();
        this.f31663D = getterMethod;
        this.f31664E = gVar;
        this.f31665F = overriddenProperty;
    }
}
