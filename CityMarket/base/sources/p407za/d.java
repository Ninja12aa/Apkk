package p407za;

import android.app.Activity;
import com.onesignal.core.activities.PermissionsActivity;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.c;

/* JADX INFO: compiled from: LocationPermissionController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lza/d;", "Ln9/c;", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f38317a;

    public d(b bVar) {
        this.f38317a = bVar;
    }

    @Override // p215n9.c
    public final void a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof PermissionsActivity) {
            return;
        }
        b bVar = this.f38317a;
        bVar.f38301b.e(this);
        b.l(bVar, activity);
    }

    @Override // p215n9.c
    public final void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
