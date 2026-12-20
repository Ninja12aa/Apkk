package p093fe;

import Gd.b;
import Zd.d;
import Zd.l;
import androidx.datastore.preferences.protobuf.C1443e;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptySet;
import p174kotlin.collections.M;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import p183l7.h;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: ErrorScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public class f implements l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f27408b;

    public f(@NotNull ErrorScopeKind kind, @NotNull String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        String debugMessage = kind.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f27408b = C1443e.m(objArrCopyOf.length, debugMessage, "format(...)", objArrCopyOf);
    }

    @Override // Zd.l
    @NotNull
    public Set<p174kotlin.reflect.jvm.internal.impl.name.f> a() {
        return EmptySet.f31178a;
    }

    @Override // Zd.l
    @NotNull
    public Set<p174kotlin.reflect.jvm.internal.impl.name.f> c() {
        return EmptySet.f31178a;
    }

    @Override // Zd.o
    @NotNull
    public Collection<InterfaceC3369g> d(@NotNull d kindFilter, @NotNull Function1<? super p174kotlin.reflect.jvm.internal.impl.name.f, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return EmptyList.f31207a;
    }

    @Override // Zd.l
    @NotNull
    public Set<p174kotlin.reflect.jvm.internal.impl.name.f> e() {
        return EmptySet.f31178a;
    }

    @Override // Zd.o
    @NotNull
    public InterfaceC3366d f(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        String str = String.format(ErrorEntity.ERROR_CLASS.getDebugText(), Arrays.copyOf(new Object[]{name}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        p174kotlin.reflect.jvm.internal.impl.name.f fVarL = p174kotlin.reflect.jvm.internal.impl.name.f.l(str);
        Intrinsics.checkNotNullExpressionValue(fVarL, "special(...)");
        return new a(fVarL);
    }

    @Override // Zd.l
    @NotNull
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set g(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        i.f27419a.getClass();
        return M.b(new b(i.f27421c));
    }

    @Override // Zd.l
    @NotNull
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        i.f27419a.getClass();
        return i.f27424f;
    }

    @NotNull
    public String toString() {
        return h.h(new StringBuilder("ErrorScope{"), this.f27408b, '}');
    }
}
