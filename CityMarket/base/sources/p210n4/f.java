package p210n4;

import S3.a;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p226o4.e;

/* JADX INFO: compiled from: NotificationInformationCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/emarsys/mobileengage/notification/command/NotificationInformationCommand;", "Ljava/lang/Runnable;", "notificationInformationListenerProvider", "Lcom/emarsys/mobileengage/push/NotificationInformationListenerProvider;", "notificationInformation", "Lcom/emarsys/mobileengage/api/push/NotificationInformation;", "<init>", "(Lcom/emarsys/mobileengage/push/NotificationInformationListenerProvider;Lcom/emarsys/mobileengage/api/push/NotificationInformation;)V", "getNotificationInformation", "()Lcom/emarsys/mobileengage/api/push/NotificationInformation;", "run", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f33583a;

    public f(@NotNull e notificationInformationListenerProvider, @NotNull a notificationInformation) {
        Intrinsics.checkNotNullParameter(notificationInformationListenerProvider, "notificationInformationListenerProvider");
        Intrinsics.checkNotNullParameter(notificationInformation, "notificationInformation");
        this.f33583a = notificationInformationListenerProvider;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f33583a.getClass();
    }
}
