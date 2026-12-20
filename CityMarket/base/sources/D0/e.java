package D0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Pools.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LD0/e;", "", "T", "LD0/d;", "", "maxPoolSize", "<init>", "(I)V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class e<T> extends d<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f1131c;

    public e(int i10) {
        super(i10);
        this.f1131c = new Object();
    }

    @Override // D0.d
    @Nullable
    public final T a() {
        T t10;
        synchronized (this.f1131c) {
            t10 = (T) super.a();
        }
        return t10;
    }

    @Override // D0.d
    public final boolean b(@NotNull T instance) {
        boolean zB;
        Intrinsics.checkNotNullParameter(instance, "instance");
        synchronized (this.f1131c) {
            zB = super.b(instance);
        }
        return zB;
    }
}
