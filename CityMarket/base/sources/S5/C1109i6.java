package S5;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: renamed from: S5.i6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1109i6 implements x6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p6 f7384a;

    public C1109i6(p6 p6Var) {
        Objects.requireNonNull(p6Var);
        this.f7384a = p6Var;
    }

    @Override // S5.x6
    public final void b(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        p6 p6Var = this.f7384a;
        if (!zIsEmpty) {
            p6Var.e().q(new RunnableC1101h6(this, str, str2, bundle));
            return;
        }
        C1178s3 c1178s3 = p6Var.f7517m;
        if (c1178s3 != null) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.b(str2, "AppId not known when logging event");
        }
    }
}
