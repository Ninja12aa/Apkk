package Jd;

import J5.w5;
import Md.InterfaceC0894a;
import com.medallia.digital.mobilesdk.S0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.C3031a;
import p174kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;

/* JADX INFO: renamed from: Jd.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyJavaAnnotationDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0858j implements p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ p174kotlin.reflect.j<Object>[] f3988i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Id.k f3989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC0894a f3990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.j f3991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i f3992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Ld.a f3993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i f3994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3995g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3996h;

    static {
        p174kotlin.jvm.internal.B b10 = new p174kotlin.jvm.internal.B(C0858j.class, "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;", 0);
        p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
        f3988i = new p174kotlin.reflect.j[]{k10.f(b10), android.support.v4.media.session.c.p(C0858j.class, S0.f24292a, "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0, k10), android.support.v4.media.session.c.p(C0858j.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0, k10)};
    }

    public C0858j(@NotNull Id.k c10, @NotNull InterfaceC0894a javaAnnotation, boolean z10) {
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(javaAnnotation, "javaAnnotation");
        this.f3989a = c10;
        this.f3990b = javaAnnotation;
        this.f3991c = c10.f3236a.f3202a.g(new C0855g(this));
        Id.d dVar = c10.f3236a;
        this.f3992d = dVar.f3202a.e(new C0856h(this));
        this.f3993e = dVar.f3211j.a(javaAnnotation);
        this.f3994f = dVar.f3202a.e(new C0857i(this));
        this.f3995g = false;
        this.f3996h = z10;
    }

    public /* synthetic */ C0858j(Id.k kVar, InterfaceC0894a interfaceC0894a, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, interfaceC0894a, (i10 & 4) != 0 ? false : z10);
    }

    @Override // p409zd.c
    @NotNull
    public final Map<p174kotlin.reflect.jvm.internal.impl.name.f, p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> a() {
        return (Map) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f3994f, f3988i[2]);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.f
    public final boolean b() {
        return this.f3995g;
    }

    public final p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?> c(Md.b bVar) {
        p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?> c3031a;
        p174kotlin.reflect.jvm.internal.impl.types.P type;
        if (bVar instanceof Md.o) {
            return p174kotlin.reflect.jvm.internal.impl.resolve.constants.i.f32644a.b(((Md.o) bVar).getValue(), null);
        }
        if (bVar instanceof Md.m) {
            Md.m mVar = (Md.m) bVar;
            return new p174kotlin.reflect.jvm.internal.impl.resolve.constants.k(mVar.b(), mVar.d());
        }
        boolean z10 = bVar instanceof Md.e;
        Id.k kVar = this.f3989a;
        if (z10) {
            Md.e eVar = (Md.e) bVar;
            p174kotlin.reflect.jvm.internal.impl.name.f name = eVar.getName();
            if (name == null) {
                name = p174kotlin.reflect.jvm.internal.impl.load.java.F.f31593b;
            }
            Intrinsics.c(name);
            ArrayList arrayListE = eVar.e();
            if (p174kotlin.reflect.jvm.internal.impl.types.A.d((p174kotlin.reflect.jvm.internal.impl.types.Y) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f3992d, f3988i[1]))) {
                return null;
            }
            InterfaceC3364b interfaceC3364bD = Wd.e.d(this);
            Intrinsics.c(interfaceC3364bD);
            p394yd.f0 f0VarB = Hd.b.b(name, interfaceC3364bD);
            if (f0VarB == null || (type = f0VarB.getType()) == null) {
                type = kVar.f3236a.f3216o.p().i(Variance.INVARIANT, p093fe.i.c(ErrorTypeKind.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT, new String[0]));
                Intrinsics.checkNotNullExpressionValue(type, "getArrayType(...)");
            }
            ArrayList value = new ArrayList(p174kotlin.collections.q.m(arrayListE, 10));
            Iterator it = arrayListE.iterator();
            while (it.hasNext()) {
                p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?> gVarC = c((Md.b) it.next());
                if (gVarC == null) {
                    gVarC = new p174kotlin.reflect.jvm.internal.impl.resolve.constants.u();
                }
                value.add(gVarC);
            }
            p174kotlin.reflect.jvm.internal.impl.resolve.constants.i.f32644a.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(type, "type");
            c3031a = new p174kotlin.reflect.jvm.internal.impl.resolve.constants.y(value, type);
        } else {
            if (!(bVar instanceof Md.c)) {
                if (!(bVar instanceof Md.h)) {
                    return null;
                }
                Ed.H hC = ((Md.h) bVar).c();
                kotlin.reflect.jvm.internal.impl.resolve.constants.s.a aVar = p174kotlin.reflect.jvm.internal.impl.resolve.constants.s.f32651b;
                p174kotlin.reflect.jvm.internal.impl.types.P argumentType = kVar.f3239d.d(hC, w5.g(TypeUsage.COMMON, false, false, null, 7));
                aVar.getClass();
                Intrinsics.checkNotNullParameter(argumentType, "argumentType");
                if (p174kotlin.reflect.jvm.internal.impl.types.A.d(argumentType)) {
                    return null;
                }
                p174kotlin.reflect.jvm.internal.impl.types.P type2 = argumentType;
                int i10 = 0;
                while (p378xd.j.z(type2)) {
                    type2 = ((w0) CollectionsKt.Z(type2.K0())).getType();
                    i10++;
                }
                InterfaceC3366d interfaceC3366dQ = type2.M0().q();
                if (interfaceC3366dQ instanceof InterfaceC3364b) {
                    p174kotlin.reflect.jvm.internal.impl.name.b bVarF = Wd.e.f(interfaceC3366dQ);
                    return bVarF == null ? new p174kotlin.reflect.jvm.internal.impl.resolve.constants.s(new kotlin.reflect.jvm.internal.impl.resolve.constants.s.b.a(argumentType)) : new p174kotlin.reflect.jvm.internal.impl.resolve.constants.s(bVarF, i10);
                }
                if (!(interfaceC3366dQ instanceof p394yd.Y)) {
                    return null;
                }
                kotlin.reflect.jvm.internal.impl.name.b.a aVar2 = p174kotlin.reflect.jvm.internal.impl.name.b.f32384d;
                p174kotlin.reflect.jvm.internal.impl.name.c cVarG = xd.p.a.f37490b.g();
                aVar2.getClass();
                return new p174kotlin.reflect.jvm.internal.impl.resolve.constants.s(kotlin.reflect.jvm.internal.impl.name.b.a.b(cVarG), 0);
            }
            c3031a = new C3031a(new C0858j(this.f3989a, ((Md.c) bVar).a(), false, 4, null));
        }
        return c3031a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p409zd.c
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.name.c d() {
        p174kotlin.reflect.j<Object> p10 = f3988i[0];
        p174kotlin.reflect.jvm.internal.impl.storage.j jVar = this.f3991c;
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        Intrinsics.checkNotNullParameter(p10, "p");
        return (p174kotlin.reflect.jvm.internal.impl.name.c) jVar.invoke();
    }

    @Override // p409zd.c
    public final p174kotlin.reflect.jvm.internal.impl.types.P getType() {
        return (p174kotlin.reflect.jvm.internal.impl.types.Y) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f3992d, f3988i[1]);
    }

    @Override // p409zd.c
    public final p394yd.T j() {
        return this.f3993e;
    }

    @NotNull
    public final String toString() {
        return p174kotlin.reflect.jvm.internal.impl.renderer.m.f32544b.x(this, null);
    }
}
