package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f31818a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final d f31819b = new d(JvmPrimitiveType.BOOLEAN);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final d f31820c = new d(JvmPrimitiveType.CHAR);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final d f31821d = new d(JvmPrimitiveType.BYTE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final d f31822e = new d(JvmPrimitiveType.SHORT);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final d f31823f = new d(JvmPrimitiveType.INT);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final d f31824g = new d(JvmPrimitiveType.FLOAT);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final d f31825h = new d(JvmPrimitiveType.LONG);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final d f31826i = new d(JvmPrimitiveType.DOUBLE);

    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class a extends t {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public final t f31827j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull t elementType) {
            super(null);
            Intrinsics.checkNotNullParameter(elementType, "elementType");
            this.f31827j = elementType;
        }
    }

    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class c extends t {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public final String f31828j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull String internalName) {
            super(null);
            Intrinsics.checkNotNullParameter(internalName, "internalName");
            this.f31828j = internalName;
        }
    }

    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class d extends t {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        public final JvmPrimitiveType f31829j;

        public d(@Nullable JvmPrimitiveType jvmPrimitiveType) {
            super(null);
            this.f31829j = jvmPrimitiveType;
        }
    }

    private t() {
    }

    public /* synthetic */ t(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public final String toString() {
        u.f31830a.getClass();
        return u.c(this);
    }
}
