package p229o7;

import S5.Z3;
import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.common.collect.AbstractC2397v;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements AppMeasurementSdk.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f33942a;

    public c(d dVar) {
        Objects.requireNonNull(dVar);
        this.f33942a = dVar;
    }

    @Override // S5.InterfaceC1051b4
    public final void a(String str, String str2, Bundle bundle, long j10) {
        d dVar = this.f33942a;
        if (dVar.f33943a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            AbstractC2397v abstractC2397v = b.f33938a;
            String strB = Z3.b(str2, Z3.f7176d, Z3.f7173a);
            if (strB != null) {
                str2 = strB;
            }
            bundle2.putString("events", str2);
            ((p277r7.c) dVar.f33944b).a(2, bundle2);
        }
    }
}
