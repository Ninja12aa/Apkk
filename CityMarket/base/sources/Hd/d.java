package Hd;

import Md.InterfaceC0894a;
import com.medallia.digital.mobilesdk.S0;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p394yd.T;

/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public class d implements p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ p174kotlin.reflect.j<Object>[] f2876f = {J.f31221a.f(new B(d.class, S0.f24292a, "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.c f2877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final T f2878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i f2879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Md.b f2880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2881e;

    public d(@NotNull Id.k c10, @Nullable InterfaceC0894a interfaceC0894a, @NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        T NO_SOURCE;
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f2877a = fqName;
        if (interfaceC0894a != null) {
            NO_SOURCE = c10.f3236a.f3211j.a(interfaceC0894a);
        } else {
            NO_SOURCE = T.f38018a;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        }
        this.f2878b = NO_SOURCE;
        this.f2879c = c10.f3236a.f3202a.e(new c(c10, this));
        this.f2880d = interfaceC0894a != null ? (Md.b) CollectionsKt.J(interfaceC0894a.e()) : null;
        this.f2881e = false;
    }

    @Override // p409zd.c
    @NotNull
    public Map<p174kotlin.reflect.jvm.internal.impl.name.f, p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> a() {
        return I.f();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.f
    public final boolean b() {
        return this.f2881e;
    }

    @Override // p409zd.c
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.c d() {
        return this.f2877a;
    }

    @Override // p409zd.c
    public final P getType() {
        return (Y) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f2879c, f2876f[0]);
    }

    @Override // p409zd.c
    @NotNull
    public final T j() {
        return this.f2878b;
    }
}
