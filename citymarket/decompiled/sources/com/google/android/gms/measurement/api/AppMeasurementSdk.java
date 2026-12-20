package com.google.android.gms.measurement.api;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.measurement.zzbs;
import com.google.android.gms.measurement.internal.zzgp;
import com.google.android.gms.measurement.internal.zzgq;
import java.util.List;
import java.util.Map;

@ShowFirstParty
@KeepForSdk
/* loaded from: classes2.dex */
public class AppMeasurementSdk {
    private final zzbs zza;

    @KeepForSdk
    public static final class ConditionalUserProperty {

        @RecentlyNonNull
        @KeepForSdk
        public static final String ACTIVE = "active";

        @RecentlyNonNull
        @KeepForSdk
        public static final String CREATION_TIMESTAMP = "creation_timestamp";

        @RecentlyNonNull
        @KeepForSdk
        public static final String EXPIRED_EVENT_NAME = "expired_event_name";

        @RecentlyNonNull
        @KeepForSdk
        public static final String EXPIRED_EVENT_PARAMS = "expired_event_params";

        @RecentlyNonNull
        @KeepForSdk
        public static final String NAME = "name";

        @RecentlyNonNull
        @KeepForSdk
        public static final String ORIGIN = "origin";

        @RecentlyNonNull
        @KeepForSdk
        public static final String TIMED_OUT_EVENT_NAME = "timed_out_event_name";

        @RecentlyNonNull
        @KeepForSdk
        public static final String TIMED_OUT_EVENT_PARAMS = "timed_out_event_params";

        @RecentlyNonNull
        @KeepForSdk
        public static final String TIME_TO_LIVE = "time_to_live";

        @RecentlyNonNull
        @KeepForSdk
        public static final String TRIGGERED_EVENT_NAME = "triggered_event_name";

        @RecentlyNonNull
        @KeepForSdk
        public static final String TRIGGERED_EVENT_PARAMS = "triggered_event_params";

        @RecentlyNonNull
        @KeepForSdk
        public static final String TRIGGERED_TIMESTAMP = "triggered_timestamp";

        @RecentlyNonNull
        @KeepForSdk
        public static final String TRIGGER_EVENT_NAME = "trigger_event_name";

        @RecentlyNonNull
        @KeepForSdk
        public static final String TRIGGER_TIMEOUT = "trigger_timeout";

        @RecentlyNonNull
        @KeepForSdk
        public static final String VALUE = "value";

        private ConditionalUserProperty() {
        }
    }

    @ShowFirstParty
    @KeepForSdk
    public interface EventInterceptor extends zzgp {
        @Override // com.google.android.gms.measurement.internal.zzgp
        @ShowFirstParty
        @KeepForSdk
        void interceptEvent(@RecentlyNonNull String str, @RecentlyNonNull String str2, @RecentlyNonNull Bundle bundle, long j10);
    }

    @ShowFirstParty
    @KeepForSdk
    public interface OnEventListener extends zzgq {
        @Override // com.google.android.gms.measurement.internal.zzgq
        @ShowFirstParty
        @KeepForSdk
        void onEvent(@RecentlyNonNull String str, @RecentlyNonNull String str2, @RecentlyNonNull Bundle bundle, long j10);
    }

    public AppMeasurementSdk(zzbs zzbsVar) {
        this.zza = zzbsVar;
    }

    @RecentlyNonNull
    @ShowFirstParty
    @KeepForSdk
    public static AppMeasurementSdk getInstance(@RecentlyNonNull Context context) {
        return zzbs.zza(context, null, null, null, null).zzb();
    }

    @KeepForSdk
    public void beginAdUnitExposure(@RecentlyNonNull String str) {
        this.zza.zzu(str);
    }

    @KeepForSdk
    public void clearConditionalUserProperty(@RecentlyNonNull String str, String str2, Bundle bundle) {
        this.zza.zzl(str, str2, bundle);
    }

    @KeepForSdk
    public void endAdUnitExposure(@RecentlyNonNull String str) {
        this.zza.zzv(str);
    }

