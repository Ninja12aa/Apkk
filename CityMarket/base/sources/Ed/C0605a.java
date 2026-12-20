package Ed;

import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: Ed.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReflectJavaRecordComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0605a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0605a f1757a = new C0605a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static C0025a f1758b;

    /* JADX INFO: renamed from: Ed.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ReflectJavaRecordComponent.kt */
    public static final class C0025a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final Method f1759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final Method f1760b;

        public C0025a(@Nullable Method method, @Nullable Method method2) {
            this.f1759a = method;
            this.f1760b = method2;
        }
    }

    private C0605a() {
    }

    public static C0025a a(Object obj) {
        C0025a c0025a = f1758b;
        if (c0025a == null) {
            Class<?> cls = obj.getClass();
            try {
                c0025a = new C0025a(cls.getMethod("getType", null), cls.getMethod("getAccessor", null));
            } catch (NoSuchMethodException unused) {
                c0025a = new C0025a(null, null);
            }
            f1758b = c0025a;
        }
        return c0025a;
    }
}
