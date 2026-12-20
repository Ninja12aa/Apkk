package p174kotlin.reflect.jvm.internal.impl.resolve;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.reflect.jvm.internal.impl.descriptors.a;
import p394yd.InterfaceC3364b;

/* JADX INFO: loaded from: classes3.dex */
public interface ExternalOverridabilityCondition {

    public enum Contract {
        CONFLICTS_ONLY,
        SUCCESS_ONLY,
        BOTH
    }

    public enum Result {
        OVERRIDABLE,
        INCOMPATIBLE,
        UNKNOWN
    }

    @NotNull
    Result a(@NotNull a aVar, @NotNull a aVar2, @Nullable InterfaceC3364b interfaceC3364b);

    @NotNull
    Contract b();
}
