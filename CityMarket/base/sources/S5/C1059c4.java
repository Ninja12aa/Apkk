package S5;

import android.util.Log;
import java.util.Objects;

/* JADX INFO: renamed from: S5.c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1059c4 implements E2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1178s3 f7245a;

    public C1059c4(C1067d4 c1067d4, C1178s3 c1178s3) {
        this.f7245a = c1178s3;
        Objects.requireNonNull(c1067d4);
    }

    public final boolean a() {
        N2 n10 = this.f7245a.f7580f;
        C1178s3.m(n10);
        return Log.isLoggable(n10.r(), 3);
    }
}
