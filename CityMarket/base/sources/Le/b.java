package Le;

import A3.g;
import Ee.h;
import Ge.e;
import Ge.f;
import Ge.k;
import Ge.l;
import Ke.w;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.P;

/* JADX INFO: compiled from: SerializersModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001Bß\u0001\u0012\u0016\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012*\u0010\u0007\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00020\u0002\u0012.\u0010\u000b\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\t0\bj\u0006\u0012\u0002\b\u0003`\n0\u0002\u0012&\u0010\r\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00020\u0002\u00122\u0010\u0010\u001a.\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012 \u0012\u001e\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000e0\bj\u0006\u0012\u0002\b\u0003`\u000f0\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"LLe/b;", "LLe/c;", "", "Lkotlin/reflect/c;", "LLe/a;", "class2ContextualFactory", "LEe/b;", "polyBase2Serializers", "Lkotlin/Function1;", "LEe/h;", "Lkotlinx/serialization/modules/PolymorphicSerializerProvider;", "polyBase2DefaultSerializerProvider", "", "polyBase2NamedSerializers", "LEe/a;", "Lkotlinx/serialization/modules/PolymorphicDeserializerProvider;", "polyBase2DefaultDeserializerProvider", "", "hasInterfaceContextualSerializers", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Z)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<p174kotlin.reflect.c<?>, a> f4633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<p174kotlin.reflect.c<?>, Map<p174kotlin.reflect.c<?>, Ee.b<?>>> f4634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Map<p174kotlin.reflect.c<?>, Function1<?, h<?>>> f4635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<p174kotlin.reflect.c<?>, Map<String, Ee.b<?>>> f4636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Map<p174kotlin.reflect.c<?>, Function1<String, Ee.a<?>>> f4637e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull Map<p174kotlin.reflect.c<?>, ? extends a> class2ContextualFactory, @NotNull Map<p174kotlin.reflect.c<?>, ? extends Map<p174kotlin.reflect.c<?>, ? extends Ee.b<?>>> polyBase2Serializers, @NotNull Map<p174kotlin.reflect.c<?>, ? extends Function1<?, ? extends h<?>>> polyBase2DefaultSerializerProvider, @NotNull Map<p174kotlin.reflect.c<?>, ? extends Map<String, ? extends Ee.b<?>>> polyBase2NamedSerializers, @NotNull Map<p174kotlin.reflect.c<?>, ? extends Function1<? super String, ? extends Ee.a<?>>> polyBase2DefaultDeserializerProvider, boolean z10) {
        super(null);
        Intrinsics.checkNotNullParameter(class2ContextualFactory, "class2ContextualFactory");
        Intrinsics.checkNotNullParameter(polyBase2Serializers, "polyBase2Serializers");
        Intrinsics.checkNotNullParameter(polyBase2DefaultSerializerProvider, "polyBase2DefaultSerializerProvider");
        Intrinsics.checkNotNullParameter(polyBase2NamedSerializers, "polyBase2NamedSerializers");
        Intrinsics.checkNotNullParameter(polyBase2DefaultDeserializerProvider, "polyBase2DefaultDeserializerProvider");
        this.f4633a = class2ContextualFactory;
        this.f4634b = polyBase2Serializers;
        this.f4635c = polyBase2DefaultSerializerProvider;
        this.f4636d = polyBase2NamedSerializers;
        this.f4637e = polyBase2DefaultDeserializerProvider;
    }

    @Override // Le.c
    public final void a(@NotNull w collector) {
        Intrinsics.checkNotNullParameter(collector, "collector");
        for (Map.Entry<p174kotlin.reflect.c<?>, a> entry : this.f4633a.entrySet()) {
            p174kotlin.reflect.c<?> kClass = entry.getKey();
            a value = entry.getValue();
            if (value instanceof a.C0059a) {
                Intrinsics.d(kClass, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                Ee.b<?> serializer = ((a.C0059a) value).f4631a;
                Intrinsics.d(serializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                Intrinsics.checkNotNullParameter(kClass, "kClass");
                Intrinsics.checkNotNullParameter(serializer, "serializer");
                collector.a(kClass, new g(serializer, 2));
            } else {
                if (!(value instanceof a.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                collector.a(kClass, ((a.b) value).f4632a);
            }
        }
        for (Map.Entry<p174kotlin.reflect.c<?>, Map<p174kotlin.reflect.c<?>, Ee.b<?>>> entry2 : this.f4634b.entrySet()) {
            p174kotlin.reflect.c<?> baseClass = entry2.getKey();
            for (Map.Entry<p174kotlin.reflect.c<?>, Ee.b<?>> entry3 : entry2.getValue().entrySet()) {
                p174kotlin.reflect.c<?> actualClass = entry3.getKey();
                Ee.b<?> actualSerializer = entry3.getValue();
                Intrinsics.d(baseClass, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                Intrinsics.d(actualClass, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                Intrinsics.d(actualSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                Intrinsics.checkNotNullParameter(baseClass, "baseClass");
                Intrinsics.checkNotNullParameter(actualClass, "actualClass");
                Intrinsics.checkNotNullParameter(actualSerializer, "actualSerializer");
                f fVarA = actualSerializer.a();
                k f2488b = fVarA.getF2488b();
                if ((f2488b instanceof Ge.d) || Intrinsics.a(f2488b, k.a.f2502a)) {
                    throw new IllegalArgumentException("Serializer for " + actualClass.q() + " can't be registered as a subclass for polymorphic serialization because its kind " + f2488b + " is not concrete. To work with multiple hierarchies, register it as a base class.");
                }
                boolean z10 = collector.f4496c;
                boolean z11 = collector.f4495b;
                if (!z11 && z10 && (Intrinsics.a(f2488b, l.b.f2505a) || Intrinsics.a(f2488b, l.c.f2506a) || (f2488b instanceof e) || (f2488b instanceof k.b))) {
                    throw new IllegalArgumentException("Serializer for " + actualClass.q() + " of kind " + f2488b + " cannot be serialized polymorphically with class discriminator.");
                }
                if (!z11 && z10) {
                    int f2489c = fVarA.getF2489c();
                    for (int i10 = 0; i10 < f2489c; i10++) {
                        String strK = fVarA.k(i10);
                        if (Intrinsics.a(strK, collector.f4494a)) {
                            throw new IllegalArgumentException("Polymorphic serializer for " + actualClass + " has property '" + strK + "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
                        }
                    }
                }
            }
        }
        for (Map.Entry<p174kotlin.reflect.c<?>, Function1<?, h<?>>> entry4 : this.f4635c.entrySet()) {
            p174kotlin.reflect.c<?> baseClass2 = entry4.getKey();
            Function1<?, h<?>> defaultSerializerProvider = entry4.getValue();
            Intrinsics.d(baseClass2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            Intrinsics.d(defaultSerializerProvider, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"value\")] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>");
            P.e(1, defaultSerializerProvider);
            Intrinsics.checkNotNullParameter(baseClass2, "baseClass");
            Intrinsics.checkNotNullParameter(defaultSerializerProvider, "defaultSerializerProvider");
        }
        for (Map.Entry<p174kotlin.reflect.c<?>, Function1<String, Ee.a<?>>> entry5 : this.f4637e.entrySet()) {
            p174kotlin.reflect.c<?> baseClass3 = entry5.getKey();
            Function1<String, Ee.a<?>> defaultDeserializerProvider = entry5.getValue();
            Intrinsics.d(baseClass3, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            Intrinsics.d(defaultDeserializerProvider, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"className\")] kotlin.String?, kotlinx.serialization.DeserializationStrategy<kotlin.Any>?>");
            P.e(1, defaultDeserializerProvider);
            Intrinsics.checkNotNullParameter(baseClass3, "baseClass");
            Intrinsics.checkNotNullParameter(defaultDeserializerProvider, "defaultDeserializerProvider");
        }
    }

    @Override // Le.c
    @Nullable
    public final <T> Ee.b<T> b(@NotNull p174kotlin.reflect.c<T> kClass, @NotNull List<? extends Ee.b<?>> typeArgumentsSerializers) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(typeArgumentsSerializers, "typeArgumentsSerializers");
        a aVar = this.f4633a.get(kClass);
        Ee.b<?> bVarA = aVar != null ? aVar.a(typeArgumentsSerializers) : null;
        if (bVarA != null) {
            return (Ee.b<T>) bVarA;
        }
        return null;
    }

    @Override // Le.c
    @Nullable
    public final Ee.a c(@Nullable String str, @NotNull p174kotlin.reflect.c baseClass) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Map<String, Ee.b<?>> map = this.f4636d.get(baseClass);
        Ee.b<?> bVar = map != null ? map.get(str) : null;
        if (bVar == null) {
            bVar = null;
        }
        if (bVar != null) {
            return bVar;
        }
        Function1<String, Ee.a<?>> function1 = this.f4637e.get(baseClass);
        Function1<String, Ee.a<?>> function2 = P.f(1, function1) ? function1 : null;
        if (function2 != null) {
            return function2.invoke(str);
        }
        return null;
    }

    @Override // Le.c
    @Nullable
    public final <T> h<T> d(@NotNull p174kotlin.reflect.c<? super T> baseClass, @NotNull T value) {
        Ee.b<?> bVar;
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!baseClass.r(value)) {
            return null;
        }
        Map<p174kotlin.reflect.c<?>, Ee.b<?>> map = this.f4634b.get(baseClass);
        if (map != null) {
            bVar = map.get(J.f31221a.b(value.getClass()));
        } else {
            bVar = null;
        }
        if (bVar == null) {
            bVar = null;
        }
        if (bVar != null) {
            return bVar;
        }
        Function1<?, h<?>> function1 = this.f4635c.get(baseClass);
        Function1<?, h<?>> function2 = P.f(1, function1) ? function1 : null;
        if (function2 != null) {
            return (h) function2.invoke(value);
        }
        return null;
    }
}
