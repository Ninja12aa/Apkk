package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import Rd.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p046ce.C1524x;
import p078ee.u;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import p183l7.h;
import p394yd.U;

/* JADX INFO: compiled from: KotlinJvmBinarySourceElement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class z implements u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final x f31834b;

    public z(@NotNull x binaryClass, @Nullable C1524x<e> c1524x, boolean z10, @NotNull DeserializedContainerAbiStability abiStability) {
        Intrinsics.checkNotNullParameter(binaryClass, "binaryClass");
        Intrinsics.checkNotNullParameter(abiStability, "abiStability");
        this.f31834b = binaryClass;
    }

    @Override // p394yd.T
    @NotNull
    public final U.a a() {
        U.a NO_SOURCE_FILE = U.f38019a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    @Override // p078ee.u
    @NotNull
    public final String c() {
        return h.h(new StringBuilder("Class '"), this.f31834b.f().a().f32390a.f32394a, '\'');
    }

    @NotNull
    public final String toString() {
        return z.class.getSimpleName() + ": " + this.f31834b;
    }
}
