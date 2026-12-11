package g3;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C0846h3;

/* loaded from: classes.dex */
public final class G0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f9168a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f9169b;

    /* renamed from: c, reason: collision with root package name */
    public final long f9170c;

    /* renamed from: d, reason: collision with root package name */
    public final C0846h3 f9171d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f9172e;

    /* renamed from: f, reason: collision with root package name */
    public final Long f9173f;

    /* renamed from: g, reason: collision with root package name */
    public final Long f9174g;

    /* renamed from: h, reason: collision with root package name */
    public final String f9175h;

    public G0(Context context, C0846h3 c0846h3, Long l6, Long l7) {
        this.f9172e = true;
        F2.C.h(context);
        Context applicationContext = context.getApplicationContext();
        F2.C.h(applicationContext);
        this.f9168a = applicationContext;
        this.f9173f = l6;
        this.f9174g = l7;
        if (c0846h3 != null) {
            this.f9171d = c0846h3;
            this.f9172e = c0846h3.f7352U;
            this.f9170c = c0846h3.f7351T;
            this.f9175h = c0846h3.f7354W;
            Bundle bundle = c0846h3.f7353V;
            if (bundle != null) {
                this.f9169b = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
