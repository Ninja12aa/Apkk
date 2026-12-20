package p174kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p174kotlin.reflect.jvm.internal.impl.storage.i;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;

/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class V extends G0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final n f32737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Function0<P> f32738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final i<P> f32739d;

    /* JADX WARN: Multi-variable type inference failed */
    public V(@NotNull n storageManager, @NotNull Function0<? extends P> computation) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(computation, "computation");
        this.f32737b = storageManager;
        this.f32738c = computation;
        this.f32739d = storageManager.e(computation);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    /* JADX INFO: renamed from: O0 */
    public final P R0(g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new V(this.f32737b, new U(kotlinTypeRefiner, this));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.G0
    @NotNull
    public final P Q0() {
        return this.f32739d.invoke();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.G0
    public final boolean R0() {
        return ((LockBasedStorageManager.f) this.f32739d).d();
    }
}
