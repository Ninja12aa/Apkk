package p174kotlin.reflect.jvm.internal.impl.load.java;

import Vd.b;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.resolve.deprecation.DeprecationLevelValue;
import p394yd.InterfaceC3369g;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3016l extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC3369g f31679a;

    public C3016l(@NotNull InterfaceC3369g target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.f31679a = target;
    }

    @Override // Vd.a
    @NotNull
    public final DeprecationLevelValue a() {
        return DeprecationLevelValue.ERROR;
    }
}
