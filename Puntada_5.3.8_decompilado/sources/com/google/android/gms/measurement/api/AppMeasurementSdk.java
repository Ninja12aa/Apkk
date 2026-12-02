package com.google.android.gms.measurement.api;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.measurement.zzdq;
import com.google.android.gms.measurement.internal.zziu;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class AppMeasurementSdk {
    private final zzdq zza;

    /* loaded from: classes.dex */
    public static final class ConditionalUserProperty {
        private ConditionalUserProperty() {
        }
    }

    /* loaded from: classes.dex */
    public interface OnEventListener extends zziu {
    }

    @WorkerThread
    public int getMaxUserProperties(@NonNull @Size String str) {
        return this.zza.zza(str);
    }

    public long generateEventId() {
        return this.zza.zza();
    }

    @Nullable
    public Bundle performActionWithResponse(@NonNull Bundle bundle) {
        return this.zza.zza(bundle, true);
    }

    @NonNull
    @RequiresPermission
    public static AppMeasurementSdk getInstance(@NonNull Context context) {
        return zzdq.zza(context).zzb();
    }

    @NonNull
    @RequiresPermission
    public static AppMeasurementSdk getInstance(@NonNull Context context, @NonNull String str, @NonNull String str2, @Nullable String str3, @NonNull Bundle bundle) {
        return zzdq.zza(context, str, str2, str3, bundle).zzb();
    }

    @Nullable
    public String getAppIdOrigin() {
        return this.zza.zzd();
    }

    @Nullable
    public String getAppInstanceId() {
        return this.zza.zzf();
    }

    @Nullable
    public String getCurrentScreenClass() {
        return this.zza.zzg();
    }

    @Nullable
    public String getCurrentScreenName() {
        return this.zza.zzh();
    }

    @Nullable
    public String getGmpAppId() {
        return this.zza.zzi();
    }

    @NonNull
    @WorkerThread
    public List<Bundle> getConditionalUserProperties(@Nullable String str, @Nullable @Size String str2) {
        return this.zza.zza(str, str2);
    }

    @NonNull
    @WorkerThread
    public Map<String, Object> getUserProperties(@Nullable String str, @Nullable @Size String str2, boolean z) {
        return this.zza.zza(str, str2, z);
    }

    public AppMeasurementSdk(zzdq zzdqVar) {
        this.zza = zzdqVar;
    }

    public void beginAdUnitExposure(@NonNull @Size String str) {
        this.zza.zzb(str);
    }

    public void clearConditionalUserProperty(@NonNull @Size String str, @Nullable String str2, @Nullable Bundle bundle) {
        this.zza.zza(str, str2, bundle);
    }

    public void endAdUnitExposure(@NonNull @Size String str) {
        this.zza.zzc(str);
    }

    public void logEvent(@NonNull String str, @NonNull String str2, @Nullable Bundle bundle) {
        this.zza.zzb(str, str2, bundle);
    }

    public void logEventNoInterceptor(@NonNull String str, @NonNull String str2, @Nullable Bundle bundle, long j) {
        this.zza.zza(str, str2, bundle, j);
    }

    @Nullable
    public void performAction(@NonNull Bundle bundle) {
        this.zza.zza(bundle, false);
    }

    public void registerOnMeasurementEventListener(OnEventListener onEventListener) {
        this.zza.zza(onEventListener);
    }

    public void setConditionalUserProperty(@NonNull Bundle bundle) {
        this.zza.zza(bundle);
    }

    public void setConsent(@NonNull Bundle bundle) {
        this.zza.zzb(bundle);
    }

    public void setCurrentScreen(@NonNull Activity activity, @Nullable @Size String str, @Nullable @Size String str2) {
        this.zza.zza(activity, str, str2);
    }

    public final void zza(boolean z) {
        this.zza.zza(z);
    }

    public void setMeasurementEnabled(@Nullable Boolean bool) {
        this.zza.zza(bool);
    }

    public void setMeasurementEnabled(boolean z) {
        this.zza.zza(Boolean.valueOf(z));
    }

    public void setUserProperty(@NonNull String str, @NonNull String str2, @NonNull Object obj) {
        this.zza.zza(str, str2, obj, true);
    }
}
