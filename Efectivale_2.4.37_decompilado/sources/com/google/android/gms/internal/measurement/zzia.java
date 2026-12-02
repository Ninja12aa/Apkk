package com.google.android.gms.internal.measurement;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
    public /* synthetic */ zzia(zzhx zzhxVar, String str, Object obj, boolean z6, zzhz zzhzVar) {
        if (zzhxVar.zzb != null) {
            this.zza = zzhxVar;
            this.zzb = str;
            this.zzj = obj;
            this.zzm = true;
            return;
        }
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    public static void zzd() {
        zzi.incrementAndGet();
    }

    public static void zze(final Context context) {
        if (zze == null) {
            Object obj = zzd;
            synchronized (obj) {
                try {
                    if (zze == null) {
                        synchronized (obj) {
                            zzhy zzhyVar = zze;
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                context = applicationContext;
                            }
                            if (zzhyVar != null) {
                                if (zzhyVar.zza() != context) {
                                }
                            }
                            zzhe.zze();
                            zzib.zzc();
                            zzhm.zze();
                            zze = new zzhb(context, zzil.zza(new zzih() { // from class: com.google.android.gms.internal.measurement.zzhr
                                @Override // com.google.android.gms.internal.measurement.zzih
                                public final Object zza() {
                                    Context context2 = context;
                                    int i6 = zzia.zzc;
                                    return zzhn.zza(context2);
                                }
                            }));
                            zzi.incrementAndGet();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                } finally {
                }
            }
        }
    }

    abstract Object zza(Object obj);

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:22:0x0069, B:24:0x0073, B:27:0x00a4, B:29:0x00b4, B:31:0x00c8, B:32:0x00cb, B:33:0x00cf, B:34:0x007c, B:36:0x0082, B:39:0x0094, B:41:0x009a, B:43:0x00a2, B:44:0x0092, B:48:0x0059, B:49:0x00d4, B:50:0x00d9, B:51:0x00da), top: B:11:0x001c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb() {
        zzhj zza;
        Object obj;
        String str;
        Object zzb;
        if (!this.zzm && this.zzb == null) {
            throw new NullPointerException("flagName must not be null");
        }
        int i6 = zzi.get();
        if (this.zzk < i6) {
            synchronized (this) {
                try {
                    if (this.zzk < i6) {
                        zzhy zzhyVar = zze;
                        if (zzhyVar != null) {
                            zzhx zzhxVar = this.zza;
                            boolean z6 = zzhxVar.zzf;
                            if (zzhxVar.zzb != null) {
                                if (zzho.zza(zzhyVar.zza(), this.zza.zzb)) {
                                    boolean z7 = this.zza.zzh;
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
                            if (zza != null && (zzb = zza.zzb(zzc())) != null) {
                                obj = zza(zzb);
                            } else {
                                obj = null;
                            }
                            if (obj == null) {
                                if (!this.zza.zze) {
                                    zzhm zza3 = zzhm.zza(zzhyVar.zza());
                                    if (this.zza.zze) {
                                        str = null;
                                    } else {
                                        str = this.zzb;
                                    }
                                    String zzb2 = zza3.zzb(str);
                                    if (zzb2 != null) {
                                        obj = zza(zzb2);
                                        if (obj == null) {
                                            obj = this.zzj;
                                        }
                                    }
                                }
                                obj = null;
                                if (obj == null) {
                                }
                            }
                            zzif zzifVar = (zzif) zzhyVar.zzb().zza();
                            if (zzifVar.zzb()) {
                                zzhg zzhgVar = (zzhg) zzifVar.zza();
                                zzhx zzhxVar2 = this.zza;
                                String zza4 = zzhgVar.zza(zzhxVar2.zzb, null, zzhxVar2.zzd, this.zzb);
                                if (zza4 == null) {
                                    obj = this.zzj;
                                } else {
                                    obj = zza(zza4);
                                }
                            }
                            this.zzl = obj;
                            this.zzk = i6;
                        } else {
                            throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                        }
                    }
                } finally {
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
