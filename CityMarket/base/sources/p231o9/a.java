package p231o9;

import K3.b;
import android.app.Activity;
import com.onesignal.common.AndroidUtils;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApplicationService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lo9/a;", "Ln9/a;", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a extends p215n9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.onesignal.core.internal.application.impl.a f33968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f33969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.onesignal.core.internal.application.impl.a f33970c;

    public a(com.onesignal.core.internal.application.impl.a aVar, Runnable runnable, com.onesignal.core.internal.application.impl.a aVar2) {
        this.f33968a = aVar;
        this.f33969b = runnable;
        this.f33970c = aVar2;
    }

    @Override // p215n9.a, p215n9.c
    public final void a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "currentActivity");
        this.f33968a.e(this);
        AndroidUtils.f25600a.getClass();
        boolean zG = AndroidUtils.g(activity);
        Runnable runnable = this.f33969b;
        if (zG) {
            runnable.run();
            return;
        }
        com.onesignal.core.internal.application.impl.a aVar = this.f33970c;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Objects.toString(runnable);
        activity.getWindow().getDecorView().post(new b(12, aVar, runnable, aVar));
    }
}
