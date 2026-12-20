package p174kotlin.reflect.jvm.internal.impl.load.java;

import Jd.C0852d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.a;
import p174kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import p394yd.InterfaceC3364b;
import p394yd.M;

/* JADX INFO: compiled from: FieldOverridabilityCondition.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements ExternalOverridabilityCondition {
    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @NotNull
    public ExternalOverridabilityCondition.Result a(@NotNull a superDescriptor, @NotNull a subDescriptor, @Nullable InterfaceC3364b interfaceC3364b) {
        Intrinsics.checkNotNullParameter(superDescriptor, "superDescriptor");
        Intrinsics.checkNotNullParameter(subDescriptor, "subDescriptor");
        if (!(subDescriptor instanceof M) || !(superDescriptor instanceof M)) {
            return ExternalOverridabilityCondition.Result.UNKNOWN;
        }
        M m10 = (M) subDescriptor;
        M m11 = (M) superDescriptor;
        if (!Intrinsics.a(m10.getName(), m11.getName())) {
            return ExternalOverridabilityCondition.Result.UNKNOWN;
        }
        if (C0852d.a(m10) && C0852d.a(m11)) {
            return ExternalOverridabilityCondition.Result.OVERRIDABLE;
        }
        return (C0852d.a(m10) || C0852d.a(m11)) ? ExternalOverridabilityCondition.Result.INCOMPATIBLE : ExternalOverridabilityCondition.Result.UNKNOWN;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @NotNull
    public ExternalOverridabilityCondition.Contract b() {
        return ExternalOverridabilityCondition.Contract.BOTH;
    }
}
