package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.X;
import p394yd.Y;

/* JADX INFO: compiled from: TypeAliasExpansion.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f32814e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final k0 f32815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final X f32816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<w0> f32817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<Y, w0> f32818d;

    /* JADX INFO: compiled from: TypeAliasExpansion.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static k0 a(@Nullable k0 k0Var, @NotNull X typeAliasDescriptor, @NotNull List arguments) {
            Intrinsics.checkNotNullParameter(typeAliasDescriptor, "typeAliasDescriptor");
            Intrinsics.checkNotNullParameter(arguments, "arguments");
            List<Y> parameters = typeAliasDescriptor.k().getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            List<Y> list = parameters;
            ArrayList arrayList = new ArrayList(q.m(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Y) it.next()).G0());
            }
            return new k0(k0Var, typeAliasDescriptor, arguments, I.n(CollectionsKt.n0(arrayList, arguments)), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private k0(k0 k0Var, X x10, List<? extends w0> list, Map<Y, ? extends w0> map) {
        this.f32815a = k0Var;
        this.f32816b = x10;
        this.f32817c = list;
        this.f32818d = map;
    }

    public /* synthetic */ k0(k0 k0Var, X x10, List list, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(k0Var, x10, list, map);
    }

    public final boolean a(@NotNull X descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (!Intrinsics.a(this.f32816b, descriptor)) {
            k0 k0Var = this.f32815a;
            if (!(k0Var != null ? k0Var.a(descriptor) : false)) {
                return false;
            }
        }
        return true;
    }
}
