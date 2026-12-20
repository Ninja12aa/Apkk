package com.google.android.libraries.places.api.net;

import com.google.android.libraries.places.api.model.Place;

/* loaded from: classes2.dex */
final class zzh extends FetchPlaceResponse {
    private final Place zza;

    zzh(Place place) {
        if (place == null) {
            throw new NullPointerException("Null place");
        }
        this.zza = place;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FetchPlaceResponse) {
            return this.zza.equals(((FetchPlaceResponse) obj).getPlace());
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPlaceResponse
    public final Place getPlace() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    public final String toString() {
        String obj = this.zza.toString();
        StringBuilder sb2 = new StringBuilder(obj.length() + 26);
        sb2.append("FetchPlaceResponse{place=");
        sb2.append(obj);
        sb2.append("}");
        return sb2.toString();
    }
}
