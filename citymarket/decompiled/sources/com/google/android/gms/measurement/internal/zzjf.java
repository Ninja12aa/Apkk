package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzlf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

@VisibleForTesting
/* loaded from: classes2.dex */
public final class zzjf extends zzf {
    private final zzje zza;
    private zzed zzb;
    private volatile Boolean zzc;
    private final zzal zzd;
    private final zzjv zze;
    private final List<Runnable> zzf;
    private final zzal zzg;

    protected zzjf(zzfp zzfpVar) {
        super(zzfpVar);
        this.zzf = new ArrayList();
        this.zze = new zzjv(zzfpVar.zzay());
        this.zza = new zzje(this);
        this.zzd = new zzip(this, zzfpVar);
        this.zzg = new zzir(this, zzfpVar);
    }

    static /* synthetic */ void zzJ(zzjf zzjfVar, ComponentName componentName) {
        zzjfVar.zzg();
        if (zzjfVar.zzb != null) {
            zzjfVar.zzb = null;
            zzjfVar.zzs.zzau().zzk().zzb("Disconnected from device MeasurementService", componentName);
            zzjfVar.zzg();
            zzjfVar.zzB();
        }
    }

    static /* synthetic */ zzed zzK(zzjf zzjfVar, zzed zzedVar) {
        zzjfVar.zzb = null;
        return null;
    }

