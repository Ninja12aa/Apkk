package p394yd;

import Bd.AbstractC0544l;
import Bd.X;
import Wd.e;
import Zd.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptySet;
import p174kotlin.collections.IntIterator;
import p174kotlin.collections.M;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.ranges.IntRange;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p174kotlin.reflect.jvm.internal.impl.storage.g;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p174kotlin.reflect.jvm.internal.impl.types.C3060s;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.p0;

/* JADX INFO: compiled from: NotFoundClasses.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final n f37996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC3385x f37997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final g<c, C> f37998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final g<a, InterfaceC3364b> f37999d;

    /* JADX INFO: compiled from: NotFoundClasses.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final p174kotlin.reflect.jvm.internal.impl.name.b f38000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final List<Integer> f38001b;

        public a(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b classId, @NotNull List<Integer> typeParametersCount) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            Intrinsics.checkNotNullParameter(typeParametersCount, "typeParametersCount");
            this.f38000a = classId;
            this.f38001b = typeParametersCount;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f38000a, aVar.f38000a) && Intrinsics.a(this.f38001b, aVar.f38001b);
        }

        public final int hashCode() {
            return this.f38001b.hashCode() + (this.f38000a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            return "ClassRequest(classId=" + this.f38000a + ", typeParametersCount=" + this.f38001b + ')';
        }
    }

    /* JADX INFO: compiled from: NotFoundClasses.kt */
    public static final class b extends AbstractC0544l {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f38002i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public final ArrayList f38003j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @NotNull
        public final C3060s f38004k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull n storageManager, @NotNull InterfaceC3369g container, @NotNull f name, boolean z10, int i10) {
            super(storageManager, container, name, T.f38018a, false);
            Intrinsics.checkNotNullParameter(storageManager, "storageManager");
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(name, "name");
            this.f38002i = z10;
            IntRange intRangeF = p174kotlin.ranges.b.f(0, i10);
            ArrayList arrayList = new ArrayList(q.m(intRangeF, 10));
            Iterator<Integer> it = intRangeF.iterator();
            while (((p299sd.a) it).f35960c) {
                int iB = ((IntIterator) it).b();
                p409zd.g.f38359k3.getClass();
                arrayList.add(X.N0(this, zd.g.a.f38361b, Variance.INVARIANT, f.j("T" + iB), iB, storageManager));
            }
            this.f38003j = arrayList;
            this.f38004k = new C3060s(this, c0.b(this), M.b(e.j(this).p().e()), storageManager);
        }

        @Override // p394yd.InterfaceC3364b
        public final boolean D() {
            return false;
        }

        @Override // p394yd.InterfaceC3383v
        public final boolean F0() {
            return false;
        }

        @Override // p394yd.InterfaceC3364b
        public final boolean I0() {
            return false;
        }

        @Override // p394yd.InterfaceC3364b
        @NotNull
        public final Collection<InterfaceC3364b> J() {
            return EmptyList.f31207a;
        }

        @Override // Bd.E
        public final l K(p174kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            return l.b.f10414b;
        }

        @Override // p394yd.InterfaceC3383v
        public final boolean L() {
            return false;
        }

        @Override // p394yd.InterfaceC3367e
        public final boolean M() {
            return this.f38002i;
        }

        @Override // p394yd.InterfaceC3364b
        @Nullable
        public final p174kotlin.reflect.jvm.internal.impl.descriptors.b R() {
            return null;
        }

        @Override // p394yd.InterfaceC3364b
        public final l S() {
            return l.b.f10414b;
        }

        @Override // p394yd.InterfaceC3364b
        @Nullable
        public final InterfaceC3364b V() {
            return null;
        }

        @Override // p394yd.InterfaceC3364b
        @NotNull
        public final ClassKind f() {
            return ClassKind.CLASS;
        }

        @Override // p409zd.a
        @NotNull
        public final p409zd.g getAnnotations() {
            p409zd.g.f38359k3.getClass();
            return zd.g.a.f38361b;
        }

        @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3383v, p394yd.InterfaceC3373k
        @NotNull
        public final AbstractC3377o getVisibility() {
            C3376n.h PUBLIC = C3376n.f38046e;
            Intrinsics.checkNotNullExpressionValue(PUBLIC, "PUBLIC");
            return PUBLIC;
        }

        @Override // Bd.AbstractC0544l, p394yd.InterfaceC3383v
        public final boolean isExternal() {
            return false;
        }

        @Override // p394yd.InterfaceC3364b
        public final boolean isInline() {
            return false;
        }

        @Override // p394yd.InterfaceC3366d
        public final p0 k() {
            return this.f38004k;
        }

        @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3383v
        @NotNull
        public final Modality l() {
            return Modality.FINAL;
        }

        @Override // p394yd.InterfaceC3364b
        @NotNull
        public final Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.b> m() {
            return EmptySet.f31178a;
        }

        @Override // p394yd.InterfaceC3364b
        public final boolean n() {
            return false;
        }

        @NotNull
        public final String toString() {
            return "class " + getName() + " (not found)";
        }

        @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3367e
        @NotNull
        public final List<Y> v() {
            return this.f38003j;
        }

        @Override // p394yd.InterfaceC3364b
        public final boolean z() {
            return false;
        }

        @Override // p394yd.InterfaceC3364b
        @Nullable
        public final d0<Y> z0() {
            return null;
        }
    }

    public B(@NotNull n storageManager, @NotNull InterfaceC3385x module) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        this.f37996a = storageManager;
        this.f37997b = module;
        this.f37998c = storageManager.h(new C3387z(this));
        this.f37999d = storageManager.h(new A(this));
    }

    @NotNull
    public final InterfaceC3364b a(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b classId, @NotNull List<Integer> typeParametersCount) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(typeParametersCount, "typeParametersCount");
        return (InterfaceC3364b) ((LockBasedStorageManager.k) this.f37999d).invoke(new a(classId, typeParametersCount));
    }
}
