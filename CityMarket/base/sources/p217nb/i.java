package p217nb;

import android.app.Activity;
import com.onesignal.core.activities.PermissionsActivity;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.c;

/* JADX INFO: compiled from: NotificationPermissionController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lnb/i;", "Ln9/c;", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class i implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f33722a;

    public i(b bVar) {
        this.f33722a = bVar;
    }

    @Override // p215n9.c
    public final void a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof PermissionsActivity) {
            return;
        }
        b bVar = this.f33722a;
        bVar.f33683a.e(this);
        b.u(bVar, activity);
    }

    @Override // p215n9.c
    public final void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
