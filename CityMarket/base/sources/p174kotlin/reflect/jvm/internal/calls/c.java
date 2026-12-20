package p174kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.l;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p347vd.f;

/* JADX INFO: compiled from: InternalUnderlyingValOfInlineClass.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0002\t\nB\u001f\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/c;", "Lkotlin/reflect/jvm/internal/calls/a;", "Ljava/lang/reflect/Method;", "unboxMethod", "", "Ljava/lang/reflect/Type;", "parameterTypes", "<init>", "(Ljava/lang/reflect/Method;Ljava/util/List;)V", "b", "a", "Lkotlin/reflect/jvm/internal/calls/c$a;", "Lkotlin/reflect/jvm/internal/calls/c$b;", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class c implements p174kotlin.reflect.jvm.internal.calls.a<Method> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Method f31424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<Type> f31425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Class f31426c;

    /* JADX INFO: compiled from: InternalUnderlyingValOfInlineClass.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/c$a;", "Lkotlin/reflect/jvm/internal/calls/c;", "Lvd/f;", "Ljava/lang/reflect/Method;", "unboxMethod", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Method;Ljava/lang/Object;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends c implements f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final Object f31427d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Method unboxMethod, @Nullable Object obj) {
            super(unboxMethod, EmptyList.f31207a, null);
            Intrinsics.checkNotNullParameter(unboxMethod, "unboxMethod");
            this.f31427d = obj;
        }

        @Override // p174kotlin.reflect.jvm.internal.calls.a
        @Nullable
        public final Object call(@NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            p174kotlin.reflect.jvm.internal.calls.a.C0386a.a(this, args);
            Intrinsics.checkNotNullParameter(args, "args");
            return this.f31424a.invoke(this.f31427d, Arrays.copyOf(args, args.length));
        }
    }

    /* JADX INFO: compiled from: InternalUnderlyingValOfInlineClass.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/c$b;", "Lkotlin/reflect/jvm/internal/calls/c;", "Ljava/lang/reflect/Method;", "unboxMethod", "<init>", "(Ljava/lang/reflect/Method;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull Method unboxMethod) {
            super(unboxMethod, C2979o.c(unboxMethod.getDeclaringClass()), null);
            Intrinsics.checkNotNullParameter(unboxMethod, "unboxMethod");
        }

        @Override // p174kotlin.reflect.jvm.internal.calls.a
        @Nullable
        public final Object call(@NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            p174kotlin.reflect.jvm.internal.calls.a.C0386a.a(this, args);
            Object obj = args[0];
            int i10 = p174kotlin.reflect.jvm.internal.calls.b.f31409e;
            Object[] args2 = args.length <= 1 ? new Object[0] : l.i(1, args.length, args);
            Intrinsics.checkNotNullParameter(args2, "args");
            return this.f31424a.invoke(obj, Arrays.copyOf(args2, args2.length));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private c(Method method, List<? extends Type> list) {
        this.f31424a = method;
        this.f31425b = list;
        Class<?> returnType = method.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        this.f31426c = returnType;
    }

    public /* synthetic */ c(Method method, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(method, list);
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    @NotNull
    public final List<Type> a() {
        return this.f31425b;
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    public final boolean c() {
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    @NotNull
    /* JADX INFO: renamed from: getReturnType */
    public final Type getF31411b() {
        return this.f31426c;
    }
}
