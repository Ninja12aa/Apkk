package Ed;

import Md.InterfaceC0894a;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class H implements Md.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f1749a = new a(null);

    /* JADX INFO: compiled from: ReflectJavaType.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static H a(@NotNull Type type) {
            H lVar;
            Intrinsics.checkNotNullParameter(type, "type");
            boolean z10 = type instanceof Class;
            if (z10) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new F(cls);
                }
            }
            if ((type instanceof GenericArrayType) || (z10 && ((Class) type).isArray())) {
                lVar = new l(type);
            } else {
                lVar = type instanceof WildcardType ? new K((WildcardType) type) : new w(type);
            }
            return lVar;
        }
    }

    @NotNull
    public abstract Type J();

    @Override // Md.d
    @Nullable
    public InterfaceC0894a a(p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Object next;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Iterator<T> it = getAnnotations().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.a(((InterfaceC0894a) next).f().a(), fqName)) {
                return (InterfaceC0894a) next;
            }
        }
        next = null;
        return (InterfaceC0894a) next;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof H) && Intrinsics.a(J(), ((H) obj).J());
    }

    public final int hashCode() {
        return J().hashCode();
    }

    @NotNull
    public final String toString() {
        return getClass().getName() + ": " + J();
    }
}
