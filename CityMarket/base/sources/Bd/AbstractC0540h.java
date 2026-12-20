package Bd;

import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p394yd.AbstractC3377o;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3371i;
import p394yd.InterfaceC3372j;

/* JADX INFO: renamed from: Bd.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractTypeAliasDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0540h extends AbstractC0548p implements p394yd.X {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ p174kotlin.reflect.j<Object>[] f748i = {p174kotlin.jvm.internal.J.f31221a.f(new p174kotlin.jvm.internal.B(AbstractC0540h.class, "constructors", "getConstructors()Ljava/util/Collection;", 0))};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.n f749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final AbstractC3377o f750f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<? extends p394yd.Y> f751g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final a f752h;

    /* JADX INFO: renamed from: Bd.h$a */
    /* JADX INFO: compiled from: AbstractTypeAliasDescriptor.kt */
    public static final class a implements p0 {
        public a() {
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
        public final List<p394yd.Y> getParameters() {
            return AbstractC0540h.this.G0();
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
        public final Collection<p174kotlin.reflect.jvm.internal.impl.types.P> n() {
            Collection<p174kotlin.reflect.jvm.internal.impl.types.P> collectionN = ((p078ee.H) AbstractC0540h.this).g0().M0().n();
            Intrinsics.checkNotNullExpressionValue(collectionN, "getSupertypes(...)");
            return collectionN;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
        public final p378xd.j p() {
            return Wd.e.e(AbstractC0540h.this);
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
        public final InterfaceC3366d q() {
            return AbstractC0540h.this;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
        public final boolean r() {
            return true;
        }

        public final String toString() {
            return "[typealias " + AbstractC0540h.this.getName().c() + ']';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0540h(@NotNull p174kotlin.reflect.jvm.internal.impl.storage.n storageManager, @NotNull InterfaceC3369g containingDeclaration, @NotNull p409zd.g annotations, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull p394yd.T sourceElement, @NotNull AbstractC3377o visibilityImpl) {
        super(containingDeclaration, annotations, name, sourceElement);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sourceElement, "sourceElement");
        Intrinsics.checkNotNullParameter(visibilityImpl, "visibilityImpl");
        this.f749e = storageManager;
        this.f750f = visibilityImpl;
        storageManager.e(new C0537e(this));
        this.f752h = new a();
    }

    @Override // Bd.AbstractC0548p
    /* JADX INFO: renamed from: A0 */
    public final InterfaceC3372j G0() {
        return this;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean F0() {
        return false;
    }

    @NotNull
    public abstract List<p394yd.Y> G0();

    @Override // p394yd.InterfaceC3383v
    public final boolean L() {
        return false;
    }

    @Override // p394yd.InterfaceC3367e
    public final boolean M() {
        return D0.d(((p078ee.H) this).g0(), new C0538f(this), null);
    }

    @Override // Bd.AbstractC0548p, Bd.AbstractC0547o, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    /* JADX INFO: renamed from: a */
    public final InterfaceC3366d G0() {
        return this;
    }

    @Override // Bd.AbstractC0548p, Bd.AbstractC0547o, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    /* JADX INFO: renamed from: a */
    public final InterfaceC3369g G0() {
        return this;
    }

    @Override // p394yd.InterfaceC3383v, p394yd.InterfaceC3373k
    @NotNull
    public final AbstractC3377o getVisibility() {
        return this.f750f;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean isExternal() {
        return false;
    }

    @Override // p394yd.InterfaceC3366d
    @NotNull
    public final p0 k() {
        return this.f752h;
    }

    @Override // Bd.AbstractC0547o
    @NotNull
    public final String toString() {
        return "typealias " + getName().c();
    }

    @Override // p394yd.InterfaceC3367e
    @NotNull
    public final List<p394yd.Y> v() {
        List list = this.f751g;
        if (list != null) {
            return list;
        }
        Intrinsics.l("declaredTypeParametersImpl");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p394yd.InterfaceC3369g
    public final <R, D> R x(@NotNull InterfaceC3371i<R, D> visitor, D d10) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        StringBuilder builder = (StringBuilder) d10;
        Intrinsics.checkNotNullParameter(this, "descriptor");
        Intrinsics.checkNotNullParameter(builder, "builder");
        int i10 = p174kotlin.reflect.jvm.internal.impl.renderer.t.f32555g;
        p174kotlin.reflect.jvm.internal.impl.renderer.t tVar = p174kotlin.reflect.jvm.internal.impl.renderer.t.this;
        tVar.getClass();
        tVar.y(builder, this, null);
        AbstractC3377o abstractC3377o = this.f750f;
        Intrinsics.checkNotNullExpressionValue(abstractC3377o, "getVisibility(...)");
        tVar.h0(abstractC3377o, builder);
        tVar.K(this, builder);
        builder.append(tVar.I("typealias"));
        builder.append(" ");
        tVar.P(this, builder, true);
        List<p394yd.Y> listV = v();
        Intrinsics.checkNotNullExpressionValue(listV, "getDeclaredTypeParameters(...)");
        tVar.c0(listV, builder, false);
        tVar.z(this, builder);
        builder.append(" = ");
        builder.append(tVar.X(((p078ee.H) this).g0()));
        return (R) Unit.f31176a;
    }
}
