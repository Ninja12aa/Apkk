package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p394yd.InterfaceC3385x;
import p409zd.c;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3031a extends g<c> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3031a(@NotNull c value) {
        super(value);
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
    @NotNull
    public final P a(@NotNull InterfaceC3385x module) {
        Intrinsics.checkNotNullParameter(module, "module");
        return ((c) this.f32642a).getType();
    }
}
