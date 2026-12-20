package p014ae;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.a;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.P;

/* JADX INFO: compiled from: ContextReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends a implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f10809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final f f10810d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull a declarationDescriptor, @NotNull P receiverType, @Nullable f fVar, @Nullable g gVar) {
        super(receiverType, gVar);
        Intrinsics.checkNotNullParameter(declarationDescriptor, "declarationDescriptor");
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        this.f10809c = declarationDescriptor;
        this.f10810d = fVar;
    }

    @Override // p014ae.f
    @Nullable
    public final f a() {
        return this.f10810d;
    }

    @NotNull
    public final String toString() {
        return "Cxt { " + this.f10809c + " }";
    }
}
