package M6;

import W5.C1246k;
import android.app.PendingIntent;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends j {
    public k(l lVar, C1246k c1246k, String str) {
        super(lVar, new N6.i("OnRequestInstallCallback"), c1246k);
    }

    @Override // M6.j, N6.h
    public final void s(Bundle bundle) {
        super.s(bundle);
        this.f4681f.d(new d((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
