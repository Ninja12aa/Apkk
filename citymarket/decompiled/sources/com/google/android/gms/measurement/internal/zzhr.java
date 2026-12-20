package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.collection.a;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.util.Strings;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzlf;
import com.google.android.gms.internal.measurement.zzll;
import com.google.android.gms.internal.measurement.zzlx;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class zzhr extends zzf {

    @VisibleForTesting
    protected zzhq zza;
    final zzr zzb;

    @VisibleForTesting
    protected boolean zzc;
    private zzgp zzd;
    private final Set<zzgq> zze;
    private boolean zzf;
    private final AtomicReference<String> zzg;
    private final Object zzh;
    private zzaf zzi;
    private int zzj;
    private final AtomicLong zzk;
    private long zzl;
    private int zzm;
    private final zzko zzn;

    protected zzhr(zzfp zzfpVar) {
        super(zzfpVar);
        this.zze = new CopyOnWriteArraySet();
        this.zzh = new Object();
        this.zzc = true;
        this.zzn = new zzhg(this);
        this.zzg = new AtomicReference<>();
        this.zzi = new zzaf(null, null);
        this.zzj = 100;
        this.zzl = -1L;
        this.zzm = 100;
        this.zzk = new AtomicLong(0L);
        this.zzb = new zzr(zzfpVar);
    }

    static /* synthetic */ void zzW(zzhr zzhrVar, zzaf zzafVar, int i10, long j10, boolean z10, boolean z11) {
        zzhrVar.zzg();
        zzhrVar.zzb();
        if (j10 <= zzhrVar.zzl && zzaf.zzm(zzhrVar.zzm, i10)) {
            zzhrVar.zzs.zzau().zzi().zzb("Dropped out-of-date consent setting, proposed settings", zzafVar);
            return;
        }
        zzfb zzd = zzhrVar.zzs.zzd();
        zzlf.zzb();
        if (zzd.zzs.zzc().zzn(null, zzea.zzau)) {
            zzd.zzg();
            if (zzd.zzh(i10)) {
                SharedPreferences.Editor edit = zzd.zzd().edit();
                edit.putString("consent_settings", zzafVar.zzd());
                edit.putInt("consent_source", i10);
                edit.apply();
                zzhrVar.zzl = j10;
                zzhrVar.zzm = i10;
                zzhrVar.zzs.zzy().zzj(z10);
                if (z11) {
                    zzhrVar.zzs.zzy().zzv(new AtomicReference<>());
                    return;
                }
                return;
            }
        }
        zzhrVar.zzs.zzau().zzi().zzb("Lower precedence consent source ignored, proposed source", Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzY(Boolean bool, boolean z10) {
        zzg();
        zzb();
        this.zzs.zzau().zzj().zzb("Setting app measurement enabled (FE)", bool);
        this.zzs.zzd().zze(bool);
        zzlf.zzb();
        zzae zzc = this.zzs.zzc();
        zzdz<Boolean> zzdzVar = zzea.zzau;
        if (zzc.zzn(null, zzdzVar) && z10) {
            zzfb zzd = this.zzs.zzd();
            zzlf.zzb();
            if (zzd.zzs.zzc().zzn(null, zzdzVar)) {
                zzd.zzg();
                SharedPreferences.Editor edit = zzd.zzd().edit();
                if (bool != null) {
                    edit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
                } else {
                    edit.remove("measurement_enabled_from_api");
                }
                edit.apply();
            }
        }
        zzlf.zzb();
        if (this.zzs.zzc().zzn(null, zzdzVar) && !this.zzs.zzI() && (bool == null || bool.booleanValue())) {
            return;
        }
        zzZ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzZ() {
        String str;
        String str2;
        Long valueOf;
        zzg();
        String zza = this.zzs.zzd().zzh.zza();
        if (zza != null) {
            if ("unset".equals(zza)) {
                str = "app";
                str2 = "_npa";
                valueOf = null;
            } else {
                str = "app";
                str2 = "_npa";
                valueOf = Long.valueOf(true != "true".equals(zza) ? 0L : 1L);
            }
            zzB(str, str2, valueOf, this.zzs.zzay().currentTimeMillis());
        }
        if (!this.zzs.zzF() || !this.zzc) {
            this.zzs.zzau().zzj().zza("Updating Scion state (FE)");
            this.zzs.zzy().zzi();
            return;
        }
        this.zzs.zzau().zzj().zza("Recording app launch after enabling measurement for the first time (FE)");
        zzH();
        zzlx.zzb();
        if (this.zzs.zzc().zzn(null, zzea.zzan)) {
            this.zzs.zzh().zza.zza();
        }
        this.zzs.zzav().zzh(new zzgv(this));
    }

    final void zzA(String str, String str2, long j10, Object obj) {
        this.zzs.zzav().zzh(new zzgy(this, str, str2, obj, j10));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzB(String str, String str2, Object obj, long j10) {
        String str3;
        Object obj2;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzg();
        zzb();
        if (FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS.equals(str2)) {
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (!TextUtils.isEmpty(str4)) {
                    Long valueOf = Long.valueOf(true != "false".equals(str4.toLowerCase(Locale.ENGLISH)) ? 0L : 1L);
                    this.zzs.zzd().zzh.zzb(valueOf.longValue() == 1 ? "true" : "false");
                    obj2 = valueOf;
                    str3 = "_npa";
                    if (!this.zzs.zzF()) {
                        this.zzs.zzau().zzk().zza("User property not set since app measurement is disabled");
                        return;
                    } else {
                        if (this.zzs.zzL()) {
                            this.zzs.zzy().zzs(new zzkl(str3, j10, obj2, str));
                            return;
                        }
                        return;
                    }
                }
            }
            if (obj == null) {
                this.zzs.zzd().zzh.zzb("unset");
                obj2 = obj;
                str3 = "_npa";
                if (!this.zzs.zzF()) {
                }
            }
        }
        str3 = str2;
        obj2 = obj;
        if (!this.zzs.zzF()) {
        }
    }

    public final List<zzkl> zzC(boolean z10) {
        zzek zzb;
        String str;
        zzb();
        this.zzs.zzau().zzk().zza("Getting user properties (FE)");
        if (this.zzs.zzav().zzd()) {
            zzb = this.zzs.zzau().zzb();
            str = "Cannot get all user properties from analytics worker thread";
        } else {
            this.zzs.zzat();
            if (!zzz.zza()) {
                AtomicReference atomicReference = new AtomicReference();
                this.zzs.zzav().zzi(atomicReference, 5000L, "get user properties", new zzgz(this, atomicReference, z10));
                List<zzkl> list = (List) atomicReference.get();
                if (list != null) {
                    return list;
                }
                this.zzs.zzau().zzb().zzb("Timed out waiting for get user properties, includeInternal", Boolean.valueOf(z10));
                return Collections.emptyList();
            }
            zzb = this.zzs.zzau().zzb();
            str = "Cannot get all user properties from main thread";
        }
        zzb.zza(str);
        return Collections.emptyList();
    }

    public final String zzD() {
        return this.zzg.get();
    }

    final void zzE(String str) {
        this.zzg.set(str);
    }

    public final void zzF(long j10) {
        this.zzg.set(null);
        this.zzs.zzav().zzh(new zzha(this, j10));
    }

    final void zzG(long j10, boolean z10) {
        zzg();
        zzb();
        this.zzs.zzau().zzj().zza("Resetting analytics data (FE)");
        zzju zzh = this.zzs.zzh();
        zzh.zzg();
        zzh.zzb.zzc();
        boolean zzF = this.zzs.zzF();
        zzfb zzd = this.zzs.zzd();
        zzd.zzc.zzb(j10);
        if (!TextUtils.isEmpty(zzd.zzs.zzd().zzo.zza())) {
            zzd.zzo.zzb(null);
        }
        zzlx.zzb();
        zzae zzc = zzd.zzs.zzc();
        zzdz<Boolean> zzdzVar = zzea.zzan;
        if (zzc.zzn(null, zzdzVar)) {
            zzd.zzj.zzb(0L);
        }
        if (!zzd.zzs.zzc().zzr()) {
            zzd.zzj(!zzF);
        }
        zzd.zzp.zzb(null);
        zzd.zzq.zzb(0L);
        zzd.zzr.zzb(null);
        if (z10) {
            this.zzs.zzy().zzu();
        }
        zzlx.zzb();
        if (this.zzs.zzc().zzn(null, zzdzVar)) {
            this.zzs.zzh().zza.zza();
        }
        this.zzc = !zzF;
    }

    public final void zzH() {
        zzg();
        zzb();
        if (this.zzs.zzL()) {
            if (this.zzs.zzc().zzn(null, zzea.zzaa)) {
                zzae zzc = this.zzs.zzc();
                zzc.zzs.zzat();
                Boolean zzp = zzc.zzp("google_analytics_deferred_deep_link_enabled");
                if (zzp != null && zzp.booleanValue()) {
                    this.zzs.zzau().zzj().zza("Deferred Deep Link feature enabled.");
                    this.zzs.zzav().zzh(new Runnable(this) { // from class: com.google.android.gms.measurement.internal.zzgt
                        private final zzhr zza;

                        {
                            this.zza = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            zzhr zzhrVar = this.zza;
                            zzhrVar.zzg();
                            if (zzhrVar.zzs.zzd().zzm.zza()) {
                                zzhrVar.zzs.zzau().zzj().zza("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long zza = zzhrVar.zzs.zzd().zzn.zza();
                            zzhrVar.zzs.zzd().zzn.zzb(1 + zza);
                            zzhrVar.zzs.zzc();
                            if (zza < 5) {
                                zzhrVar.zzs.zzM();
                            } else {
                                zzhrVar.zzs.zzau().zze().zza("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                zzhrVar.zzs.zzd().zzm.zzb(true);
                            }
                        }
                    });
                }
            }
            this.zzs.zzy().zzy();
            this.zzc = false;
            zzfb zzd = this.zzs.zzd();
            zzd.zzg();
            String string = zzd.zzd().getString("previous_os_version", null);
            zzd.zzs.zzz().zzv();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor edit = zzd.zzd().edit();
                edit.putString("previous_os_version", str);
                edit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            this.zzs.zzz().zzv();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            zzs("auto", "_ou", bundle);
        }
    }

    public final void zzI(zzgp zzgpVar) {
        zzgp zzgpVar2;
        zzg();
        zzb();
        if (zzgpVar != null && zzgpVar != (zzgpVar2 = this.zzd)) {
            Preconditions.checkState(zzgpVar2 == null, "EventInterceptor already set.");
        }
        this.zzd = zzgpVar;
    }

    public final void zzJ(zzgq zzgqVar) {
        zzb();
        Preconditions.checkNotNull(zzgqVar);
        if (this.zze.add(zzgqVar)) {
            return;
        }
        this.zzs.zzau().zze().zza("OnEventListener already registered");
    }

    public final void zzK(zzgq zzgqVar) {
        zzb();
        Preconditions.checkNotNull(zzgqVar);
        if (this.zze.remove(zzgqVar)) {
            return;
        }
        this.zzs.zzau().zze().zza("OnEventListener had not been registered");
    }

    public final int zzL(String str) {
        Preconditions.checkNotEmpty(str);
        this.zzs.zzc();
        return 25;
    }

    public final void zzM(Bundle bundle) {
        zzN(bundle, this.zzs.zzay().currentTimeMillis());
    }

    public final void zzN(Bundle bundle, long j10) {
        Preconditions.checkNotNull(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            this.zzs.zzau().zze().zza("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        Preconditions.checkNotNull(bundle2);
        zzgl.zzb(bundle2, "app_id", String.class, null);
        zzgl.zzb(bundle2, "origin", String.class, null);
        zzgl.zzb(bundle2, AppMeasurementSdk.ConditionalUserProperty.NAME, String.class, null);
        zzgl.zzb(bundle2, "value", Object.class, null);
        zzgl.zzb(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, String.class, null);
        zzgl.zzb(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.class, 0L);
        zzgl.zzb(bundle2, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, String.class, null);
        zzgl.zzb(bundle2, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, Bundle.class, null);
        zzgl.zzb(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, String.class, null);
        zzgl.zzb(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, Bundle.class, null);
        zzgl.zzb(bundle2, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.class, 0L);
        zzgl.zzb(bundle2, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, String.class, null);
        zzgl.zzb(bundle2, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, Bundle.class, null);
        Preconditions.checkNotEmpty(bundle2.getString(AppMeasurementSdk.ConditionalUserProperty.NAME));
        Preconditions.checkNotEmpty(bundle2.getString("origin"));
        Preconditions.checkNotNull(bundle2.get("value"));
        bundle2.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, j10);
        String string = bundle2.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
        Object obj = bundle2.get("value");
        if (this.zzs.zzl().zzo(string) != 0) {
            this.zzs.zzau().zzb().zzb("Invalid conditional user property name", this.zzs.zzm().zze(string));
            return;
        }
        if (this.zzs.zzl().zzJ(string, obj) != 0) {
            this.zzs.zzau().zzb().zzc("Invalid conditional user property value", this.zzs.zzm().zze(string), obj);
            return;
        }
        Object zzK = this.zzs.zzl().zzK(string, obj);
        if (zzK == null) {
            this.zzs.zzau().zzb().zzc("Unable to normalize conditional user property value", this.zzs.zzm().zze(string), obj);
            return;
        }
        zzgl.zza(bundle2, zzK);
        long j11 = bundle2.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT);
        if (!TextUtils.isEmpty(bundle2.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME))) {
            this.zzs.zzc();
            if (j11 > 15552000000L || j11 < 1) {
                this.zzs.zzau().zzb().zzc("Invalid conditional user property timeout", this.zzs.zzm().zze(string), Long.valueOf(j11));
                return;
            }
        }
        long j12 = bundle2.getLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE);
        this.zzs.zzc();
        if (j12 > 15552000000L || j12 < 1) {
            this.zzs.zzau().zzb().zzc("Invalid conditional user property time to live", this.zzs.zzm().zze(string), Long.valueOf(j12));
        } else {
            this.zzs.zzav().zzh(new zzhb(this, bundle2));
        }
    }

    public final void zzO(String str, String str2, Bundle bundle) {
        long currentTimeMillis = this.zzs.zzay().currentTimeMillis();
        Preconditions.checkNotEmpty(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString(AppMeasurementSdk.ConditionalUserProperty.NAME, str);
        bundle2.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, currentTimeMillis);
        if (str2 != null) {
            bundle2.putString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, str2);
            bundle2.putBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, bundle);
        }
        this.zzs.zzav().zzh(new zzhc(this, bundle2));
    }

    public final ArrayList<Bundle> zzP(String str, String str2) {
        if (this.zzs.zzav().zzd()) {
            this.zzs.zzau().zzb().zza("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList<>(0);
        }
        this.zzs.zzat();
        if (zzz.zza()) {
            this.zzs.zzau().zzb().zza("Cannot get conditional user properties from main thread");
            return new ArrayList<>(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.zzs.zzav().zzi(atomicReference, 5000L, "get conditional user properties", new zzhe(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return zzkp.zzak(list);
        }
        this.zzs.zzau().zzb().zzb("Timed out waiting for get conditional user properties", null);
        return new ArrayList<>();
    }

    public final Map<String, Object> zzQ(String str, String str2, boolean z10) {
        zzek zzb;
        String str3;
        if (this.zzs.zzav().zzd()) {
            zzb = this.zzs.zzau().zzb();
            str3 = "Cannot get user properties from analytics worker thread";
        } else {
            this.zzs.zzat();
            if (!zzz.zza()) {
                AtomicReference atomicReference = new AtomicReference();
                this.zzs.zzav().zzi(atomicReference, 5000L, "get user properties", new zzhf(this, atomicReference, null, str, str2, z10));
                List<zzkl> list = (List) atomicReference.get();
                if (list == null) {
                    this.zzs.zzau().zzb().zzb("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z10));
                    return Collections.emptyMap();
                }
                a aVar = new a(list.size());
                for (zzkl zzklVar : list) {
                    Object zza = zzklVar.zza();
                    if (zza != null) {
                        aVar.put(zzklVar.zzb, zza);
                    }
                }
                return aVar;
            }
            zzb = this.zzs.zzau().zzb();
            str3 = "Cannot get user properties from main thread";
        }
        zzb.zza(str3);
        return Collections.emptyMap();
    }

    public final String zzR() {
        zzhy zzl = this.zzs.zzx().zzl();
        if (zzl != null) {
            return zzl.zza;
        }
        return null;
    }

    public final String zzS() {
        zzhy zzl = this.zzs.zzx().zzl();
        if (zzl != null) {
            return zzl.zzb;
        }
        return null;
    }

    public final String zzT() {
        if (this.zzs.zzr() != null) {
            return this.zzs.zzr();
        }
        try {
            return zzhx.zza(this.zzs.zzax(), "google_app_id", this.zzs.zzv());
        } catch (IllegalStateException e10) {
            this.zzs.zzau().zzb().zzb("getGoogleAppId failed with exception", e10);
            return null;
        }
    }

    final /* synthetic */ void zzU(Bundle bundle) {
        if (bundle == null) {
            this.zzs.zzd().zzr.zzb(new Bundle());
            return;
        }
        Bundle zza = this.zzs.zzd().zzr.zza();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                if (this.zzs.zzl().zzs(obj)) {
                    this.zzs.zzl().zzM(this.zzn, null, 27, null, null, 0, this.zzs.zzc().zzn(null, zzea.zzaz));
                }
                this.zzs.zzau().zzh().zzc("Invalid default event parameter type. Name, value", str, obj);
            } else if (zzkp.zzR(str)) {
                this.zzs.zzau().zzh().zzb("Invalid default event parameter name. Name", str);
            } else if (obj == null) {
                zza.remove(str);
            } else {
                zzkp zzl = this.zzs.zzl();
                this.zzs.zzc();
                if (zzl.zzt("param", str, 100, obj)) {
                    this.zzs.zzl().zzL(zza, str, obj);
                }
            }
        }
        this.zzs.zzl();
        int zzc = this.zzs.zzc().zzc();
        if (zza.size() > zzc) {
            int i10 = 0;
            for (String str2 : new TreeSet(zza.keySet())) {
                i10++;
                if (i10 > zzc) {
                    zza.remove(str2);
                }
            }
            this.zzs.zzl().zzM(this.zzn, null, 26, null, null, 0, this.zzs.zzc().zzn(null, zzea.zzaz));
            this.zzs.zzau().zzh().zza("Too many default event parameters set. Discarding beyond event parameter limit");
        }
        this.zzs.zzd().zzr.zzb(zza);
        this.zzs.zzy().zzA(zza);
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zze() {
        return false;
    }

    public final void zzh() {
        if (!(this.zzs.zzax().getApplicationContext() instanceof Application) || this.zza == null) {
            return;
        }
        ((Application) this.zzs.zzax().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.zza);
    }

    public final Boolean zzi() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.zzs.zzav().zzi(atomicReference, 15000L, "boolean test flag value", new zzhd(this, atomicReference));
    }

    public final String zzj() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.zzs.zzav().zzi(atomicReference, 15000L, "String test flag value", new zzhh(this, atomicReference));
    }

    public final Long zzk() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.zzs.zzav().zzi(atomicReference, 15000L, "long test flag value", new zzhi(this, atomicReference));
    }

    public final Integer zzl() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.zzs.zzav().zzi(atomicReference, 15000L, "int test flag value", new zzhj(this, atomicReference));
    }

    public final Double zzm() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.zzs.zzav().zzi(atomicReference, 15000L, "double test flag value", new zzhk(this, atomicReference));
    }

    public final void zzn(Boolean bool) {
        zzb();
        this.zzs.zzav().zzh(new zzhl(this, bool));
    }

    public final void zzo(Bundle bundle, int i10, long j10) {
        zzlf.zzb();
        if (this.zzs.zzc().zzn(null, zzea.zzau)) {
            zzb();
            String zza = zzaf.zza(bundle);
            if (zza != null) {
                this.zzs.zzau().zzh().zzb("Ignoring invalid consent setting", zza);
                this.zzs.zzau().zzh().zza("Valid consent values are 'granted', 'denied'");
            }
            zzq(zzaf.zzb(bundle), i10, j10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a9, code lost:
    
        if (r5 == (-10)) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzq(zzaf zzafVar, int i10, long j10) {
        int i11;
        boolean z10;
        boolean z11;
        boolean z12;
        zzlf.zzb();
        if (this.zzs.zzc().zzn(null, zzea.zzau)) {
            zzb();
            zzae zzc = this.zzs.zzc();
            zzdz<Boolean> zzdzVar = zzea.zzav;
            int i12 = -10;
            if (zzc.zzn(null, zzdzVar) && i10 == -10) {
                i11 = -10;
            } else {
                if (zzafVar.zze() == null && zzafVar.zzg() == null) {
                    this.zzs.zzau().zzh().zza("Discarding empty consent settings");
                    return;
                }
                i11 = i10;
            }
            synchronized (this.zzh) {
                try {
                    z10 = false;
                    if (zzaf.zzm(i11, this.zzj)) {
                        z11 = zzafVar.zzi(this.zzi);
                        if (zzafVar.zzh() && !this.zzi.zzh()) {
                            z10 = true;
                        }
                        zzafVar = zzafVar.zzl(this.zzi);
                        this.zzi = zzafVar;
                        this.zzj = i11;
                        z12 = z10;
                        z10 = true;
                    } else {
                        z11 = false;
                        z12 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z10) {
                this.zzs.zzau().zzi().zzb("Ignoring lower-priority consent settings, proposed settings", zzafVar);
                return;
            }
            long andIncrement = this.zzk.getAndIncrement();
            if (z11) {
                this.zzg.set(null);
                this.zzs.zzav().zzj(new zzhm(this, zzafVar, j10, i11, andIncrement, z12));
                return;
            }
            if (this.zzs.zzc().zzn(null, zzdzVar)) {
                if (i11 == 30) {
                    i12 = i11;
                }
                this.zzs.zzav().zzj(new zzhn(this, zzafVar, i12, andIncrement, z12));
                return;
            }
            this.zzs.zzav().zzh(new zzho(this, zzafVar, i11, andIncrement, z12));
        }
    }

    final void zzr(zzaf zzafVar) {
        zzg();
        boolean z10 = (zzafVar.zzh() && zzafVar.zzf()) || this.zzs.zzy().zzH();
        if (z10 != this.zzs.zzI()) {
            this.zzs.zzH(z10);
            zzfb zzd = this.zzs.zzd();
            zzlf.zzb();
            Boolean bool = null;
            if (zzd.zzs.zzc().zzn(null, zzea.zzau)) {
                zzd.zzg();
                if (zzd.zzd().contains("measurement_enabled_from_api")) {
                    bool = Boolean.valueOf(zzd.zzd().getBoolean("measurement_enabled_from_api", true));
                }
            }
            if (!z10 || bool == null || bool.booleanValue()) {
                zzY(Boolean.valueOf(z10), false);
            }
        }
    }

    public final void zzs(String str, String str2, Bundle bundle) {
        zzv(str, str2, bundle, true, true, this.zzs.zzay().currentTimeMillis());
    }

    final void zzt(String str, String str2, long j10, Bundle bundle) {
        zzg();
        zzu(str, str2, j10, bundle, true, this.zzd == null || zzkp.zzR(str2), false, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x049c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void zzu(String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12, String str3) {
        boolean z13;
        String str4;
        String str5;
        ArrayList arrayList;
        Bundle bundle2;
        ArrayList arrayList2;
        int size;
        int i10;
        int i11;
        Bundle[] bundleArr;
        Object[] objArr;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(bundle);
        zzg();
        zzb();
        if (!this.zzs.zzF()) {
            this.zzs.zzau().zzj().zza("Event not sent since app measurement is disabled");
            return;
        }
        List<String> zzo = this.zzs.zzA().zzo();
        if (zzo != null && !zzo.contains(str2)) {
            this.zzs.zzau().zzj().zzc("Dropping non-safelisted event. event name, origin", str2, str);
            return;
        }
        if (!this.zzf) {
            this.zzf = true;
            try {
                try {
                    (!this.zzs.zzu() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, this.zzs.zzax().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, this.zzs.zzax());
                } catch (Exception e10) {
                    this.zzs.zzau().zze().zzb("Failed to invoke Tag Manager's initialize() method", e10);
                }
            } catch (ClassNotFoundException unused) {
                this.zzs.zzau().zzi().zza("Tag Manager is not found and thus will not be used");
            }
        }
        if (this.zzs.zzc().zzn(null, zzea.zzab) && Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(str2) && bundle.containsKey("gclid")) {
            this.zzs.zzat();
            zzB("auto", "_lgclid", bundle.getString("gclid"), this.zzs.zzay().currentTimeMillis());
        }
        this.zzs.zzat();
        if (z10 && zzkp.zzY(str2)) {
            this.zzs.zzl().zzH(bundle, this.zzs.zzd().zzr.zza());
        }
        if (z12) {
            this.zzs.zzat();
            if (!"_iap".equals(str2)) {
                zzkp zzl = this.zzs.zzl();
                int i12 = 2;
                if (zzl.zzj(Constants.FirelogAnalytics.PARAM_EVENT, str2)) {
                    if (zzl.zzl(Constants.FirelogAnalytics.PARAM_EVENT, zzgm.zza, zzgm.zzb, str2)) {
                        zzl.zzs.zzc();
                        if (zzl.zzm(Constants.FirelogAnalytics.PARAM_EVENT, 40, str2)) {
                            i12 = 0;
                        }
                    } else {
                        i12 = 13;
                    }
                }
                if (i12 != 0) {
                    this.zzs.zzau().zzd().zzb("Invalid public event name. Event will not be logged (FE)", this.zzs.zzm().zzc(str2));
                    zzkp zzl2 = this.zzs.zzl();
                    this.zzs.zzc();
                    this.zzs.zzl().zzM(this.zzn, null, i12, "_ev", zzl2.zzC(str2, 40, true), str2 != null ? str2.length() : 0, this.zzs.zzc().zzn(null, zzea.zzaz));
                    return;
                }
            }
        }
        this.zzs.zzat();
        zzhy zzh = this.zzs.zzx().zzh(false);
        if (zzh != null && !bundle.containsKey("_sc")) {
            zzh.zzd = true;
        }
        zzif.zzm(zzh, bundle, z10 && z12);
        boolean equals = "am".equals(str);
        boolean zzR = zzkp.zzR(str2);
        if (!z10 || this.zzd == null || zzR) {
            z13 = equals;
        } else {
            if (!equals) {
                this.zzs.zzau().zzj().zzc("Passing event to registered event handler (FE)", this.zzs.zzm().zzc(str2), this.zzs.zzm().zzf(bundle));
                Preconditions.checkNotNull(this.zzd);
                this.zzd.interceptEvent(str, str2, bundle, j10);
                return;
            }
            z13 = true;
        }
        if (this.zzs.zzL()) {
            int zzn = this.zzs.zzl().zzn(str2);
            if (zzn != 0) {
                this.zzs.zzau().zzd().zzb("Invalid event name. Event will not be logged (FE)", this.zzs.zzm().zzc(str2));
                zzkp zzl3 = this.zzs.zzl();
                this.zzs.zzc();
                this.zzs.zzl().zzM(this.zzn, str3, zzn, "_ev", zzl3.zzC(str2, 40, true), str2 != null ? str2.length() : 0, this.zzs.zzc().zzn(null, zzea.zzaz));
                return;
            }
            String str6 = "_o";
            Bundle zzF = this.zzs.zzl().zzF(str3, str2, bundle, CollectionUtils.listOf((Object[]) new String[]{"_o", "_sn", "_sc", "_si"}), z12);
            Preconditions.checkNotNull(zzF);
            if (zzF.containsKey("_sc") && zzF.containsKey("_si")) {
                new zzhy(zzF.getString("_sn"), zzF.getString("_sc"), zzF.getLong("_si"));
            }
            this.zzs.zzat();
            if (this.zzs.zzx().zzh(false) == null || !"_ae".equals(str2)) {
                str4 = "_ae";
            } else {
                zzjs zzjsVar = this.zzs.zzh().zzb;
                long elapsedRealtime = zzjsVar.zzc.zzs.zzay().elapsedRealtime();
                str4 = "_ae";
                long j11 = elapsedRealtime - zzjsVar.zzb;
                zzjsVar.zzb = elapsedRealtime;
                if (j11 > 0) {
                    this.zzs.zzl().zzac(zzF, j11);
                }
            }
            zzll.zzb();
            if (this.zzs.zzc().zzn(null, zzea.zzam)) {
                if ("auto".equals(str) || !"_ssr".equals(str2)) {
                    str5 = str4;
                    if (str5.equals(str2)) {
                        String zza = this.zzs.zzl().zzs.zzd().zzo.zza();
                        if (!TextUtils.isEmpty(zza)) {
                            zzF.putString("_ffr", zza);
                        }
                    }
                    arrayList = new ArrayList();
                    arrayList.add(zzF);
                    if (this.zzs.zzd().zzj.zza() <= 0 && this.zzs.zzd().zzl(j10) && this.zzs.zzd().zzl.zza()) {
                        this.zzs.zzau().zzk().zza("Current session is expired, remove the session number, ID, and engagement time");
                        bundle2 = zzF;
                        arrayList2 = arrayList;
                        zzB("auto", "_sid", null, this.zzs.zzay().currentTimeMillis());
                        zzB("auto", "_sno", null, this.zzs.zzay().currentTimeMillis());
                        zzB("auto", "_se", null, this.zzs.zzay().currentTimeMillis());
                    } else {
                        bundle2 = zzF;
                        arrayList2 = arrayList;
                    }
                    if (bundle2.getLong(FirebaseAnalytics.Param.EXTEND_SESSION, 0L) == 1) {
                        this.zzs.zzau().zzk().zza("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                        this.zzs.zzh().zza.zzb(j10, true);
                    }
                    ArrayList arrayList3 = new ArrayList(bundle2.keySet());
                    Collections.sort(arrayList3);
                    size = arrayList3.size();
                    for (i10 = 0; i10 < size; i10++) {
                        String str7 = (String) arrayList3.get(i10);
                        if (str7 != null) {
                            this.zzs.zzl();
                            Object obj = bundle2.get(str7);
                            if (obj instanceof Bundle) {
                                bundleArr = new Bundle[]{(Bundle) obj};
                            } else {
                                if (obj instanceof Parcelable[]) {
                                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                                    objArr = Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                                } else if (obj instanceof ArrayList) {
                                    ArrayList arrayList4 = (ArrayList) obj;
                                    objArr = arrayList4.toArray(new Bundle[arrayList4.size()]);
                                } else {
                                    bundleArr = null;
                                }
                                bundleArr = (Bundle[]) objArr;
                            }
                            if (bundleArr != null) {
                                bundle2.putParcelableArray(str7, bundleArr);
                            }
                        }
                    }
                    i11 = 0;
                    while (i11 < arrayList2.size()) {
                        ArrayList arrayList5 = arrayList2;
                        Bundle bundle3 = (Bundle) arrayList5.get(i11);
                        String str8 = i11 != 0 ? "_ep" : str2;
                        bundle3.putString(str6, str);
                        if (z11) {
                            bundle3 = this.zzs.zzl().zzU(bundle3);
                        }
                        Bundle bundle4 = bundle3;
                        String str9 = str6;
                        this.zzs.zzy().zzl(new zzas(str8, new zzaq(bundle4), str, j10), str3);
                        if (!z13) {
                            Iterator<zzgq> it = this.zze.iterator();
                            while (it.hasNext()) {
                                it.next().onEvent(str, str2, new Bundle(bundle4), j10);
                            }
                        }
                        i11++;
                        str6 = str9;
                        arrayList2 = arrayList5;
                    }
                    this.zzs.zzat();
                    if (this.zzs.zzx().zzh(false) == null && str5.equals(str2)) {
                        this.zzs.zzh().zzb.zzd(true, true, this.zzs.zzay().elapsedRealtime());
                        return;
                    }
                }
                zzkp zzl4 = this.zzs.zzl();
                String string = zzF.getString("_ffr");
                if (Strings.isEmptyOrWhitespace(string)) {
                    string = null;
                } else if (string != null) {
                    string = string.trim();
                }
                if (zzkp.zzS(string, zzl4.zzs.zzd().zzo.zza())) {
                    zzl4.zzs.zzau().zzj().zza("Not logging duplicate session_start_with_rollout event");
                    return;
                }
                zzl4.zzs.zzd().zzo.zzb(string);
            }
            str5 = str4;
            arrayList = new ArrayList();
            arrayList.add(zzF);
            if (this.zzs.zzd().zzj.zza() <= 0) {
            }
            bundle2 = zzF;
            arrayList2 = arrayList;
            if (bundle2.getLong(FirebaseAnalytics.Param.EXTEND_SESSION, 0L) == 1) {
            }
            ArrayList arrayList32 = new ArrayList(bundle2.keySet());
            Collections.sort(arrayList32);
            size = arrayList32.size();
            while (i10 < size) {
            }
            i11 = 0;
            while (i11 < arrayList2.size()) {
            }
            this.zzs.zzat();
            if (this.zzs.zzx().zzh(false) == null) {
            }
        }
    }

    public final void zzv(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) {
        String str3 = str == null ? "app" : str;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        if (this.zzs.zzc().zzn(null, zzea.zzar) && zzkp.zzS(str2, FirebaseAnalytics.Event.SCREEN_VIEW)) {
            this.zzs.zzx().zzj(bundle2, j10);
            return;
        }
        zzx(str3, str2, j10, bundle2, z11, !z11 || this.zzd == null || zzkp.zzR(str2), !z10, null);
    }

    protected final void zzx(String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12, String str3) {
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i10 = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i10 < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i10];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i10] = new Bundle((Bundle) parcelable);
                        }
                        i10++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i10 < list.size()) {
                        Object obj2 = list.get(i10);
                        if (obj2 instanceof Bundle) {
                            list.set(i10, new Bundle((Bundle) obj2));
                        }
                        i10++;
                    }
                }
            }
        }
        this.zzs.zzav().zzh(new zzgx(this, str, str2, j10, bundle2, z10, z11, z12, str3));
    }

    public final void zzy(String str, String str2, Object obj, boolean z10) {
        zzz("auto", str2, obj, true, this.zzs.zzay().currentTimeMillis());
    }

    public final void zzz(String str, String str2, Object obj, boolean z10, long j10) {
        int i10;
        String str3 = str == null ? "app" : str;
        zzkp zzl = this.zzs.zzl();
        if (z10) {
            i10 = zzl.zzo(str2);
        } else {
            if (zzl.zzj("user property", str2)) {
                if (zzl.zzl("user property", zzgo.zza, null, str2)) {
                    zzl.zzs.zzc();
                    if (zzl.zzm("user property", 24, str2)) {
                        i10 = 0;
                    }
                } else {
                    i10 = 15;
                }
            }
            i10 = 6;
        }
        if (i10 != 0) {
            zzkp zzl2 = this.zzs.zzl();
            this.zzs.zzc();
            this.zzs.zzl().zzM(this.zzn, null, i10, "_ev", zzl2.zzC(str2, 24, true), str2 != null ? str2.length() : 0, this.zzs.zzc().zzn(null, zzea.zzaz));
        } else {
            if (obj == null) {
                zzA(str3, str2, j10, null);
                return;
            }
            int zzJ = this.zzs.zzl().zzJ(str2, obj);
            if (zzJ != 0) {
                zzkp zzl3 = this.zzs.zzl();
                this.zzs.zzc();
                this.zzs.zzl().zzM(this.zzn, null, zzJ, "_ev", zzl3.zzC(str2, 24, true), ((obj instanceof String) || (obj instanceof CharSequence)) ? String.valueOf(obj).length() : 0, this.zzs.zzc().zzn(null, zzea.zzaz));
            } else {
                Object zzK = this.zzs.zzl().zzK(str2, obj);
                if (zzK != null) {
                    zzA(str3, str2, j10, zzK);
                }
            }
        }
    }
}
