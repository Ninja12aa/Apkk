package S5;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C1978z5;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.d4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1067d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f7258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1978z5 f7260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f7261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f7262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Long f7263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f7264h;

    public C1067d4(Context context, C1978z5 c1978z5, Long l9, Long l10) {
        this.f7261e = true;
        C3247p.h(context);
        Context applicationContext = context.getApplicationContext();
        C3247p.h(applicationContext);
        this.f7257a = applicationContext;
        this.f7262f = l9;
        this.f7263g = l10;
        if (c1978z5 != null) {
            this.f7260d = c1978z5;
            this.f7261e = c1978z5.f18525c;
            this.f7259c = c1978z5.f18524b;
            this.f7264h = c1978z5.f18527e;
            Bundle bundle = c1978z5.f18526d;
            if (bundle != null) {
                this.f7258b = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
