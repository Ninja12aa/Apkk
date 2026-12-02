package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.1 */
/* loaded from: classes.dex */
public abstract class zzia {
    public static final /* synthetic */ int zzc = 0;

    @Nullable
    private static volatile zzhy zze = null;
    private static volatile boolean zzf = false;
    final zzhx zza;
    final String zzb;
    private final Object zzj;
    private volatile int zzk = -1;
    private volatile Object zzl;
    private final boolean zzm;
    private static final Object zzd = new Object();
    private static final AtomicReference zzg = new AtomicReference();
    private static final zzic zzh = new zzic(new Object() { // from class: com.google.android.gms.internal.measurement.zzhs
    }, null);
    private static final AtomicInteger zzi = new AtomicInteger();

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzia(zzhx zzhxVar, String str, Object obj, boolean z, zzhz zzhzVar) {
        if (zzhxVar.zzb == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.zza = zzhxVar;
        this.zzb = str;
        this.zzj = obj;
        this.zzm = true;
    }

    public static void zzd() {
        zzi.incrementAndGet();
    }

    public static void zze(final Context context) {
        if (zze == null) {
            Object obj = zzd;
            synchronized (obj) {
                if (zze == null) {
                    synchronized (obj) {
                        zzhy zzhyVar = zze;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            context = applicationContext;
                        }
                        if (zzhyVar == null || zzhyVar.zza() != context) {
                            zzhe.zze();
                            zzib.zzc();
                            zzhm.zze();
                            zze = new zzhb(context, zzil.zza(new zzih() { // from class: com.google.android.gms.internal.measurement.zzhr
                                @Override // com.google.android.gms.internal.measurement.zzih
                                public final Object zza() {
                                    Context context2 = context;
                                    int i = zzia.zzc;
                                    return zzhn.zza(context2);
                                }
                            }));
                            zzi.incrementAndGet();
                        }
                    }
                }
            }
        }
    }

    abstract Object zza(Object obj);

    /* JADX WARN: Removed duplicated region for block: B:39:0x009d A[Catch: all -> 0x00d9, TryCatch #0 {, blocks: (B:8:0x0016, B:10:0x001a, B:12:0x0020, B:14:0x0029, B:16:0x0037, B:18:0x0060, B:20:0x006a, B:23:0x009f, B:25:0x00af, B:27:0x00c5, B:28:0x00c8, B:29:0x00cc, B:30:0x0073, B:32:0x0079, B:35:0x008f, B:37:0x0095, B:39:0x009d, B:40:0x008b, B:44:0x0050, B:45:0x00d1, B:46:0x00d6, B:48:0x00d7), top: B:7:0x0016 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb() {
        zzhj zza;
        String str;
        Object zzb;
        if (!this.zzm) {
            Objects.requireNonNull(this.zzb, "flagName must not be null");
        }
        int i = zzi.get();
        if (this.zzk < i) {
            synchronized (this) {
                if (this.zzk < i) {
                    zzhy zzhyVar = zze;
                    if (zzhyVar != null) {
                        zzhx zzhxVar = this.zza;
                        boolean z = zzhxVar.zzf;
                        if (zzhxVar.zzb != null) {
                            if (zzho.zza(zzhyVar.zza(), this.zza.zzb)) {
                                boolean z2 = this.zza.zzh;
                                zza = zzhe.zza(zzhyVar.zza().getContentResolver(), this.zza.zzb, new Runnable() { // from class: com.google.android.gms.internal.measurement.zzhq
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        zzia.zzd();
                                    }
                                });
                            } else {
                                zza = null;
                            }
                        } else {
                            Context zza2 = zzhyVar.zza();
                            String str2 = this.zza.zza;
                            zza = zzib.zza(zza2, null, new Runnable() { // from class: com.google.android.gms.internal.measurement.zzhq
                                @Override // java.lang.Runnable
                                public final void run() {
                                    zzia.zzd();
                                }
                            });
                        }
                        Object zza3 = (zza == null || (zzb = zza.zzb(zzc())) == null) ? null : zza(zzb);
                        if (zza3 == null) {
                            zzhx zzhxVar2 = this.zza;
                            if (!zzhxVar2.zze) {
                                zzie zzieVar = zzhxVar2.zzi;
                                zzhm zza4 = zzhm.zza(zzhyVar.zza());
                                zzhx zzhxVar3 = this.zza;
                                if (zzhxVar3.zze) {
                                    str = null;
                                } else {
                                    String str3 = zzhxVar3.zzc;
                                    str = this.zzb;
                                }
                                String zzb2 = zza4.zzb(str);
                                if (zzb2 != null) {
                                    zza3 = zza(zzb2);
                                    if (zza3 == null) {
                                        zza3 = this.zzj;
                                    }
                                }
                            }
                            zza3 = null;
                            if (zza3 == null) {
                            }
                        }
                        zzif zzifVar = (zzif) zzhyVar.zzb().zza();
                        if (zzifVar.zzb()) {
                            zzhg zzhgVar = (zzhg) zzifVar.zza();
                            zzhx zzhxVar4 = this.zza;
                            Uri uri = zzhxVar4.zzb;
                            String str4 = zzhxVar4.zza;
                            String zza5 = zzhgVar.zza(uri, null, zzhxVar4.zzd, this.zzb);
                            zza3 = zza5 == null ? this.zzj : zza(zza5);
                        }
                        this.zzl = zza3;
                        this.zzk = i;
                    } else {
                        throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                    }
                }
            }
        }
        return this.zzl;
    }

    public final String zzc() {
        String str = this.zza.zzd;
        return this.zzb;
    }
}
