package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;

/* loaded from: classes2.dex */
final class zzfe extends zzfc {
    public static final Parcelable.Creator<zzfe> CREATOR = new zzfd();

    zzfe(AutocompleteActivityMode autocompleteActivityMode, zzhs zzhsVar, zzfj zzfjVar, String str, String str2, LocationBias locationBias, LocationRestriction locationRestriction, zzhs zzhsVar2, TypeFilter typeFilter, int i10, int i11) {
        super(autocompleteActivityMode, zzhsVar, zzfjVar, str, str2, locationBias, locationRestriction, zzhsVar2, typeFilter, i10, i11);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(zzh(), i10);
        parcel.writeList(zzj());
        parcel.writeParcelable(zzf(), i10);
        if (zzl() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(zzl());
        }
        if (zzk() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(zzk());
        }
        parcel.writeParcelable(zzc(), i10);
        parcel.writeParcelable(zzd(), i10);
        parcel.writeList(zzi());
        parcel.writeParcelable(zze(), i10);
        parcel.writeInt(zza());
        parcel.writeInt(zzb());
    }
}
