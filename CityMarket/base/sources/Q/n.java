package Q;

import androidx.lifecycle.AbstractC1499w;
import androidx.lifecycle.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LiveDataUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00028\u0001\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LQ/n;", "I", "O", "Landroidx/lifecycle/x;", "initialValue", "Lt/a;", "mapFunction", "<init>", "(Ljava/lang/Object;Lt/a;)V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class n<I, O> extends x<O> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final O f6097m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final p301t.a<I, O> f6098n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public AbstractC1499w<I> f6099o;

    public n(O o10, @NotNull p301t.a<I, O> mapFunction) {
        Intrinsics.checkNotNullParameter(mapFunction, "mapFunction");
        this.f6097m = o10;
        this.f6098n = mapFunction;
    }

    @Override // androidx.lifecycle.AbstractC1499w
    @Nullable
    public final O d() {
        AbstractC1499w<I> abstractC1499w = this.f6099o;
        return abstractC1499w == null ? this.f6097m : this.f6098n.apply(abstractC1499w.d());
    }
}
