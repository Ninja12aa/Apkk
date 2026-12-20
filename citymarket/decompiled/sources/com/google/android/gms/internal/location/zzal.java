package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.IInterface;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationSettingsRequest;

/* loaded from: classes.dex */
public interface zzal extends IInterface {
    @Deprecated
    Location zza();

    Location zza(String str);

    void zza(long j10, boolean z10, PendingIntent pendingIntent);

    void zza(PendingIntent pendingIntent);

    void zza(PendingIntent pendingIntent, IStatusCallback iStatusCallback);

    void zza(PendingIntent pendingIntent, zzaj zzajVar, String str);

    void zza(Location location);

    void zza(zzai zzaiVar);

    void zza(zzbe zzbeVar);

    void zza(zzl zzlVar);

    void zza(ActivityTransitionRequest activityTransitionRequest, PendingIntent pendingIntent, IStatusCallback iStatusCallback);

    void zza(GeofencingRequest geofencingRequest, PendingIntent pendingIntent, zzaj zzajVar);

    void zza(LocationSettingsRequest locationSettingsRequest, zzan zzanVar, String str);

    void zza(com.google.android.gms.location.zzbe zzbeVar, zzaj zzajVar);

    void zza(boolean z10);

    void zza(String[] strArr, zzaj zzajVar, String str);

    LocationAvailability zzb(String str);
}
