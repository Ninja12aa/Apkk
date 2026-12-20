package K2;

import android.app.NotificationManager;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p238p0.E;

/* JADX INFO: compiled from: NotificationManagerProxy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\u0015\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0017\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/emarsys/core/notification/NotificationManagerProxy;", "", "notificationManager", "Landroid/app/NotificationManager;", "notificationManagerCompat", "Landroidx/core/app/NotificationManagerCompat;", "<init>", "(Landroid/app/NotificationManager;Landroidx/core/app/NotificationManagerCompat;)V", "areNotificationsEnabled", "", "getAreNotificationsEnabled", "()Z", "importance", "", "getImportance", "()I", "notificationChannels", "", "Lcom/emarsys/core/api/notification/ChannelSettings;", "getNotificationChannels", "()Ljava/util/List;", "equals", "other", "hashCode", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final NotificationManager f4149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final E f4150b;

    public b(@NotNull NotificationManager notificationManager, @NotNull E notificationManagerCompat) {
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(notificationManagerCompat, "notificationManagerCompat");
        this.f4149a = notificationManager;
        this.f4150b = notificationManagerCompat;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !getClass().equals(other.getClass())) {
            return false;
        }
        b bVar = (b) other;
        if (Intrinsics.a(this.f4149a, bVar.f4149a)) {
            E e10 = this.f4150b;
            E e11 = bVar.f4150b;
            if (Intrinsics.a(e10, e11) && E.a.a(e10.f34189b) == E.a.a(e11.f34189b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        E e10 = this.f4150b;
        return Objects.hash(this.f4149a, e10, Boolean.valueOf(E.a.a(e10.f34189b)));
    }
}
