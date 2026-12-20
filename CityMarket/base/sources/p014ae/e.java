package p014ae;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p394yd.InterfaceC3364b;

/* JADX INFO: compiled from: ImplicitClassReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
public class e implements g, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC3364b f10812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC3364b f10813b;

    public e(@NotNull InterfaceC3364b classDescriptor, @Nullable e eVar) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        this.f10812a = classDescriptor;
        this.f10813b = classDescriptor;
    }

    public final boolean equals(@Nullable Object obj) {
        e eVar = obj instanceof e ? (e) obj : null;
        return Intrinsics.a(this.f10812a, eVar != null ? eVar.f10812a : null);
    }

    @Override // p014ae.g
    public final P getType() {
        Y yU = this.f10812a.u();
        Intrinsics.checkNotNullExpressionValue(yU, "getDefaultType(...)");
        return yU;
    }

    public final int hashCode() {
        return this.f10812a.hashCode();
    }

    @Override // p014ae.i
    @NotNull
    public final InterfaceC3364b t() {
        return this.f10812a;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Class{");
        Y yU = this.f10812a.u();
        Intrinsics.checkNotNullExpressionValue(yU, "getDefaultType(...)");
        sb2.append(yU);
        sb2.append('}');
        return sb2.toString();
    }
}
