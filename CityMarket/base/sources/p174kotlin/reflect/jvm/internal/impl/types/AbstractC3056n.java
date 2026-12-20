package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.storage.i;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p394yd.W;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3056n extends AbstractC3061t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final i<a> f32822b;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.n$a */
    /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Collection<P> f32823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public List<? extends P> f32824b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull Collection<? extends P> allSupertypes) {
            Intrinsics.checkNotNullParameter(allSupertypes, "allSupertypes");
            this.f32823a = allSupertypes;
            p093fe.i.f27419a.getClass();
            this.f32824b = C2979o.c(p093fe.i.f27422d);
        }
    }

    public AbstractC3056n(@NotNull n storageManager) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        this.f32822b = storageManager.f(new C3051i(this), C3052j.f32809a, new C3053k(this));
    }

    @NotNull
    public abstract Collection<P> c();

    @Nullable
    public P d() {
        return null;
    }

    @NotNull
    public Collection<P> e(boolean z10) {
        return EmptyList.f31207a;
    }

    @NotNull
    public abstract W f();

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final List<P> n() {
        return this.f32822b.invoke().f32824b;
    }

    @NotNull
    public List<P> h(@NotNull List<P> supertypes) {
        Intrinsics.checkNotNullParameter(supertypes, "supertypes");
        return supertypes;
    }

    public void i(@NotNull P type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }
}
