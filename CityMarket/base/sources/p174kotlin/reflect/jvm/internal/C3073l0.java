package p174kotlin.reflect.jvm.internal;

import io.flutter.plugins.firebase.analytics.Constants;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.h;
import p174kotlin.reflect.i;
import p174kotlin.reflect.j;
import p394yd.M;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KProperty1Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001\u0011B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB+\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u0010¨\u0006\u0012"}, d2 = {"Lkotlin/reflect/jvm/internal/l0;", "T", "V", "Lkotlin/reflect/jvm/internal/C0;", "Lkotlin/reflect/i;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "container", "Lyd/M;", "descriptor", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", Constants.NAME, "signature", "", "boundReceiver", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "a", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3073l0<T, V> extends C0<T, V> implements i<T, V> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f32864r = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final Object f32865q;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.l0$a */
    /* JADX INFO: compiled from: KProperty1Impl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\b\u0012\u0004\u0012\u00028\u00030\u00032\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/reflect/jvm/internal/l0$a;", "T", "V", "Lkotlin/reflect/jvm/internal/I0$d;", "Lkotlin/reflect/i$a;", "Lkotlin/reflect/jvm/internal/l0;", "property", "<init>", "(Lkotlin/reflect/jvm/internal/l0;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a<T, V> extends I0.d<V> implements i.a<T, V> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public final C3073l0<T, V> f32866j;

        public a(@NotNull C3073l0<T, V> property) {
            Intrinsics.checkNotNullParameter(property, "property");
            this.f32866j = property;
        }

        @Override // kotlin.reflect.jvm.internal.I0.a
        public final I0 B() {
            return this.f32866j;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Zc.l, java.lang.Object] */
        @Override // p174kotlin.jvm.functions.Function2
        public final Unit invoke(Object obj, Object obj2) throws p315td.a {
            ((a) this.f32866j.f32865q.getValue()).call(obj, obj2);
            return Unit.f31176a;
        }

        @Override // kotlin.reflect.j.a
        public final j o() {
            return this.f32866j;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3073l0(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, @Nullable Object obj) {
        super(container, name, signature, obj);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.f32865q = m.a(LazyThreadSafetyMode.PUBLICATION, new C3071k0(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3073l0(@NotNull KDeclarationContainerImpl container, @NotNull M descriptor) {
        super(container, descriptor);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f32865q = m.a(LazyThreadSafetyMode.PUBLICATION, new C3071k0(this));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.h
    public final h.a g() {
        return (a) this.f32865q.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.i, p174kotlin.reflect.h
    public final i.a g() {
        return (a) this.f32865q.getValue();
    }
}
