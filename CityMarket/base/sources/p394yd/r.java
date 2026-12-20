package p394yd;

import org.jetbrains.annotations.NotNull;
import p125he.f;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InlineClassRepresentation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class r<Type extends f> extends d0<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.f f38060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Type f38061b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f underlyingPropertyName, @NotNull Type underlyingType) {
        super(null);
        Intrinsics.checkNotNullParameter(underlyingPropertyName, "underlyingPropertyName");
        Intrinsics.checkNotNullParameter(underlyingType, "underlyingType");
        this.f38060a = underlyingPropertyName;
        this.f38061b = underlyingType;
    }

    @Override // p394yd.d0
    public final boolean a(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return Intrinsics.a(this.f38060a, name);
    }

    @NotNull
    public final String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f38060a + ", underlyingType=" + this.f38061b + ')';
    }
}
