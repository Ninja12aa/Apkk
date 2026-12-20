package Bd;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Unit;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p394yd.C3380s;
import p394yd.C3381t;
import p394yd.C3384w;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3371i;
import p394yd.InterfaceC3382u;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: ModuleDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class I extends AbstractC0547o implements InterfaceC3385x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.n f643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p378xd.j f644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Map<C3384w<?>, Object> f645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final L f646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public F f647g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public p394yd.D f648h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f649i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.g<p174kotlin.reflect.jvm.internal.impl.name.c, p394yd.J> f650j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f651k;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public I(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f moduleName, @NotNull p174kotlin.reflect.jvm.internal.impl.storage.n storageManager, @NotNull p378xd.j builtIns, @Nullable Sd.a aVar) {
        this(moduleName, storageManager, builtIns, aVar, null, null, 48, null);
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f moduleName, @NotNull p174kotlin.reflect.jvm.internal.impl.storage.n storageManager, @NotNull p378xd.j builtIns, @Nullable Sd.a aVar, @NotNull Map<C3384w<?>, ? extends Object> capabilities, @Nullable p174kotlin.reflect.jvm.internal.impl.name.f fVar) {
        super(zd.g.a.f38361b, moduleName);
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        p409zd.g.f38359k3.getClass();
        this.f643c = storageManager;
        this.f644d = builtIns;
        if (!moduleName.f32400b) {
            throw new IllegalArgumentException("Module name must be special: " + moduleName);
        }
        this.f645e = capabilities;
        L.f662a.getClass();
        L l9 = (L) y(L.a.f664b);
        this.f646f = l9 == null ? L.b.f665b : l9;
        this.f649i = true;
        this.f650j = storageManager.h(new G(this));
        this.f651k = kotlin.m.b(new H(this));
    }

    public /* synthetic */ I(p174kotlin.reflect.jvm.internal.impl.name.f fVar, p174kotlin.reflect.jvm.internal.impl.storage.n nVar, p378xd.j jVar, Sd.a aVar, Map map, p174kotlin.reflect.jvm.internal.impl.name.f fVar2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, nVar, jVar, (i10 & 8) != 0 ? null : aVar, (i10 & 16) != 0 ? p174kotlin.collections.I.f() : map, (i10 & 32) != 0 ? null : fVar2);
    }

    public final void A0() {
        if (this.f649i) {
            return;
        }
        C3384w<InterfaceC3382u> c3384w = C3381t.f38062a;
        Intrinsics.checkNotNullParameter(this, "<this>");
        InterfaceC3382u interfaceC3382u = (InterfaceC3382u) y(C3381t.f38062a);
        if (interfaceC3382u != null) {
            interfaceC3382u.a();
        } else {
            throw new C3380s("Accessing invalid module descriptor " + this);
        }
    }

    public final void G0(@NotNull I... descriptors) {
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        List descriptors2 = C2978n.H(descriptors);
        Intrinsics.checkNotNullParameter(descriptors2, "descriptors");
        EmptySet friends = EmptySet.f31178a;
        Intrinsics.checkNotNullParameter(descriptors2, "descriptors");
        Intrinsics.checkNotNullParameter(friends, "friends");
        F dependencies = new F(descriptors2, friends, EmptyList.f31207a, friends);
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        this.f647g = dependencies;
    }

    @Override // p394yd.InterfaceC3385x
    @NotNull
    public final p394yd.J N(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        A0();
        return (p394yd.J) ((LockBasedStorageManager.k) this.f650j).invoke(fqName);
    }

    @Override // p394yd.InterfaceC3385x
    public final boolean Q(@NotNull InterfaceC3385x targetModule) {
        Intrinsics.checkNotNullParameter(targetModule, "targetModule");
        if (equals(targetModule)) {
            return true;
        }
        F f10 = this.f647g;
        Intrinsics.c(f10);
        return CollectionsKt.B(f10.f639b, targetModule) || t0().contains(targetModule) || targetModule.t0().contains(this);
    }

    @Override // p394yd.InterfaceC3369g
    @Nullable
    public final InterfaceC3369g e() {
        return null;
    }

    @Override // p394yd.InterfaceC3385x
    @NotNull
    public final p378xd.j p() {
        return this.f644d;
    }

    @Override // p394yd.InterfaceC3385x
    @NotNull
    public final Collection<p174kotlin.reflect.jvm.internal.impl.name.c> r(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull Function1<? super p174kotlin.reflect.jvm.internal.impl.name.f, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        A0();
        A0();
        return ((C0546n) this.f651k.getValue()).r(fqName, nameFilter);
    }

    @Override // p394yd.InterfaceC3385x
    @NotNull
    public final List<InterfaceC3385x> t0() {
        F f10 = this.f647g;
        if (f10 != null) {
            return f10.f640c;
        }
        StringBuilder sb2 = new StringBuilder("Dependencies of module ");
        String str = getName().f32399a;
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        sb2.append(str);
        sb2.append(" were not set");
        throw new AssertionError(sb2.toString());
    }

    @Override // Bd.AbstractC0547o
    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AbstractC0547o.K(this));
        if (!this.f649i) {
            sb2.append(" !isValid");
        }
        sb2.append(" packageFragmentProvider: ");
        p394yd.D d10 = this.f648h;
        sb2.append(d10 != null ? d10.getClass().getSimpleName() : null);
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p394yd.InterfaceC3369g
    @Nullable
    public final <R, D> R x(@NotNull InterfaceC3371i<R, D> visitor, D d10) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        StringBuilder builder = (StringBuilder) d10;
        Intrinsics.checkNotNullParameter(this, "descriptor");
        Intrinsics.checkNotNullParameter(builder, "builder");
        int i10 = p174kotlin.reflect.jvm.internal.impl.renderer.t.f32555g;
        p174kotlin.reflect.jvm.internal.impl.renderer.t.this.P(this, builder, true);
        return (R) Unit.f31176a;
    }

    @Override // p394yd.InterfaceC3385x
    @Nullable
    public final <T> T y(@NotNull C3384w<T> capability) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        T t10 = (T) this.f645e.get(capability);
        if (t10 == null) {
            return null;
        }
        return t10;
    }
}
