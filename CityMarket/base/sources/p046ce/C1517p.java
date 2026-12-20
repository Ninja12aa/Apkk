package p046ce;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p394yd.C;
import p394yd.D;
import p394yd.H;

/* JADX INFO: renamed from: ce.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeserializedClassDataFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1517p implements InterfaceC1510i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final D f16832a;

    public C1517p(@NotNull D packageFragmentProvider) {
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        this.f16832a = packageFragmentProvider;
    }

    @Override // p046ce.InterfaceC1510i
    @Nullable
    public final C1509h a(@NotNull b classId) {
        C1509h c1509hA;
        Intrinsics.checkNotNullParameter(classId, "classId");
        for (C c10 : H.c(this.f16832a, classId.f32385a)) {
            if ((c10 instanceof AbstractC1518q) && (c1509hA = ((AbstractC1518q) c10).G0().a(classId)) != null) {
                return c1509hA;
            }
        }
        return null;
    }
}
