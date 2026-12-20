package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import Ad.b;
import Bd.C0545m;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptySet;
import p174kotlin.collections.M;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.d;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.storage.i;
import p174kotlin.reflect.jvm.internal.impl.storage.m;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p378xd.p;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: JvmBuiltInClassDescriptorFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final f f31543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final p174kotlin.reflect.jvm.internal.impl.name.b f31544h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC3385x f31545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function1<InterfaceC3385x, InterfaceC3369g> f31546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final i f31547c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ j<Object>[] f31541e = {J.f31221a.f(new B(g.class, "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;", 0))};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f31540d = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final c f31542f = p.f37456l;

    /* JADX INFO: compiled from: JvmBuiltInClassDescriptorFactory.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        d dVar = p.a.f37494d;
        f31543g = dVar.f();
        kotlin.reflect.jvm.internal.impl.name.b.a aVar = p174kotlin.reflect.jvm.internal.impl.name.b.f32384d;
        c cVarG = dVar.g();
        aVar.getClass();
        f31544h = kotlin.reflect.jvm.internal.impl.name.b.a.b(cVarG);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(@NotNull n storageManager, @NotNull InterfaceC3385x moduleDescriptor, @NotNull Function1<? super InterfaceC3385x, ? extends InterfaceC3369g> computeContainingDeclaration) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(computeContainingDeclaration, "computeContainingDeclaration");
        this.f31545a = moduleDescriptor;
        this.f31546b = computeContainingDeclaration;
        this.f31547c = storageManager.e(new e(this, storageManager));
    }

    public /* synthetic */ g(n nVar, InterfaceC3385x interfaceC3385x, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, interfaceC3385x, (i10 & 4) != 0 ? f.f31539a : function1);
    }

    @Override // Ad.b
    @NotNull
    public final Collection<InterfaceC3364b> a(@NotNull c packageFqName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        if (!Intrinsics.a(packageFqName, f31542f)) {
            return EmptySet.f31178a;
        }
        return M.b((C0545m) m.a(this.f31547c, f31541e[0]));
    }

    @Override // Ad.b
    public final boolean b(@NotNull c packageFqName, @NotNull f name) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(name, "name");
        return Intrinsics.a(name, f31543g) && Intrinsics.a(packageFqName, f31542f);
    }

    @Override // Ad.b
    @Nullable
    public final InterfaceC3364b c(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        if (!Intrinsics.a(classId, f31544h)) {
            return null;
        }
        return (C0545m) m.a(this.f31547c, f31541e[0]);
    }
}
