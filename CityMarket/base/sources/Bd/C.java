package Bd;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3371i;

/* JADX INFO: compiled from: LazyPackageViewDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public class C extends AbstractC0547o implements p394yd.J {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ p174kotlin.reflect.j<Object>[] f623h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final I f624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.c f625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i f626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i f627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Zd.j f628g;

    static {
        p174kotlin.jvm.internal.B b10 = new p174kotlin.jvm.internal.B(C.class, "fragments", "getFragments()Ljava/util/List;", 0);
        p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
        f623h = new p174kotlin.reflect.j[]{k10.f(b10), android.support.v4.media.session.c.p(C.class, "empty", "getEmpty()Z", 0, k10)};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C(@NotNull I module, @NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull p174kotlin.reflect.jvm.internal.impl.storage.n storageManager) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        p409zd.g.f38359k3.getClass();
        zd.g.a.C0515a c0515a = zd.g.a.f38361b;
        p174kotlin.reflect.jvm.internal.impl.name.d dVar = fqName.f32390a;
        super(c0515a, dVar.c() ? p174kotlin.reflect.jvm.internal.impl.name.d.f32393f : dVar.f());
        this.f624c = module;
        this.f625d = fqName;
        this.f626e = storageManager.e(new C0557z(this));
        this.f627f = storageManager.e(new A(this));
        this.f628g = new Zd.j(storageManager, new B(this));
    }

    @Override // p394yd.J
    @NotNull
    public final List<p394yd.C> I() {
        return (List) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f626e, f623h[0]);
    }

    @Override // p394yd.J
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.c d() {
        return this.f625d;
    }

    @Override // p394yd.InterfaceC3369g
    public final InterfaceC3369g e() {
        p174kotlin.reflect.jvm.internal.impl.name.c cVar = this.f625d;
        if (cVar.f32390a.c()) {
            return null;
        }
        return this.f624c.N(cVar.b());
    }

    public final boolean equals(@Nullable Object obj) {
        p394yd.J j10 = obj instanceof p394yd.J ? (p394yd.J) obj : null;
        if (j10 == null) {
            return false;
        }
        if (Intrinsics.a(this.f625d, j10.d())) {
            return Intrinsics.a(this.f624c, j10.v0());
        }
        return false;
    }

    public final int hashCode() {
        return this.f625d.hashCode() + (this.f624c.hashCode() * 31);
    }

    @Override // p394yd.J
    public final boolean isEmpty() {
        return ((Boolean) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f627f, f623h[1])).booleanValue();
    }

    @Override // p394yd.J
    @NotNull
    public final Zd.l s() {
        return this.f628g;
    }

    @Override // p394yd.J
    public final I v0() {
        return this.f624c;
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
        builder.append(tVar.I("package"));
        String strG = tVar.G(this.f625d.f32390a);
        if (strG.length() > 0) {
            builder.append(" ");
            builder.append(strG);
        }
        if (tVar.f32556e.n()) {
            builder.append(" in context of ");
            tVar.P(this.f624c, builder, false);
        }
        return (R) Unit.f31176a;
    }
}
