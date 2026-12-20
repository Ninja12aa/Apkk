package p065e1;

import androidx.lifecycle.Q;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import org.jetbrains.annotations.NotNull;
import p049d1.a;
import p049d1.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.c;

/* JADX INFO: compiled from: ViewModelProviderImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Le1/f;", "", "Landroidx/lifecycle/V;", "store", "Landroidx/lifecycle/U$c;", "factory", "Ld1/a;", "defaultExtras", "<init>", "(Landroidx/lifecycle/V;Landroidx/lifecycle/U$c;Ld1/a;)V", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final V f26656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final U.c f26657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f26658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final d f26659d;

    public f(@NotNull V store, @NotNull U.c factory, @NotNull a defaultExtras) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(defaultExtras, "defaultExtras");
        this.f26656a = store;
        this.f26657b = factory;
        this.f26658c = defaultExtras;
        this.f26659d = new d();
    }

    @NotNull
    public final Q a(@NotNull String key, @NotNull c modelClass) {
        Q viewModel;
        Q qA;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.f26659d) {
            try {
                V v10 = this.f26656a;
                v10.getClass();
                Intrinsics.checkNotNullParameter(key, "key");
                viewModel = (Q) v10.f15291a.get(key);
                if (modelClass.r(viewModel)) {
                    Object obj = this.f26657b;
                    if (obj instanceof U.e) {
                        Intrinsics.c(viewModel);
                        ((U.e) obj).d(viewModel);
                    }
                    Intrinsics.d(viewModel, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.internal.ViewModelProviderImpl.getViewModel");
                } else {
                    b extras = new b(this.f26658c);
                    extras.b(U.f15282c, key);
                    U.c factory = this.f26657b;
                    Intrinsics.checkNotNullParameter(factory, "factory");
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    Intrinsics.checkNotNullParameter(extras, "extras");
                    try {
                        try {
                            qA = factory.c(modelClass, extras);
                        } catch (AbstractMethodError unused) {
                            qA = factory.a(p188ld.a.b(modelClass));
                        }
                    } catch (AbstractMethodError unused2) {
                        qA = factory.b(p188ld.a.b(modelClass), extras);
                    }
                    viewModel = qA;
                    V v11 = this.f26656a;
                    v11.getClass();
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    Q q10 = (Q) v11.f15291a.put(key, viewModel);
                    if (q10 != null) {
                        q10.a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return viewModel;
    }
}
