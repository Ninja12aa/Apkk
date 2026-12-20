package androidx.lifecycle;

import androidx.lifecycle.Q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewModelLazy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BC\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/lifecycle/T;", "Landroidx/lifecycle/Q;", "VM", "LZc/l;", "Lkotlin/reflect/c;", "viewModelClass", "Lkotlin/Function0;", "Landroidx/lifecycle/V;", "storeProducer", "Landroidx/lifecycle/U$c;", "factoryProducer", "Ld1/a;", "extrasProducer", "<init>", "(Lkotlin/reflect/c;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class T<VM extends Q> implements kotlin.l<VM> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.c<VM> f15276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function0<V> f15277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Function0<U.c> f15278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Function0<p049d1.a> f15279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public VM f15280e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public T(@NotNull p174kotlin.reflect.c<VM> viewModelClass, @NotNull Function0<? extends V> storeProducer, @NotNull Function0<? extends U.c> factoryProducer) {
        this(viewModelClass, storeProducer, factoryProducer, null, 8, null);
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(storeProducer, "storeProducer");
        Intrinsics.checkNotNullParameter(factoryProducer, "factoryProducer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T(@NotNull p174kotlin.reflect.c<VM> viewModelClass, @NotNull Function0<? extends V> storeProducer, @NotNull Function0<? extends U.c> factoryProducer, @NotNull Function0<? extends p049d1.a> extrasProducer) {
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(storeProducer, "storeProducer");
        Intrinsics.checkNotNullParameter(factoryProducer, "factoryProducer");
        Intrinsics.checkNotNullParameter(extrasProducer, "extrasProducer");
        this.f15276a = viewModelClass;
        this.f15277b = storeProducer;
        this.f15278c = factoryProducer;
        this.f15279d = extrasProducer;
    }

    public /* synthetic */ T(p174kotlin.reflect.c cVar, Function0 function0, Function0 function1, Function0 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, function0, function1, (i10 & 8) != 0 ? new Je.k(3) : function2);
    }

    @Override // kotlin.l
    public final boolean a() {
        return this.f15280e != null;
    }

    @Override // kotlin.l
    public final Object getValue() {
        VM vm = this.f15280e;
        if (vm != null) {
            return vm;
        }
        V store = this.f15277b.invoke();
        U.c factory = this.f15278c.invoke();
        p049d1.a extras = this.f15279d.invoke();
        U.f15281b.getClass();
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(extras, "extras");
        VM vm2 = (VM) new U(store, factory, extras).b(this.f15276a);
        this.f15280e = vm2;
        return vm2;
    }
}
