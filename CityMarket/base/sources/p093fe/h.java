package p093fe;

import androidx.datastore.preferences.protobuf.C1443e;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p378xd.g;
import p378xd.j;
import p394yd.InterfaceC3366d;
import p394yd.Y;

/* JADX INFO: compiled from: ErrorTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ErrorTypeKind f27416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String[] f27417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f27418c;

    public h(@NotNull ErrorTypeKind kind, @NotNull String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        this.f27416a = kind;
        this.f27417b = formatParams;
        String debugText = ErrorEntity.ERROR_TYPE.getDebugText();
        String debugMessage = kind.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f27418c = C1443e.m(1, debugText, "format(...)", new Object[]{C1443e.m(objArrCopyOf.length, debugMessage, "format(...)", objArrCopyOf)});
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    public final List<Y> getParameters() {
        return EmptyList.f31207a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    public final Collection<P> n() {
        return EmptyList.f31207a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    public final j p() {
        g.f37421f.getClass();
        return (g) g.f37422g.getValue();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    public final InterfaceC3366d q() {
        i.f27419a.getClass();
        return i.f27421c;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    public final boolean r() {
        return false;
    }

    @NotNull
    public final String toString() {
        return this.f27418c;
    }
}
