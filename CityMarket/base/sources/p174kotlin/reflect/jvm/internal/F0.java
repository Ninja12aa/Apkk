package p174kotlin.reflect.jvm.internal;

import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.AbstractC2982f;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p174kotlin.reflect.m;
import p394yd.M;

/* JADX INFO: compiled from: KProperty2Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0006\b\u0002\u0010\u0003 \u00012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00042\b\u0012\u0004\u0012\u00028\u00020\u0005:\u0001\u0010B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000f¨\u0006\u0011"}, d2 = {"Lkotlin/reflect/jvm/internal/F0;", "D", "E", "V", "Lkotlin/reflect/m;", "Lkotlin/reflect/jvm/internal/I0;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "container", "Lyd/M;", "descriptor", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", Constants.NAME, "signature", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;)V", "a", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class F0<D, E, V> extends I0<V> implements m<D, E, V> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f31295p = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final Object f31296n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final Object f31297o;

    /* JADX INFO: compiled from: KProperty2Impl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0003\u0010\u0001*\u0004\b\u0004\u0010\u0002*\u0006\b\u0005\u0010\u0003 \u00012\b\u0012\u0004\u0012\u00028\u00050\u00042\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0005B!\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lkotlin/reflect/jvm/internal/F0$a;", "D", "E", "V", "Lkotlin/reflect/jvm/internal/I0$c;", "Lkotlin/reflect/m$a;", "Lkotlin/reflect/jvm/internal/F0;", "property", "<init>", "(Lkotlin/reflect/jvm/internal/F0;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a<D, E, V> extends I0.c<V> implements m.a<D, E, V> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public final F0<D, E, V> f31298j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull F0<D, E, ? extends V> property) {
            Intrinsics.checkNotNullParameter(property, "property");
            this.f31298j = property;
        }

        @Override // kotlin.reflect.jvm.internal.I0.a
        public final I0 B() {
            return this.f31298j;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Zc.l, java.lang.Object] */
        @Override // p174kotlin.jvm.functions.Function2
        public final V invoke(D d10, E e10) {
            return ((a) this.f31298j.f31296n.getValue()).call(d10, e10);
        }

        @Override // kotlin.reflect.j.a
        public final j o() {
            return this.f31298j;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F0(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature) {
        super(container, name, signature, AbstractC2982f.NO_RECEIVER);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f31296n = kotlin.m.a(lazyThreadSafetyMode, new D0(this));
        this.f31297o = kotlin.m.a(lazyThreadSafetyMode, new E0(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F0(@NotNull KDeclarationContainerImpl container, @NotNull M descriptor) {
        super(container, descriptor);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f31296n = kotlin.m.a(lazyThreadSafetyMode, new D0(this));
        this.f31297o = kotlin.m.a(lazyThreadSafetyMode, new E0(this));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.jvm.internal.I0
    public final I0.c C() {
        return (a) this.f31296n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.j
    public final j.b c() {
        return (a) this.f31296n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.j
    public final m.a c() {
        return (a) this.f31296n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.jvm.functions.Function2
    public final V invoke(D d10, E e10) {
        return ((a) this.f31296n.getValue()).call(d10, e10);
    }
}
