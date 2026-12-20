package p174kotlin.reflect.jvm.internal;

import io.flutter.plugins.firebase.analytics.Constants;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.h;
import p174kotlin.reflect.j;
import p394yd.M;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KProperty0Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u000fB\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB+\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\u000e¨\u0006\u0010"}, d2 = {"Lkotlin/reflect/jvm/internal/j0;", "V", "Lkotlin/reflect/jvm/internal/z0;", "", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "container", "Lyd/M;", "descriptor", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", Constants.NAME, "signature", "boundReceiver", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "a", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3069j0<V> extends C3100z0<V> implements h {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f32858r = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final Object f32859q;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.j0$a */
    /* JADX INFO: compiled from: KProperty0Impl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/reflect/jvm/internal/j0$a;", "R", "Lkotlin/reflect/jvm/internal/I0$d;", "", "Lkotlin/reflect/jvm/internal/j0;", "property", "<init>", "(Lkotlin/reflect/jvm/internal/j0;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a<R> extends I0.d<R> implements Function1 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public final C3069j0<R> f32860j;

        public a(@NotNull C3069j0<R> property) {
            Intrinsics.checkNotNullParameter(property, "property");
            this.f32860j = property;
        }

        @Override // kotlin.reflect.jvm.internal.I0.a
        public final I0 B() {
            return this.f32860j;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Zc.l, java.lang.Object] */
        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) throws p315td.a {
            ((a) this.f32860j.f32859q.getValue()).call(obj);
            return Unit.f31176a;
        }

        @Override // kotlin.reflect.j.a
        public final j o() {
            return this.f32860j;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3069j0(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, @Nullable Object obj) {
        super(container, name, signature, obj);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.f32859q = m.a(LazyThreadSafetyMode.PUBLICATION, new C3004i0(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3069j0(@NotNull KDeclarationContainerImpl container, @NotNull M descriptor) {
        super(container, descriptor);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f32859q = m.a(LazyThreadSafetyMode.PUBLICATION, new C3004i0(this));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.h
    public final h.a g() {
        return (a) this.f32859q.getValue();
    }
}
