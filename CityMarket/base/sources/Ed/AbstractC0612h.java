package Ed;

import java.lang.annotation.Annotation;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ed.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0612h implements Md.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f1778b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.name.f f1779a;

    /* JADX INFO: renamed from: Ed.h$a */
    /* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static AbstractC0612h a(@Nullable p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Object value) {
            Intrinsics.checkNotNullParameter(value, "value");
            Class<?> cls = value.getClass();
            List<p174kotlin.reflect.c<? extends Object>> list = C0610f.f1773a;
            Intrinsics.checkNotNullParameter(cls, "<this>");
            if (Enum.class.isAssignableFrom(cls)) {
                return new z(fVar, (Enum) value);
            }
            if (value instanceof Annotation) {
                return new C0613i(fVar, (Annotation) value);
            }
            if (value instanceof Object[]) {
                return new C0615k(fVar, (Object[]) value);
            }
            return value instanceof Class ? new v(fVar, (Class) value) : new B(fVar, value);
        }
    }

    private AbstractC0612h(p174kotlin.reflect.jvm.internal.impl.name.f fVar) {
        this.f1779a = fVar;
    }

    public /* synthetic */ AbstractC0612h(p174kotlin.reflect.jvm.internal.impl.name.f fVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar);
    }

    @Override // Md.b
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.name.f getName() {
        return this.f1779a;
    }
}
