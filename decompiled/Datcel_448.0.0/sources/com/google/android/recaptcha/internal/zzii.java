package com.google.android.recaptcha.internal;

import android.content.Context;
import java.util.Map;
import x7.C1496e;
import y7.s;

/* loaded from: classes.dex */
public final class zzii implements zzih {
    private final Context zza;
    private final Map zzb = s.F(new C1496e(2, Context.ACTIVITY_SERVICE), new C1496e(3, Context.TELEPHONY_SERVICE), new C1496e(4, Context.INPUT_METHOD_SERVICE), new C1496e(5, Context.AUDIO_SERVICE));

    public zzii(Context context) {
        this.zza = context;
    }

    @Override // com.google.android.recaptcha.internal.zzih
    public final /* synthetic */ Object cs(Object[] objArr) {
        return zzie.zza(this, objArr);
    }

    @Override // com.google.android.recaptcha.internal.zzih
    public final Object zza(Object... objArr) {
        Object obj = objArr[0];
        if (true != (obj instanceof Integer)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num == null) {
            throw new zzce(4, 5, null);
        }
        Object obj2 = this.zzb.get(Integer.valueOf(num.intValue()));
        if (obj2 != null) {
            return this.zza.getSystemService((String) obj2);
        }
        throw new zzce(4, 4, null);
    }
}
