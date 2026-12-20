package com.google.android.gms.internal.measurement;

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
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class zzfh<T> {
    public static final /* synthetic */ int zzc = 0;
    private static volatile zzfg zze = null;
    private static volatile boolean zzf = false;
    final zzff zza;
    final String zzb;
    private final T zzi;
    private volatile int zzk = -1;
    private volatile T zzl;
    private final boolean zzm;
    private static final Object zzd = new Object();
    private static final AtomicReference<Collection<zzfh<?>>> zzg = new AtomicReference<>();
    private static final zzfj zzh = new zzfj(zzfa.zza);
    private static final AtomicInteger zzj = new AtomicInteger();

    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ zzfh(zzff zzffVar, String str, Object obj, boolean z10, zzfb zzfbVar) {
        if (zzffVar.zzb == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.zza = zzffVar;
        this.zzb = str;
        this.zzi = obj;
        this.zzm = true;
    }

    @Deprecated
    public static void zzb(final Context context) {
        synchronized (zzd) {
            try {
                zzfg zzfgVar = zze;
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                if (zzfgVar != null) {
                    if (zzfgVar.zza() != context) {
                    }
                }
                zzeo.zzd();
                zzfi.zzb();
                zzev.zzc();
                zze = new zzel(context, zzft.zza(new zzfp(context) { // from class: com.google.android.gms.internal.measurement.zzez
                    private final Context zza;

                    {
                        this.zza = context;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:28:0x0077 A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #0 {all -> 0x0062, blocks: (B:19:0x0046, B:22:0x004a, B:23:0x0057, B:25:0x005d, B:26:0x0071, B:28:0x0077, B:30:0x007d, B:59:0x0130, B:60:0x0133, B:68:0x0142, B:71:0x013f, B:73:0x0143, B:74:0x0148, B:75:0x0149, B:76:0x0065, B:79:0x006b), top: B:18:0x0046, inners: #2, #3 }] */
                    /* JADX WARN: Removed duplicated region for block: B:75:0x0149 A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #0 {all -> 0x0062, blocks: (B:19:0x0046, B:22:0x004a, B:23:0x0057, B:25:0x005d, B:26:0x0071, B:28:0x0077, B:30:0x007d, B:59:0x0130, B:60:0x0133, B:68:0x0142, B:71:0x013f, B:73:0x0143, B:74:0x0148, B:75:0x0149, B:76:0x0065, B:79:0x006b), top: B:18:0x0046, inners: #2, #3 }] */
                    @Override // com.google.android.gms.internal.measurement.zzfp
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object zza() {
                        zzfn zzc2;
                        zzfn zzc3;
                        File file;
                        boolean isDeviceProtectedStorage;
                        Context context2 = this.zza;
                        int i10 = zzfh.zzc;
                        String str = Build.TYPE;
                        String str2 = Build.TAGS;
                        if ((!str.equals("eng") && !str.equals("userdebug")) || (!str2.contains("dev-keys") && !str2.contains("test-keys"))) {
                            return zzfn.zzc();
                        }
                        if (zzek.zza()) {
                            isDeviceProtectedStorage = context2.isDeviceProtectedStorage();
                            if (!isDeviceProtectedStorage) {
                                context2 = context2.createDeviceProtectedStorageContext();
                            }
                        }
                        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            StrictMode.allowThreadDiskWrites();
                            try {
                                file = new File(context2.getDir("phenotype_hermetic", 0), "overrides.txt");
                            } catch (RuntimeException e10) {
                                Log.e("HermeticFileOverrides", "no data dir", e10);
                            }
                            if (file.exists()) {
                                zzc2 = zzfn.zzd(file);
                                if (zzc2.zza()) {
                                    zzc3 = zzfn.zzc();
                                } else {
                                    File file2 = (File) zzc2.zzb();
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
                                            StringBuilder sb2 = new StringBuilder(valueOf.length() + 7);
                                            sb2.append("Parsed ");
                                            sb2.append(valueOf);
                                            Log.i("HermeticFileOverrides", sb2.toString());
                                            zzew zzewVar = new zzew(hashMap);
                                            bufferedReader.close();
                                            zzc3 = zzfn.zzd(zzewVar);
                                        } catch (Throwable th) {
                                            try {
                                                bufferedReader.close();
                                            } catch (Throwable th2) {
                                                zzga.zza(th, th2);
                                            }
                                            throw th;
                                        }
                                    } catch (IOException e11) {
                                        throw new RuntimeException(e11);
                                    }
                                }
                                StrictMode.setThreadPolicy(allowThreadDiskReads);
                                return zzc3;
                            }
                            zzc2 = zzfn.zzc();
                            if (zzc2.zza()) {
                            }
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                            return zzc3;
                        } catch (Throwable th3) {
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                            throw th3;
                        }
                    }
                }));
                zzj.incrementAndGet();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void zzc() {
        zzj.incrementAndGet();
    }

    abstract T zza(Object obj);

    public final String zzd() {
        String str = this.zza.zzd;
        return this.zzb;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f1 A[Catch: all -> 0x0067, TryCatch #0 {all -> 0x0067, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x003b, B:20:0x0047, B:22:0x0050, B:24:0x0062, B:25:0x0070, B:26:0x006a, B:30:0x00e1, B:32:0x00f1, B:34:0x0105, B:35:0x0108, B:36:0x010c, B:37:0x00bf, B:39:0x00d7, B:41:0x00df, B:43:0x0075, B:45:0x007b, B:47:0x0089, B:49:0x00ae, B:51:0x00b8, B:53:0x00a0, B:54:0x0111, B:55:0x0116, B:56:0x0117), top: B:11:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bf A[Catch: all -> 0x0067, TryCatch #0 {all -> 0x0067, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x003b, B:20:0x0047, B:22:0x0050, B:24:0x0062, B:25:0x0070, B:26:0x006a, B:30:0x00e1, B:32:0x00f1, B:34:0x0105, B:35:0x0108, B:36:0x010c, B:37:0x00bf, B:39:0x00d7, B:41:0x00df, B:43:0x0075, B:45:0x007b, B:47:0x0089, B:49:0x00ae, B:51:0x00b8, B:53:0x00a0, B:54:0x0111, B:55:0x0116, B:56:0x0117), top: B:11:0x001c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final T zze() {
        zzes zza;
        Object zze2;
        T zza2;
        zzfn<zzew> zza3;
        if (!this.zzm && this.zzb == null) {
            throw new NullPointerException("flagName must not be null");
        }
        int i10 = zzj.get();
        if (this.zzk < i10) {
            synchronized (this) {
                try {
                    if (this.zzk < i10) {
                        zzfg zzfgVar = zze;
                        if (zzfgVar == null) {
                            throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                        }
                        boolean z10 = this.zza.zzf;
                        String zze3 = zzev.zza(zzfgVar.zza()).zze("gms:phenotype:phenotype_flag:debug_bypass_phenotype");
                        if (zze3 == null || !zzej.zzc.matcher(zze3).matches()) {
                            if (this.zza.zzb == null) {
                                Context zza4 = zzfgVar.zza();
                                String str = this.zza.zza;
                                zza = zzfi.zza(zza4, null);
                            } else if (zzex.zza(zzfgVar.zza(), this.zza.zzb)) {
                                boolean z11 = this.zza.zzh;
                                zza = zzeo.zza(zzfgVar.zza().getContentResolver(), this.zza.zzb);
                            } else {
                                zza = null;
                            }
                            if (zza != null && (zze2 = zza.zze(zzd())) != null) {
                                zza2 = zza(zze2);
                                if (zza2 != null) {
                                    boolean z12 = this.zza.zze;
                                    zzev zza5 = zzev.zza(zzfgVar.zza());
                                    boolean z13 = this.zza.zze;
                                    String zze4 = zza5.zze(this.zzb);
                                    zza2 = zze4 != null ? zza(zze4) : null;
                                    if (zza2 == null) {
                                        zza2 = this.zzi;
                                    }
                                }
                                zza3 = zzfgVar.zzb().zza();
                                if (zza3.zza()) {
                                    zzew zzb = zza3.zzb();
                                    zzff zzffVar = this.zza;
                                    String zza6 = zzb.zza(zzffVar.zzb, null, zzffVar.zzd, this.zzb);
                                    zza2 = zza6 == null ? this.zzi : zza(zza6);
                                }
                                this.zzl = zza2;
                                this.zzk = i10;
                            }
                        } else if (Log.isLoggable("PhenotypeFlag", 3)) {
                            String valueOf = String.valueOf(zzd());
                            Log.d("PhenotypeFlag", valueOf.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(valueOf) : new String("Bypass reading Phenotype values for flag: "));
                        }
                        zza2 = null;
                        if (zza2 != null) {
                        }
                        zza3 = zzfgVar.zzb().zza();
                        if (zza3.zza()) {
                        }
                        this.zzl = zza2;
                        this.zzk = i10;
                    }
                } finally {
                }
            }
        }
        return this.zzl;
    }
}
