package androidx.lifecycle;

import A.C0520e;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedStateHandleSupport.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/lifecycle/K;", "Lq1/c$b;", "Lq1/c;", "savedStateRegistry", "Landroidx/lifecycle/W;", "viewModelStoreOwner", "<init>", "(Lq1/c;Landroidx/lifecycle/W;)V", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class K implements q1.c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p255q1.c f15252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f15253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Bundle f15254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f15255d;

    public K(@NotNull p255q1.c savedStateRegistry, @NotNull W viewModelStoreOwner) {
        Intrinsics.checkNotNullParameter(savedStateRegistry, "savedStateRegistry");
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        this.f15252a = savedStateRegistry;
        this.f15255d = kotlin.m.b(new C0520e(viewModelStoreOwner, 12));
    }

    @Override // q1.c.b
    @NotNull
    public final Bundle a() {
        p174kotlin.collections.I.f();
        Bundle source = A0.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Intrinsics.checkNotNullParameter(source, "source");
        Bundle from = this.f15254c;
        if (from != null) {
            Intrinsics.checkNotNullParameter(from, "from");
            source.putAll(from);
        }
        for (Map.Entry entry : ((L) this.f15255d.getValue()).f15256b.entrySet()) {
            String key = (String) entry.getKey();
            Bundle value = ((G) entry.getValue()).f15244a.f16451e.a();
            Intrinsics.checkNotNullParameter(value, "source");
            if (!value.isEmpty()) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                source.putBundle(key, value);
            }
        }
        this.f15253b = false;
        return source;
    }

    public final void b() {
        if (this.f15253b) {
            return;
        }
        Bundle from = this.f15252a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        p174kotlin.collections.I.f();
        Bundle source = A0.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Intrinsics.checkNotNullParameter(source, "source");
        Bundle from2 = this.f15254c;
        if (from2 != null) {
            Intrinsics.checkNotNullParameter(from2, "from");
            source.putAll(from2);
        }
        if (from != null) {
            Intrinsics.checkNotNullParameter(from, "from");
            source.putAll(from);
        }
        this.f15254c = source;
        this.f15253b = true;
    }
}
