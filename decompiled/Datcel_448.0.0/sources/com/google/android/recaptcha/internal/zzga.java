package com.google.android.recaptcha.internal;

import java.lang.reflect.Method;
import kotlin.jvm.internal.k;
import y7.f;
import y7.o;

/* loaded from: classes.dex */
public final class zzga extends zzfx {
    private final zzfz zza;
    private final String zzb;

    public zzga(zzfz zzfzVar, String str, Object obj) {
        super(obj);
        this.zza = zzfzVar;
        this.zzb = str;
    }

    @Override // com.google.android.recaptcha.internal.zzfx
    public final boolean zza(Object obj, Method method, Object[] objArr) {
        if (!k.a(method.getName(), this.zzb)) {
            return false;
        }
        this.zza.zzb(objArr != null ? f.y(objArr) : o.f17859a);
        return true;
    }
}
