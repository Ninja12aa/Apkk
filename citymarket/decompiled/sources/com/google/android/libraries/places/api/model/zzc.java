package com.google.android.libraries.places.api.model;

import java.util.List;

/* loaded from: classes2.dex */
abstract class zzc extends AddressComponents {
    private final List zza;

    zzc(List list) {
        if (list == null) {
            throw new NullPointerException("Null asList");
        }
        this.zza = list;
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponents
    public final List<AddressComponent> asList() {
        return this.zza;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AddressComponents) {
            return this.zza.equals(((AddressComponents) obj).asList());
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    public final String toString() {
        String obj = this.zza.toString();
        StringBuilder sb2 = new StringBuilder(obj.length() + 26);
        sb2.append("AddressComponents{asList=");
        sb2.append(obj);
        sb2.append("}");
        return sb2.toString();
    }
}
