package p174kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final z f32616a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Set<c> f32617b;

    static {
        c[] elements = {new c("kotlin.internal.NoInfer"), new c("kotlin.internal.Exact")};
        Intrinsics.checkNotNullParameter(elements, "elements");
        f32617b = C2978n.I(elements);
    }

    private z() {
    }
}
