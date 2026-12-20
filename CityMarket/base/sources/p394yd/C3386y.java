package p394yd;

import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p125he.f;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: yd.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MultiFieldValueClassRepresentation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3386y<Type extends f> extends d0<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<Pair<p174kotlin.reflect.jvm.internal.impl.name.f, Type>> f38064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<p174kotlin.reflect.jvm.internal.impl.name.f, Type> f38065b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C3386y(@NotNull List<? extends Pair<p174kotlin.reflect.jvm.internal.impl.name.f, ? extends Type>> underlyingPropertyNamesToTypes) {
        super(null);
        Intrinsics.checkNotNullParameter(underlyingPropertyNamesToTypes, "underlyingPropertyNamesToTypes");
        this.f38064a = underlyingPropertyNamesToTypes;
        Map<p174kotlin.reflect.jvm.internal.impl.name.f, Type> mapN = I.n(underlyingPropertyNamesToTypes);
        if (mapN.size() != underlyingPropertyNamesToTypes.size()) {
            throw new IllegalArgumentException("Some properties have the same names");
        }
        this.f38065b = mapN;
    }

    @Override // p394yd.d0
    public final boolean a(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f38065b.containsKey(name);
    }

    @NotNull
    public final String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + this.f38064a + ')';
    }
}