    @KeepForSdk
    public long generateEventId() {
        return this.zza.zzy();
    }

    @RecentlyNullable
    @KeepForSdk
    public String getAppIdOrigin() {
        return this.zza.zzG();
    }

    @RecentlyNullable
    @KeepForSdk
    public String getAppInstanceId() {
        return this.zza.zzx();
    }

    @RecentlyNonNull
    @KeepForSdk
    public List<Bundle> getConditionalUserProperties(String str, String str2) {
        return this.zza.zzm(str, str2);
    }

    @RecentlyNullable
    @KeepForSdk
    public String getCurrentScreenClass() {
        return this.zza.zzA();
    }

    @RecentlyNullable
    @KeepForSdk
    public String getCurrentScreenName() {
        return this.zza.zzz();
    }

    @RecentlyNullable
    @KeepForSdk
    public String getGmpAppId() {
        return this.zza.zzw();
    }

    @KeepForSdk
    public int getMaxUserProperties(@RecentlyNonNull String str) {
        return this.zza.zzE(str);
    }

    @RecentlyNonNull
    @KeepForSdk
    public Map<String, Object> getUserProperties(String str, String str2, boolean z10) {
        return this.zza.zzB(str, str2, z10);
    }

    @KeepForSdk
    public void logEvent(@RecentlyNonNull String str, @RecentlyNonNull String str2, @RecentlyNonNull Bundle bundle) {
        this.zza.zzh(str, str2, bundle);
    }

    @KeepForSdk
    public void logEventNoInterceptor(@RecentlyNonNull String str, @RecentlyNonNull String str2, @RecentlyNonNull Bundle bundle, long j10) {
        this.zza.zzi(str, str2, bundle, j10);
    }

    @RecentlyNullable
    @KeepForSdk
    public void performAction(@RecentlyNonNull Bundle bundle) {
        this.zza.zzD(bundle, false);
    }

    @RecentlyNullable
    @KeepForSdk
    public Bundle performActionWithResponse(@RecentlyNonNull Bundle bundle) {
        return this.zza.zzD(bundle, true);
    }

    @ShowFirstParty
    @KeepForSdk
    public void registerOnMeasurementEventListener(@RecentlyNonNull OnEventListener onEventListener) {
        this.zza.zze(onEventListener);
    }

    @KeepForSdk
    public void setConditionalUserProperty(@RecentlyNonNull Bundle bundle) {
        this.zza.zzk(bundle);
    }

    @KeepForSdk
    public void setConsent(@RecentlyNonNull Bundle bundle) {
        this.zza.zzq(bundle);
    }

    @KeepForSdk
    public void setCurrentScreen(@RecentlyNonNull Activity activity, String str, String str2) {
        this.zza.zzo(activity, str, str2);
    }

    @ShowFirstParty
    @KeepForSdk
    public void setEventInterceptor(@RecentlyNonNull EventInterceptor eventInterceptor) {
        this.zza.zzd(eventInterceptor);
    }

    @KeepForSdk
    public void setMeasurementEnabled(Boolean bool) {
        this.zza.zzp(bool);
    }

    @KeepForSdk
    public void setUserProperty(@RecentlyNonNull String str, @RecentlyNonNull String str2, @RecentlyNonNull Object obj) {
        this.zza.zzj(str, str2, obj, true);
    }

    @ShowFirstParty
    @KeepForSdk
    public void unregisterOnMeasurementEventListener(@RecentlyNonNull OnEventListener onEventListener) {
        this.zza.zzf(onEventListener);
    }

    public final void zza(boolean z10) {
        this.zza.zzI(z10);
    }

    @RecentlyNonNull
    @KeepForSdk
    public static AppMeasurementSdk getInstance(@RecentlyNonNull Context context, @RecentlyNonNull String str, @RecentlyNonNull String str2, String str3, @RecentlyNonNull Bundle bundle) {
        return zzbs.zza(context, str, str2, str3, bundle).zzb();
    }

    @KeepForSdk
    public void setMeasurementEnabled(boolean z10) {
        this.zza.zzp(Boolean.valueOf(z10));
    }
}
