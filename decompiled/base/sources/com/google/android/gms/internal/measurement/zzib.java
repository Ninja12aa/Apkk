package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.3.0 */
/* loaded from: classes.dex */
public abstract class zzib {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static volatile zzhz zze;
    final zzhy zza;
    final String zzb;
    private final Object zzj;
    private volatile int zzk = -1;
    private volatile Object zzl;
    private static final Object zzd = new Object();
    private static final AtomicReference zzg = new AtomicReference();
    private static final zzid zzh = new zzid(new Object() { // from class: com.google.android.gms.internal.measurement.zzht
    });
    private static final AtomicInteger zzi = new AtomicInteger();

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzib(zzhy zzhyVar, String str, Object obj, boolean z, zzia zziaVar) {
        if (zzhyVar.zza == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.zza = zzhyVar;
        this.zzb = str;
        this.zzj = obj;
    }

    public static void zzc() {
        zzi.incrementAndGet();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0045, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004a, code lost:
    
        throw r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void zzd(final Context context) {
        if (zze != null || context == null) {
            return;
        }
        Object obj = zzd;
        synchronized (obj) {
            try {
                if (zze == null) {
                    synchronized (obj) {
                        zzhz zzhzVar = zze;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            context = applicationContext;
                        }
                        if (zzhzVar != null) {
                            if (zzhzVar.zza() != context) {
                            }
                        }
                        zzhf.zze();
                        zzic.zzc();
                        zzhn.zze();
                        zze = new zzhc(context, zzir.zza(new zzim() { // from class: com.google.android.gms.internal.measurement.zzhs
                            @Override // com.google.android.gms.internal.measurement.zzim
                            public final Object zza() {
                                Context context2 = context;
                                int i = zzib.$r8$clinit;
                                return zzho.zza(context2);
                            }
                        }));
                        zzi.incrementAndGet();
                    }
                }
            } finally {
            }
        }
    }

    abstract Object zza(Object obj);

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x0028, B:14:0x0043, B:16:0x0049, B:18:0x0053, B:20:0x0074, B:22:0x007c, B:24:0x0084, B:26:0x008a, B:29:0x009c, B:31:0x00a2, B:32:0x009a, B:34:0x00a8, B:36:0x00ac, B:39:0x00b4, B:40:0x00b7, B:41:0x00bb, B:44:0x0068, B:45:0x00c0, B:46:0x00c5, B:49:0x00c6), top: B:4:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0084 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x0028, B:14:0x0043, B:16:0x0049, B:18:0x0053, B:20:0x0074, B:22:0x007c, B:24:0x0084, B:26:0x008a, B:29:0x009c, B:31:0x00a2, B:32:0x009a, B:34:0x00a8, B:36:0x00ac, B:39:0x00b4, B:40:0x00b7, B:41:0x00bb, B:44:0x0068, B:45:0x00c0, B:46:0x00c5, B:49:0x00c6), top: B:4:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c0 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x0028, B:14:0x0043, B:16:0x0049, B:18:0x0053, B:20:0x0074, B:22:0x007c, B:24:0x0084, B:26:0x008a, B:29:0x009c, B:31:0x00a2, B:32:0x009a, B:34:0x00a8, B:36:0x00ac, B:39:0x00b4, B:40:0x00b7, B:41:0x00bb, B:44:0x0068, B:45:0x00c0, B:46:0x00c5, B:49:0x00c6), top: B:4:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb() {
        String str;
        zzhf zzhfVar;
        Object zza;
        Object zzb;
        int i = zzi.get();
        if (this.zzk < i) {
            synchronized (this) {
                try {
                    if (this.zzk < i) {
                        zzhz zzhzVar = zze;
                        zzii zzc = zzii.zzc();
                        Object obj = null;
                        if (zzhzVar != null) {
                            zzc = (zzii) zzhzVar.zzb().zza();
                            if (zzc.zzb()) {
                                zzhh zzhhVar = (zzhh) zzc.zza();
                                zzhy zzhyVar = this.zza;
                                str = zzhhVar.zza(zzhyVar.zza, null, zzhyVar.zzc, this.zzb);
                                if (zzhzVar == null) {
                                    Uri uri = this.zza.zza;
                                    if (uri != null) {
                                        if (zzhp.zza(zzhzVar.zza(), uri)) {
                                            zzhfVar = zzhf.zza(zzhzVar.zza().getContentResolver(), this.zza.zza, new Runnable() { // from class: com.google.android.gms.internal.measurement.zzhr
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    zzib.zzc();
                                                }
                                            });
                                            zza = (zzhfVar != null || (zzb = zzhfVar.zzb(this.zzb)) == null) ? null : zza(zzb);
                                            if (zza == null) {
                                                if (!this.zza.zzd) {
                                                    String zzb2 = zzhn.zza(zzhzVar.zza()).zzb(this.zza.zzd ? null : this.zzb);
                                                    if (zzb2 != null) {
                                                        obj = zza(zzb2);
                                                    }
                                                }
                                                zza = obj == null ? this.zzj : obj;
                                            }
                                            if (zzc.zzb()) {
                                                zza = str == null ? this.zzj : zza(str);
                                            }
                                            this.zzl = zza;
                                            this.zzk = i;
                                        }
                                    } else {
                                        zzic.zza(zzhzVar.zza(), null, new Runnable() { // from class: com.google.android.gms.internal.measurement.zzhr
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                zzib.zzc();
                                            }
                                        });
                                    }
                                    zzhfVar = null;
                                    if (zzhfVar != null) {
                                    }
                                    if (zza == null) {
                                    }
                                    if (zzc.zzb()) {
                                    }
                                    this.zzl = zza;
                                    this.zzk = i;
                                } else {
                                    throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                                }
                            }
                        }
                        str = null;
                        if (zzhzVar == null) {
                        }
                    }
                } finally {
                }
            }
        }
        return this.zzl;
    }
}
