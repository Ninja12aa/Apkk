package p394yd;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.w0;

/* JADX INFO: compiled from: typeParameterUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC3367e f38008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<w0> f38009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final L f38010c;

    /* JADX WARN: Multi-variable type inference failed */
    public L(@NotNull InterfaceC3367e classifierDescriptor, @NotNull List<? extends w0> arguments, @Nullable L l9) {
        Intrinsics.checkNotNullParameter(classifierDescriptor, "classifierDescriptor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.f38008a = classifierDescriptor;
        this.f38009b = arguments;
        this.f38010c = l9;
    }
}
