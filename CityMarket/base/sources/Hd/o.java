package Hd;

import Md.InterfaceC0894a;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;

/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o extends d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ p174kotlin.reflect.j<Object>[] f2900h = {J.f31221a.f(new B(o.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i f2901g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(@NotNull InterfaceC0894a annotation, @NotNull Id.k c10) {
        super(c10, annotation, xd.p.a.f37513u);
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        Intrinsics.checkNotNullParameter(c10, "c");
        this.f2901g = c10.f3236a.f3202a.e(new n(this));
    }

    @Override // Hd.d, p409zd.c
    @NotNull
    public final Map<p174kotlin.reflect.jvm.internal.impl.name.f, p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<Object>> a() {
        return (Map) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f2901g, f2900h[0]);
    }
}
