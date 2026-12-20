package com.google.mlkit.common.model;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_common.C2067h7;
import java.util.Arrays;
import p275r5.C3246o;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class RemoteModelSource {
    private final String zza;

    public RemoteModelSource(String str) {
        this.zza = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (obj.getClass().equals(getClass())) {
            return C3246o.a(this.zza, ((RemoteModelSource) obj).zza);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza});
    }

    @NonNull
    public String toString() {
        C2067h7 c2067h7 = new C2067h7("RemoteModelSource", null);
        c2067h7.a(this.zza, "firebaseModelName");
        return c2067h7.toString();
    }

    public final String zza() {
        return this.zza;
    }
}
