package p394yd;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013ad.d;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Visibility.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f38039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f38040b;

    public i0(@NotNull String name, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f38039a = name;
        this.f38040b = z10;
    }

    @Nullable
    public Integer a(@NotNull i0 second) {
        Intrinsics.checkNotNullParameter(second, "visibility");
        h0.f38028a.getClass();
        Intrinsics.checkNotNullParameter(this, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (this == second) {
            return 0;
        }
        d dVar = h0.f38029b;
        Integer num = (Integer) dVar.get(this);
        Integer num2 = (Integer) dVar.get(second);
        if (num == null || num2 == null || num.equals(num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    @NotNull
    public String b() {
        return this.f38039a;
    }

    @NotNull
    public i0 c() {
        return this;
    }

    @NotNull
    public final String toString() {
        return b();
    }
}
