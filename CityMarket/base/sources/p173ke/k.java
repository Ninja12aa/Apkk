package p173ke;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f31126a;

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f31127b = new a();

        private a() {
            super("must be a member function", null);
        }

        @Override // p173ke.f
        public final boolean a(@NotNull JavaMethodDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.f808j != null;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final b f31128b = new b();

        private b() {
            super("must be a member or an extension function", null);
        }

        @Override // p173ke.f
        public final boolean a(@NotNull JavaMethodDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return (functionDescriptor.f808j == null && functionDescriptor.f807i == null) ? false : true;
        }
    }

    private k(String str) {
        this.f31126a = str;
    }

    public /* synthetic */ k(String str, DefaultConstructorMarker defaultConstructorMarker) {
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
        return this.f31126a;
    }
}
