package p174kotlin.reflect.jvm.internal;

import com.google.android.gms.internal.mlkit_common.z8;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RuntimeTypeMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lkotlin/reflect/jvm/internal/m;", "", "<init>", "()V", "e", "d", "c", "b", "a", "Lkotlin/reflect/jvm/internal/m$a;", "Lkotlin/reflect/jvm/internal/m$b;", "Lkotlin/reflect/jvm/internal/m$c;", "Lkotlin/reflect/jvm/internal/m$d;", "Lkotlin/reflect/jvm/internal/m$e;", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC3074m {

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.m$a */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/m$a;", "Lkotlin/reflect/jvm/internal/m;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends AbstractC3074m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final List<Method> f32867a;

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0413a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return p029bd.a.a(((Method) t10).getName(), ((Method) t11).getName());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Class<?> jClass) {
            super(null);
            Intrinsics.checkNotNullParameter(jClass, "jClass");
            Method[] declaredMethods = jClass.getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
            this.f32867a = C2978n.F(declaredMethods, new C0413a());
        }

        @Override // p174kotlin.reflect.jvm.internal.AbstractC3074m
        @NotNull
        /* JADX INFO: renamed from: a */
        public final String getF32873b() {
            return CollectionsKt.N(this.f32867a, "", "<init>(", ")V", 0, C3072l.f32863a, 24);
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.m$b */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/m$b;", "Lkotlin/reflect/jvm/internal/m;", "Ljava/lang/reflect/Constructor;", "constructor", "<init>", "(Ljava/lang/reflect/Constructor;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends AbstractC3074m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Constructor<?> f32868a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull Constructor<?> constructor) {
            super(null);
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            this.f32868a = constructor;
        }

        @Override // p174kotlin.reflect.jvm.internal.AbstractC3074m
        @NotNull
        /* JADX INFO: renamed from: a */
        public final String getF32873b() {
            Class<?>[] parameterTypes = this.f32868a.getParameterTypes();
            Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
            return C2978n.B(parameterTypes, "", "<init>(", ")V", C3076n.f32875a, 24);
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.m$c */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/m$c;", "Lkotlin/reflect/jvm/internal/m;", "Ljava/lang/reflect/Method;", Constants.METHOD, "<init>", "(Ljava/lang/reflect/Method;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends AbstractC3074m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Method f32869a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull Method method) {
            super(null);
            Intrinsics.checkNotNullParameter(method, "method");
            this.f32869a = method;
        }

        @Override // p174kotlin.reflect.jvm.internal.AbstractC3074m
        @NotNull
        /* JADX INFO: renamed from: a */
        public final String getF32873b() {
            return z8.f(this.f32869a);
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.m$d */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/m$d;", "Lkotlin/reflect/jvm/internal/m;", "LRd/d$b;", "signature", "<init>", "(Lorg/jetbrains/kotlin/metadata/jvm/deserialization/JvmMemberSignature$Method;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends AbstractC3074m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Rd.d.b f32870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f32871b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull Rd.d.b signature) {
            super(null);
            Intrinsics.checkNotNullParameter(signature, "signature");
            this.f32870a = signature;
            this.f32871b = signature.a();
        }

        @Override // p174kotlin.reflect.jvm.internal.AbstractC3074m
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getF32873b() {
            return this.f32871b;
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.m$e */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/m$e;", "Lkotlin/reflect/jvm/internal/m;", "LRd/d$b;", "signature", "<init>", "(Lorg/jetbrains/kotlin/metadata/jvm/deserialization/JvmMemberSignature$Method;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends AbstractC3074m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Rd.d.b f32872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f32873b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull Rd.d.b signature) {
            super(null);
            Intrinsics.checkNotNullParameter(signature, "signature");
            this.f32872a = signature;
            this.f32873b = signature.a();
        }

        @Override // p174kotlin.reflect.jvm.internal.AbstractC3074m
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getF32873b() {
            return this.f32873b;
        }
    }

    private AbstractC3074m() {
    }

    public /* synthetic */ AbstractC3074m(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public abstract String getF32873b();
}
