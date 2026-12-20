package p014ae;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p394yd.InterfaceC3364b;

/* JADX INFO: compiled from: ContextClassReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends a implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final InterfaceC3364b f10807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final f f10808d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull InterfaceC3364b classDescriptor, @NotNull P receiverType, @Nullable f fVar, @Nullable g gVar) {
        super(receiverType, gVar);
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        this.f10807c = classDescriptor;
        this.f10808d = fVar;
    }

    @Override // p014ae.f
    @Nullable
    public final f a() {
        return this.f10808d;
    }

    @NotNull
    public final String toString() {
        return getType() + ": Ctx { " + this.f10807c + " }";
    }
}
