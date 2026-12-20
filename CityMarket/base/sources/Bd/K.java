package Bd;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3371i;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: PackageFragmentDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class K extends AbstractC0548p implements p394yd.C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.c f660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f661f;

    /* JADX WARN: Illegal instructions before constructor call */
    public K(@NotNull InterfaceC3385x module, @NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        p409zd.g.f38359k3.getClass();
        zd.g.a.C0515a c0515a = zd.g.a.f38361b;
        p174kotlin.reflect.jvm.internal.impl.name.d dVar = fqName.f32390a;
        super(module, c0515a, dVar.c() ? p174kotlin.reflect.jvm.internal.impl.name.d.f32393f : dVar.f(), p394yd.T.f38018a);
        this.f660e = fqName;
        this.f661f = "package " + fqName + " of " + module;
    }

    @Override // p394yd.C
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.c d() {
        return this.f660e;
    }

    @Override // Bd.AbstractC0548p, p394yd.InterfaceC3369g
    @NotNull
    public final InterfaceC3385x e() {
        InterfaceC3369g interfaceC3369gE = super.e();
        Intrinsics.d(interfaceC3369gE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (InterfaceC3385x) interfaceC3369gE;
    }

    @Override // Bd.AbstractC0548p, p394yd.InterfaceC3372j
    @NotNull
    public p394yd.T j() {
        yd.T.a NO_SOURCE = p394yd.T.f38018a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // Bd.AbstractC0547o
    @NotNull
    public String toString() {
        return this.f661f;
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
        builder.append(tVar.I("package-fragment"));
        String strG = tVar.G(this.f660e.f32390a);
        if (strG.length() > 0) {
            builder.append(" ");
            builder.append(strG);
        }
        if (tVar.f32556e.n()) {
            builder.append(" in ");
            tVar.P(e(), builder, false);
        }
        return (R) Unit.f31176a;
    }
}
