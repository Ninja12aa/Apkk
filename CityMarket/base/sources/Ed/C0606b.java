package Ed;

import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: Ed.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0606b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0606b f1761a = new C0606b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static a f1762b;

    /* JADX INFO: renamed from: Ed.b$a */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final Method f1763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final Method f1764b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Method f1765c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final Method f1766d;

        public a(@Nullable Method method, @Nullable Method method2, @Nullable Method method3, @Nullable Method method4) {
            this.f1763a = method;
            this.f1764b = method2;
            this.f1765c = method3;
            this.f1766d = method4;
        }
    }

    private C0606b() {
    }

    public static a a() {
        a aVar = f1762b;
        if (aVar == null) {
            try {
                aVar = new a(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
            } catch (NoSuchMethodException unused) {
                aVar = new a(null, null, null, null);
            }
            f1762b = aVar;
        }
        return aVar;
    }
}
