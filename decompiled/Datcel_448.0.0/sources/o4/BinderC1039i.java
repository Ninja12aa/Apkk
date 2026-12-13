package o4;

import android.os.Bundle;
import com.google.android.gms.common.api.r;
import com.google.android.gms.tasks.TaskCompletionSource;

/* renamed from: o4.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1039i extends AbstractBinderC1038h {
    @Override // o4.AbstractBinderC1038h, p4.i
    public final void f(Bundle bundle) {
        super.f(bundle);
        int i9 = bundle.getInt("error.code", -2);
        TaskCompletionSource taskCompletionSource = this.f14646c;
        if (i9 != 0) {
            taskCompletionSource.trySetException(new r(bundle.getInt("error.code", -2)));
        } else {
            taskCompletionSource.trySetResult(null);
        }
    }
}
