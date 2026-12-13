package p3;

import L3.b;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.l;

/* renamed from: p3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1060a extends l {
    private static final h zza;
    private static final com.google.android.gms.common.api.a zzb;
    private static final i zzc;

    static {
        h hVar = new h();
        zza = hVar;
        b bVar = new b(6);
        zzb = bVar;
        zzc = new i("SmsRetriever.API", bVar, hVar);
    }

    public AbstractC1060a(Activity activity) {
        super(activity, activity, zzc, e.m, k.f10088c);
    }

    public AbstractC1060a(Context context) {
        super(context, null, zzc, e.m, k.f10088c);
    }
}
