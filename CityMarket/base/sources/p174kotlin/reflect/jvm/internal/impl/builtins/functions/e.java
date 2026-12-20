package p174kotlin.reflect.jvm.internal.impl.builtins.functions;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p183l7.h;
import p378xd.p;

/* JADX INFO: compiled from: FunctionTypeKind.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.c f31486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f31487b;

    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class a extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f31488c = new a();

        private a() {
            super(p.f37456l, "Function", false, null);
        }
    }

    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class b extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final b f31489c = new b();

        private b() {
            super(p.f37453i, "KFunction", true, null);
        }
    }

    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class c extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final c f31490c = new c();

        private c() {
            super(p.f37453i, "KSuspendFunction", true, null);
        }
    }

    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class d extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final d f31491c = new d();

        private d() {
            super(p.f37450f, "SuspendFunction", false, null);
        }
    }

    public e(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c packageFqName, @NotNull String classNamePrefix, boolean z10, @Nullable p174kotlin.reflect.jvm.internal.impl.name.b bVar) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(classNamePrefix, "classNamePrefix");
        this.f31486a = packageFqName;
        this.f31487b = classNamePrefix;
    }

    @NotNull
    public final f a(int i10) {
        f fVarJ = f.j(this.f31487b + i10);
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        return fVarJ;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f31486a);
        sb2.append('.');
        return h.h(sb2, this.f31487b, 'N');
    }
}
