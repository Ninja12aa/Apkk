package U1;

import android.app.Activity;
import android.os.Bundle;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class H extends M1.L {

    /* renamed from: k, reason: collision with root package name */
    public final String f4318k;

    /* renamed from: l, reason: collision with root package name */
    public final String f4319l;

    /* renamed from: m, reason: collision with root package name */
    public final long f4320m;

    public H(Activity activity, String str, String str2, String str3) {
        super(activity, 65546, 65547, 20170411, str, null);
        this.f4318k = str2;
        this.f4319l = str3;
        this.f4320m = 5000L;
    }

    @Override // M1.L
    public final void b(Bundle bundle) {
        bundle.putString("com.facebook.platform.extra.LOGGER_REF", this.f4318k);
        bundle.putString("com.facebook.platform.extra.GRAPH_API_VERSION", this.f4319l);
        bundle.putLong("com.facebook.platform.extra.EXTRA_TOAST_DURATION_MS", this.f4320m);
    }
}
