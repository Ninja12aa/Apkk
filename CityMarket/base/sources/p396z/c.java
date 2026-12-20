package p396z;

import O.e0;
import O.g0;
import O.i0;
import androidx.camera.core.impl.utils.executor.a;
import androidx.camera.core.impl.utils.executor.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceQuirks.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz/c;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f38130a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile i0 f38131b;

    static {
        g0 g0Var = g0.f5357c;
        b bVarA = a.a();
        b bVar = new b();
        g0Var.getClass();
        g0Var.f5358a.c(bVarA, new g0.a(bVar));
    }

    private c() {
    }

    @Nullable
    public static e0 a(@NotNull Class quirkClass) {
        Intrinsics.checkNotNullParameter(quirkClass, "quirkClass");
        i0 i0Var = f38131b;
        if (i0Var != null) {
            return i0Var.b(quirkClass);
        }
        Intrinsics.l("all");
        throw null;
    }
}
