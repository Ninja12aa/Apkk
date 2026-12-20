package p297sb;

import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p281rb.a;

/* JADX INFO: compiled from: PushRegistratorNone.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lsb/D;", "Lrb/a;", "Lsb/l;", "<init>", "()V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class D implements a, l {
    @Override // p297sb.l
    @Nullable
    public final Object a(@Nullable String str) {
        return Unit.f31176a;
    }

    @Override // p281rb.a
    @Nullable
    public final Object b(@NotNull b<? super a.C0451a> bVar) {
        return new a.C0451a(null, SubscriptionStatus.ERROR, false, 4, null);
    }
}
