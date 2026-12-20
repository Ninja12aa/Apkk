package y3;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class c0 implements u3.j {

    /* renamed from: a, reason: collision with root package name */
    private final HashMap f36252a = new HashMap();

    @Override // u3.j
    public u3.r a(String str) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        android.support.v4.media.session.b.a(this.f36252a.get(str));
        return null;
    }
}
