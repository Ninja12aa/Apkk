package D0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Pools.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LD0/d;", "", "T", "", "maxPoolSize", "<init>", "(I)V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Object[] f1129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1130b;

    public d(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f1129a = new Object[i10];
    }

    @Nullable
    public T a() {
        int i10 = this.f1130b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.f1129a;
        T t10 = (T) objArr[i11];
        Intrinsics.d(t10, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        objArr[i11] = null;
        this.f1130b--;
        return t10;
    }

    public boolean b(@NotNull T instance) {
        Object[] objArr;
        boolean z10;
        Intrinsics.checkNotNullParameter(instance, "instance");
        int i10 = this.f1130b;
        int i11 = 0;
        while (true) {
            objArr = this.f1129a;
            if (i11 >= i10) {
                z10 = false;
                break;
            }
            if (objArr[i11] == instance) {
                z10 = true;
                break;
            }
            i11++;
        }
        if (z10) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i12 = this.f1130b;
        if (i12 >= objArr.length) {
            return false;
        }
        objArr[i12] = instance;
        this.f1130b = i12 + 1;
        return true;
    }
}
