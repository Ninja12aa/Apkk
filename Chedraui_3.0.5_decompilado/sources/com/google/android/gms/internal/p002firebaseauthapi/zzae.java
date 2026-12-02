package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzae {
    private final zzp zza;
    private final zzad zzb;

    private zzae(zzad zzadVar) {
        zzo zzoVar = zzo.zza;
        this.zzb = zzadVar;
        this.zza = zzoVar;
    }

    public static zzae zzb(char c) {
        return new zzae(new zzz(new zzm('.')));
    }

    public static zzae zzc(String str) {
        zzs zza = zzx.zza("[.-]");
        if (!(!((zzt) zza.zza("")).zza.matches())) {
            throw new IllegalArgumentException(zzaf.zzb("The pattern may not match the empty string: %s", zza));
        }
        return new zzae(new zzab(zza));
    }

    public final List<String> zzd(CharSequence charSequence) {
        Objects.requireNonNull(charSequence);
        Iterator<String> zza = this.zzb.zza(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (zza.hasNext()) {
            arrayList.add(zza.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
