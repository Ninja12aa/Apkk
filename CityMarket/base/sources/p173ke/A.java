package p173ke;

import E.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import p183l7.i;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class A implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f31101a;

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f31102b;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(int i10) {
            StringBuilder sbK = z.k(i10, "must have at least ", " value parameter");
            sbK.append(i10 > 1 ? "s" : "");
            super(sbK.toString(), null);
            this.f31102b = i10;
        }

        @Override // p173ke.f
        public final boolean a(@NotNull JavaMethodDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.h().size() >= this.f31102b;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f31103b;

        public b(int i10) {
            super(i.h("must have exactly ", i10, " value parameters"), null);
            this.f31103b = i10;
        }

        @Override // p173ke.f
        public final boolean a(@NotNull JavaMethodDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.h().size() == this.f31103b;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class c extends A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final c f31104b = new c();

        private c() {
            super("must have no value parameters", null);
        }

        @Override // p173ke.f
        public final boolean a(@NotNull JavaMethodDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.h().isEmpty();
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class d extends A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final d f31105b = new d();

        private d() {
            super("must have a single value parameter", null);
        }

        @Override // p173ke.f
        public final boolean a(@NotNull JavaMethodDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.h().size() == 1;
        }
    }

    private A(String str) {
        this.f31101a = str;
    }

    public /* synthetic */ A(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // p173ke.f
    @Nullable
    public final String b(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        return f.a.a(this, javaMethodDescriptor);
    }

    @Override // p173ke.f
    @NotNull
    public final String getDescription() {
        return this.f31101a;
    }
}
