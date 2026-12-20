package p093fe;

import Gd.b;
import Zd.d;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import p183l7.h;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: ThrowingScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull ErrorScopeKind kind, @NotNull String... formatParams) {
        super(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
    }

    @Override // p093fe.f, Zd.l
    @NotNull
    public final Set<f> a() {
        throw new IllegalStateException();
    }

    @Override // p093fe.f, Zd.l
    public final /* bridge */ /* synthetic */ Collection b(f fVar, NoLookupLocation noLookupLocation) {
        b(fVar, noLookupLocation);
        throw null;
    }

    @Override // p093fe.f, Zd.l
    @NotNull
    public final Set<f> c() {
        throw new IllegalStateException();
    }

    @Override // p093fe.f, Zd.o
    @NotNull
    public final Collection<InterfaceC3369g> d(@NotNull d kindFilter, @NotNull Function1<? super f, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        throw new IllegalStateException(this.f27408b);
    }

    @Override // p093fe.f, Zd.l
    @NotNull
    public final Set<f> e() {
        throw new IllegalStateException();
    }

    @Override // p093fe.f, Zd.o
    @NotNull
    public final InterfaceC3366d f(@NotNull f name, @NotNull b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        throw new IllegalStateException(this.f27408b + ", required name: " + name);
    }

    @Override // p093fe.f, Zd.l
    public final /* bridge */ /* synthetic */ Collection g(f fVar, b bVar) {
        g(fVar, (NoLookupLocation) bVar);
        throw null;
    }

    @Override // p093fe.f
    @NotNull
    /* JADX INFO: renamed from: h */
    public final Set g(@NotNull f name, @NotNull NoLookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        throw new IllegalStateException(this.f27408b + ", required name: " + name);
    }

    @Override // p093fe.f
    @NotNull
    /* JADX INFO: renamed from: i */
    public final Set b(@NotNull f name, @NotNull NoLookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        throw new IllegalStateException(this.f27408b + ", required name: " + name);
    }

    @Override // p093fe.f
    @NotNull
    public final String toString() {
        return h.h(new StringBuilder("ThrowingScope{"), this.f27408b, '}');
    }
}
