package com.onesignal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.onesignal.common.threading.F;
import com.onesignal.common.threading.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p025b9.e;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.f;

/* JADX INFO: compiled from: NotificationOpenedActivityHMS.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/onesignal/NotificationOpenedActivityHMS;", "Landroid/app/Activity;", "Ln9/f;", "<init>", "()V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NotificationOpenedActivityHMS extends Activity implements f {
    @Override // android.app.Activity
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        z.f25743a.f(this);
        F.f(new e(this, null));
    }

    @Override // android.app.Activity
    public final void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        z.f25743a.f(this);
        F.f(new e(this, null));
    }
}
