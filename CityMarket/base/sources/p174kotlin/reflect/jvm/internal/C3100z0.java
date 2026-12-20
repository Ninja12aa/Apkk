package p174kotlin.reflect.jvm.internal;

import io.flutter.plugins.firebase.analytics.Constants;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p174kotlin.reflect.k;
import p394yd.M;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KProperty0Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0010B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB+\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000f¨\u0006\u0011"}, d2 = {"Lkotlin/reflect/jvm/internal/z0;", "V", "Lkotlin/reflect/k;", "Lkotlin/reflect/jvm/internal/I0;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "container", "Lyd/M;", "descriptor", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", Constants.NAME, "signature", "", "boundReceiver", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "a", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class C3100z0<V> extends I0<V> implements k<V> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f32928p = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final Object f32929n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final Object f32930o;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.z0$a */
    /* JADX INFO: compiled from: KProperty0Impl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/reflect/jvm/internal/z0$a;", "R", "Lkotlin/reflect/jvm/internal/I0$c;", "Lkotlin/reflect/k$a;", "Lkotlin/reflect/jvm/internal/z0;", "property", "<init>", "(Lkotlin/reflect/jvm/internal/z0;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a<R> extends I0.c<R> implements k.a<R> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public final C3100z0<R> f32931j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull C3100z0<? extends R> property) {
            Intrinsics.checkNotNullParameter(property, "property");
            this.f32931j = property;
        }

        @Override // kotlin.reflect.jvm.internal.I0.a
        public final I0 B() {
            return this.f32931j;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final R invoke() {
            return this.f32931j.l();
        }

        @Override // kotlin.reflect.j.a
        public final j o() {
            return this.f32931j;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3100z0(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, @Nullable Object obj) {
        super(container, name, signature, obj);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f32929n = m.a(lazyThreadSafetyMode, new C3096x0(this));
        this.f32930o = m.a(lazyThreadSafetyMode, new C3098y0(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3100z0(@NotNull KDeclarationContainerImpl container, @NotNull M descriptor) {
        super(container, descriptor);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f32929n = m.a(lazyThreadSafetyMode, new C3096x0(this));
        this.f32930o = m.a(lazyThreadSafetyMode, new C3098y0(this));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.jvm.internal.I0
    public final I0.c C() {
        return (a) this.f32929n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.j
    public final j.b c() {
        return (a) this.f32929n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.j
    public final k.a c() {
        return (a) this.f32929n.getValue();
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final V invoke() {
        return l();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.k
    public final V l() {
        return (V) ((a) this.f32929n.getValue()).call(new Object[0]);
    }
}
