package p254q0;

import A.C0520e;
import androidx.core.backported.fixes.Status;
import java.util.Set;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemPropertyResolver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lq0/e;", "Lq0/d;", "<init>", "()V", "core-backported-fixes"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f34871a = m.b(new C0520e(this, 17));

    @Override // p254q0.d
    @NotNull
    public final Status a(@NotNull b ki) {
        Intrinsics.checkNotNullParameter(ki, "ki");
        Integer num = ki.f34867b;
        if (num == null) {
            return Status.Unknown;
        }
        return ((Set) this.f34871a.getValue()).contains(num) ? Status.Fixed : Status.NotFixed;
    }
}
