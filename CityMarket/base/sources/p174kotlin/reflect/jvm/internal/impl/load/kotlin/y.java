package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import Jd.F;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.storage.m;
import p394yd.T;
import p394yd.U;

/* JADX INFO: compiled from: KotlinJvmBinaryPackageSourceElement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class y implements T {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final F f31833b;

    public y(@NotNull F packageFragment) {
        Intrinsics.checkNotNullParameter(packageFragment, "packageFragment");
        this.f31833b = packageFragment;
    }

    @Override // p394yd.T
    @NotNull
    public final U.a a() {
        U.a NO_SOURCE_FILE = U.f38019a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        F f10 = this.f31833b;
        sb2.append(f10);
        sb2.append(": ");
        f10.getClass();
        sb2.append(((Map) m.a(f10.f3903j, F.f3899n[0])).keySet());
        return sb2.toString();
    }
}
