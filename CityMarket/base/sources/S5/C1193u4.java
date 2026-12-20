package S5;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: renamed from: S5.u4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1193u4 implements x6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ R4 f7648a;

    public C1193u4(R4 r10) {
        Objects.requireNonNull(r10);
        this.f7648a = r10;
    }

    @Override // S5.x6
    public final void b(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        R4 r10 = this.f7648a;
        if (!zIsEmpty) {
            r10.getClass();
            throw new IllegalStateException("Unexpected call on client side");
        }
        C1178s3 c1178s3 = r10.f7124a;
        c1178s3.f7585k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1178s3.f7585k.getClass();
        r10.p("auto", "_err", bundle, true, true, jCurrentTimeMillis, SystemClock.elapsedRealtime());
    }
}
