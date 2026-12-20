package p174kotlin.reflect.jvm.internal;

import io.flutter.plugins.firebase.analytics.Constants;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p174kotlin.reflect.l;
import p394yd.M;

/* JADX INFO: compiled from: KProperty1Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0006\b\u0001\u0010\u0002 \u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\u0012\u0004\u0012\u00028\u00010\u0004:\u0001\u0011B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB+\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u0010¨\u0006\u0012"}, d2 = {"Lkotlin/reflect/jvm/internal/C0;", "T", "V", "Lkotlin/reflect/l;", "Lkotlin/reflect/jvm/internal/I0;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "container", "Lyd/M;", "descriptor", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", Constants.NAME, "signature", "", "boundReceiver", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "a", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class C0<T, V> extends I0<V> implements l<T, V> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f31286p = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final Object f31287n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final Object f31288o;

    /* JADX INFO: compiled from: KProperty1Impl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0006\b\u0003\u0010\u0002 \u00012\b\u0012\u0004\u0012\u00028\u00030\u00032\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/reflect/jvm/internal/C0$a;", "T", "V", "Lkotlin/reflect/jvm/internal/I0$c;", "Lkotlin/reflect/l$a;", "Lkotlin/reflect/jvm/internal/C0;", "property", "<init>", "(Lkotlin/reflect/jvm/internal/C0;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a<T, V> extends I0.c<V> implements l.a<T, V> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public final C0<T, V> f31289j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull C0<T, ? extends V> property) {
            Intrinsics.checkNotNullParameter(property, "property");
            this.f31289j = property;
        }

        @Override // kotlin.reflect.jvm.internal.I0.a
        public final I0 B() {
            return this.f31289j;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final V invoke(T t10) {
            return this.f31289j.get(t10);
        }

        @Override // kotlin.reflect.j.a
        public final j o() {
            return this.f31289j;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, @Nullable Object obj) {
        super(container, name, signature, obj);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f31287n = m.a(lazyThreadSafetyMode, new A0(this));
        this.f31288o = m.a(lazyThreadSafetyMode, new B0(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(@NotNull KDeclarationContainerImpl container, @NotNull M descriptor) {
        super(container, descriptor);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f31287n = m.a(lazyThreadSafetyMode, new A0(this));
        this.f31288o = m.a(lazyThreadSafetyMode, new B0(this));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.jvm.internal.I0
    public final I0.c C() {
        return (a) this.f31287n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.j
    public final j.b c() {
        return (a) this.f31287n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.j
    public final l.a c() {
        return (a) this.f31287n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.l
    public final V get(T t10) {
        return ((a) this.f31287n.getValue()).call(t10);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final V invoke(T t10) {
        return get(t10);
    }
}
