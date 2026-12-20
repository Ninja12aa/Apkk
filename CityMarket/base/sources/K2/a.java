package K2;

import android.app.NotificationChannel;
import java.util.ArrayList;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p238p0.E;

/* JADX INFO: compiled from: NotificationManagerHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/emarsys/core/notification/NotificationManagerHelper;", "Lcom/emarsys/core/api/notification/NotificationSettings;", "notificationManagerProxy", "Lcom/emarsys/core/notification/NotificationManagerProxy;", "<init>", "(Lcom/emarsys/core/notification/NotificationManagerProxy;)V", "areNotificationsEnabled", "", "getAreNotificationsEnabled", "()Z", "importance", "", "getImportance", "()I", "channelSettings", "", "Lcom/emarsys/core/api/notification/ChannelSettings;", "getChannelSettings", "()Ljava/util/List;", "equals", "other", "", "hashCode", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a implements p288s2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f4148a;

    public a(@NotNull b notificationManagerProxy) {
        Intrinsics.checkNotNullParameter(notificationManagerProxy, "notificationManagerProxy");
        this.f4148a = notificationManagerProxy;
    }

    @Override // p288s2.b
    @NotNull
    public final ArrayList a() {
        b bVar = this.f4148a;
        bVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (NotificationChannel notificationChannel : bVar.f4149a.getNotificationChannels()) {
            String id2 = notificationChannel.getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            arrayList.add(new p288s2.a(id2, notificationChannel.getImportance(), notificationChannel.canBypassDnd(), notificationChannel.canShowBadge(), notificationChannel.shouldVibrate(), notificationChannel.shouldShowLights()));
        }
        return arrayList;
    }

    @Override // p288s2.b
    public final int b() {
        return E.a.b(this.f4148a.f4150b.f34189b);
    }

    @Override // p288s2.b
    public final boolean c() {
        return E.a.a(this.f4148a.f4150b.f34189b);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !getClass().equals(other.getClass())) {
            return false;
        }
        return Intrinsics.a(this.f4148a, ((a) other).f4148a);
    }

    public final int hashCode() {
        return Objects.hash(this.f4148a);
    }
}
