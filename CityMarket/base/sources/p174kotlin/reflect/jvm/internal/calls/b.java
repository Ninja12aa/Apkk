package p174kotlin.reflect.jvm.internal.calls;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.l;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.N;

/* JADX INFO: compiled from: CallerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\b\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014B5\b\u0004\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0004\b\u000b\u0010\f\u0082\u0001\u0007\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b;", "Ljava/lang/reflect/Member;", "M", "Lkotlin/reflect/jvm/internal/calls/a;", "member", "Ljava/lang/reflect/Type;", "returnType", "Ljava/lang/Class;", "instanceClass", "", "valueParameterTypes", "<init>", "(Ljava/lang/reflect/Member;Ljava/lang/reflect/Type;Ljava/lang/Class;[Ljava/lang/reflect/Type;)V", "e", "c", "b", "a", "h", "f", "g", "d", "Lkotlin/reflect/jvm/internal/calls/b$a;", "Lkotlin/reflect/jvm/internal/calls/b$b;", "Lkotlin/reflect/jvm/internal/calls/b$c;", "Lkotlin/reflect/jvm/internal/calls/b$e;", "Lkotlin/reflect/jvm/internal/calls/b$f;", "Lkotlin/reflect/jvm/internal/calls/b$g;", "Lkotlin/reflect/jvm/internal/calls/b$h;", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class b<M extends Member> implements p174kotlin.reflect.jvm.internal.calls.a<M> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f31409e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final M f31410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Type f31411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Class<?> f31412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<Type> f31413d;

    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00012\u00020\u0003B\u001d\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$a;", "Lkotlin/reflect/jvm/internal/calls/b;", "Ljava/lang/reflect/Constructor;", "Lvd/f;", "constructor", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends b<Constructor<?>> implements p347vd.f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public final Object f31414f;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(@NotNull Constructor<?> constructor, @Nullable Object obj) {
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 2 ? new Type[0] : l.i(1, genericParameterTypes.length - 1, genericParameterTypes)), null);
            this.f31414f = obj;
        }

        @Override // p174kotlin.reflect.jvm.internal.calls.a
        @Nullable
        public final Object call(@NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            p174kotlin.reflect.jvm.internal.calls.a.C0386a.a(this, args);
            Constructor constructor = (Constructor) this.f31410a;
            N n10 = new N(3);
            n10.a(this.f31414f);
            n10.b(args);
            n10.a(null);
            ArrayList<Object> arrayList = n10.f31224a;
            return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.calls.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$b;", "Lkotlin/reflect/jvm/internal/calls/b;", "Ljava/lang/reflect/Constructor;", "constructor", "<init>", "(Ljava/lang/reflect/Constructor;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0387b extends b<Constructor<?>> {
        /* JADX WARN: Illegal instructions before constructor call */
        public C0387b(@NotNull Constructor<?> constructor) {
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : l.i(0, genericParameterTypes.length - 1, genericParameterTypes)), null);
        }

        @Override // p174kotlin.reflect.jvm.internal.calls.a
        @Nullable
        public final Object call(@NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            p174kotlin.reflect.jvm.internal.calls.a.C0386a.a(this, args);
            Constructor constructor = (Constructor) this.f31410a;
            N n10 = new N(2);
            n10.b(args);
            n10.a(null);
            ArrayList<Object> arrayList = n10.f31224a;
            return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
        }
    }

    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u00012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002B\u001d\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$c;", "Lvd/f;", "Lkotlin/reflect/jvm/internal/calls/b;", "Ljava/lang/reflect/Constructor;", "constructor", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends b<Constructor<?>> implements p347vd.f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public final Object f31415f;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(@NotNull Constructor<?> constructor, @Nullable Object obj) {
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, genericParameterTypes, null);
            this.f31415f = obj;
        }

        @Override // p174kotlin.reflect.jvm.internal.calls.a
        @Nullable
        public final Object call(@NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            p174kotlin.reflect.jvm.internal.calls.a.C0386a.a(this, args);
            Constructor constructor = (Constructor) this.f31410a;
            N n10 = new N(2);
            n10.a(this.f31415f);
            n10.b(args);
            ArrayList<Object> arrayList = n10.f31224a;
            return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
        }
    }

    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u0006\b\u0001\u0010\u0004\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00010\u0005H\u0086\b¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u0006\b\u0001\u0010\u0004\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00010\u0005H\u0086\b¢\u0006\u0004\b\b\u0010\u0007J*\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u0006\b\u0001\u0010\u0004\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00010\u0005H\u0086\b¢\u0006\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$d;", "", "<init>", "()V", "T", "", "dropFirst", "([Ljava/lang/Object;)[Ljava/lang/Object;", "dropLast", "dropFirstAndLast", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d {
        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$e;", "Lkotlin/reflect/jvm/internal/calls/b;", "Ljava/lang/reflect/Constructor;", "constructor", "<init>", "(Ljava/lang/reflect/Constructor;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends b<Constructor<?>> {
        /* JADX WARN: Illegal instructions before constructor call */
        public e(@NotNull Constructor<?> constructor) {
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
            Class<?> declaringClass2 = constructor.getDeclaringClass();
            Class<?> declaringClass3 = declaringClass2.getDeclaringClass();
            Class<?> cls = (declaringClass3 == null || Modifier.isStatic(declaringClass2.getModifiers())) ? null : declaringClass3;
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, cls, genericParameterTypes, null);
        }

        @Override // p174kotlin.reflect.jvm.internal.calls.a
        @Nullable
        public final Object call(@NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            p174kotlin.reflect.jvm.internal.calls.a.C0386a.a(this, args);
            return ((Constructor) this.f31410a).newInstance(Arrays.copyOf(args, args.length));
        }
    }

    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005\b\t\n\u000b\fB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0005\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$f;", "Lkotlin/reflect/jvm/internal/calls/b;", "Ljava/lang/reflect/Field;", "field", "", "requiresInstance", "<init>", "(Ljava/lang/reflect/Field;Z)V", "e", "c", "d", "a", "b", "Lkotlin/reflect/jvm/internal/calls/b$f$a;", "Lkotlin/reflect/jvm/internal/calls/b$f$b;", "Lkotlin/reflect/jvm/internal/calls/b$f$c;", "Lkotlin/reflect/jvm/internal/calls/b$f$d;", "Lkotlin/reflect/jvm/internal/calls/b$f$e;", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class f extends b<Field> {

        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$f$a;", "Lvd/f;", "Lkotlin/reflect/jvm/internal/calls/b$f;", "Ljava/lang/reflect/Field;", "field", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Field;Ljava/lang/Object;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a extends f implements p347vd.f {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @Nullable
            public final Object f31416f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull Field field, @Nullable Object obj) {
                super(field, false, null);
                Intrinsics.checkNotNullParameter(field, "field");
                this.f31416f = obj;
            }

            @Override // kotlin.reflect.jvm.internal.calls.b.f, p174kotlin.reflect.jvm.internal.calls.a
            @Nullable
            public final Object call(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                p174kotlin.reflect.jvm.internal.calls.a.C0386a.a(this, args);
                return ((Field) this.f31410a).get(this.f31416f);
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.calls.b$f$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$f$b;", "Lvd/f;", "Lkotlin/reflect/jvm/internal/calls/b$f;", "Ljava/lang/reflect/Field;", "field", "<init>", "(Ljava/lang/reflect/Field;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0388b extends f implements p347vd.f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0388b(@NotNull Field field) {
                super(field, false, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }
        }

        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$f$c;", "Lkotlin/reflect/jvm/internal/calls/b$f;", "Ljava/lang/reflect/Field;", "field", "<init>", "(Ljava/lang/reflect/Field;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class c extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull Field field) {
                super(field, true, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }
        }

        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$f$d;", "Lkotlin/reflect/jvm/internal/calls/b$f;", "Ljava/lang/reflect/Field;", "field", "<init>", "(Ljava/lang/reflect/Field;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class d extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(@NotNull Field field) {
                super(field, true, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }

            @Override // p174kotlin.reflect.jvm.internal.calls.b
            public final void d(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                p174kotlin.reflect.jvm.internal.calls.a.C0386a.a(this, args);
                e(C2978n.v(args));
            }
        }

        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$f$e;", "Lkotlin/reflect/jvm/internal/calls/b$f;", "Ljava/lang/reflect/Field;", "field", "<init>", "(Ljava/lang/reflect/Field;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class e extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(@NotNull Field field) {
                super(field, false, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private f(Field field, boolean z10) {
            Type genericType = field.getGenericType();
            Intrinsics.checkNotNullExpressionValue(genericType, "getGenericType(...)");
            super(field, genericType, z10 ? field.getDeclaringClass() : null, new Type[0], null);
        }

        public /* synthetic */ f(Field field, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(field, z10);
        }

        @Override // p174kotlin.reflect.jvm.internal.calls.a
        @Nullable
        public Object call(@NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            d(args);
            return ((Field) this.f31410a).get(this.f31412c != null ? C2978n.u(args) : null);
        }
    }

    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005\t\n\u000b\f\rB!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$g;", "Lkotlin/reflect/jvm/internal/calls/b;", "Ljava/lang/reflect/Field;", "field", "", "notNull", "requiresInstance", "<init>", "(Ljava/lang/reflect/Field;ZZ)V", "e", "c", "d", "a", "b", "Lkotlin/reflect/jvm/internal/calls/b$g$a;", "Lkotlin/reflect/jvm/internal/calls/b$g$b;", "Lkotlin/reflect/jvm/internal/calls/b$g$c;", "Lkotlin/reflect/jvm/internal/calls/b$g$d;", "Lkotlin/reflect/jvm/internal/calls/b$g$e;", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class g extends b<Field> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f31417f;

        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$g$a;", "Lvd/f;", "Lkotlin/reflect/jvm/internal/calls/b$g;", "Ljava/lang/reflect/Field;", "field", "", "notNull", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Field;ZLjava/lang/Object;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a extends g implements p347vd.f {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            @Nullable
            public final Object f31418g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull Field field, boolean z10, @Nullable Object obj) {
                super(field, z10, false, null);
                Intrinsics.checkNotNullParameter(field, "field");
                this.f31418g = obj;
            }

            @Override // kotlin.reflect.jvm.internal.calls.b.g, p174kotlin.reflect.jvm.internal.calls.a
            @NotNull
            public final Object call(@NotNull Object[] args) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(args, "args");
                d(args);
                ((Field) this.f31410a).set(this.f31418g, C2978n.u(args));
                return Unit.f31176a;
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.calls.b$g$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$g$b;", "Lvd/f;", "Lkotlin/reflect/jvm/internal/calls/b$g;", "Ljava/lang/reflect/Field;", "field", "", "notNull", "<init>", "(Ljava/lang/reflect/Field;Z)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0389b extends g implements p347vd.f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0389b(@NotNull Field field, boolean z10) {
                super(field, z10, false, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }

            @Override // kotlin.reflect.jvm.internal.calls.b.g, p174kotlin.reflect.jvm.internal.calls.a
            @NotNull
            public final Object call(@NotNull Object[] args) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(args, "args");
                d(args);
                ((Field) this.f31410a).set(null, C2978n.C(args));
                return Unit.f31176a;
            }
        }

        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$g$c;", "Lkotlin/reflect/jvm/internal/calls/b$g;", "Ljava/lang/reflect/Field;", "field", "", "notNull", "<init>", "(Ljava/lang/reflect/Field;Z)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class c extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull Field field, boolean z10) {
                super(field, z10, true, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }
        }

        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$g$d;", "Lkotlin/reflect/jvm/internal/calls/b$g;", "Ljava/lang/reflect/Field;", "field", "", "notNull", "<init>", "(Ljava/lang/reflect/Field;Z)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class d extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(@NotNull Field field, boolean z10) {
                super(field, z10, true, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }

            @Override // kotlin.reflect.jvm.internal.calls.b.g, p174kotlin.reflect.jvm.internal.calls.b
            public final void d(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                super.d(args);
                e(C2978n.v(args));
            }
        }

        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$g$e;", "Lkotlin/reflect/jvm/internal/calls/b$g;", "Ljava/lang/reflect/Field;", "field", "", "notNull", "<init>", "(Ljava/lang/reflect/Field;Z)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class e extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(@NotNull Field field, boolean z10) {
                super(field, z10, false, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private g(Field field, boolean z10, boolean z11) {
            Class TYPE = Void.TYPE;
            Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
            super(field, TYPE, z11 ? field.getDeclaringClass() : null, new Type[]{field.getGenericType()}, null);
            this.f31417f = z10;
        }

        public /* synthetic */ g(Field field, boolean z10, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
            this(field, z10, z11);
        }

        @Override // p174kotlin.reflect.jvm.internal.calls.a
        @Nullable
        public Object call(@NotNull Object[] args) throws IllegalAccessException {
            Intrinsics.checkNotNullParameter(args, "args");
            d(args);
            ((Field) this.f31410a).set(this.f31412c != null ? C2978n.u(args) : null, C2978n.C(args));
            return Unit.f31176a;
        }

        @Override // p174kotlin.reflect.jvm.internal.calls.b
        public void d(@NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            p174kotlin.reflect.jvm.internal.calls.a.C0386a.a(this, args);
            if (this.f31417f && C2978n.C(args) == null) {
                throw new IllegalArgumentException("null is not allowed as a value for this property.");
            }
        }
    }

    /* JADX INFO: compiled from: CallerImpl.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007\u000b\f\r\u000e\u000f\u0010\u0011B+\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\n\u0082\u0001\u0007\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$h;", "Lkotlin/reflect/jvm/internal/calls/b;", "Ljava/lang/reflect/Method;", Constants.METHOD, "", "requiresInstance", "", "Ljava/lang/reflect/Type;", "parameterTypes", "<init>", "(Ljava/lang/reflect/Method;Z[Ljava/lang/reflect/Type;)V", "g", "e", "f", "c", "d", "a", "b", "Lkotlin/reflect/jvm/internal/calls/b$h$a;", "Lkotlin/reflect/jvm/internal/calls/b$h$b;", "Lkotlin/reflect/jvm/internal/calls/b$h$c;", "Lkotlin/reflect/jvm/internal/calls/b$h$d;", "Lkotlin/reflect/jvm/internal/calls/b$h$e;", "Lkotlin/reflect/jvm/internal/calls/b$h$f;", "Lkotlin/reflect/jvm/internal/calls/b$h$g;", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class h extends b<Method> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f31419f;

        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$h$a;", "Lvd/f;", "Lkotlin/reflect/jvm/internal/calls/b$h;", "Ljava/lang/reflect/Method;", Constants.METHOD, "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Method;Ljava/lang/Object;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a extends h implements p347vd.f {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            @Nullable
            public final Object f31420g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull Method method, @Nullable Object obj) {
                super(method, false, null, 4, null);
                Intrinsics.checkNotNullParameter(method, "method");
                this.f31420g = obj;
            }

            @Override // p174kotlin.reflect.jvm.internal.calls.a
            @Nullable
            public final Object call(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                p174kotlin.reflect.jvm.internal.calls.a.C0386a.a(this, args);
                return f(args, this.f31420g);
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.calls.b$h$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$h$b;", "Lvd/f;", "Lkotlin/reflect/jvm/internal/calls/b$h;", "Ljava/lang/reflect/Method;", Constants.METHOD, "<init>", "(Ljava/lang/reflect/Method;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0390b extends h implements p347vd.f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0390b(@NotNull Method method) {
                super(method, false, null, 4, null);
                Intrinsics.checkNotNullParameter(method, "method");
            }

            @Override // p174kotlin.reflect.jvm.internal.calls.a
            @Nullable
            public final Object call(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                p174kotlin.reflect.jvm.internal.calls.a.C0386a.a(this, args);
                return f(args, null);
            }
        }

        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$h$c;", "Lvd/f;", "Lkotlin/reflect/jvm/internal/calls/b$h;", "Ljava/lang/reflect/Method;", Constants.METHOD, "", "isCallByToValueClassMangledMethod", "", "boundReceiver", "<init>", "(Ljava/lang/reflect/Method;ZLjava/lang/Object;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class c extends h implements p347vd.f {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final boolean f31421g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            @Nullable
            public final Object f31422h;

            /* JADX WARN: Illegal instructions before constructor call */
            public c(@NotNull Method method, boolean z10, @Nullable Object obj) {
                Intrinsics.checkNotNullParameter(method, "method");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
                super(method, false, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : l.i(1, genericParameterTypes.length, genericParameterTypes)), null);
                this.f31421g = z10;
                this.f31422h = obj;
            }

            @Override // p174kotlin.reflect.jvm.internal.calls.a
            @Nullable
            public final Object call(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                p174kotlin.reflect.jvm.internal.calls.a.C0386a.a(this, args);
                N n10 = new N(2);
                n10.a(this.f31422h);
                n10.b(args);
                ArrayList<Object> arrayList = n10.f31224a;
                return f(arrayList.toArray(new Object[arrayList.size()]), null);
            }
        }

        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$h$d;", "Lvd/f;", "Lkotlin/reflect/jvm/internal/calls/b$h;", "Ljava/lang/reflect/Method;", Constants.METHOD, "", "", "boundReceiverComponents", "<init>", "(Ljava/lang/reflect/Method;[Ljava/lang/Object;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class d extends h implements p347vd.f {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            @NotNull
            public final Object[] f31423g;

            /* JADX WARN: Illegal instructions before constructor call */
            public d(@NotNull Method method, @NotNull Object[] boundReceiverComponents) {
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(boundReceiverComponents, "boundReceiverComponents");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
                super(method, false, (Type[]) C2978n.s(boundReceiverComponents.length, genericParameterTypes).toArray(new Type[0]), null);
                this.f31423g = boundReceiverComponents;
            }

            @Override // p174kotlin.reflect.jvm.internal.calls.a
            @Nullable
            public final Object call(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                p174kotlin.reflect.jvm.internal.calls.a.C0386a.a(this, args);
                N n10 = new N(2);
                n10.b(this.f31423g);
                n10.b(args);
                ArrayList<Object> arrayList = n10.f31224a;
                return f(arrayList.toArray(new Object[arrayList.size()]), null);
            }
        }

        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$h$e;", "Lkotlin/reflect/jvm/internal/calls/b$h;", "Ljava/lang/reflect/Method;", Constants.METHOD, "<init>", "(Ljava/lang/reflect/Method;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class e extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(@NotNull Method method) {
                super(method, false, null, 6, null);
                Intrinsics.checkNotNullParameter(method, "method");
            }

            @Override // p174kotlin.reflect.jvm.internal.calls.a
            @Nullable
            public final Object call(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                p174kotlin.reflect.jvm.internal.calls.a.C0386a.a(this, args);
                return f(args.length <= 1 ? new Object[0] : l.i(1, args.length, args), args[0]);
            }
        }

        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$h$f;", "Lkotlin/reflect/jvm/internal/calls/b$h;", "Ljava/lang/reflect/Method;", Constants.METHOD, "<init>", "(Ljava/lang/reflect/Method;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class f extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(@NotNull Method method) {
                super(method, true, null, 4, null);
                Intrinsics.checkNotNullParameter(method, "method");
            }

            @Override // p174kotlin.reflect.jvm.internal.calls.a
            @Nullable
            public final Object call(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                p174kotlin.reflect.jvm.internal.calls.a.C0386a.a(this, args);
                e(C2978n.v(args));
                return f(args.length <= 1 ? new Object[0] : l.i(1, args.length, args), null);
            }
        }

        /* JADX INFO: compiled from: CallerImpl.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/b$h$g;", "Lkotlin/reflect/jvm/internal/calls/b$h;", "Ljava/lang/reflect/Method;", Constants.METHOD, "<init>", "(Ljava/lang/reflect/Method;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class g extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(@NotNull Method method) {
                super(method, false, null, 6, null);
                Intrinsics.checkNotNullParameter(method, "method");
            }

            @Override // p174kotlin.reflect.jvm.internal.calls.a
            @Nullable
            public final Object call(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                p174kotlin.reflect.jvm.internal.calls.a.C0386a.a(this, args);
                return f(args, null);
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private h(Method method, boolean z10, Type[] typeArr) {
            Type genericReturnType = method.getGenericReturnType();
            Intrinsics.checkNotNullExpressionValue(genericReturnType, "getGenericReturnType(...)");
            super(method, genericReturnType, z10 ? method.getDeclaringClass() : null, typeArr, null);
            this.f31419f = Intrinsics.a(this.f31411b, Void.TYPE);
        }

        public /* synthetic */ h(Method method, boolean z10, Type[] typeArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(method, (i10 & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z10, (i10 & 4) != 0 ? method.getGenericParameterTypes() : typeArr, null);
        }

        public /* synthetic */ h(Method method, boolean z10, Type[] typeArr, DefaultConstructorMarker defaultConstructorMarker) {
            this(method, z10, typeArr);
        }

        @Nullable
        public final Object f(@NotNull Object[] args, @Nullable Object obj) {
            Intrinsics.checkNotNullParameter(args, "args");
            return this.f31419f ? Unit.f31176a : ((Method) this.f31410a).invoke(obj, Arrays.copyOf(args, args.length));
        }
    }

    static {
        new d(null);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0029  */
    private b(M m10, Type type, Class<?> cls, Type[] typeArr) {
        List<Type> listH;
        this.f31410a = m10;
        this.f31411b = type;
        this.f31412c = cls;
        if (cls != null) {
            N n10 = new N(2);
            n10.a(cls);
            n10.b(typeArr);
            ArrayList<Object> arrayList = n10.f31224a;
            listH = p.g(arrayList.toArray(new Type[arrayList.size()]));
            listH = listH == null ? C2978n.H(typeArr) : listH;
        }
        this.f31413d = listH;
    }

    public /* synthetic */ b(Member member, Type type, Class cls, Type[] typeArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(member, type, cls, typeArr);
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    @NotNull
    public final List<Type> a() {
        return this.f31413d;
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    @NotNull
    public final M b() {
        return this.f31410a;
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    public final boolean c() {
        return false;
    }

    public void d(@NotNull Object[] objArr) {
        p174kotlin.reflect.jvm.internal.calls.a.C0386a.a(this, objArr);
    }

    public final void e(@Nullable Object obj) {
        if (obj == null || !this.f31410a.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    @NotNull
    /* JADX INFO: renamed from: getReturnType, reason: from getter */
    public final Type getF31411b() {
        return this.f31411b;
    }
}
