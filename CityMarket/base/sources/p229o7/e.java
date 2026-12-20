package p229o7;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Objects;
import p277r7.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements AppMeasurementSdk.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f33945a;

    public e(f fVar) {
        Objects.requireNonNull(fVar);
        this.f33945a = fVar;
    }

    @Override // S5.InterfaceC1051b4
    public final void a(String str, String str2, Bundle bundle, long j10) {
        if (str == null || b.f33938a.contains(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString(Constants.NAME, str2);
        bundle2.putLong("timestampInMillis", j10);
        bundle2.putBundle("params", bundle);
        ((c) this.f33945a.f33946a).a(3, bundle2);
    }
}
