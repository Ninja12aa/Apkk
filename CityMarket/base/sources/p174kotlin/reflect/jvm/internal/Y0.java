package p174kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: compiled from: ReflectProperties.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Y0 {

    /* JADX INFO: compiled from: ReflectProperties.java */
    public static class a<T> extends b<T> implements Function0<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Function0<T> f31389b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile SoftReference<Object> f31390c;

        public a(@Nullable T t10, @NotNull Function0<T> function0) {
            if (function0 == null) {
                throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null");
            }
            this.f31390c = null;
            this.f31389b = function0;
            if (t10 != null) {
                this.f31390c = new SoftReference<>(t10);
            }
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final T invoke() {
            T t10;
            SoftReference<Object> softReference = this.f31390c;
            if (softReference == null || (t10 = (T) softReference.get()) == null) {
                T tInvoke = this.f31389b.invoke();
                this.f31390c = new SoftReference<>(tInvoke == null ? b.f31391a : tInvoke);
                return tInvoke;
            }
            if (t10 == b.f31391a) {
                return null;
            }
            return t10;
        }
    }

    /* JADX INFO: compiled from: ReflectProperties.java */
    public static abstract class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f31391a = new a();

        /* JADX INFO: compiled from: ReflectProperties.java */
        public static class a {
        }
    }

    @NotNull
    public static a a(@Nullable CallableMemberDescriptor callableMemberDescriptor, @NotNull Function0 function0) {
        if (function0 != null) {
            return new a(callableMemberDescriptor, function0);
        }
        throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties.lazySoft must not be null");
    }
}
