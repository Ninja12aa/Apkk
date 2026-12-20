package p210n4;

import S3.a;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p226o4.h;

/* JADX INFO: compiled from: SilentNotificationInformationCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/emarsys/mobileengage/notification/command/SilentNotificationInformationCommand;", "Ljava/lang/Runnable;", "silentNotificationInformationListenerProvider", "Lcom/emarsys/mobileengage/push/SilentNotificationInformationListenerProvider;", "notificationInformation", "Lcom/emarsys/mobileengage/api/push/NotificationInformation;", "<init>", "(Lcom/emarsys/mobileengage/push/SilentNotificationInformationListenerProvider;Lcom/emarsys/mobileengage/api/push/NotificationInformation;)V", "run", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final h f33587a;

    public i(@NotNull h silentNotificationInformationListenerProvider, @NotNull a notificationInformation) {
        Intrinsics.checkNotNullParameter(silentNotificationInformationListenerProvider, "silentNotificationInformationListenerProvider");
        Intrinsics.checkNotNullParameter(notificationInformation, "notificationInformation");
        this.f33587a = silentNotificationInformationListenerProvider;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f33587a.getClass();
    }
}
