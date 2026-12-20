package p210n4;

import android.app.NotificationManager;
import android.content.Context;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p290s4.h;

/* JADX INFO: compiled from: DismissNotificationCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/emarsys/mobileengage/notification/command/DismissNotificationCommand;", "Ljava/lang/Runnable;", "context", "Landroid/content/Context;", "notificationData", "Lcom/emarsys/mobileengage/service/NotificationData;", "<init>", "(Landroid/content/Context;Lcom/emarsys/mobileengage/service/NotificationData;)V", "run", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f33578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final h f33579b;

    public d(@NotNull Context context, @Nullable h hVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f33578a = context;
        this.f33579b = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        Object systemService = this.f33578a.getSystemService("notification");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        h hVar = this.f33579b;
        if (hVar == null || (str = hVar.f35777k) == null) {
            return;
        }
        notificationManager.cancel(str, str.hashCode());
    }
}
