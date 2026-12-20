package p173ke;

import B.l;
import Wd.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p378xd.j;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class v implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function1<j, P> f31164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f31165b;

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f31166c = new a();

        private a() {
            super("Boolean", u.f31163a, null);
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final b f31167c = new b();

        private b() {
            super("Int", w.f31169a, null);
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class c extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final c f31168c = new c();

        private c() {
            super("Unit", x.f31170a, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private v(String str, Function1<? super j, ? extends P> function1) {
        this.f31164a = function1;
        this.f31165b = l.k("must return ", str);
    }

    public /* synthetic */ v(String str, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function1);
    }

    @Override // p173ke.f
    public final boolean a(@NotNull JavaMethodDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        return Intrinsics.a(functionDescriptor.f805g, this.f31164a.invoke(e.e(functionDescriptor)));
    }

    @Override // p173ke.f
    @Nullable
    public final String b(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        return f.a.a(this, javaMethodDescriptor);
    }

    @Override // p173ke.f
    @NotNull
    public final String getDescription() {
        return this.f31165b;
    }
}
