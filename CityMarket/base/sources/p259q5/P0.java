package p259q5;

import android.app.Dialog;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class P0 extends AbstractC3202k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dialog f34984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q0 f34985b;

    public P0(Q0 q10, Dialog dialog) {
        this.f34984a = dialog;
        Objects.requireNonNull(q10);
        this.f34985b = q10;
    }

    @Override // p259q5.AbstractC3202k0
    public final void a() {
        R0 r10 = this.f34985b.f34988b;
        r10.f34990c.set(null);
        r10.k();
        Dialog dialog = this.f34984a;
        if (dialog.isShowing()) {
            dialog.dismiss();
        }
    }
}
