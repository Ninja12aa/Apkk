package Jd;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;

/* JADX INFO: compiled from: LazyJavaPackageFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class F extends Bd.K {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ p174kotlin.reflect.j<Object>[] f3899n;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Md.t f3900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Id.k f3901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final Rd.e f3902i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i f3903j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final C0854f f3904k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i<List<p174kotlin.reflect.jvm.internal.impl.name.c>> f3905l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final p409zd.g f3906m;

    /* JADX INFO: compiled from: LazyJavaPackageFragment.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3907a;

        static {
            int[] iArr = new int[KotlinClassHeader.Kind.values().length];
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS_PART.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KotlinClassHeader.Kind.FILE_FACADE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f3907a = iArr;
        }
    }

    static {
        p174kotlin.jvm.internal.B b10 = new p174kotlin.jvm.internal.B(F.class, "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;", 0);
        p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
        f3899n = new p174kotlin.reflect.j[]{k10.f(b10), android.support.v4.media.session.c.p(F.class, "partToFacade", "getPartToFacade()Ljava/util/HashMap;", 0, k10)};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(@NotNull Id.k outerContext, @NotNull Md.t jPackage) {
        p409zd.g gVarA;
        super(outerContext.f3236a.f3216o, jPackage.d());
        Intrinsics.checkNotNullParameter(outerContext, "outerContext");
        Intrinsics.checkNotNullParameter(jPackage, "jPackage");
        this.f3900g = jPackage;
        Id.k kVarA = Id.c.a(outerContext, this, null, 6);
        this.f3901h = kVarA;
        this.f3902i = p220ne.c.a(outerContext.f3236a.f3205d.c().f16804c);
        Id.d dVar = kVarA.f3236a;
        this.f3903j = dVar.f3202a.e(new C(this));
        this.f3904k = new C0854f(kVarA, jPackage, this);
        D d10 = new D(this);
        EmptyList emptyList = EmptyList.f31207a;
        p174kotlin.reflect.jvm.internal.impl.storage.n nVar = dVar.f3202a;
        this.f3905l = nVar.c(d10, emptyList);
        if (dVar.f3223v.f31581c) {
            p409zd.g.f38359k3.getClass();
            gVarA = zd.g.a.f38361b;
        } else {
            gVarA = Id.h.a(kVarA, jPackage);
        }
        this.f3906m = gVarA;
        nVar.e(new E(this));
    }

    @Override // p409zd.b, p409zd.a
    @NotNull
    public final p409zd.g getAnnotations() {
        return this.f3906m;
    }

    @Override // Bd.K, Bd.AbstractC0548p, p394yd.InterfaceC3372j
    @NotNull
    public final p394yd.T j() {
        return new p174kotlin.reflect.jvm.internal.impl.load.kotlin.y(this);
    }

    @Override // p394yd.C
    public final Zd.l s() {
        return this.f3904k;
    }

    @Override // Bd.K, Bd.AbstractC0547o
    @NotNull
    public final String toString() {
        return "Lazy Java package fragment: " + this.f660e + " of module " + this.f3901h.f3236a.f3216o;
    }
}
