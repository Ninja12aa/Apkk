package com.google.android.gms.internal.mlkit_vision_face_bundled;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public abstract class zzaa<T> {
    public static final /* synthetic */ int zzc = 0;

    @Nullable
    private static volatile zzz zze = null;
    private static volatile boolean zzf = false;
    final zzy zza;
    final String zzb;
    private final T zzj;
    private volatile int zzk = -1;
    private volatile T zzl;
    private final boolean zzm;
    private static final Object zzd = new Object();
    private static final AtomicReference<Collection<zzaa<?>>> zzg = new AtomicReference<>();
    private static final zzac zzh = new zzac(new Object() { // from class: com.google.android.gms.internal.mlkit_vision_face_bundled.zzu
    }, null);
    private static final AtomicInteger zzi = new AtomicInteger();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zzaa(zzy zzyVar, String str, Object obj, boolean z, zzw zzwVar) {
        if (zzyVar.zzb != null) {
            this.zza = zzyVar;
            this.zzb = str;
            this.zzj = obj;
            this.zzm = true;
            return;
        }
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzd() {
        zzi.incrementAndGet();
    }

    public static void zze(final Context context) {
        if (zze == null) {
            Object obj = zzd;
            synchronized (obj) {
                if (zze == null) {
                    synchronized (obj) {
                        zzz zzzVar = zze;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            context = applicationContext;
                        }
                        if (zzzVar == null || zzzVar.zza() != context) {
                            zzj.zzd();
                            zzab.zzc();
                            zzq.zze();
                            zze = new zzg(context, zzcf.zza(new zzcb() { // from class: com.google.android.gms.internal.mlkit_vision_face_bundled.zzv
                                @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzcb
                                public final Object zza() {
                                    zzbu zzc2;
                                    zzbu zzc3;
                                    Context context2 = context;
                                    int i = zzaa.zzc;
                                    String str = Build.TYPE;
                                    String str2 = Build.TAGS;
                                    if ((!str.equals("eng") && !str.equals("userdebug")) || (!str2.contains("dev-keys") && !str2.contains("test-keys"))) {
                                        return zzbu.zzc();
                                    }
                                    if (zzf.zza() && !context2.isDeviceProtectedStorage()) {
                                        context2 = context2.createDeviceProtectedStorageContext();
                                    }
                                    StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                                    try {
                                        StrictMode.allowThreadDiskWrites();
                                        try {
                                            File file = new File(context2.getDir("phenotype_hermetic", 0), "overrides.txt");
                                            zzc2 = file.exists() ? zzbu.zzd(file) : zzbu.zzc();
                                        } catch (RuntimeException e) {
                                            Log.e("HermeticFileOverrides", "no data dir", e);
                                            zzc2 = zzbu.zzc();
                                        }
                                        if (zzc2.zzb()) {
                                            File file2 = (File) zzc2.zza();
                                            try {
                                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                                try {
                                                    HashMap hashMap = new HashMap();
                                                    HashMap hashMap2 = new HashMap();
                                                    while (true) {
                                                        String readLine = bufferedReader.readLine();
                                                        if (readLine == null) {
                                                            break;
                                                        }
                                                        String[] split = readLine.split(" ", 3);
                                                        if (split.length != 3) {
                                                            Log.e("HermeticFileOverrides", readLine.length() != 0 ? "Invalid: ".concat(readLine) : new String("Invalid: "));
                                                        } else {
                                                            String str3 = new String(split[0]);
                                                            String decode = Uri.decode(new String(split[1]));
                                                            String str4 = (String) hashMap2.get(split[2]);
                                                            if (str4 == null) {
                                                                String str5 = new String(split[2]);
                                                                str4 = Uri.decode(str5);
                                                                if (str4.length() < 1024 || str4 == str5) {
                                                                    hashMap2.put(str5, str4);
                                                                }
                                                            }
                                                            if (!hashMap.containsKey(str3)) {
                                                                hashMap.put(str3, new HashMap());
                                                            }
                                                            ((Map) hashMap.get(str3)).put(decode, str4);
                                                        }
                                                    }
                                                    String valueOf = String.valueOf(file2);
                                                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 7);
                                                    sb.append("Parsed ");
                                                    sb.append(valueOf);
                                                    Log.i("HermeticFileOverrides", sb.toString());
                                                    zzr zzrVar = new zzr(hashMap);
                                                    bufferedReader.close();
                                                    zzc3 = zzbu.zzd(zzrVar);
                                                } catch (Throwable th) {
                                                    try {
                                                        bufferedReader.close();
                                                    } catch (Throwable th2) {
                                                        th.addSuppressed(th2);
                                                    }
                                                    throw th;
                                                }
                                            } catch (IOException e2) {
                                                throw new RuntimeException(e2);
                                            }
                                        } else {
                                            zzc3 = zzbu.zzc();
                                        }
                                        return zzc3;
                                    } finally {
                                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                                    }
                                }
                            }));
                            zzi.incrementAndGet();
                        }
                    }
                }
            }
        }
    }

    private final String zzf(String str) {
        if (str.isEmpty()) {
            return this.zzb;
        }
        String valueOf = String.valueOf(this.zzb);
        return valueOf.length() != 0 ? str.concat(valueOf) : new String(str);
    }

    abstract T zza(Object obj);

    public final String zzc() {
        return zzf(this.zza.zzd);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f0 A[Catch: all -> 0x011a, TryCatch #0 {, blocks: (B:8:0x0016, B:10:0x001a, B:12:0x0020, B:14:0x0037, B:16:0x0043, B:18:0x004c, B:20:0x005e, B:21:0x0069, B:22:0x0063, B:26:0x00e0, B:28:0x00f0, B:30:0x0106, B:31:0x0109, B:32:0x010d, B:33:0x00b8, B:35:0x00d6, B:37:0x00de, B:39:0x006e, B:41:0x0074, B:43:0x0082, B:45:0x00a7, B:47:0x00b1, B:49:0x0099, B:50:0x0112, B:51:0x0117, B:53:0x0118), top: B:7:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b8 A[Catch: all -> 0x011a, TryCatch #0 {, blocks: (B:8:0x0016, B:10:0x001a, B:12:0x0020, B:14:0x0037, B:16:0x0043, B:18:0x004c, B:20:0x005e, B:21:0x0069, B:22:0x0063, B:26:0x00e0, B:28:0x00f0, B:30:0x0106, B:31:0x0109, B:32:0x010d, B:33:0x00b8, B:35:0x00d6, B:37:0x00de, B:39:0x006e, B:41:0x0074, B:43:0x0082, B:45:0x00a7, B:47:0x00b1, B:49:0x0099, B:50:0x0112, B:51:0x0117, B:53:0x0118), top: B:7:0x0016 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final T zzb() {
        zzn zza;
        Object zzb;
        T zza2;
        zzbu<zzr> zza3;
        if (!this.zzm) {
            Objects.requireNonNull(this.zzb, "flagName must not be null");
        }
        int i = zzi.get();
        if (this.zzk < i) {
            synchronized (this) {
                if (this.zzk < i) {
                    zzz zzzVar = zze;
                    if (zzzVar != null) {
                        zzy zzyVar = this.zza;
                        boolean z = zzyVar.zzf;
                        boolean z2 = zzyVar.zzg;
                        String zzb2 = zzq.zza(zzzVar.zza()).zzb("gms:phenotype:phenotype_flag:debug_bypass_phenotype");
                        if (zzb2 == null || !zze.zzc.matcher(zzb2).matches()) {
                            if (this.zza.zzb != null) {
                                if (zzs.zza(zzzVar.zza(), this.zza.zzb)) {
                                    boolean z3 = this.zza.zzh;
                                    zza = zzj.zza(zzzVar.zza().getContentResolver(), this.zza.zzb);
                                } else {
                                    zza = null;
                                }
                            } else {
                                Context zza4 = zzzVar.zza();
                                String str = this.zza.zza;
                                zza = zzab.zza(zza4, null);
                            }
                            if (zza != null && (zzb = zza.zzb(zzc())) != null) {
                                zza2 = zza(zzb);
                                if (zza2 != null) {
                                    zzy zzyVar2 = this.zza;
                                    boolean z4 = zzyVar2.zze;
                                    zzbs<Context, Boolean> zzbsVar = zzyVar2.zzi;
                                    zzq zza5 = zzq.zza(zzzVar.zza());
                                    zzy zzyVar3 = this.zza;
                                    boolean z5 = zzyVar3.zze;
                                    String zzb3 = zza5.zzb(zzf(zzyVar3.zzc));
                                    zza2 = zzb3 != null ? zza(zzb3) : null;
                                    if (zza2 == null) {
                                        zza2 = this.zzj;
                                    }
                                }
                                zza3 = zzzVar.zzb().zza();
                                if (zza3.zzb()) {
                                    zzr zza6 = zza3.zza();
                                    zzy zzyVar4 = this.zza;
                                    Uri uri = zzyVar4.zzb;
                                    String str2 = zzyVar4.zza;
                                    String zza7 = zza6.zza(uri, null, zzyVar4.zzd, this.zzb);
                                    zza2 = zza7 == null ? this.zzj : zza(zza7);
                                }
                                this.zzl = zza2;
                                this.zzk = i;
                            }
                        } else if (Log.isLoggable("PhenotypeFlag", 3)) {
                            String valueOf = String.valueOf(zzc());
                            Log.d("PhenotypeFlag", valueOf.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(valueOf) : new String("Bypass reading Phenotype values for flag: "));
                        }
                        zza2 = null;
                        if (zza2 != null) {
                        }
                        zza3 = zzzVar.zzb().zza();
                        if (zza3.zzb()) {
                        }
                        this.zzl = zza2;
                        this.zzk = i;
                    } else {
                        throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                    }
                }
            }
        }
        return this.zzl;
    }
}