    private final boolean zzO() {
        this.zzs.zzat();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzP() {
        zzg();
        this.zze.zza();
        zzal zzalVar = this.zzd;
        this.zzs.zzc();
        zzalVar.zzb(zzea.zzI.zzb(null).longValue());
    }

    private final void zzQ(Runnable runnable) {
        zzg();
        if (zzh()) {
            runnable.run();
            return;
        }
        int size = this.zzf.size();
        this.zzs.zzc();
        if (size >= 1000) {
            this.zzs.zzau().zzb().zza("Discarding data. Max runnable queue size reached");
            return;
        }
        this.zzf.add(runnable);
        this.zzg.zzb(60000L);
        zzB();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzR() {
        zzg();
        this.zzs.zzau().zzk().zzb("Processing queued up service tasks", Integer.valueOf(this.zzf.size()));
        Iterator<Runnable> it = this.zzf.iterator();
        while (it.hasNext()) {
            try {
                it.next().run();
            } catch (Exception e10) {
                this.zzs.zzau().zzb().zzb("Task exception while flushing queue", e10);
            }
        }
        this.zzf.clear();
        this.zzg.zzd();
    }

    private final zzp zzS(boolean z10) {
        Pair<String, Long> zzb;
        this.zzs.zzat();
        zzee zzA = this.zzs.zzA();
        String str = null;
        if (z10) {
            zzem zzau = this.zzs.zzau();
            if (zzau.zzs.zzd().zzb != null && (zzb = zzau.zzs.zzd().zzb.zzb()) != null && zzb != zzfb.zza) {
                String valueOf = String.valueOf(zzb.second);
                String str2 = (String) zzb.first;
                StringBuilder sb2 = new StringBuilder(valueOf.length() + 1 + String.valueOf(str2).length());
                sb2.append(valueOf);
                sb2.append(":");
                sb2.append(str2);
                str = sb2.toString();
            }
        }
        return zzA.zzh(str);
    }

    public final void zzA(Bundle bundle) {
        zzg();
        zzb();
        zzQ(new zzio(this, zzS(false), bundle));
    }

    final void zzB() {
        zzg();
        zzb();
        if (zzh()) {
            return;
        }
        if (zzD()) {
            this.zza.zzc();
            return;
        }
        if (this.zzs.zzc().zzy()) {
            return;
        }
        this.zzs.zzat();
        List<ResolveInfo> queryIntentServices = this.zzs.zzax().getPackageManager().queryIntentServices(new Intent().setClassName(this.zzs.zzax(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (queryIntentServices == null || queryIntentServices.size() <= 0) {
            this.zzs.zzau().zzb().zza("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        Context zzax = this.zzs.zzax();
        this.zzs.zzat();
        intent.setComponent(new ComponentName(zzax, "com.google.android.gms.measurement.AppMeasurementService"));
        this.zza.zza(intent);
    }

    final Boolean zzC() {
        return this.zzc;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final boolean zzD() {
        zzek zzk;
        String str;
        zzek zze;
        String str2;
        zzg();
        zzb();
        if (this.zzc == null) {
            zzg();
            zzb();
            zzfb zzd = this.zzs.zzd();
            zzd.zzg();
            boolean z10 = false;
            Boolean valueOf = !zzd.zzd().contains("use_service") ? null : Boolean.valueOf(zzd.zzd().getBoolean("use_service", false));
            if (valueOf == null || !valueOf.booleanValue()) {
                this.zzs.zzat();
                if (this.zzs.zzA().zzn() != 1) {
                    this.zzs.zzau().zzk().zza("Checking service availability");
                    int zzaa = this.zzs.zzl().zzaa(GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE);
                    if (zzaa != 0) {
                        if (zzaa != 1) {
                            if (zzaa != 2) {
                                if (zzaa == 3) {
                                    zze = this.zzs.zzau().zze();
                                    str2 = "Service disabled";
                                } else if (zzaa == 9) {
                                    zze = this.zzs.zzau().zze();
                                    str2 = "Service invalid";
                                } else if (zzaa != 18) {
                                    this.zzs.zzau().zze().zzb("Unexpected service status", Integer.valueOf(zzaa));
                                } else {
                                    zzk = this.zzs.zzau().zze();
                                    str = "Service updating";
                                }
                                zze.zza(str2);
                            } else {
                                this.zzs.zzau().zzj().zza("Service container out of date");
                                if (this.zzs.zzl().zzZ() >= 17443) {
                                    z10 = valueOf == null;
                                }
                            }
                            r1 = false;
                        } else {
                            this.zzs.zzau().zzk().zza("Service missing");
                        }
                        if (z10 && this.zzs.zzc().zzy()) {
                            this.zzs.zzau().zzb().zza("No way to upload. Consider using the full version of Analytics");
                        } else if (r1) {
                            zzfb zzd2 = this.zzs.zzd();
                            zzd2.zzg();
                            SharedPreferences.Editor edit = zzd2.zzd().edit();
                            edit.putBoolean("use_service", z10);
                            edit.apply();
                        }
                        r1 = z10;
                    } else {
                        zzk = this.zzs.zzau().zzk();
                        str = "Service available";
                    }
                    zzk.zza(str);
                }
                z10 = true;
                if (z10) {
                }
                if (r1) {
                }
                r1 = z10;
            }
            this.zzc = Boolean.valueOf(r1);
        }
        return this.zzc.booleanValue();
    }

    @VisibleForTesting
    protected final void zzE(zzed zzedVar) {
        zzg();
        Preconditions.checkNotNull(zzedVar);
        this.zzb = zzedVar;
        zzP();
        zzR();
    }

    public final void zzF() {
        zzg();
        zzb();
        this.zza.zzb();
        try {
            ConnectionTracker.getInstance().unbindService(this.zzs.zzax(), this.zza);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.zzb = null;
    }

    public final void zzG(com.google.android.gms.internal.measurement.zzt zztVar, zzas zzasVar, String str) {
        zzg();
        zzb();
        if (this.zzs.zzl().zzaa(GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE) == 0) {
            zzQ(new zziq(this, zzasVar, str, zztVar));
        } else {
            this.zzs.zzau().zze().zza("Not bundling data. Service unavailable or out of date");
            this.zzs.zzl().zzag(zztVar, new byte[0]);
        }
    }

    final boolean zzH() {
        zzg();
        zzb();
        if (this.zzs.zzc().zzn(null, zzea.zzaw)) {
            return !zzD() || this.zzs.zzl().zzZ() >= zzea.zzax.zzb(null).intValue();
        }
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zze() {
        return false;
    }

    public final boolean zzh() {
        zzg();
        zzb();
        return this.zzb != null;
    }

    protected final void zzi() {
        zzg();
        zzb();
        zzQ(new zzis(this, zzS(true)));
    }

    protected final void zzj(boolean z10) {
        zzlf.zzb();
        if (this.zzs.zzc().zzn(null, zzea.zzau)) {
            zzg();
            zzb();
            if (z10) {
                zzO();
                this.zzs.zzn().zzh();
            }
            if (zzH()) {
                zzQ(new zzit(this, zzS(false)));
            }
        }
    }

    @VisibleForTesting
    final void zzk(zzed zzedVar, AbstractSafeParcelable abstractSafeParcelable, zzp zzpVar) {
        int i10;
        zzek zzb;
        String str;
        zzg();
        zzb();
        zzO();
        this.zzs.zzc();
        int i11 = 0;
        int i12 = 100;
        while (i11 < 1001 && i12 == 100) {
            ArrayList arrayList = new ArrayList();
            List<AbstractSafeParcelable> zzl = this.zzs.zzn().zzl(100);
            if (zzl != null) {
                arrayList.addAll(zzl);
                i10 = zzl.size();
            } else {
                i10 = 0;
            }
            if (abstractSafeParcelable != null && i10 < 100) {
                arrayList.add(abstractSafeParcelable);
            }
            int size = arrayList.size();
            for (int i13 = 0; i13 < size; i13++) {
                AbstractSafeParcelable abstractSafeParcelable2 = (AbstractSafeParcelable) arrayList.get(i13);
                if (abstractSafeParcelable2 instanceof zzas) {
                    try {
                        zzedVar.zzd((zzas) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e10) {
                        e = e10;
                        zzb = this.zzs.zzau().zzb();
                        str = "Failed to send event to the service";
                        zzb.zzb(str, e);
                    }
                } else if (abstractSafeParcelable2 instanceof zzkl) {
                    try {
                        zzedVar.zze((zzkl) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e11) {
                        e = e11;
                        zzb = this.zzs.zzau().zzb();
                        str = "Failed to send user property to the service";
                        zzb.zzb(str, e);
                    }
                } else if (abstractSafeParcelable2 instanceof zzaa) {
                    try {
                        zzedVar.zzm((zzaa) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e12) {
                        e = e12;
                        zzb = this.zzs.zzau().zzb();
                        str = "Failed to send conditional user property to the service";
                        zzb.zzb(str, e);
                    }
                } else {
                    this.zzs.zzau().zzb().zza("Discarding data. Unrecognized parcel type.");
                }
            }
            i11++;
            i12 = i10;
        }
    }

    protected final void zzl(zzas zzasVar, String str) {
        Preconditions.checkNotNull(zzasVar);
        zzg();
        zzb();
        zzO();
        zzQ(new zziu(this, true, zzS(true), this.zzs.zzn().zzi(zzasVar), zzasVar, str));
    }

    protected final void zzm(zzaa zzaaVar) {
        Preconditions.checkNotNull(zzaaVar);
        zzg();
        zzb();
        this.zzs.zzat();
        zzQ(new zziv(this, true, zzS(true), this.zzs.zzn().zzk(zzaaVar), new zzaa(zzaaVar), zzaaVar));
    }

    protected final void zzn(AtomicReference<List<zzaa>> atomicReference, String str, String str2, String str3) {
        zzg();
        zzb();
        zzQ(new zziw(this, atomicReference, null, str2, str3, zzS(false)));
    }

    protected final void zzo(com.google.android.gms.internal.measurement.zzt zztVar, String str, String str2) {
        zzg();
        zzb();
        zzQ(new zzix(this, str, str2, zzS(false), zztVar));
    }

    protected final void zzq(AtomicReference<List<zzkl>> atomicReference, String str, String str2, String str3, boolean z10) {
        zzg();
        zzb();
        zzQ(new zziy(this, atomicReference, null, str2, str3, zzS(false), z10));
    }

    protected final void zzr(com.google.android.gms.internal.measurement.zzt zztVar, String str, String str2, boolean z10) {
        zzg();
        zzb();
        zzQ(new zzig(this, str, str2, zzS(false), z10, zztVar));
    }

    protected final void zzs(zzkl zzklVar) {
        zzg();
        zzb();
        zzO();
        zzQ(new zzih(this, zzS(true), this.zzs.zzn().zzj(zzklVar), zzklVar));
    }

    protected final void zzt(AtomicReference<List<zzkl>> atomicReference, boolean z10) {
        zzg();
        zzb();
        zzQ(new zzii(this, atomicReference, zzS(false), z10));
    }

    protected final void zzu() {
        zzg();
        zzb();
        zzp zzS = zzS(false);
        zzO();
        this.zzs.zzn().zzh();
        zzQ(new zzij(this, zzS));
    }

    public final void zzv(AtomicReference<String> atomicReference) {
        zzg();
        zzb();
        zzQ(new zzik(this, atomicReference, zzS(false)));
    }

    public final void zzx(com.google.android.gms.internal.measurement.zzt zztVar) {
        zzg();
        zzb();
        zzQ(new zzil(this, zzS(false), zztVar));
    }

    protected final void zzy() {
        zzg();
        zzb();
        zzp zzS = zzS(true);
        this.zzs.zzn().zzm();
        zzQ(new zzim(this, zzS));
    }

    protected final void zzz(zzhy zzhyVar) {
        zzg();
        zzb();
        zzQ(new zzin(this, zzhyVar));
    }
}
