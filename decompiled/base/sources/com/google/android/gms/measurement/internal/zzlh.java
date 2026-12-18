package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzop;
import com.google.android.gms.internal.measurement.zzpk;
import com.google.android.gms.internal.measurement.zzpn;
import com.google.android.gms.internal.measurement.zzpq;
import com.google.android.gms.internal.measurement.zzpz;
import com.google.android.gms.internal.measurement.zzqu;
import com.google.android.gms.internal.measurement.zzrd;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.zip.GZIPInputStream;

/* compiled from: com.google.android.gms:play-services-measurement@@21.3.0 */
/* loaded from: classes.dex */
public final class zzlh implements zzgy {
    private static volatile zzlh zzb;
    private long zzA;
    private final Map zzB;
    private final Map zzC;
    private zzir zzD;
    private String zzE;
    long zza;
    private final zzfu zzc;
    private final zzez zzd;
    private zzak zze;
    private zzfb zzf;
    private zzks zzg;
    private zzaa zzh;
    private final zzlj zzi;
    private zzip zzj;
    private zzkb zzk;
    private final zzkw zzl;
    private zzfl zzm;
    private final zzgd zzn;
    private boolean zzp;
    private List zzq;
    private int zzr;
    private int zzs;
    private boolean zzt;
    private boolean zzu;
    private boolean zzv;
    private FileLock zzw;
    private FileChannel zzx;
    private List zzy;
    private List zzz;
    private boolean zzo = false;
    private final zzlo zzF = new zzlc(this);

    zzlh(zzli zzliVar, zzgd zzgdVar) {
        Preconditions.checkNotNull(zzliVar);
        this.zzn = zzgd.zzp(zzliVar.zza, null, null);
        this.zzA = -1L;
        this.zzl = new zzkw(this);
        zzlj zzljVar = new zzlj(this);
        zzljVar.zzX();
        this.zzi = zzljVar;
        zzez zzezVar = new zzez(this);
        zzezVar.zzX();
        this.zzd = zzezVar;
        zzfu zzfuVar = new zzfu(this);
        zzfuVar.zzX();
        this.zzc = zzfuVar;
        this.zzB = new HashMap();
        this.zzC = new HashMap();
        zzaB().zzp(new zzkx(this, zzliVar));
    }

    static final void zzaa(com.google.android.gms.internal.measurement.zzfs zzfsVar, int i, String str) {
        List zzp = zzfsVar.zzp();
        for (int i2 = 0; i2 < zzp.size(); i2++) {
            if ("_err".equals(((com.google.android.gms.internal.measurement.zzfx) zzp.get(i2)).zzg())) {
                return;
            }
        }
        zzfw zze = com.google.android.gms.internal.measurement.zzfx.zze();
        zze.zzj("_err");
        zze.zzi(i);
        com.google.android.gms.internal.measurement.zzfx zzfxVar = (com.google.android.gms.internal.measurement.zzfx) zze.zzaD();
        zzfw zze2 = com.google.android.gms.internal.measurement.zzfx.zze();
        zze2.zzj("_ev");
        zze2.zzk(str);
        com.google.android.gms.internal.measurement.zzfx zzfxVar2 = (com.google.android.gms.internal.measurement.zzfx) zze2.zzaD();
        zzfsVar.zzf(zzfxVar);
        zzfsVar.zzf(zzfxVar2);
    }

    static final void zzab(com.google.android.gms.internal.measurement.zzfs zzfsVar, String str) {
        List zzp = zzfsVar.zzp();
        for (int i = 0; i < zzp.size(); i++) {
            if (str.equals(((com.google.android.gms.internal.measurement.zzfx) zzp.get(i)).zzg())) {
                zzfsVar.zzh(i);
                return;
            }
        }
    }

    private final zzq zzac(String str) {
        zzak zzakVar = this.zze;
        zzal(zzakVar);
        zzh zzj = zzakVar.zzj(str);
        if (zzj == null || TextUtils.isEmpty(zzj.zzy())) {
            zzaA().zzc().zzb("No app data available; dropping", str);
            return null;
        }
        Boolean zzad = zzad(zzj);
        if (zzad == null || zzad.booleanValue()) {
            String zzA = zzj.zzA();
            String zzy = zzj.zzy();
            long zzb2 = zzj.zzb();
            String zzx = zzj.zzx();
            long zzm = zzj.zzm();
            long zzj2 = zzj.zzj();
            boolean zzan = zzj.zzan();
            String zzz = zzj.zzz();
            zzj.zza();
            return new zzq(str, zzA, zzy, zzb2, zzx, zzm, zzj2, (String) null, zzan, false, zzz, 0L, 0L, 0, zzj.zzam(), false, zzj.zzt(), zzj.zzs(), zzj.zzk(), zzj.zzE(), (String) null, zzq(str).zzi(), "", (String) null, zzj.zzap(), zzj.zzr());
        }
        zzaA().zzd().zzb("App version does not match; dropping. appId", zzet.zzn(str));
        return null;
    }

    private final Boolean zzad(zzh zzhVar) {
        try {
            if (zzhVar.zzb() == -2147483648L) {
                String str = Wrappers.packageManager(this.zzn.zzaw()).getPackageInfo(zzhVar.zzv(), 0).versionName;
                String zzy = zzhVar.zzy();
                if (zzy != null && zzy.equals(str)) {
                    return Boolean.TRUE;
                }
            } else {
                if (zzhVar.zzb() == Wrappers.packageManager(this.zzn.zzaw()).getPackageInfo(zzhVar.zzv(), 0).versionCode) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final void zzae() {
        zzaB().zzg();
        if (this.zzt || this.zzu || this.zzv) {
            zzaA().zzj().zzd("Not stopping services. fetch, network, upload", Boolean.valueOf(this.zzt), Boolean.valueOf(this.zzu), Boolean.valueOf(this.zzv));
            return;
        }
        zzaA().zzj().zza("Stopping uploading service(s)");
        List list = this.zzq;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((List) Preconditions.checkNotNull(this.zzq)).clear();
    }

    private final void zzaf(com.google.android.gms.internal.measurement.zzgc zzgcVar, long j, boolean z) {
        zzlm zzlmVar;
        zzak zzakVar = this.zze;
        zzal(zzakVar);
        String str = true != z ? "_lte" : "_se";
        zzlm zzp = zzakVar.zzp(zzgcVar.zzaq(), str);
        if (zzp == null || zzp.zze == null) {
            zzlmVar = new zzlm(zzgcVar.zzaq(), "auto", str, zzax().currentTimeMillis(), Long.valueOf(j));
        } else {
            zzlmVar = new zzlm(zzgcVar.zzaq(), "auto", str, zzax().currentTimeMillis(), Long.valueOf(((Long) zzp.zze).longValue() + j));
        }
        com.google.android.gms.internal.measurement.zzgl zzd = com.google.android.gms.internal.measurement.zzgm.zzd();
        zzd.zzf(str);
        zzd.zzg(zzax().currentTimeMillis());
        zzd.zze(((Long) zzlmVar.zze).longValue());
        com.google.android.gms.internal.measurement.zzgm zzgmVar = (com.google.android.gms.internal.measurement.zzgm) zzd.zzaD();
        int zza = zzlj.zza(zzgcVar, str);
        if (zza < 0) {
            zzgcVar.zzm(zzgmVar);
        } else {
            zzgcVar.zzan(zza, zzgmVar);
        }
        if (j > 0) {
            zzak zzakVar2 = this.zze;
            zzal(zzakVar2);
            zzakVar2.zzL(zzlmVar);
            zzaA().zzj().zzc("Updated engagement user property. scope, value", true != z ? "lifetime" : "session-scoped", zzlmVar.zze);
        }
    }

    private final void zzag() {
        long max;
        long j;
        zzaB().zzg();
        zzB();
        if (this.zza > 0) {
            long abs = 3600000 - Math.abs(zzax().elapsedRealtime() - this.zza);
            if (abs > 0) {
                zzaA().zzj().zzb("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(abs));
                zzl().zzc();
                zzks zzksVar = this.zzg;
                zzal(zzksVar);
                zzksVar.zza();
                return;
            }
            this.zza = 0L;
        }
        if (!this.zzn.zzM() || !zzai()) {
            zzaA().zzj().zza("Nothing to upload or uploading impossible");
            zzl().zzc();
            zzks zzksVar2 = this.zzg;
            zzal(zzksVar2);
            zzksVar2.zza();
            return;
        }
        long currentTimeMillis = zzax().currentTimeMillis();
        zzg();
        long max2 = Math.max(0L, ((Long) zzeg.zzA.zza(null)).longValue());
        zzak zzakVar = this.zze;
        zzal(zzakVar);
        boolean z = true;
        if (!zzakVar.zzH()) {
            zzak zzakVar2 = this.zze;
            zzal(zzakVar2);
            if (!zzakVar2.zzG()) {
                z = false;
            }
        }
        if (z) {
            String zzl = zzg().zzl();
            if (TextUtils.isEmpty(zzl) || ".none.".equals(zzl)) {
                zzg();
                max = Math.max(0L, ((Long) zzeg.zzu.zza(null)).longValue());
            } else {
                zzg();
                max = Math.max(0L, ((Long) zzeg.zzv.zza(null)).longValue());
            }
        } else {
            zzg();
            max = Math.max(0L, ((Long) zzeg.zzt.zza(null)).longValue());
        }
        long zza = this.zzk.zzc.zza();
        long zza2 = this.zzk.zzd.zza();
        zzak zzakVar3 = this.zze;
        zzal(zzakVar3);
        long j2 = 0;
        long zzd = zzakVar3.zzd();
        zzak zzakVar4 = this.zze;
        zzal(zzakVar4);
        boolean z2 = z;
        long max3 = Math.max(zzd, zzakVar4.zze());
        if (max3 == 0) {
            j = 0;
        } else {
            long abs2 = currentTimeMillis - Math.abs(max3 - currentTimeMillis);
            long abs3 = currentTimeMillis - Math.abs(zza - currentTimeMillis);
            long abs4 = currentTimeMillis - Math.abs(zza2 - currentTimeMillis);
            j = max2 + abs2;
            long max4 = Math.max(abs3, abs4);
            if (z2 && max4 > 0) {
                j = Math.min(abs2, max4) + max;
            }
            zzlj zzljVar = this.zzi;
            zzal(zzljVar);
            if (!zzljVar.zzx(max4, max)) {
                j = max4 + max;
            }
            if (abs4 != 0 && abs4 >= abs2) {
                int i = 0;
                while (true) {
                    zzg();
                    if (i >= Math.min(20, Math.max(0, ((Integer) zzeg.zzC.zza(null)).intValue()))) {
                        j = 0;
                        break;
                    }
                    zzg();
                    j += Math.max(j2, ((Long) zzeg.zzB.zza(null)).longValue()) * (1 << i);
                    if (j > abs4) {
                        break;
                    }
                    i++;
                    j2 = 0;
                }
            }
            j2 = 0;
        }
        if (j != j2) {
            zzez zzezVar = this.zzd;
            zzal(zzezVar);
            if (zzezVar.zza()) {
                long zza3 = this.zzk.zzb.zza();
                zzg();
                long max5 = Math.max(0L, ((Long) zzeg.zzr.zza(null)).longValue());
                zzlj zzljVar2 = this.zzi;
                zzal(zzljVar2);
                if (!zzljVar2.zzx(zza3, max5)) {
                    j = Math.max(j, zza3 + max5);
                }
                zzl().zzc();
                long currentTimeMillis2 = j - zzax().currentTimeMillis();
                if (currentTimeMillis2 <= 0) {
                    zzg();
                    currentTimeMillis2 = Math.max(0L, ((Long) zzeg.zzw.zza(null)).longValue());
                    this.zzk.zzc.zzb(zzax().currentTimeMillis());
                }
                zzaA().zzj().zzb("Upload scheduled in approximately ms", Long.valueOf(currentTimeMillis2));
                zzks zzksVar3 = this.zzg;
                zzal(zzksVar3);
                zzksVar3.zzd(currentTimeMillis2);
                return;
            }
            zzaA().zzj().zza("No network");
            zzl().zzb();
            zzks zzksVar4 = this.zzg;
            zzal(zzksVar4);
            zzksVar4.zza();
            return;
        }
        zzaA().zzj().zza("Next upload time is 0");
        zzl().zzc();
        zzks zzksVar5 = this.zzg;
        zzal(zzksVar5);
        zzksVar5.zza();
    }

    /* JADX WARN: Code restructure failed: missing block: B:375:0x0b42, code lost:
    
        if (r9 > (com.google.android.gms.measurement.internal.zzag.zzA() + r7)) goto L364;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0463 A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0508, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:55:0x01c7, B:58:0x01d1, B:60:0x01df, B:63:0x0228, B:64:0x01fe, B:66:0x020e, B:72:0x0233, B:74:0x0266, B:75:0x0290, B:77:0x02ca, B:78:0x02d0, B:82:0x0398, B:83:0x03a4, B:86:0x03b0, B:90:0x03d3, B:91:0x03c2, B:100:0x0457, B:102:0x0463, B:105:0x0476, B:107:0x0487, B:109:0x0493, B:111:0x04f4, B:117:0x04a3, B:119:0x04af, B:122:0x04c4, B:124:0x04d5, B:126:0x04e1, B:128:0x03dd, B:130:0x03e9, B:132:0x03f5, B:137:0x043b, B:138:0x0413, B:141:0x0425, B:143:0x042b, B:145:0x0435, B:150:0x02dc, B:152:0x0312, B:153:0x032d, B:155:0x0333, B:157:0x0341, B:159:0x0355, B:160:0x0349, B:168:0x035c, B:171:0x0364, B:172:0x037d, B:180:0x0521, B:182:0x052f, B:184:0x053a, B:186:0x056c, B:187:0x0542, B:189:0x054d, B:191:0x0553, B:193:0x055f, B:195:0x0567, B:202:0x056f, B:203:0x057b, B:206:0x0583, B:209:0x0595, B:210:0x05a1, B:212:0x05a9, B:213:0x05cf, B:215:0x05f4, B:217:0x0605, B:219:0x060b, B:221:0x0617, B:222:0x0646, B:224:0x064c, B:228:0x065a, B:226:0x065e, B:230:0x0661, B:231:0x0664, B:232:0x0672, B:234:0x0678, B:236:0x0688, B:237:0x068f, B:239:0x069b, B:241:0x06a2, B:244:0x06a5, B:246:0x06e5, B:247:0x06f8, B:249:0x06fe, B:252:0x0719, B:254:0x0734, B:256:0x074b, B:258:0x0750, B:260:0x0754, B:262:0x0758, B:264:0x0762, B:265:0x076f, B:267:0x0773, B:269:0x0779, B:270:0x0786, B:271:0x0794, B:274:0x09d1, B:278:0x079f, B:346:0x07ba, B:282:0x07dd, B:284:0x07f9, B:285:0x0801, B:287:0x0807, B:291:0x0819, B:294:0x082f, B:296:0x0844, B:297:0x0867, B:299:0x0873, B:301:0x0888, B:302:0x08c9, B:307:0x08e5, B:309:0x08f0, B:311:0x08f4, B:313:0x08f8, B:315:0x08fc, B:316:0x0908, B:318:0x0913, B:320:0x0919, B:322:0x0933, B:323:0x0938, B:324:0x09ce, B:326:0x094f, B:328:0x0955, B:331:0x097e, B:333:0x09a2, B:334:0x09a9, B:338:0x09bf, B:339:0x0965, B:350:0x07c2, B:352:0x09dc, B:354:0x09eb, B:355:0x09f1, B:356:0x09f9, B:358:0x09ff, B:361:0x0a1a, B:363:0x0a2b, B:364:0x0a9b, B:366:0x0aa1, B:368:0x0ab9, B:371:0x0ac0, B:372:0x0aef, B:374:0x0b32, B:376:0x0b67, B:378:0x0b6b, B:379:0x0b76, B:381:0x0bb9, B:383:0x0bc6, B:385:0x0bd5, B:388:0x0bee, B:391:0x0c07, B:392:0x0b44, B:393:0x0ac8, B:395:0x0ad4, B:396:0x0ad8, B:397:0x0c1e, B:398:0x0c36, B:401:0x0c3e, B:403:0x0c43, B:406:0x0c53, B:408:0x0c6d, B:409:0x0c88, B:411:0x0c91, B:412:0x0caf, B:418:0x0c9c, B:419:0x0a43, B:421:0x0a49, B:423:0x0a51, B:424:0x0a58, B:429:0x0a66, B:430:0x0a6d, B:432:0x0a8c, B:433:0x0a93, B:434:0x0a90, B:435:0x0a6a, B:437:0x0a55, B:439:0x05af, B:441:0x05b5, B:444:0x0cc2), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x04a3 A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0508, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:55:0x01c7, B:58:0x01d1, B:60:0x01df, B:63:0x0228, B:64:0x01fe, B:66:0x020e, B:72:0x0233, B:74:0x0266, B:75:0x0290, B:77:0x02ca, B:78:0x02d0, B:82:0x0398, B:83:0x03a4, B:86:0x03b0, B:90:0x03d3, B:91:0x03c2, B:100:0x0457, B:102:0x0463, B:105:0x0476, B:107:0x0487, B:109:0x0493, B:111:0x04f4, B:117:0x04a3, B:119:0x04af, B:122:0x04c4, B:124:0x04d5, B:126:0x04e1, B:128:0x03dd, B:130:0x03e9, B:132:0x03f5, B:137:0x043b, B:138:0x0413, B:141:0x0425, B:143:0x042b, B:145:0x0435, B:150:0x02dc, B:152:0x0312, B:153:0x032d, B:155:0x0333, B:157:0x0341, B:159:0x0355, B:160:0x0349, B:168:0x035c, B:171:0x0364, B:172:0x037d, B:180:0x0521, B:182:0x052f, B:184:0x053a, B:186:0x056c, B:187:0x0542, B:189:0x054d, B:191:0x0553, B:193:0x055f, B:195:0x0567, B:202:0x056f, B:203:0x057b, B:206:0x0583, B:209:0x0595, B:210:0x05a1, B:212:0x05a9, B:213:0x05cf, B:215:0x05f4, B:217:0x0605, B:219:0x060b, B:221:0x0617, B:222:0x0646, B:224:0x064c, B:228:0x065a, B:226:0x065e, B:230:0x0661, B:231:0x0664, B:232:0x0672, B:234:0x0678, B:236:0x0688, B:237:0x068f, B:239:0x069b, B:241:0x06a2, B:244:0x06a5, B:246:0x06e5, B:247:0x06f8, B:249:0x06fe, B:252:0x0719, B:254:0x0734, B:256:0x074b, B:258:0x0750, B:260:0x0754, B:262:0x0758, B:264:0x0762, B:265:0x076f, B:267:0x0773, B:269:0x0779, B:270:0x0786, B:271:0x0794, B:274:0x09d1, B:278:0x079f, B:346:0x07ba, B:282:0x07dd, B:284:0x07f9, B:285:0x0801, B:287:0x0807, B:291:0x0819, B:294:0x082f, B:296:0x0844, B:297:0x0867, B:299:0x0873, B:301:0x0888, B:302:0x08c9, B:307:0x08e5, B:309:0x08f0, B:311:0x08f4, B:313:0x08f8, B:315:0x08fc, B:316:0x0908, B:318:0x0913, B:320:0x0919, B:322:0x0933, B:323:0x0938, B:324:0x09ce, B:326:0x094f, B:328:0x0955, B:331:0x097e, B:333:0x09a2, B:334:0x09a9, B:338:0x09bf, B:339:0x0965, B:350:0x07c2, B:352:0x09dc, B:354:0x09eb, B:355:0x09f1, B:356:0x09f9, B:358:0x09ff, B:361:0x0a1a, B:363:0x0a2b, B:364:0x0a9b, B:366:0x0aa1, B:368:0x0ab9, B:371:0x0ac0, B:372:0x0aef, B:374:0x0b32, B:376:0x0b67, B:378:0x0b6b, B:379:0x0b76, B:381:0x0bb9, B:383:0x0bc6, B:385:0x0bd5, B:388:0x0bee, B:391:0x0c07, B:392:0x0b44, B:393:0x0ac8, B:395:0x0ad4, B:396:0x0ad8, B:397:0x0c1e, B:398:0x0c36, B:401:0x0c3e, B:403:0x0c43, B:406:0x0c53, B:408:0x0c6d, B:409:0x0c88, B:411:0x0c91, B:412:0x0caf, B:418:0x0c9c, B:419:0x0a43, B:421:0x0a49, B:423:0x0a51, B:424:0x0a58, B:429:0x0a66, B:430:0x0a6d, B:432:0x0a8c, B:433:0x0a93, B:434:0x0a90, B:435:0x0a6a, B:437:0x0a55, B:439:0x05af, B:441:0x05b5, B:444:0x0cc2), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x07f9 A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0508, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:55:0x01c7, B:58:0x01d1, B:60:0x01df, B:63:0x0228, B:64:0x01fe, B:66:0x020e, B:72:0x0233, B:74:0x0266, B:75:0x0290, B:77:0x02ca, B:78:0x02d0, B:82:0x0398, B:83:0x03a4, B:86:0x03b0, B:90:0x03d3, B:91:0x03c2, B:100:0x0457, B:102:0x0463, B:105:0x0476, B:107:0x0487, B:109:0x0493, B:111:0x04f4, B:117:0x04a3, B:119:0x04af, B:122:0x04c4, B:124:0x04d5, B:126:0x04e1, B:128:0x03dd, B:130:0x03e9, B:132:0x03f5, B:137:0x043b, B:138:0x0413, B:141:0x0425, B:143:0x042b, B:145:0x0435, B:150:0x02dc, B:152:0x0312, B:153:0x032d, B:155:0x0333, B:157:0x0341, B:159:0x0355, B:160:0x0349, B:168:0x035c, B:171:0x0364, B:172:0x037d, B:180:0x0521, B:182:0x052f, B:184:0x053a, B:186:0x056c, B:187:0x0542, B:189:0x054d, B:191:0x0553, B:193:0x055f, B:195:0x0567, B:202:0x056f, B:203:0x057b, B:206:0x0583, B:209:0x0595, B:210:0x05a1, B:212:0x05a9, B:213:0x05cf, B:215:0x05f4, B:217:0x0605, B:219:0x060b, B:221:0x0617, B:222:0x0646, B:224:0x064c, B:228:0x065a, B:226:0x065e, B:230:0x0661, B:231:0x0664, B:232:0x0672, B:234:0x0678, B:236:0x0688, B:237:0x068f, B:239:0x069b, B:241:0x06a2, B:244:0x06a5, B:246:0x06e5, B:247:0x06f8, B:249:0x06fe, B:252:0x0719, B:254:0x0734, B:256:0x074b, B:258:0x0750, B:260:0x0754, B:262:0x0758, B:264:0x0762, B:265:0x076f, B:267:0x0773, B:269:0x0779, B:270:0x0786, B:271:0x0794, B:274:0x09d1, B:278:0x079f, B:346:0x07ba, B:282:0x07dd, B:284:0x07f9, B:285:0x0801, B:287:0x0807, B:291:0x0819, B:294:0x082f, B:296:0x0844, B:297:0x0867, B:299:0x0873, B:301:0x0888, B:302:0x08c9, B:307:0x08e5, B:309:0x08f0, B:311:0x08f4, B:313:0x08f8, B:315:0x08fc, B:316:0x0908, B:318:0x0913, B:320:0x0919, B:322:0x0933, B:323:0x0938, B:324:0x09ce, B:326:0x094f, B:328:0x0955, B:331:0x097e, B:333:0x09a2, B:334:0x09a9, B:338:0x09bf, B:339:0x0965, B:350:0x07c2, B:352:0x09dc, B:354:0x09eb, B:355:0x09f1, B:356:0x09f9, B:358:0x09ff, B:361:0x0a1a, B:363:0x0a2b, B:364:0x0a9b, B:366:0x0aa1, B:368:0x0ab9, B:371:0x0ac0, B:372:0x0aef, B:374:0x0b32, B:376:0x0b67, B:378:0x0b6b, B:379:0x0b76, B:381:0x0bb9, B:383:0x0bc6, B:385:0x0bd5, B:388:0x0bee, B:391:0x0c07, B:392:0x0b44, B:393:0x0ac8, B:395:0x0ad4, B:396:0x0ad8, B:397:0x0c1e, B:398:0x0c36, B:401:0x0c3e, B:403:0x0c43, B:406:0x0c53, B:408:0x0c6d, B:409:0x0c88, B:411:0x0c91, B:412:0x0caf, B:418:0x0c9c, B:419:0x0a43, B:421:0x0a49, B:423:0x0a51, B:424:0x0a58, B:429:0x0a66, B:430:0x0a6d, B:432:0x0a8c, B:433:0x0a93, B:434:0x0a90, B:435:0x0a6a, B:437:0x0a55, B:439:0x05af, B:441:0x05b5, B:444:0x0cc2), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0844 A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0508, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:55:0x01c7, B:58:0x01d1, B:60:0x01df, B:63:0x0228, B:64:0x01fe, B:66:0x020e, B:72:0x0233, B:74:0x0266, B:75:0x0290, B:77:0x02ca, B:78:0x02d0, B:82:0x0398, B:83:0x03a4, B:86:0x03b0, B:90:0x03d3, B:91:0x03c2, B:100:0x0457, B:102:0x0463, B:105:0x0476, B:107:0x0487, B:109:0x0493, B:111:0x04f4, B:117:0x04a3, B:119:0x04af, B:122:0x04c4, B:124:0x04d5, B:126:0x04e1, B:128:0x03dd, B:130:0x03e9, B:132:0x03f5, B:137:0x043b, B:138:0x0413, B:141:0x0425, B:143:0x042b, B:145:0x0435, B:150:0x02dc, B:152:0x0312, B:153:0x032d, B:155:0x0333, B:157:0x0341, B:159:0x0355, B:160:0x0349, B:168:0x035c, B:171:0x0364, B:172:0x037d, B:180:0x0521, B:182:0x052f, B:184:0x053a, B:186:0x056c, B:187:0x0542, B:189:0x054d, B:191:0x0553, B:193:0x055f, B:195:0x0567, B:202:0x056f, B:203:0x057b, B:206:0x0583, B:209:0x0595, B:210:0x05a1, B:212:0x05a9, B:213:0x05cf, B:215:0x05f4, B:217:0x0605, B:219:0x060b, B:221:0x0617, B:222:0x0646, B:224:0x064c, B:228:0x065a, B:226:0x065e, B:230:0x0661, B:231:0x0664, B:232:0x0672, B:234:0x0678, B:236:0x0688, B:237:0x068f, B:239:0x069b, B:241:0x06a2, B:244:0x06a5, B:246:0x06e5, B:247:0x06f8, B:249:0x06fe, B:252:0x0719, B:254:0x0734, B:256:0x074b, B:258:0x0750, B:260:0x0754, B:262:0x0758, B:264:0x0762, B:265:0x076f, B:267:0x0773, B:269:0x0779, B:270:0x0786, B:271:0x0794, B:274:0x09d1, B:278:0x079f, B:346:0x07ba, B:282:0x07dd, B:284:0x07f9, B:285:0x0801, B:287:0x0807, B:291:0x0819, B:294:0x082f, B:296:0x0844, B:297:0x0867, B:299:0x0873, B:301:0x0888, B:302:0x08c9, B:307:0x08e5, B:309:0x08f0, B:311:0x08f4, B:313:0x08f8, B:315:0x08fc, B:316:0x0908, B:318:0x0913, B:320:0x0919, B:322:0x0933, B:323:0x0938, B:324:0x09ce, B:326:0x094f, B:328:0x0955, B:331:0x097e, B:333:0x09a2, B:334:0x09a9, B:338:0x09bf, B:339:0x0965, B:350:0x07c2, B:352:0x09dc, B:354:0x09eb, B:355:0x09f1, B:356:0x09f9, B:358:0x09ff, B:361:0x0a1a, B:363:0x0a2b, B:364:0x0a9b, B:366:0x0aa1, B:368:0x0ab9, B:371:0x0ac0, B:372:0x0aef, B:374:0x0b32, B:376:0x0b67, B:378:0x0b6b, B:379:0x0b76, B:381:0x0bb9, B:383:0x0bc6, B:385:0x0bd5, B:388:0x0bee, B:391:0x0c07, B:392:0x0b44, B:393:0x0ac8, B:395:0x0ad4, B:396:0x0ad8, B:397:0x0c1e, B:398:0x0c36, B:401:0x0c3e, B:403:0x0c43, B:406:0x0c53, B:408:0x0c6d, B:409:0x0c88, B:411:0x0c91, B:412:0x0caf, B:418:0x0c9c, B:419:0x0a43, B:421:0x0a49, B:423:0x0a51, B:424:0x0a58, B:429:0x0a66, B:430:0x0a6d, B:432:0x0a8c, B:433:0x0a93, B:434:0x0a90, B:435:0x0a6a, B:437:0x0a55, B:439:0x05af, B:441:0x05b5, B:444:0x0cc2), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0867 A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0508, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:55:0x01c7, B:58:0x01d1, B:60:0x01df, B:63:0x0228, B:64:0x01fe, B:66:0x020e, B:72:0x0233, B:74:0x0266, B:75:0x0290, B:77:0x02ca, B:78:0x02d0, B:82:0x0398, B:83:0x03a4, B:86:0x03b0, B:90:0x03d3, B:91:0x03c2, B:100:0x0457, B:102:0x0463, B:105:0x0476, B:107:0x0487, B:109:0x0493, B:111:0x04f4, B:117:0x04a3, B:119:0x04af, B:122:0x04c4, B:124:0x04d5, B:126:0x04e1, B:128:0x03dd, B:130:0x03e9, B:132:0x03f5, B:137:0x043b, B:138:0x0413, B:141:0x0425, B:143:0x042b, B:145:0x0435, B:150:0x02dc, B:152:0x0312, B:153:0x032d, B:155:0x0333, B:157:0x0341, B:159:0x0355, B:160:0x0349, B:168:0x035c, B:171:0x0364, B:172:0x037d, B:180:0x0521, B:182:0x052f, B:184:0x053a, B:186:0x056c, B:187:0x0542, B:189:0x054d, B:191:0x0553, B:193:0x055f, B:195:0x0567, B:202:0x056f, B:203:0x057b, B:206:0x0583, B:209:0x0595, B:210:0x05a1, B:212:0x05a9, B:213:0x05cf, B:215:0x05f4, B:217:0x0605, B:219:0x060b, B:221:0x0617, B:222:0x0646, B:224:0x064c, B:228:0x065a, B:226:0x065e, B:230:0x0661, B:231:0x0664, B:232:0x0672, B:234:0x0678, B:236:0x0688, B:237:0x068f, B:239:0x069b, B:241:0x06a2, B:244:0x06a5, B:246:0x06e5, B:247:0x06f8, B:249:0x06fe, B:252:0x0719, B:254:0x0734, B:256:0x074b, B:258:0x0750, B:260:0x0754, B:262:0x0758, B:264:0x0762, B:265:0x076f, B:267:0x0773, B:269:0x0779, B:270:0x0786, B:271:0x0794, B:274:0x09d1, B:278:0x079f, B:346:0x07ba, B:282:0x07dd, B:284:0x07f9, B:285:0x0801, B:287:0x0807, B:291:0x0819, B:294:0x082f, B:296:0x0844, B:297:0x0867, B:299:0x0873, B:301:0x0888, B:302:0x08c9, B:307:0x08e5, B:309:0x08f0, B:311:0x08f4, B:313:0x08f8, B:315:0x08fc, B:316:0x0908, B:318:0x0913, B:320:0x0919, B:322:0x0933, B:323:0x0938, B:324:0x09ce, B:326:0x094f, B:328:0x0955, B:331:0x097e, B:333:0x09a2, B:334:0x09a9, B:338:0x09bf, B:339:0x0965, B:350:0x07c2, B:352:0x09dc, B:354:0x09eb, B:355:0x09f1, B:356:0x09f9, B:358:0x09ff, B:361:0x0a1a, B:363:0x0a2b, B:364:0x0a9b, B:366:0x0aa1, B:368:0x0ab9, B:371:0x0ac0, B:372:0x0aef, B:374:0x0b32, B:376:0x0b67, B:378:0x0b6b, B:379:0x0b76, B:381:0x0bb9, B:383:0x0bc6, B:385:0x0bd5, B:388:0x0bee, B:391:0x0c07, B:392:0x0b44, B:393:0x0ac8, B:395:0x0ad4, B:396:0x0ad8, B:397:0x0c1e, B:398:0x0c36, B:401:0x0c3e, B:403:0x0c43, B:406:0x0c53, B:408:0x0c6d, B:409:0x0c88, B:411:0x0c91, B:412:0x0caf, B:418:0x0c9c, B:419:0x0a43, B:421:0x0a49, B:423:0x0a51, B:424:0x0a58, B:429:0x0a66, B:430:0x0a6d, B:432:0x0a8c, B:433:0x0a93, B:434:0x0a90, B:435:0x0a6a, B:437:0x0a55, B:439:0x05af, B:441:0x05b5, B:444:0x0cc2), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x08e5 A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0508, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:55:0x01c7, B:58:0x01d1, B:60:0x01df, B:63:0x0228, B:64:0x01fe, B:66:0x020e, B:72:0x0233, B:74:0x0266, B:75:0x0290, B:77:0x02ca, B:78:0x02d0, B:82:0x0398, B:83:0x03a4, B:86:0x03b0, B:90:0x03d3, B:91:0x03c2, B:100:0x0457, B:102:0x0463, B:105:0x0476, B:107:0x0487, B:109:0x0493, B:111:0x04f4, B:117:0x04a3, B:119:0x04af, B:122:0x04c4, B:124:0x04d5, B:126:0x04e1, B:128:0x03dd, B:130:0x03e9, B:132:0x03f5, B:137:0x043b, B:138:0x0413, B:141:0x0425, B:143:0x042b, B:145:0x0435, B:150:0x02dc, B:152:0x0312, B:153:0x032d, B:155:0x0333, B:157:0x0341, B:159:0x0355, B:160:0x0349, B:168:0x035c, B:171:0x0364, B:172:0x037d, B:180:0x0521, B:182:0x052f, B:184:0x053a, B:186:0x056c, B:187:0x0542, B:189:0x054d, B:191:0x0553, B:193:0x055f, B:195:0x0567, B:202:0x056f, B:203:0x057b, B:206:0x0583, B:209:0x0595, B:210:0x05a1, B:212:0x05a9, B:213:0x05cf, B:215:0x05f4, B:217:0x0605, B:219:0x060b, B:221:0x0617, B:222:0x0646, B:224:0x064c, B:228:0x065a, B:226:0x065e, B:230:0x0661, B:231:0x0664, B:232:0x0672, B:234:0x0678, B:236:0x0688, B:237:0x068f, B:239:0x069b, B:241:0x06a2, B:244:0x06a5, B:246:0x06e5, B:247:0x06f8, B:249:0x06fe, B:252:0x0719, B:254:0x0734, B:256:0x074b, B:258:0x0750, B:260:0x0754, B:262:0x0758, B:264:0x0762, B:265:0x076f, B:267:0x0773, B:269:0x0779, B:270:0x0786, B:271:0x0794, B:274:0x09d1, B:278:0x079f, B:346:0x07ba, B:282:0x07dd, B:284:0x07f9, B:285:0x0801, B:287:0x0807, B:291:0x0819, B:294:0x082f, B:296:0x0844, B:297:0x0867, B:299:0x0873, B:301:0x0888, B:302:0x08c9, B:307:0x08e5, B:309:0x08f0, B:311:0x08f4, B:313:0x08f8, B:315:0x08fc, B:316:0x0908, B:318:0x0913, B:320:0x0919, B:322:0x0933, B:323:0x0938, B:324:0x09ce, B:326:0x094f, B:328:0x0955, B:331:0x097e, B:333:0x09a2, B:334:0x09a9, B:338:0x09bf, B:339:0x0965, B:350:0x07c2, B:352:0x09dc, B:354:0x09eb, B:355:0x09f1, B:356:0x09f9, B:358:0x09ff, B:361:0x0a1a, B:363:0x0a2b, B:364:0x0a9b, B:366:0x0aa1, B:368:0x0ab9, B:371:0x0ac0, B:372:0x0aef, B:374:0x0b32, B:376:0x0b67, B:378:0x0b6b, B:379:0x0b76, B:381:0x0bb9, B:383:0x0bc6, B:385:0x0bd5, B:388:0x0bee, B:391:0x0c07, B:392:0x0b44, B:393:0x0ac8, B:395:0x0ad4, B:396:0x0ad8, B:397:0x0c1e, B:398:0x0c36, B:401:0x0c3e, B:403:0x0c43, B:406:0x0c53, B:408:0x0c6d, B:409:0x0c88, B:411:0x0c91, B:412:0x0caf, B:418:0x0c9c, B:419:0x0a43, B:421:0x0a49, B:423:0x0a51, B:424:0x0a58, B:429:0x0a66, B:430:0x0a6d, B:432:0x0a8c, B:433:0x0a93, B:434:0x0a90, B:435:0x0a6a, B:437:0x0a55, B:439:0x05af, B:441:0x05b5, B:444:0x0cc2), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0913 A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0508, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:55:0x01c7, B:58:0x01d1, B:60:0x01df, B:63:0x0228, B:64:0x01fe, B:66:0x020e, B:72:0x0233, B:74:0x0266, B:75:0x0290, B:77:0x02ca, B:78:0x02d0, B:82:0x0398, B:83:0x03a4, B:86:0x03b0, B:90:0x03d3, B:91:0x03c2, B:100:0x0457, B:102:0x0463, B:105:0x0476, B:107:0x0487, B:109:0x0493, B:111:0x04f4, B:117:0x04a3, B:119:0x04af, B:122:0x04c4, B:124:0x04d5, B:126:0x04e1, B:128:0x03dd, B:130:0x03e9, B:132:0x03f5, B:137:0x043b, B:138:0x0413, B:141:0x0425, B:143:0x042b, B:145:0x0435, B:150:0x02dc, B:152:0x0312, B:153:0x032d, B:155:0x0333, B:157:0x0341, B:159:0x0355, B:160:0x0349, B:168:0x035c, B:171:0x0364, B:172:0x037d, B:180:0x0521, B:182:0x052f, B:184:0x053a, B:186:0x056c, B:187:0x0542, B:189:0x054d, B:191:0x0553, B:193:0x055f, B:195:0x0567, B:202:0x056f, B:203:0x057b, B:206:0x0583, B:209:0x0595, B:210:0x05a1, B:212:0x05a9, B:213:0x05cf, B:215:0x05f4, B:217:0x0605, B:219:0x060b, B:221:0x0617, B:222:0x0646, B:224:0x064c, B:228:0x065a, B:226:0x065e, B:230:0x0661, B:231:0x0664, B:232:0x0672, B:234:0x0678, B:236:0x0688, B:237:0x068f, B:239:0x069b, B:241:0x06a2, B:244:0x06a5, B:246:0x06e5, B:247:0x06f8, B:249:0x06fe, B:252:0x0719, B:254:0x0734, B:256:0x074b, B:258:0x0750, B:260:0x0754, B:262:0x0758, B:264:0x0762, B:265:0x076f, B:267:0x0773, B:269:0x0779, B:270:0x0786, B:271:0x0794, B:274:0x09d1, B:278:0x079f, B:346:0x07ba, B:282:0x07dd, B:284:0x07f9, B:285:0x0801, B:287:0x0807, B:291:0x0819, B:294:0x082f, B:296:0x0844, B:297:0x0867, B:299:0x0873, B:301:0x0888, B:302:0x08c9, B:307:0x08e5, B:309:0x08f0, B:311:0x08f4, B:313:0x08f8, B:315:0x08fc, B:316:0x0908, B:318:0x0913, B:320:0x0919, B:322:0x0933, B:323:0x0938, B:324:0x09ce, B:326:0x094f, B:328:0x0955, B:331:0x097e, B:333:0x09a2, B:334:0x09a9, B:338:0x09bf, B:339:0x0965, B:350:0x07c2, B:352:0x09dc, B:354:0x09eb, B:355:0x09f1, B:356:0x09f9, B:358:0x09ff, B:361:0x0a1a, B:363:0x0a2b, B:364:0x0a9b, B:366:0x0aa1, B:368:0x0ab9, B:371:0x0ac0, B:372:0x0aef, B:374:0x0b32, B:376:0x0b67, B:378:0x0b6b, B:379:0x0b76, B:381:0x0bb9, B:383:0x0bc6, B:385:0x0bd5, B:388:0x0bee, B:391:0x0c07, B:392:0x0b44, B:393:0x0ac8, B:395:0x0ad4, B:396:0x0ad8, B:397:0x0c1e, B:398:0x0c36, B:401:0x0c3e, B:403:0x0c43, B:406:0x0c53, B:408:0x0c6d, B:409:0x0c88, B:411:0x0c91, B:412:0x0caf, B:418:0x0c9c, B:419:0x0a43, B:421:0x0a49, B:423:0x0a51, B:424:0x0a58, B:429:0x0a66, B:430:0x0a6d, B:432:0x0a8c, B:433:0x0a93, B:434:0x0a90, B:435:0x0a6a, B:437:0x0a55, B:439:0x05af, B:441:0x05b5, B:444:0x0cc2), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:340:0x08e1  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0b32 A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0508, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:55:0x01c7, B:58:0x01d1, B:60:0x01df, B:63:0x0228, B:64:0x01fe, B:66:0x020e, B:72:0x0233, B:74:0x0266, B:75:0x0290, B:77:0x02ca, B:78:0x02d0, B:82:0x0398, B:83:0x03a4, B:86:0x03b0, B:90:0x03d3, B:91:0x03c2, B:100:0x0457, B:102:0x0463, B:105:0x0476, B:107:0x0487, B:109:0x0493, B:111:0x04f4, B:117:0x04a3, B:119:0x04af, B:122:0x04c4, B:124:0x04d5, B:126:0x04e1, B:128:0x03dd, B:130:0x03e9, B:132:0x03f5, B:137:0x043b, B:138:0x0413, B:141:0x0425, B:143:0x042b, B:145:0x0435, B:150:0x02dc, B:152:0x0312, B:153:0x032d, B:155:0x0333, B:157:0x0341, B:159:0x0355, B:160:0x0349, B:168:0x035c, B:171:0x0364, B:172:0x037d, B:180:0x0521, B:182:0x052f, B:184:0x053a, B:186:0x056c, B:187:0x0542, B:189:0x054d, B:191:0x0553, B:193:0x055f, B:195:0x0567, B:202:0x056f, B:203:0x057b, B:206:0x0583, B:209:0x0595, B:210:0x05a1, B:212:0x05a9, B:213:0x05cf, B:215:0x05f4, B:217:0x0605, B:219:0x060b, B:221:0x0617, B:222:0x0646, B:224:0x064c, B:228:0x065a, B:226:0x065e, B:230:0x0661, B:231:0x0664, B:232:0x0672, B:234:0x0678, B:236:0x0688, B:237:0x068f, B:239:0x069b, B:241:0x06a2, B:244:0x06a5, B:246:0x06e5, B:247:0x06f8, B:249:0x06fe, B:252:0x0719, B:254:0x0734, B:256:0x074b, B:258:0x0750, B:260:0x0754, B:262:0x0758, B:264:0x0762, B:265:0x076f, B:267:0x0773, B:269:0x0779, B:270:0x0786, B:271:0x0794, B:274:0x09d1, B:278:0x079f, B:346:0x07ba, B:282:0x07dd, B:284:0x07f9, B:285:0x0801, B:287:0x0807, B:291:0x0819, B:294:0x082f, B:296:0x0844, B:297:0x0867, B:299:0x0873, B:301:0x0888, B:302:0x08c9, B:307:0x08e5, B:309:0x08f0, B:311:0x08f4, B:313:0x08f8, B:315:0x08fc, B:316:0x0908, B:318:0x0913, B:320:0x0919, B:322:0x0933, B:323:0x0938, B:324:0x09ce, B:326:0x094f, B:328:0x0955, B:331:0x097e, B:333:0x09a2, B:334:0x09a9, B:338:0x09bf, B:339:0x0965, B:350:0x07c2, B:352:0x09dc, B:354:0x09eb, B:355:0x09f1, B:356:0x09f9, B:358:0x09ff, B:361:0x0a1a, B:363:0x0a2b, B:364:0x0a9b, B:366:0x0aa1, B:368:0x0ab9, B:371:0x0ac0, B:372:0x0aef, B:374:0x0b32, B:376:0x0b67, B:378:0x0b6b, B:379:0x0b76, B:381:0x0bb9, B:383:0x0bc6, B:385:0x0bd5, B:388:0x0bee, B:391:0x0c07, B:392:0x0b44, B:393:0x0ac8, B:395:0x0ad4, B:396:0x0ad8, B:397:0x0c1e, B:398:0x0c36, B:401:0x0c3e, B:403:0x0c43, B:406:0x0c53, B:408:0x0c6d, B:409:0x0c88, B:411:0x0c91, B:412:0x0caf, B:418:0x0c9c, B:419:0x0a43, B:421:0x0a49, B:423:0x0a51, B:424:0x0a58, B:429:0x0a66, B:430:0x0a6d, B:432:0x0a8c, B:433:0x0a93, B:434:0x0a90, B:435:0x0a6a, B:437:0x0a55, B:439:0x05af, B:441:0x05b5, B:444:0x0cc2), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0bb9 A[Catch: all -> 0x00ef, TRY_LEAVE, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0508, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:55:0x01c7, B:58:0x01d1, B:60:0x01df, B:63:0x0228, B:64:0x01fe, B:66:0x020e, B:72:0x0233, B:74:0x0266, B:75:0x0290, B:77:0x02ca, B:78:0x02d0, B:82:0x0398, B:83:0x03a4, B:86:0x03b0, B:90:0x03d3, B:91:0x03c2, B:100:0x0457, B:102:0x0463, B:105:0x0476, B:107:0x0487, B:109:0x0493, B:111:0x04f4, B:117:0x04a3, B:119:0x04af, B:122:0x04c4, B:124:0x04d5, B:126:0x04e1, B:128:0x03dd, B:130:0x03e9, B:132:0x03f5, B:137:0x043b, B:138:0x0413, B:141:0x0425, B:143:0x042b, B:145:0x0435, B:150:0x02dc, B:152:0x0312, B:153:0x032d, B:155:0x0333, B:157:0x0341, B:159:0x0355, B:160:0x0349, B:168:0x035c, B:171:0x0364, B:172:0x037d, B:180:0x0521, B:182:0x052f, B:184:0x053a, B:186:0x056c, B:187:0x0542, B:189:0x054d, B:191:0x0553, B:193:0x055f, B:195:0x0567, B:202:0x056f, B:203:0x057b, B:206:0x0583, B:209:0x0595, B:210:0x05a1, B:212:0x05a9, B:213:0x05cf, B:215:0x05f4, B:217:0x0605, B:219:0x060b, B:221:0x0617, B:222:0x0646, B:224:0x064c, B:228:0x065a, B:226:0x065e, B:230:0x0661, B:231:0x0664, B:232:0x0672, B:234:0x0678, B:236:0x0688, B:237:0x068f, B:239:0x069b, B:241:0x06a2, B:244:0x06a5, B:246:0x06e5, B:247:0x06f8, B:249:0x06fe, B:252:0x0719, B:254:0x0734, B:256:0x074b, B:258:0x0750, B:260:0x0754, B:262:0x0758, B:264:0x0762, B:265:0x076f, B:267:0x0773, B:269:0x0779, B:270:0x0786, B:271:0x0794, B:274:0x09d1, B:278:0x079f, B:346:0x07ba, B:282:0x07dd, B:284:0x07f9, B:285:0x0801, B:287:0x0807, B:291:0x0819, B:294:0x082f, B:296:0x0844, B:297:0x0867, B:299:0x0873, B:301:0x0888, B:302:0x08c9, B:307:0x08e5, B:309:0x08f0, B:311:0x08f4, B:313:0x08f8, B:315:0x08fc, B:316:0x0908, B:318:0x0913, B:320:0x0919, B:322:0x0933, B:323:0x0938, B:324:0x09ce, B:326:0x094f, B:328:0x0955, B:331:0x097e, B:333:0x09a2, B:334:0x09a9, B:338:0x09bf, B:339:0x0965, B:350:0x07c2, B:352:0x09dc, B:354:0x09eb, B:355:0x09f1, B:356:0x09f9, B:358:0x09ff, B:361:0x0a1a, B:363:0x0a2b, B:364:0x0a9b, B:366:0x0aa1, B:368:0x0ab9, B:371:0x0ac0, B:372:0x0aef, B:374:0x0b32, B:376:0x0b67, B:378:0x0b6b, B:379:0x0b76, B:381:0x0bb9, B:383:0x0bc6, B:385:0x0bd5, B:388:0x0bee, B:391:0x0c07, B:392:0x0b44, B:393:0x0ac8, B:395:0x0ad4, B:396:0x0ad8, B:397:0x0c1e, B:398:0x0c36, B:401:0x0c3e, B:403:0x0c43, B:406:0x0c53, B:408:0x0c6d, B:409:0x0c88, B:411:0x0c91, B:412:0x0caf, B:418:0x0c9c, B:419:0x0a43, B:421:0x0a49, B:423:0x0a51, B:424:0x0a58, B:429:0x0a66, B:430:0x0a6d, B:432:0x0a8c, B:433:0x0a93, B:434:0x0a90, B:435:0x0a6a, B:437:0x0a55, B:439:0x05af, B:441:0x05b5, B:444:0x0cc2), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0bd5 A[Catch: all -> 0x00ef, SQLiteException -> 0x0bed, TRY_LEAVE, TryCatch #3 {SQLiteException -> 0x0bed, blocks: (B:383:0x0bc6, B:385:0x0bd5), top: B:382:0x0bc6, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0398 A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0508, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:55:0x01c7, B:58:0x01d1, B:60:0x01df, B:63:0x0228, B:64:0x01fe, B:66:0x020e, B:72:0x0233, B:74:0x0266, B:75:0x0290, B:77:0x02ca, B:78:0x02d0, B:82:0x0398, B:83:0x03a4, B:86:0x03b0, B:90:0x03d3, B:91:0x03c2, B:100:0x0457, B:102:0x0463, B:105:0x0476, B:107:0x0487, B:109:0x0493, B:111:0x04f4, B:117:0x04a3, B:119:0x04af, B:122:0x04c4, B:124:0x04d5, B:126:0x04e1, B:128:0x03dd, B:130:0x03e9, B:132:0x03f5, B:137:0x043b, B:138:0x0413, B:141:0x0425, B:143:0x042b, B:145:0x0435, B:150:0x02dc, B:152:0x0312, B:153:0x032d, B:155:0x0333, B:157:0x0341, B:159:0x0355, B:160:0x0349, B:168:0x035c, B:171:0x0364, B:172:0x037d, B:180:0x0521, B:182:0x052f, B:184:0x053a, B:186:0x056c, B:187:0x0542, B:189:0x054d, B:191:0x0553, B:193:0x055f, B:195:0x0567, B:202:0x056f, B:203:0x057b, B:206:0x0583, B:209:0x0595, B:210:0x05a1, B:212:0x05a9, B:213:0x05cf, B:215:0x05f4, B:217:0x0605, B:219:0x060b, B:221:0x0617, B:222:0x0646, B:224:0x064c, B:228:0x065a, B:226:0x065e, B:230:0x0661, B:231:0x0664, B:232:0x0672, B:234:0x0678, B:236:0x0688, B:237:0x068f, B:239:0x069b, B:241:0x06a2, B:244:0x06a5, B:246:0x06e5, B:247:0x06f8, B:249:0x06fe, B:252:0x0719, B:254:0x0734, B:256:0x074b, B:258:0x0750, B:260:0x0754, B:262:0x0758, B:264:0x0762, B:265:0x076f, B:267:0x0773, B:269:0x0779, B:270:0x0786, B:271:0x0794, B:274:0x09d1, B:278:0x079f, B:346:0x07ba, B:282:0x07dd, B:284:0x07f9, B:285:0x0801, B:287:0x0807, B:291:0x0819, B:294:0x082f, B:296:0x0844, B:297:0x0867, B:299:0x0873, B:301:0x0888, B:302:0x08c9, B:307:0x08e5, B:309:0x08f0, B:311:0x08f4, B:313:0x08f8, B:315:0x08fc, B:316:0x0908, B:318:0x0913, B:320:0x0919, B:322:0x0933, B:323:0x0938, B:324:0x09ce, B:326:0x094f, B:328:0x0955, B:331:0x097e, B:333:0x09a2, B:334:0x09a9, B:338:0x09bf, B:339:0x0965, B:350:0x07c2, B:352:0x09dc, B:354:0x09eb, B:355:0x09f1, B:356:0x09f9, B:358:0x09ff, B:361:0x0a1a, B:363:0x0a2b, B:364:0x0a9b, B:366:0x0aa1, B:368:0x0ab9, B:371:0x0ac0, B:372:0x0aef, B:374:0x0b32, B:376:0x0b67, B:378:0x0b6b, B:379:0x0b76, B:381:0x0bb9, B:383:0x0bc6, B:385:0x0bd5, B:388:0x0bee, B:391:0x0c07, B:392:0x0b44, B:393:0x0ac8, B:395:0x0ad4, B:396:0x0ad8, B:397:0x0c1e, B:398:0x0c36, B:401:0x0c3e, B:403:0x0c43, B:406:0x0c53, B:408:0x0c6d, B:409:0x0c88, B:411:0x0c91, B:412:0x0caf, B:418:0x0c9c, B:419:0x0a43, B:421:0x0a49, B:423:0x0a51, B:424:0x0a58, B:429:0x0a66, B:430:0x0a6d, B:432:0x0a8c, B:433:0x0a93, B:434:0x0a90, B:435:0x0a6a, B:437:0x0a55, B:439:0x05af, B:441:0x05b5, B:444:0x0cc2), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean zzah(String str, long j) {
        int i;
        long j2;
        com.google.android.gms.internal.measurement.zzgc zzgcVar;
        zzak zzakVar;
        com.google.android.gms.internal.measurement.zzgd zzgdVar;
        long currentTimeMillis;
        long zzk;
        ContentValues contentValues;
        Long l;
        long j3;
        long parseLong;
        long j4;
        int i2;
        Long l2;
        com.google.android.gms.internal.measurement.zzgc zzgcVar2;
        int i3;
        Long l3;
        zzle zzleVar;
        long zzr;
        int i4;
        String str2;
        boolean z;
        Long l4;
        int i5;
        String str3;
        int i6;
        int i7;
        int i8;
        boolean z2;
        String str4;
        int i9;
        String str5 = "_ai";
        Long l5 = 1L;
        zzak zzakVar2 = this.zze;
        zzal(zzakVar2);
        zzakVar2.zzw();
        try {
            zzle zzleVar2 = new zzle(this, null);
            zzak zzakVar3 = this.zze;
            zzal(zzakVar3);
            zzakVar3.zzU(null, j, this.zzA, zzleVar2);
            List list = zzleVar2.zzc;
            if (list != null && !list.isEmpty()) {
                com.google.android.gms.internal.measurement.zzgc zzgcVar3 = (com.google.android.gms.internal.measurement.zzgc) zzleVar2.zza.zzbB();
                zzgcVar3.zzr();
                com.google.android.gms.internal.measurement.zzfs zzfsVar = null;
                com.google.android.gms.internal.measurement.zzfs zzfsVar2 = null;
                int i10 = -1;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = -1;
                while (true) {
                    i = i12;
                    if (i11 >= zzleVar2.zzc.size()) {
                        break;
                    }
                    com.google.android.gms.internal.measurement.zzfs zzfsVar3 = (com.google.android.gms.internal.measurement.zzfs) ((com.google.android.gms.internal.measurement.zzft) zzleVar2.zzc.get(i11)).zzbB();
                    zzfu zzfuVar = this.zzc;
                    zzal(zzfuVar);
                    int i15 = i13;
                    com.google.android.gms.internal.measurement.zzfs zzfsVar4 = zzfsVar;
                    if (zzfuVar.zzr(zzleVar2.zza.zzy(), zzfsVar3.zzo())) {
                        zzaA().zzk().zzc("Dropping blocked raw event. appId", zzet.zzn(zzleVar2.zza.zzy()), this.zzn.zzj().zzd(zzfsVar3.zzo()));
                        zzfu zzfuVar2 = this.zzc;
                        zzal(zzfuVar2);
                        if (!zzfuVar2.zzp(zzleVar2.zza.zzy())) {
                            zzfu zzfuVar3 = this.zzc;
                            zzal(zzfuVar3);
                            if (!zzfuVar3.zzs(zzleVar2.zza.zzy()) && !"_err".equals(zzfsVar3.zzo())) {
                                zzv().zzO(this.zzF, zzleVar2.zza.zzy(), 11, "_ev", zzfsVar3.zzo(), 0);
                            }
                        }
                        str2 = str5;
                        l4 = l5;
                        i8 = i11;
                        i12 = i;
                        i13 = i15;
                        zzfsVar = zzfsVar4;
                    } else {
                        if (zzfsVar3.zzo().equals(zzhc.zza(str5))) {
                            zzfsVar3.zzi(str5);
                            zzaA().zzj().zza("Renaming ad_impression to _ai");
                            if (Log.isLoggable(zzaA().zzr(), 5)) {
                                int i16 = 0;
                                while (i16 < zzfsVar3.zza()) {
                                    String str6 = str5;
                                    if ("ad_platform".equals(zzfsVar3.zzn(i16).zzg()) && !zzfsVar3.zzn(i16).zzh().isEmpty() && "admob".equalsIgnoreCase(zzfsVar3.zzn(i16).zzh())) {
                                        zzaA().zzl().zza("AdMob ad impression logged from app. Potentially duplicative.");
                                    }
                                    i16++;
                                    str5 = str6;
                                }
                            }
                        }
                        str2 = str5;
                        zzfu zzfuVar4 = this.zzc;
                        zzal(zzfuVar4);
                        boolean zzq = zzfuVar4.zzq(zzleVar2.zza.zzy(), zzfsVar3.zzo());
                        if (zzq) {
                            z = zzq;
                            l4 = l5;
                        } else {
                            zzal(this.zzi);
                            String zzo = zzfsVar3.zzo();
                            Preconditions.checkNotEmpty(zzo);
                            z = zzq;
                            l4 = l5;
                            if (zzo.hashCode() != 95027 || !zzo.equals("_ui")) {
                                str3 = "_et";
                                i6 = i11;
                                i5 = i14;
                                z = false;
                                int i17 = i15;
                                if (z) {
                                    i7 = i17;
                                } else {
                                    ArrayList arrayList = new ArrayList(zzfsVar3.zzp());
                                    int i18 = 0;
                                    int i19 = -1;
                                    int i20 = -1;
                                    while (true) {
                                        i7 = i17;
                                        if (i18 >= arrayList.size()) {
                                            break;
                                        }
                                        if ("value".equals(((com.google.android.gms.internal.measurement.zzfx) arrayList.get(i18)).zzg())) {
                                            i19 = i18;
                                        } else if ("currency".equals(((com.google.android.gms.internal.measurement.zzfx) arrayList.get(i18)).zzg())) {
                                            i20 = i18;
                                        }
                                        i18++;
                                        i17 = i7;
                                    }
                                    if (i19 != -1) {
                                        if (((com.google.android.gms.internal.measurement.zzfx) arrayList.get(i19)).zzw() || ((com.google.android.gms.internal.measurement.zzfx) arrayList.get(i19)).zzu()) {
                                            if (i20 != -1) {
                                                String zzh = ((com.google.android.gms.internal.measurement.zzfx) arrayList.get(i20)).zzh();
                                                if (zzh.length() == 3) {
                                                    int i21 = 0;
                                                    while (i21 < zzh.length()) {
                                                        int codePointAt = zzh.codePointAt(i21);
                                                        if (Character.isLetter(codePointAt)) {
                                                            i21 += Character.charCount(codePointAt);
                                                        }
                                                    }
                                                }
                                            }
                                            zzaA().zzl().zza("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                            zzfsVar3.zzh(i19);
                                            zzab(zzfsVar3, "_c");
                                            zzaa(zzfsVar3, 19, "currency");
                                            break;
                                        }
                                        zzaA().zzl().zza("Value must be specified with a numeric type.");
                                        zzfsVar3.zzh(i19);
                                        zzab(zzfsVar3, "_c");
                                        zzaa(zzfsVar3, 18, "value");
                                    }
                                    if ("_e".equals(zzfsVar3.zzo())) {
                                        zzal(this.zzi);
                                        if (zzlj.zzC((com.google.android.gms.internal.measurement.zzft) zzfsVar3.zzaD(), "_fr") == null) {
                                            if (zzfsVar2 != null && Math.abs(zzfsVar2.zzc() - zzfsVar3.zzc()) <= 1000) {
                                                com.google.android.gms.internal.measurement.zzfs zzfsVar5 = (com.google.android.gms.internal.measurement.zzfs) zzfsVar2.clone();
                                                if (zzaj(zzfsVar3, zzfsVar5)) {
                                                    zzgcVar3.zzS(i10, zzfsVar5);
                                                    i14 = i5;
                                                    zzfsVar = null;
                                                    zzfsVar2 = null;
                                                    i8 = i6;
                                                    zzleVar2.zzc.set(i8, (com.google.android.gms.internal.measurement.zzft) zzfsVar3.zzaD());
                                                    i12 = i + 1;
                                                    zzgcVar3.zzk(zzfsVar3);
                                                    i13 = i7;
                                                }
                                            }
                                            zzfsVar = zzfsVar3;
                                            i14 = i;
                                            i8 = i6;
                                            zzleVar2.zzc.set(i8, (com.google.android.gms.internal.measurement.zzft) zzfsVar3.zzaD());
                                            i12 = i + 1;
                                            zzgcVar3.zzk(zzfsVar3);
                                            i13 = i7;
                                        }
                                        i14 = i5;
                                        zzfsVar = zzfsVar4;
                                        i8 = i6;
                                        zzleVar2.zzc.set(i8, (com.google.android.gms.internal.measurement.zzft) zzfsVar3.zzaD());
                                        i12 = i + 1;
                                        zzgcVar3.zzk(zzfsVar3);
                                        i13 = i7;
                                    } else {
                                        if ("_vs".equals(zzfsVar3.zzo())) {
                                            zzal(this.zzi);
                                            if (zzlj.zzC((com.google.android.gms.internal.measurement.zzft) zzfsVar3.zzaD(), str3) == null) {
                                                if (zzfsVar4 != null && Math.abs(zzfsVar4.zzc() - zzfsVar3.zzc()) <= 1000) {
                                                    com.google.android.gms.internal.measurement.zzfs zzfsVar6 = (com.google.android.gms.internal.measurement.zzfs) zzfsVar4.clone();
                                                    if (zzaj(zzfsVar6, zzfsVar3)) {
                                                        int i22 = i5;
                                                        zzgcVar3.zzS(i22, zzfsVar6);
                                                        i14 = i22;
                                                        zzfsVar = null;
                                                        zzfsVar2 = null;
                                                        i8 = i6;
                                                        zzleVar2.zzc.set(i8, (com.google.android.gms.internal.measurement.zzft) zzfsVar3.zzaD());
                                                        i12 = i + 1;
                                                        zzgcVar3.zzk(zzfsVar3);
                                                        i13 = i7;
                                                    }
                                                }
                                                zzfsVar2 = zzfsVar3;
                                                i14 = i5;
                                                i10 = i;
                                                zzfsVar = zzfsVar4;
                                                i8 = i6;
                                                zzleVar2.zzc.set(i8, (com.google.android.gms.internal.measurement.zzft) zzfsVar3.zzaD());
                                                i12 = i + 1;
                                                zzgcVar3.zzk(zzfsVar3);
                                                i13 = i7;
                                            }
                                        }
                                        i14 = i5;
                                        zzfsVar = zzfsVar4;
                                        i8 = i6;
                                        zzleVar2.zzc.set(i8, (com.google.android.gms.internal.measurement.zzft) zzfsVar3.zzaD());
                                        i12 = i + 1;
                                        zzgcVar3.zzk(zzfsVar3);
                                        i13 = i7;
                                    }
                                }
                                if ("_e".equals(zzfsVar3.zzo())) {
                                }
                            }
                        }
                        int i23 = 0;
                        boolean z3 = false;
                        boolean z4 = false;
                        while (true) {
                            z2 = z3;
                            if (i23 >= zzfsVar3.zza()) {
                                break;
                            }
                            if ("_c".equals(zzfsVar3.zzn(i23).zzg())) {
                                zzfw zzfwVar = (zzfw) zzfsVar3.zzn(i23).zzbB();
                                i9 = i14;
                                zzfwVar.zzi(1L);
                                zzfsVar3.zzk(i23, (com.google.android.gms.internal.measurement.zzfx) zzfwVar.zzaD());
                                z4 = true;
                            } else {
                                i9 = i14;
                                if ("_r".equals(zzfsVar3.zzn(i23).zzg())) {
                                    zzfw zzfwVar2 = (zzfw) zzfsVar3.zzn(i23).zzbB();
                                    zzfwVar2.zzi(1L);
                                    zzfsVar3.zzk(i23, (com.google.android.gms.internal.measurement.zzfx) zzfwVar2.zzaD());
                                    z3 = true;
                                    i23++;
                                    i14 = i9;
                                }
                            }
                            z3 = z2;
                            i23++;
                            i14 = i9;
                        }
                        i5 = i14;
                        if (z4 || !z) {
                            str4 = "_et";
                            i6 = i11;
                        } else {
                            i6 = i11;
                            zzaA().zzj().zzb("Marking event as conversion", this.zzn.zzj().zzd(zzfsVar3.zzo()));
                            zzfw zze = com.google.android.gms.internal.measurement.zzfx.zze();
                            zze.zzj("_c");
                            str4 = "_et";
                            zze.zzi(1L);
                            zzfsVar3.zze(zze);
                        }
                        if (!z2) {
                            zzaA().zzj().zzb("Marking event as real-time", this.zzn.zzj().zzd(zzfsVar3.zzo()));
                            zzfw zze2 = com.google.android.gms.internal.measurement.zzfx.zze();
                            zze2.zzj("_r");
                            zze2.zzi(1L);
                            zzfsVar3.zze(zze2);
                        }
                        zzak zzakVar4 = this.zze;
                        zzal(zzakVar4);
                        str3 = str4;
                        if (zzakVar4.zzl(zza(), zzleVar2.zza.zzy(), false, false, false, false, true).zze > zzg().zze(zzleVar2.zza.zzy(), zzeg.zzo)) {
                            zzab(zzfsVar3, "_r");
                        } else {
                            i15 = 1;
                        }
                        if (zzlp.zzak(zzfsVar3.zzo()) && z) {
                            zzak zzakVar5 = this.zze;
                            zzal(zzakVar5);
                            if (zzakVar5.zzl(zza(), zzleVar2.zza.zzy(), false, false, true, false, false).zzc > zzg().zze(zzleVar2.zza.zzy(), zzeg.zzn)) {
                                zzaA().zzk().zzb("Too many conversions. Not logging as conversion. appId", zzet.zzn(zzleVar2.zza.zzy()));
                                zzfw zzfwVar3 = null;
                                boolean z5 = false;
                                int i24 = -1;
                                for (int i25 = 0; i25 < zzfsVar3.zza(); i25++) {
                                    com.google.android.gms.internal.measurement.zzfx zzn = zzfsVar3.zzn(i25);
                                    if ("_c".equals(zzn.zzg())) {
                                        zzfwVar3 = (zzfw) zzn.zzbB();
                                        i24 = i25;
                                    } else if ("_err".equals(zzn.zzg())) {
                                        z5 = true;
                                    }
                                }
                                if (z5) {
                                    if (zzfwVar3 != null) {
                                        zzfsVar3.zzh(i24);
                                    } else {
                                        zzfwVar3 = null;
                                    }
                                }
                                if (zzfwVar3 != null) {
                                    zzfw zzfwVar4 = (zzfw) zzfwVar3.clone();
                                    zzfwVar4.zzj("_err");
                                    zzfwVar4.zzi(10L);
                                    zzfsVar3.zzk(i24, (com.google.android.gms.internal.measurement.zzfx) zzfwVar4.zzaD());
                                } else {
                                    zzaA().zzd().zzb("Did not find conversion parameter. appId", zzet.zzn(zzleVar2.zza.zzy()));
                                }
                            }
                        }
                        int i172 = i15;
                        if (z) {
                        }
                        if ("_e".equals(zzfsVar3.zzo())) {
                        }
                    }
                    i11 = i8 + 1;
                    str5 = str2;
                    l5 = l4;
                }
                Long l6 = l5;
                int i26 = i13;
                long j5 = 0;
                long j6 = 0;
                int i27 = i;
                int i28 = 0;
                while (i28 < i27) {
                    com.google.android.gms.internal.measurement.zzft zze3 = zzgcVar3.zze(i28);
                    if ("_e".equals(zze3.zzh())) {
                        zzal(this.zzi);
                        if (zzlj.zzC(zze3, "_fr") != null) {
                            zzgcVar3.zzA(i28);
                            i27--;
                            i28--;
                            i28++;
                        }
                    }
                    zzal(this.zzi);
                    com.google.android.gms.internal.measurement.zzfx zzC = zzlj.zzC(zze3, "_et");
                    if (zzC != null) {
                        Long valueOf = zzC.zzw() ? Long.valueOf(zzC.zzd()) : null;
                        if (valueOf != null && valueOf.longValue() > 0) {
                            j6 += valueOf.longValue();
                        }
                    }
                    i28++;
                }
                zzaf(zzgcVar3, j6, false);
                Iterator it = zzgcVar3.zzat().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if ("_s".equals(((com.google.android.gms.internal.measurement.zzft) it.next()).zzh())) {
                        zzak zzakVar6 = this.zze;
                        zzal(zzakVar6);
                        zzakVar6.zzA(zzgcVar3.zzaq(), "_se");
                        break;
                    }
                }
                if (zzlj.zza(zzgcVar3, "_sid") >= 0) {
                    zzaf(zzgcVar3, j6, true);
                } else {
                    int zza = zzlj.zza(zzgcVar3, "_se");
                    if (zza >= 0) {
                        zzgcVar3.zzB(zza);
                        zzaA().zzd().zzb("Session engagement user property is in the bundle without session ID. appId", zzet.zzn(zzleVar2.zza.zzy()));
                    }
                }
                zzlj zzljVar = this.zzi;
                zzal(zzljVar);
                zzljVar.zzt.zzaA().zzj().zza("Checking account type status for ad personalization signals");
                zzfu zzfuVar5 = zzljVar.zzf.zzc;
                zzal(zzfuVar5);
                if (zzfuVar5.zzn(zzgcVar3.zzaq())) {
                    zzak zzakVar7 = zzljVar.zzf.zze;
                    zzal(zzakVar7);
                    zzh zzj = zzakVar7.zzj(zzgcVar3.zzaq());
                    if (zzj != null && zzj.zzam() && zzljVar.zzt.zzg().zze()) {
                        zzljVar.zzt.zzaA().zzc().zza("Turning off ad personalization due to account type");
                        com.google.android.gms.internal.measurement.zzgl zzd = com.google.android.gms.internal.measurement.zzgm.zzd();
                        zzd.zzf("_npa");
                        zzd.zzg(zzljVar.zzt.zzg().zza());
                        zzd.zze(1L);
                        com.google.android.gms.internal.measurement.zzgm zzgmVar = (com.google.android.gms.internal.measurement.zzgm) zzd.zzaD();
                        int i29 = 0;
                        while (true) {
                            if (i29 >= zzgcVar3.zzb()) {
                                zzgcVar3.zzm(zzgmVar);
                                break;
                            }
                            if ("_npa".equals(zzgcVar3.zzap(i29).zzf())) {
                                zzgcVar3.zzan(i29, zzgmVar);
                                break;
                            }
                            i29++;
                        }
                    }
                }
                zzgcVar3.zzai(Long.MAX_VALUE);
                zzgcVar3.zzQ(Long.MIN_VALUE);
                for (int i30 = 0; i30 < zzgcVar3.zza(); i30++) {
                    com.google.android.gms.internal.measurement.zzft zze4 = zzgcVar3.zze(i30);
                    if (zze4.zzd() < zzgcVar3.zzd()) {
                        zzgcVar3.zzai(zze4.zzd());
                    }
                    if (zze4.zzd() > zzgcVar3.zzc()) {
                        zzgcVar3.zzQ(zze4.zzd());
                    }
                }
                zzgcVar3.zzz();
                zzgcVar3.zzo();
                zzaa zzaaVar = this.zzh;
                zzal(zzaaVar);
                zzgcVar3.zzf(zzaaVar.zza(zzgcVar3.zzaq(), zzgcVar3.zzat(), zzgcVar3.zzau(), Long.valueOf(zzgcVar3.zzd()), Long.valueOf(zzgcVar3.zzc())));
                if (zzg().zzw(zzleVar2.zza.zzy())) {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    SecureRandom zzG = zzv().zzG();
                    int i31 = 0;
                    while (i31 < zzgcVar3.zza()) {
                        com.google.android.gms.internal.measurement.zzfs zzfsVar7 = (com.google.android.gms.internal.measurement.zzfs) zzgcVar3.zze(i31).zzbB();
                        if (zzfsVar7.zzo().equals("_ep")) {
                            zzal(this.zzi);
                            String str7 = (String) zzlj.zzD((com.google.android.gms.internal.measurement.zzft) zzfsVar7.zzaD(), "_en");
                            zzaq zzaqVar = (zzaq) hashMap.get(str7);
                            if (zzaqVar == null) {
                                zzak zzakVar8 = this.zze;
                                zzal(zzakVar8);
                                zzaqVar = zzakVar8.zzn(zzleVar2.zza.zzy(), (String) Preconditions.checkNotNull(str7));
                                if (zzaqVar != null) {
                                    hashMap.put(str7, zzaqVar);
                                }
                            }
                            if (zzaqVar == null || zzaqVar.zzi != null) {
                                l = l6;
                            } else {
                                Long l7 = zzaqVar.zzj;
                                if (l7 != null && l7.longValue() > 1) {
                                    zzal(this.zzi);
                                    zzlj.zzA(zzfsVar7, "_sr", zzaqVar.zzj);
                                }
                                Boolean bool = zzaqVar.zzk;
                                if (bool == null || !bool.booleanValue()) {
                                    l = l6;
                                } else {
                                    zzal(this.zzi);
                                    l = l6;
                                    zzlj.zzA(zzfsVar7, "_efs", l);
                                }
                                arrayList2.add((com.google.android.gms.internal.measurement.zzft) zzfsVar7.zzaD());
                            }
                            zzgcVar3.zzS(i31, zzfsVar7);
                            j3 = j5;
                        } else {
                            l = l6;
                            zzfu zzfuVar6 = this.zzc;
                            zzal(zzfuVar6);
                            String zzy = zzleVar2.zza.zzy();
                            String zza2 = zzfuVar6.zza(zzy, "measurement.account.time_zone_offset_minutes");
                            if (TextUtils.isEmpty(zza2)) {
                                j3 = j5;
                            } else {
                                try {
                                    parseLong = Long.parseLong(zza2);
                                    j3 = j5;
                                } catch (NumberFormatException e) {
                                    j3 = j5;
                                    zzfuVar6.zzt.zzaA().zzk().zzc("Unable to parse timezone offset. appId", zzet.zzn(zzy), e);
                                }
                                long zzr2 = zzv().zzr(zzfsVar7.zzc(), parseLong);
                                com.google.android.gms.internal.measurement.zzft zzftVar = (com.google.android.gms.internal.measurement.zzft) zzfsVar7.zzaD();
                                if (!TextUtils.isEmpty("_dbg")) {
                                    for (com.google.android.gms.internal.measurement.zzfx zzfxVar : zzftVar.zzi()) {
                                        j4 = parseLong;
                                        if (!"_dbg".equals(zzfxVar.zzg())) {
                                            parseLong = j4;
                                        } else if (l.equals(Long.valueOf(zzfxVar.zzd()))) {
                                            i2 = 1;
                                            if (i2 > 0) {
                                            }
                                        } else {
                                            zzfu zzfuVar7 = this.zzc;
                                            zzal(zzfuVar7);
                                            i2 = zzfuVar7.zzc(zzleVar2.zza.zzy(), zzfsVar7.zzo());
                                            if (i2 > 0) {
                                                zzaA().zzk().zzc("Sample rate must be positive. event, rate", zzfsVar7.zzo(), Integer.valueOf(i2));
                                                arrayList2.add((com.google.android.gms.internal.measurement.zzft) zzfsVar7.zzaD());
                                                zzgcVar3.zzS(i31, zzfsVar7);
                                            } else {
                                                zzaq zzaqVar2 = (zzaq) hashMap.get(zzfsVar7.zzo());
                                                if (zzaqVar2 == null) {
                                                    zzak zzakVar9 = this.zze;
                                                    zzal(zzakVar9);
                                                    zzaqVar2 = zzakVar9.zzn(zzleVar2.zza.zzy(), zzfsVar7.zzo());
                                                    if (zzaqVar2 == null) {
                                                        l2 = l;
                                                        zzaA().zzk().zzc("Event being bundled has no eventAggregate. appId, eventName", zzleVar2.zza.zzy(), zzfsVar7.zzo());
                                                        zzaqVar2 = new zzaq(zzleVar2.zza.zzy(), zzfsVar7.zzo(), 1L, 1L, 1L, zzfsVar7.zzc(), 0L, null, null, null, null);
                                                        zzal(this.zzi);
                                                        Long l8 = (Long) zzlj.zzD((com.google.android.gms.internal.measurement.zzft) zzfsVar7.zzaD(), "_eid");
                                                        boolean z6 = l8 == null;
                                                        if (i2 != 1) {
                                                            arrayList2.add((com.google.android.gms.internal.measurement.zzft) zzfsVar7.zzaD());
                                                            if (z6 && (zzaqVar2.zzi != null || zzaqVar2.zzj != null || zzaqVar2.zzk != null)) {
                                                                hashMap.put(zzfsVar7.zzo(), zzaqVar2.zza(null, null, null));
                                                            }
                                                            zzgcVar3.zzS(i31, zzfsVar7);
                                                            zzgcVar2 = zzgcVar3;
                                                            i4 = i31;
                                                            zzleVar = zzleVar2;
                                                            l = l2;
                                                        } else {
                                                            if (zzG.nextInt(i2) == 0) {
                                                                zzal(this.zzi);
                                                                boolean z7 = z6;
                                                                Long valueOf2 = Long.valueOf(i2);
                                                                zzlj.zzA(zzfsVar7, "_sr", valueOf2);
                                                                arrayList2.add((com.google.android.gms.internal.measurement.zzft) zzfsVar7.zzaD());
                                                                if (z7) {
                                                                    zzaqVar2 = zzaqVar2.zza(null, valueOf2, null);
                                                                }
                                                                hashMap.put(zzfsVar7.zzo(), zzaqVar2.zzb(zzfsVar7.zzc(), zzr2));
                                                                zzgcVar2 = zzgcVar3;
                                                                i4 = i31;
                                                                zzleVar = zzleVar2;
                                                                l = l2;
                                                            } else {
                                                                boolean z8 = z6;
                                                                Long l9 = zzaqVar2.zzh;
                                                                if (l9 != null) {
                                                                    i3 = i31;
                                                                    l3 = l8;
                                                                    zzleVar = zzleVar2;
                                                                    zzgcVar2 = zzgcVar3;
                                                                    zzr = l9.longValue();
                                                                } else {
                                                                    zzgcVar2 = zzgcVar3;
                                                                    i3 = i31;
                                                                    l3 = l8;
                                                                    zzleVar = zzleVar2;
                                                                    zzr = zzv().zzr(zzfsVar7.zzb(), j4);
                                                                }
                                                                if (zzr != zzr2) {
                                                                    zzal(this.zzi);
                                                                    l = l2;
                                                                    zzlj.zzA(zzfsVar7, "_efs", l);
                                                                    zzal(this.zzi);
                                                                    Long valueOf3 = Long.valueOf(i2);
                                                                    zzlj.zzA(zzfsVar7, "_sr", valueOf3);
                                                                    arrayList2.add((com.google.android.gms.internal.measurement.zzft) zzfsVar7.zzaD());
                                                                    if (z8) {
                                                                        zzaqVar2 = zzaqVar2.zza(null, valueOf3, Boolean.TRUE);
                                                                    }
                                                                    hashMap.put(zzfsVar7.zzo(), zzaqVar2.zzb(zzfsVar7.zzc(), zzr2));
                                                                } else {
                                                                    l = l2;
                                                                    if (z8) {
                                                                        hashMap.put(zzfsVar7.zzo(), zzaqVar2.zza(l3, null, null));
                                                                    }
                                                                }
                                                                i4 = i3;
                                                            }
                                                            zzgcVar2.zzS(i4, zzfsVar7);
                                                        }
                                                        i31 = i4 + 1;
                                                        l6 = l;
                                                        zzgcVar3 = zzgcVar2;
                                                        j5 = j3;
                                                        zzleVar2 = zzleVar;
                                                    }
                                                }
                                                l2 = l;
                                                zzal(this.zzi);
                                                Long l82 = (Long) zzlj.zzD((com.google.android.gms.internal.measurement.zzft) zzfsVar7.zzaD(), "_eid");
                                                if (l82 == null) {
                                                }
                                                if (i2 != 1) {
                                                }
                                                i31 = i4 + 1;
                                                l6 = l;
                                                zzgcVar3 = zzgcVar2;
                                                j5 = j3;
                                                zzleVar2 = zzleVar;
                                            }
                                        }
                                    }
                                }
                                j4 = parseLong;
                                zzfu zzfuVar72 = this.zzc;
                                zzal(zzfuVar72);
                                i2 = zzfuVar72.zzc(zzleVar2.zza.zzy(), zzfsVar7.zzo());
                                if (i2 > 0) {
                                }
                            }
                            parseLong = j3;
                            long zzr22 = zzv().zzr(zzfsVar7.zzc(), parseLong);
                            com.google.android.gms.internal.measurement.zzft zzftVar2 = (com.google.android.gms.internal.measurement.zzft) zzfsVar7.zzaD();
                            if (!TextUtils.isEmpty("_dbg")) {
                            }
                            j4 = parseLong;
                            zzfu zzfuVar722 = this.zzc;
                            zzal(zzfuVar722);
                            i2 = zzfuVar722.zzc(zzleVar2.zza.zzy(), zzfsVar7.zzo());
                            if (i2 > 0) {
                            }
                        }
                        zzgcVar2 = zzgcVar3;
                        i4 = i31;
                        zzleVar = zzleVar2;
                        i31 = i4 + 1;
                        l6 = l;
                        zzgcVar3 = zzgcVar2;
                        j5 = j3;
                        zzleVar2 = zzleVar;
                    }
                    j2 = j5;
                    zzgcVar = zzgcVar3;
                    zzle zzleVar3 = zzleVar2;
                    if (arrayList2.size() < zzgcVar.zza()) {
                        zzgcVar.zzr();
                        zzgcVar.zzg(arrayList2);
                    }
                    for (Map.Entry entry : hashMap.entrySet()) {
                        zzak zzakVar10 = this.zze;
                        zzal(zzakVar10);
                        zzakVar10.zzE((zzaq) entry.getValue());
                    }
                    zzleVar2 = zzleVar3;
                } else {
                    j2 = 0;
                    zzgcVar = zzgcVar3;
                }
                String zzy2 = zzleVar2.zza.zzy();
                zzak zzakVar11 = this.zze;
                zzal(zzakVar11);
                zzh zzj2 = zzakVar11.zzj(zzy2);
                if (zzj2 == null) {
                    zzaA().zzd().zzb("Bundling raw events w/o app info. appId", zzet.zzn(zzleVar2.zza.zzy()));
                } else if (zzgcVar.zza() > 0) {
                    long zzn2 = zzj2.zzn();
                    if (zzn2 != j2) {
                        zzgcVar.zzab(zzn2);
                    } else {
                        zzgcVar.zzv();
                    }
                    long zzp = zzj2.zzp();
                    if (zzp != j2) {
                        zzn2 = zzp;
                    }
                    if (zzn2 != j2) {
                        zzgcVar.zzac(zzn2);
                    } else {
                        zzgcVar.zzw();
                    }
                    zzj2.zzG();
                    zzgcVar.zzI((int) zzj2.zzo());
                    zzj2.zzad(zzgcVar.zzd());
                    zzj2.zzab(zzgcVar.zzc());
                    String zzu = zzj2.zzu();
                    if (zzu != null) {
                        zzgcVar.zzW(zzu);
                    } else {
                        zzgcVar.zzs();
                    }
                    zzak zzakVar12 = this.zze;
                    zzal(zzakVar12);
                    zzakVar12.zzD(zzj2);
                }
                if (zzgcVar.zza() > 0) {
                    this.zzn.zzay();
                    zzfu zzfuVar8 = this.zzc;
                    zzal(zzfuVar8);
                    com.google.android.gms.internal.measurement.zzff zze5 = zzfuVar8.zze(zzleVar2.zza.zzy());
                    try {
                        try {
                            if (zze5 != null && zze5.zzu()) {
                                zzgcVar.zzK(zze5.zzc());
                                zzakVar = this.zze;
                                zzal(zzakVar);
                                zzgdVar = (com.google.android.gms.internal.measurement.zzgd) zzgcVar.zzaD();
                                zzakVar.zzg();
                                zzakVar.zzW();
                                Preconditions.checkNotNull(zzgdVar);
                                Preconditions.checkNotEmpty(zzgdVar.zzy());
                                Preconditions.checkState(zzgdVar.zzbg());
                                zzakVar.zzz();
                                currentTimeMillis = zzakVar.zzt.zzax().currentTimeMillis();
                                zzk = zzgdVar.zzk();
                                zzakVar.zzt.zzf();
                                if (zzk >= currentTimeMillis - zzag.zzA()) {
                                    long zzk2 = zzgdVar.zzk();
                                    zzakVar.zzt.zzf();
                                }
                                zzakVar.zzt.zzaA().zzk().zzd("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzet.zzn(zzgdVar.zzy()), Long.valueOf(currentTimeMillis), Long.valueOf(zzgdVar.zzk()));
                                byte[] zzbx = zzgdVar.zzbx();
                                zzlj zzljVar2 = zzakVar.zzf.zzi;
                                zzal(zzljVar2);
                                byte[] zzz = zzljVar2.zzz(zzbx);
                                zzakVar.zzt.zzaA().zzj().zzb("Saving bundle, size", Integer.valueOf(zzz.length));
                                contentValues = new ContentValues();
                                contentValues.put("app_id", zzgdVar.zzy());
                                contentValues.put("bundle_end_timestamp", Long.valueOf(zzgdVar.zzk()));
                                contentValues.put("data", zzz);
                                contentValues.put("has_realtime", Integer.valueOf(i26));
                                if (zzgdVar.zzbm()) {
                                    contentValues.put("retry_count", Integer.valueOf(zzgdVar.zze()));
                                }
                                if (zzakVar.zzh().insert("queue", null, contentValues) == -1) {
                                    zzakVar.zzt.zzaA().zzd().zzb("Failed to insert bundle (got -1). appId", zzet.zzn(zzgdVar.zzy()));
                                }
                            }
                            if (zzakVar.zzh().insert("queue", null, contentValues) == -1) {
                            }
                        } catch (SQLiteException e2) {
                            zzakVar.zzt.zzaA().zzd().zzc("Error storing bundle. appId", zzet.zzn(zzgdVar.zzy()), e2);
                        }
                        zzlj zzljVar22 = zzakVar.zzf.zzi;
                        zzal(zzljVar22);
                        byte[] zzz2 = zzljVar22.zzz(zzbx);
                        zzakVar.zzt.zzaA().zzj().zzb("Saving bundle, size", Integer.valueOf(zzz2.length));
                        contentValues = new ContentValues();
                        contentValues.put("app_id", zzgdVar.zzy());
                        contentValues.put("bundle_end_timestamp", Long.valueOf(zzgdVar.zzk()));
                        contentValues.put("data", zzz2);
                        contentValues.put("has_realtime", Integer.valueOf(i26));
                        if (zzgdVar.zzbm()) {
                        }
                    } catch (IOException e3) {
                        zzakVar.zzt.zzaA().zzd().zzc("Data loss. Failed to serialize bundle. appId", zzet.zzn(zzgdVar.zzy()), e3);
                    }
                    if (zzleVar2.zza.zzG().isEmpty()) {
                        zzgcVar.zzK(-1L);
                    } else {
                        zzaA().zzk().zzb("Did not find measurement config or missing version info. appId", zzet.zzn(zzleVar2.zza.zzy()));
                    }
                    zzakVar = this.zze;
                    zzal(zzakVar);
                    zzgdVar = (com.google.android.gms.internal.measurement.zzgd) zzgcVar.zzaD();
                    zzakVar.zzg();
                    zzakVar.zzW();
                    Preconditions.checkNotNull(zzgdVar);
                    Preconditions.checkNotEmpty(zzgdVar.zzy());
                    Preconditions.checkState(zzgdVar.zzbg());
                    zzakVar.zzz();
                    currentTimeMillis = zzakVar.zzt.zzax().currentTimeMillis();
                    zzk = zzgdVar.zzk();
                    zzakVar.zzt.zzf();
                    if (zzk >= currentTimeMillis - zzag.zzA()) {
                    }
                    zzakVar.zzt.zzaA().zzk().zzd("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzet.zzn(zzgdVar.zzy()), Long.valueOf(currentTimeMillis), Long.valueOf(zzgdVar.zzk()));
                    byte[] zzbx2 = zzgdVar.zzbx();
                }
                zzak zzakVar13 = this.zze;
                zzal(zzakVar13);
                List list2 = zzleVar2.zzb;
                Preconditions.checkNotNull(list2);
                zzakVar13.zzg();
                zzakVar13.zzW();
                StringBuilder sb = new StringBuilder("rowid in (");
                for (int i32 = 0; i32 < list2.size(); i32++) {
                    if (i32 != 0) {
                        sb.append(",");
                    }
                    sb.append(((Long) list2.get(i32)).longValue());
                }
                sb.append(")");
                int delete = zzakVar13.zzh().delete("raw_events", sb.toString(), null);
                if (delete != list2.size()) {
                    zzakVar13.zzt.zzaA().zzd().zzc("Deleted fewer rows from raw events table than expected", Integer.valueOf(delete), Integer.valueOf(list2.size()));
                }
                zzak zzakVar14 = this.zze;
                zzal(zzakVar14);
                try {
                    zzakVar14.zzh().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{zzy2, zzy2});
                } catch (SQLiteException e4) {
                    zzakVar14.zzt.zzaA().zzd().zzc("Failed to remove unused event metadata. appId", zzet.zzn(zzy2), e4);
                }
                zzak zzakVar15 = this.zze;
                zzal(zzakVar15);
                zzakVar15.zzC();
                zzak zzakVar16 = this.zze;
                zzal(zzakVar16);
                zzakVar16.zzx();
                return true;
            }
            zzak zzakVar17 = this.zze;
            zzal(zzakVar17);
            zzakVar17.zzC();
            zzak zzakVar18 = this.zze;
            zzal(zzakVar18);
            zzakVar18.zzx();
            return false;
        } catch (Throwable th) {
            zzak zzakVar19 = this.zze;
            zzal(zzakVar19);
            zzakVar19.zzx();
            throw th;
        }
    }

    private final boolean zzai() {
        zzaB().zzg();
        zzB();
        zzak zzakVar = this.zze;
        zzal(zzakVar);
        if (zzakVar.zzF()) {
            return true;
        }
        zzak zzakVar2 = this.zze;
        zzal(zzakVar2);
        return !TextUtils.isEmpty(zzakVar2.zzr());
    }

    private final boolean zzaj(com.google.android.gms.internal.measurement.zzfs zzfsVar, com.google.android.gms.internal.measurement.zzfs zzfsVar2) {
        Preconditions.checkArgument("_e".equals(zzfsVar.zzo()));
        zzal(this.zzi);
        com.google.android.gms.internal.measurement.zzfx zzC = zzlj.zzC((com.google.android.gms.internal.measurement.zzft) zzfsVar.zzaD(), "_sc");
        String zzh = zzC == null ? null : zzC.zzh();
        zzal(this.zzi);
        com.google.android.gms.internal.measurement.zzfx zzC2 = zzlj.zzC((com.google.android.gms.internal.measurement.zzft) zzfsVar2.zzaD(), "_pc");
        String zzh2 = zzC2 != null ? zzC2.zzh() : null;
        if (zzh2 == null || !zzh2.equals(zzh)) {
            return false;
        }
        Preconditions.checkArgument("_e".equals(zzfsVar.zzo()));
        zzal(this.zzi);
        com.google.android.gms.internal.measurement.zzfx zzC3 = zzlj.zzC((com.google.android.gms.internal.measurement.zzft) zzfsVar.zzaD(), "_et");
        if (zzC3 == null || !zzC3.zzw() || zzC3.zzd() <= 0) {
            return true;
        }
        long zzd = zzC3.zzd();
        zzal(this.zzi);
        com.google.android.gms.internal.measurement.zzfx zzC4 = zzlj.zzC((com.google.android.gms.internal.measurement.zzft) zzfsVar2.zzaD(), "_et");
        if (zzC4 != null && zzC4.zzd() > 0) {
            zzd += zzC4.zzd();
        }
        zzal(this.zzi);
        zzlj.zzA(zzfsVar2, "_et", Long.valueOf(zzd));
        zzal(this.zzi);
        zzlj.zzA(zzfsVar, "_fr", 1L);
        return true;
    }

    private static final boolean zzak(zzq zzqVar) {
        return (TextUtils.isEmpty(zzqVar.zzb) && TextUtils.isEmpty(zzqVar.zzq)) ? false : true;
    }

    private static final zzku zzal(zzku zzkuVar) {
        if (zzkuVar != null) {
            if (zzkuVar.zzY()) {
                return zzkuVar;
            }
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(zzkuVar.getClass())));
        }
        throw new IllegalStateException("Upload Component not created");
    }

    public static zzlh zzt(Context context) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (zzb == null) {
            synchronized (zzlh.class) {
                try {
                    if (zzb == null) {
                        zzb = new zzlh((zzli) Preconditions.checkNotNull(new zzli(context)), null);
                    }
                } finally {
                }
            }
        }
        return zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void zzy(zzlh zzlhVar, zzli zzliVar) {
        zzlhVar.zzaB().zzg();
        zzlhVar.zzm = new zzfl(zzlhVar);
        zzak zzakVar = new zzak(zzlhVar);
        zzakVar.zzX();
        zzlhVar.zze = zzakVar;
        zzlhVar.zzg().zzq((zzaf) Preconditions.checkNotNull(zzlhVar.zzc));
        zzkb zzkbVar = new zzkb(zzlhVar);
        zzkbVar.zzX();
        zzlhVar.zzk = zzkbVar;
        zzaa zzaaVar = new zzaa(zzlhVar);
        zzaaVar.zzX();
        zzlhVar.zzh = zzaaVar;
        zzip zzipVar = new zzip(zzlhVar);
        zzipVar.zzX();
        zzlhVar.zzj = zzipVar;
        zzks zzksVar = new zzks(zzlhVar);
        zzksVar.zzX();
        zzlhVar.zzg = zzksVar;
        zzlhVar.zzf = new zzfb(zzlhVar);
        if (zzlhVar.zzr != zzlhVar.zzs) {
            zzlhVar.zzaA().zzd().zzc("Not all upload components initialized", Integer.valueOf(zzlhVar.zzr), Integer.valueOf(zzlhVar.zzs));
        }
        zzlhVar.zzo = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzA() {
        zzaB().zzg();
        zzB();
        if (this.zzp) {
            return;
        }
        this.zzp = true;
        if (zzZ()) {
            FileChannel fileChannel = this.zzx;
            zzaB().zzg();
            int i = 0;
            if (fileChannel == null || !fileChannel.isOpen()) {
                zzaA().zzd().zza("Bad channel to read from");
            } else {
                ByteBuffer allocate = ByteBuffer.allocate(4);
                try {
                    fileChannel.position(0L);
                    int read = fileChannel.read(allocate);
                    if (read == 4) {
                        allocate.flip();
                        i = allocate.getInt();
                    } else if (read != -1) {
                        zzaA().zzk().zzb("Unexpected data length. Bytes read", Integer.valueOf(read));
                    }
                } catch (IOException e) {
                    zzaA().zzd().zzb("Failed to read from channel", e);
                }
            }
            int zzi = this.zzn.zzh().zzi();
            zzaB().zzg();
            if (i > zzi) {
                zzaA().zzd().zzc("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i), Integer.valueOf(zzi));
                return;
            }
            if (i < zzi) {
                FileChannel fileChannel2 = this.zzx;
                zzaB().zzg();
                if (fileChannel2 == null || !fileChannel2.isOpen()) {
                    zzaA().zzd().zza("Bad channel to read from");
                } else {
                    ByteBuffer allocate2 = ByteBuffer.allocate(4);
                    allocate2.putInt(zzi);
                    allocate2.flip();
                    try {
                        fileChannel2.truncate(0L);
                        fileChannel2.write(allocate2);
                        fileChannel2.force(true);
                        if (fileChannel2.size() != 4) {
                            zzaA().zzd().zzb("Error writing to channel. Bytes written", Long.valueOf(fileChannel2.size()));
                        }
                        zzaA().zzj().zzc("Storage version upgraded. Previous, current version", Integer.valueOf(i), Integer.valueOf(zzi));
                        return;
                    } catch (IOException e2) {
                        zzaA().zzd().zzb("Failed to write to channel", e2);
                    }
                }
                zzaA().zzd().zzc("Storage version upgrade failed. Previous, current version", Integer.valueOf(i), Integer.valueOf(zzi));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzB() {
        if (!this.zzo) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzC(String str, com.google.android.gms.internal.measurement.zzgc zzgcVar) {
        int zza;
        int indexOf;
        zzfu zzfuVar = this.zzc;
        zzal(zzfuVar);
        Set zzk = zzfuVar.zzk(str);
        if (zzk != null) {
            zzgcVar.zzi(zzk);
        }
        zzfu zzfuVar2 = this.zzc;
        zzal(zzfuVar2);
        if (zzfuVar2.zzv(str)) {
            zzgcVar.zzp();
        }
        zzfu zzfuVar3 = this.zzc;
        zzal(zzfuVar3);
        if (zzfuVar3.zzy(str)) {
            if (zzg().zzs(str, zzeg.zzar)) {
                String zzas = zzgcVar.zzas();
                if (!TextUtils.isEmpty(zzas) && (indexOf = zzas.indexOf(".")) != -1) {
                    zzgcVar.zzY(zzas.substring(0, indexOf));
                }
            } else {
                zzgcVar.zzu();
            }
        }
        zzfu zzfuVar4 = this.zzc;
        zzal(zzfuVar4);
        if (zzfuVar4.zzz(str) && (zza = zzlj.zza(zzgcVar, "_id")) != -1) {
            zzgcVar.zzB(zza);
        }
        zzfu zzfuVar5 = this.zzc;
        zzal(zzfuVar5);
        if (zzfuVar5.zzx(str)) {
            zzgcVar.zzq();
        }
        zzfu zzfuVar6 = this.zzc;
        zzal(zzfuVar6);
        if (zzfuVar6.zzu(str)) {
            zzgcVar.zzn();
            zzlg zzlgVar = (zzlg) this.zzC.get(str);
            if (zzlgVar == null || zzlgVar.zzb + zzg().zzi(str, zzeg.zzT) < zzax().elapsedRealtime()) {
                zzlgVar = new zzlg(this);
                this.zzC.put(str, zzlgVar);
            }
            zzgcVar.zzR(zzlgVar.zza);
        }
        zzfu zzfuVar7 = this.zzc;
        zzal(zzfuVar7);
        if (zzfuVar7.zzw(str)) {
            zzgcVar.zzy();
        }
    }

    final void zzD(zzh zzhVar) {
        zzaB().zzg();
        if (!TextUtils.isEmpty(zzhVar.zzA()) || !TextUtils.isEmpty(zzhVar.zzt())) {
            zzkw zzkwVar = this.zzl;
            Uri.Builder builder = new Uri.Builder();
            String zzA = zzhVar.zzA();
            if (TextUtils.isEmpty(zzA)) {
                zzA = zzhVar.zzt();
            }
            ArrayMap arrayMap = null;
            Uri.Builder appendQueryParameter = builder.scheme((String) zzeg.zze.zza(null)).encodedAuthority((String) zzeg.zzf.zza(null)).path("config/app/".concat(String.valueOf(zzA))).appendQueryParameter("platform", "android");
            zzkwVar.zzt.zzf().zzh();
            appendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(79000L)).appendQueryParameter("runtime_version", "0");
            String uri = builder.build().toString();
            try {
                String str = (String) Preconditions.checkNotNull(zzhVar.zzv());
                URL url = new URL(uri);
                zzaA().zzj().zzb("Fetching remote configuration", str);
                zzfu zzfuVar = this.zzc;
                zzal(zzfuVar);
                com.google.android.gms.internal.measurement.zzff zze = zzfuVar.zze(str);
                zzfu zzfuVar2 = this.zzc;
                zzal(zzfuVar2);
                String zzh = zzfuVar2.zzh(str);
                if (zze != null) {
                    if (!TextUtils.isEmpty(zzh)) {
                        arrayMap = new ArrayMap();
                        arrayMap.put("If-Modified-Since", zzh);
                    }
                    zzfu zzfuVar3 = this.zzc;
                    zzal(zzfuVar3);
                    String zzf = zzfuVar3.zzf(str);
                    if (!TextUtils.isEmpty(zzf)) {
                        if (arrayMap == null) {
                            arrayMap = new ArrayMap();
                        }
                        arrayMap.put("If-None-Match", zzf);
                    }
                }
                this.zzt = true;
                zzez zzezVar = this.zzd;
                zzal(zzezVar);
                zzkz zzkzVar = new zzkz(this);
                zzezVar.zzg();
                zzezVar.zzW();
                Preconditions.checkNotNull(url);
                Preconditions.checkNotNull(zzkzVar);
                zzezVar.zzt.zzaB().zzo(new zzey(zzezVar, str, url, null, arrayMap, zzkzVar));
                return;
            } catch (MalformedURLException unused) {
                zzaA().zzd().zzc("Failed to parse config URL. Not fetching. appId", zzet.zzn(zzhVar.zzv()), uri);
                return;
            }
        }
        zzI((String) Preconditions.checkNotNull(zzhVar.zzv()), 204, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzE(zzau zzauVar, zzq zzqVar) {
        zzau zzauVar2;
        List<zzac> zzt;
        List<zzac> zzt2;
        List<zzac> zzt3;
        String str;
        Preconditions.checkNotNull(zzqVar);
        Preconditions.checkNotEmpty(zzqVar.zza);
        zzaB().zzg();
        zzB();
        String str2 = zzqVar.zza;
        long j = zzauVar.zzd;
        zzeu zzb2 = zzeu.zzb(zzauVar);
        zzaB().zzg();
        zzir zzirVar = null;
        if (this.zzD != null && (str = this.zzE) != null && str.equals(str2)) {
            zzirVar = this.zzD;
        }
        int i = 0;
        zzlp.zzK(zzirVar, zzb2.zzd, false);
        zzau zza = zzb2.zza();
        zzal(this.zzi);
        if (zzlj.zzB(zza, zzqVar)) {
            if (!zzqVar.zzh) {
                zzd(zzqVar);
                return;
            }
            List list = zzqVar.zzt;
            if (list == null) {
                zzauVar2 = zza;
            } else if (list.contains(zza.zza)) {
                Bundle zzc = zza.zzb.zzc();
                zzc.putLong("ga_safelisted", 1L);
                zzauVar2 = new zzau(zza.zza, new zzas(zzc), zza.zzc, zza.zzd);
            } else {
                zzaA().zzc().zzd("Dropping non-safelisted event. appId, event name, origin", str2, zza.zza, zza.zzc);
                return;
            }
            zzak zzakVar = this.zze;
            zzal(zzakVar);
            zzakVar.zzw();
            try {
                zzak zzakVar2 = this.zze;
                zzal(zzakVar2);
                Preconditions.checkNotEmpty(str2);
                zzakVar2.zzg();
                zzakVar2.zzW();
                if (j < 0) {
                    zzakVar2.zzt.zzaA().zzk().zzc("Invalid time querying timed out conditional properties", zzet.zzn(str2), Long.valueOf(j));
                    zzt = Collections.EMPTY_LIST;
                } else {
                    zzt = zzakVar2.zzt("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j)});
                }
                for (zzac zzacVar : zzt) {
                    if (zzacVar != null) {
                        zzaA().zzj().zzd("User property timed out", zzacVar.zza, this.zzn.zzj().zzf(zzacVar.zzc.zzb), zzacVar.zzc.zza());
                        zzau zzauVar3 = zzacVar.zzg;
                        if (zzauVar3 != null) {
                            zzY(new zzau(zzauVar3, j), zzqVar);
                        }
                        zzak zzakVar3 = this.zze;
                        zzal(zzakVar3);
                        zzakVar3.zza(str2, zzacVar.zzc.zzb);
                    }
                }
                zzak zzakVar4 = this.zze;
                zzal(zzakVar4);
                Preconditions.checkNotEmpty(str2);
                zzakVar4.zzg();
                zzakVar4.zzW();
                if (j < 0) {
                    zzakVar4.zzt.zzaA().zzk().zzc("Invalid time querying expired conditional properties", zzet.zzn(str2), Long.valueOf(j));
                    zzt2 = Collections.EMPTY_LIST;
                } else {
                    zzt2 = zzakVar4.zzt("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j)});
                }
                ArrayList arrayList = new ArrayList(zzt2.size());
                for (zzac zzacVar2 : zzt2) {
                    if (zzacVar2 != null) {
                        zzaA().zzj().zzd("User property expired", zzacVar2.zza, this.zzn.zzj().zzf(zzacVar2.zzc.zzb), zzacVar2.zzc.zza());
                        zzak zzakVar5 = this.zze;
                        zzal(zzakVar5);
                        zzakVar5.zzA(str2, zzacVar2.zzc.zzb);
                        zzau zzauVar4 = zzacVar2.zzk;
                        if (zzauVar4 != null) {
                            arrayList.add(zzauVar4);
                        }
                        zzak zzakVar6 = this.zze;
                        zzal(zzakVar6);
                        zzakVar6.zza(str2, zzacVar2.zzc.zzb);
                    }
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    zzY(new zzau((zzau) obj, j), zzqVar);
                }
                zzak zzakVar7 = this.zze;
                zzal(zzakVar7);
                String str3 = zzauVar2.zza;
                Preconditions.checkNotEmpty(str2);
                Preconditions.checkNotEmpty(str3);
                zzakVar7.zzg();
                zzakVar7.zzW();
                if (j < 0) {
                    zzakVar7.zzt.zzaA().zzk().zzd("Invalid time querying triggered conditional properties", zzet.zzn(str2), zzakVar7.zzt.zzj().zzd(str3), Long.valueOf(j));
                    zzt3 = Collections.EMPTY_LIST;
                } else {
                    zzt3 = zzakVar7.zzt("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str3, String.valueOf(j)});
                }
                ArrayList arrayList2 = new ArrayList(zzt3.size());
                for (zzac zzacVar3 : zzt3) {
                    if (zzacVar3 != null) {
                        zzlk zzlkVar = zzacVar3.zzc;
                        zzlm zzlmVar = new zzlm((String) Preconditions.checkNotNull(zzacVar3.zza), zzacVar3.zzb, zzlkVar.zzb, j, Preconditions.checkNotNull(zzlkVar.zza()));
                        zzak zzakVar8 = this.zze;
                        zzal(zzakVar8);
                        if (zzakVar8.zzL(zzlmVar)) {
                            zzaA().zzj().zzd("User property triggered", zzacVar3.zza, this.zzn.zzj().zzf(zzlmVar.zzc), zzlmVar.zze);
                        } else {
                            zzaA().zzd().zzd("Too many active user properties, ignoring", zzet.zzn(zzacVar3.zza), this.zzn.zzj().zzf(zzlmVar.zzc), zzlmVar.zze);
                        }
                        zzau zzauVar5 = zzacVar3.zzi;
                        if (zzauVar5 != null) {
                            arrayList2.add(zzauVar5);
                        }
                        zzacVar3.zzc = new zzlk(zzlmVar);
                        zzacVar3.zze = true;
                        zzak zzakVar9 = this.zze;
                        zzal(zzakVar9);
                        zzakVar9.zzK(zzacVar3);
                    }
                }
                zzY(zzauVar2, zzqVar);
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    zzY(new zzau((zzau) obj2, j), zzqVar);
                }
                zzak zzakVar10 = this.zze;
                zzal(zzakVar10);
                zzakVar10.zzC();
                zzak zzakVar11 = this.zze;
                zzal(zzakVar11);
                zzakVar11.zzx();
            } catch (Throwable th) {
                zzak zzakVar12 = this.zze;
                zzal(zzakVar12);
                zzakVar12.zzx();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzF(zzau zzauVar, String str) {
        zzak zzakVar = this.zze;
        zzal(zzakVar);
        zzh zzj = zzakVar.zzj(str);
        if (zzj == null || TextUtils.isEmpty(zzj.zzy())) {
            zzaA().zzc().zzb("No app data available; dropping event", str);
            return;
        }
        Boolean zzad = zzad(zzj);
        if (zzad == null) {
            if (!"_ui".equals(zzauVar.zza)) {
                zzaA().zzk().zzb("Could not find package. appId", zzet.zzn(str));
            }
        } else if (!zzad.booleanValue()) {
            zzaA().zzd().zzb("App version does not match; dropping event. appId", zzet.zzn(str));
            return;
        }
        String zzA = zzj.zzA();
        String zzy = zzj.zzy();
        long zzb2 = zzj.zzb();
        String zzx = zzj.zzx();
        long zzm = zzj.zzm();
        long zzj2 = zzj.zzj();
        boolean zzan = zzj.zzan();
        String zzz = zzj.zzz();
        zzj.zza();
        zzG(zzauVar, new zzq(str, zzA, zzy, zzb2, zzx, zzm, zzj2, (String) null, zzan, false, zzz, 0L, 0L, 0, zzj.zzam(), false, zzj.zzt(), zzj.zzs(), zzj.zzk(), zzj.zzE(), (String) null, zzq(str).zzi(), "", (String) null, zzj.zzap(), zzj.zzr()));
    }

    final void zzG(zzau zzauVar, zzq zzqVar) {
        Preconditions.checkNotEmpty(zzqVar.zza);
        zzeu zzb2 = zzeu.zzb(zzauVar);
        zzlp zzv = zzv();
        Bundle bundle = zzb2.zzd;
        zzak zzakVar = this.zze;
        zzal(zzakVar);
        zzv.zzL(bundle, zzakVar.zzi(zzqVar.zza));
        zzv().zzN(zzb2, zzg().zzd(zzqVar.zza));
        zzau zza = zzb2.zza();
        if ("_cmp".equals(zza.zza) && "referrer API v2".equals(zza.zzb.zzg("_cis"))) {
            String zzg = zza.zzb.zzg("gclid");
            if (!TextUtils.isEmpty(zzg)) {
                zzW(new zzlk("_lgclid", zza.zzd, zzg, "auto"), zzqVar);
            }
        }
        zzE(zza, zzqVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzH() {
        this.zzs++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:5:0x0030, B:13:0x004e, B:14:0x0168, B:24:0x006b, B:28:0x00bd, B:29:0x00ae, B:32:0x00c5, B:34:0x00d1, B:36:0x00d7, B:38:0x00e1, B:40:0x00ed, B:42:0x00f3, B:46:0x0100, B:47:0x011c, B:49:0x0131, B:50:0x0150, B:52:0x015b, B:54:0x0161, B:55:0x0165, B:56:0x013f, B:57:0x0109, B:59:0x0114), top: B:4:0x0030, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0131 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:5:0x0030, B:13:0x004e, B:14:0x0168, B:24:0x006b, B:28:0x00bd, B:29:0x00ae, B:32:0x00c5, B:34:0x00d1, B:36:0x00d7, B:38:0x00e1, B:40:0x00ed, B:42:0x00f3, B:46:0x0100, B:47:0x011c, B:49:0x0131, B:50:0x0150, B:52:0x015b, B:54:0x0161, B:55:0x0165, B:56:0x013f, B:57:0x0109, B:59:0x0114), top: B:4:0x0030, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013f A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:5:0x0030, B:13:0x004e, B:14:0x0168, B:24:0x006b, B:28:0x00bd, B:29:0x00ae, B:32:0x00c5, B:34:0x00d1, B:36:0x00d7, B:38:0x00e1, B:40:0x00ed, B:42:0x00f3, B:46:0x0100, B:47:0x011c, B:49:0x0131, B:50:0x0150, B:52:0x015b, B:54:0x0161, B:55:0x0165, B:56:0x013f, B:57:0x0109, B:59:0x0114), top: B:4:0x0030, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzI(String str, int i, Throwable th, byte[] bArr, Map map) {
        boolean z;
        zzez zzezVar;
        zzaB().zzg();
        zzB();
        Preconditions.checkNotEmpty(str);
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.zzt = false;
                zzae();
                throw th2;
            }
        }
        zzer zzj = zzaA().zzj();
        Integer valueOf = Integer.valueOf(bArr.length);
        zzj.zzb("onConfigFetched. Response size", valueOf);
        zzak zzakVar = this.zze;
        zzal(zzakVar);
        zzakVar.zzw();
        try {
            zzak zzakVar2 = this.zze;
            zzal(zzakVar2);
            zzh zzj2 = zzakVar2.zzj(str);
            if (i != 200 && i != 204) {
                if (i == 304) {
                    i = 304;
                }
                z = false;
                if (zzj2 == null) {
                    zzaA().zzk().zzb("App does not exist in onConfigFetched. appId", zzet.zzn(str));
                } else {
                    if (!z && i != 404) {
                        zzj2.zzW(zzax().currentTimeMillis());
                        zzak zzakVar3 = this.zze;
                        zzal(zzakVar3);
                        zzakVar3.zzD(zzj2);
                        zzaA().zzj().zzc("Fetching config failed. code, error", Integer.valueOf(i), th);
                        zzfu zzfuVar = this.zzc;
                        zzal(zzfuVar);
                        zzfuVar.zzl(str);
                        this.zzk.zzd.zzb(zzax().currentTimeMillis());
                        if (i == 503 || i == 429) {
                            this.zzk.zzb.zzb(zzax().currentTimeMillis());
                        }
                        zzag();
                    }
                    List list = map != null ? (List) map.get("Last-Modified") : null;
                    String str2 = (list == null || list.isEmpty()) ? null : (String) list.get(0);
                    List list2 = map != null ? (List) map.get("ETag") : null;
                    String str3 = (list2 == null || list2.isEmpty()) ? null : (String) list2.get(0);
                    if (i != 404 && i != 304) {
                        zzfu zzfuVar2 = this.zzc;
                        zzal(zzfuVar2);
                        zzfuVar2.zzt(str, bArr, str2, str3);
                        zzj2.zzN(zzax().currentTimeMillis());
                        zzak zzakVar4 = this.zze;
                        zzal(zzakVar4);
                        zzakVar4.zzD(zzj2);
                        if (i != 404) {
                            zzaA().zzl().zzb("Config not found. Using empty config. appId", str);
                        } else {
                            zzaA().zzj().zzc("Successfully fetched config. Got network response. code, size", Integer.valueOf(i), valueOf);
                        }
                        zzezVar = this.zzd;
                        zzal(zzezVar);
                        if (zzezVar.zza() || !zzai()) {
                            zzag();
                        } else {
                            zzX();
                        }
                    }
                    zzfu zzfuVar3 = this.zzc;
                    zzal(zzfuVar3);
                    if (zzfuVar3.zze(str) == null) {
                        zzfu zzfuVar4 = this.zzc;
                        zzal(zzfuVar4);
                        zzfuVar4.zzt(str, null, null, null);
                    }
                    zzj2.zzN(zzax().currentTimeMillis());
                    zzak zzakVar42 = this.zze;
                    zzal(zzakVar42);
                    zzakVar42.zzD(zzj2);
                    if (i != 404) {
                    }
                    zzezVar = this.zzd;
                    zzal(zzezVar);
                    if (zzezVar.zza()) {
                    }
                    zzag();
                }
                zzak zzakVar5 = this.zze;
                zzal(zzakVar5);
                zzakVar5.zzC();
                zzak zzakVar6 = this.zze;
                zzal(zzakVar6);
                zzakVar6.zzx();
                this.zzt = false;
                zzae();
            }
            if (th == null) {
                z = true;
                if (zzj2 == null) {
                }
                zzak zzakVar52 = this.zze;
                zzal(zzakVar52);
                zzakVar52.zzC();
                zzak zzakVar62 = this.zze;
                zzal(zzakVar62);
                zzakVar62.zzx();
                this.zzt = false;
                zzae();
            }
            z = false;
            if (zzj2 == null) {
            }
            zzak zzakVar522 = this.zze;
            zzal(zzakVar522);
            zzakVar522.zzC();
            zzak zzakVar622 = this.zze;
            zzal(zzakVar622);
            zzakVar622.zzx();
            this.zzt = false;
            zzae();
        } catch (Throwable th3) {
            zzak zzakVar7 = this.zze;
            zzal(zzakVar7);
            zzakVar7.zzx();
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzJ(boolean z) {
        zzag();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzK(int i, Throwable th, byte[] bArr, String str) {
        zzak zzakVar;
        long longValue;
        zzaB().zzg();
        zzB();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.zzu = false;
                zzae();
                throw th2;
            }
        }
        List<Long> list = (List) Preconditions.checkNotNull(this.zzy);
        this.zzy = null;
        if (i != 200) {
            if (i == 204) {
                i = 204;
            }
            zzaA().zzj().zzc("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
            this.zzk.zzd.zzb(zzax().currentTimeMillis());
            if (i != 503 || i == 429) {
                this.zzk.zzb.zzb(zzax().currentTimeMillis());
            }
            zzak zzakVar2 = this.zze;
            zzal(zzakVar2);
            zzakVar2.zzy(list);
            zzag();
            this.zzu = false;
            zzae();
        }
        if (th == null) {
            try {
                this.zzk.zzc.zzb(zzax().currentTimeMillis());
                this.zzk.zzd.zzb(0L);
                zzag();
                zzaA().zzj().zzc("Successful upload. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                zzak zzakVar3 = this.zze;
                zzal(zzakVar3);
                zzakVar3.zzw();
            } catch (SQLiteException e) {
                zzaA().zzd().zzb("Database error while trying to delete uploaded bundles", e);
                this.zza = zzax().elapsedRealtime();
                zzaA().zzj().zzb("Disable upload, time", Long.valueOf(this.zza));
            }
            try {
                for (Long l : list) {
                    try {
                        zzakVar = this.zze;
                        zzal(zzakVar);
                        longValue = l.longValue();
                        zzakVar.zzg();
                        zzakVar.zzW();
                    } catch (SQLiteException e2) {
                        List list2 = this.zzz;
                        if (list2 == null || !list2.contains(l)) {
                            throw e2;
                        }
                    }
                    try {
                        if (zzakVar.zzh().delete("queue", "rowid=?", new String[]{String.valueOf(longValue)}) != 1) {
                            throw new SQLiteException("Deleted fewer rows from queue than expected");
                            break;
                        }
                    } catch (SQLiteException e3) {
                        zzakVar.zzt.zzaA().zzd().zzb("Failed to delete a bundle in a queue table", e3);
                        throw e3;
                        break;
                    }
                }
                zzak zzakVar4 = this.zze;
                zzal(zzakVar4);
                zzakVar4.zzC();
                zzak zzakVar5 = this.zze;
                zzal(zzakVar5);
                zzakVar5.zzx();
                this.zzz = null;
                zzez zzezVar = this.zzd;
                zzal(zzezVar);
                if (zzezVar.zza() && zzai()) {
                    zzX();
                } else {
                    this.zzA = -1L;
                    zzag();
                }
                this.zza = 0L;
                this.zzu = false;
                zzae();
            } catch (Throwable th3) {
                zzak zzakVar6 = this.zze;
                zzal(zzakVar6);
                zzakVar6.zzx();
                throw th3;
            }
        }
        zzaA().zzj().zzc("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
        this.zzk.zzd.zzb(zzax().currentTimeMillis());
        if (i != 503) {
        }
        this.zzk.zzb.zzb(zzax().currentTimeMillis());
        zzak zzakVar22 = this.zze;
        zzal(zzakVar22);
        zzakVar22.zzy(list);
        zzag();
        this.zzu = false;
        zzae();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't wrap try/catch for region: R(6:(2:94|95)|(2:97|(8:99|(3:101|(2:103|(1:105))(1:125)|124)(1:126)|106|(1:108)(1:123)|109|110|111|(4:113|(1:115)(1:119)|116|(1:118))))|127|110|111|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x049a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x049b, code lost:
    
        zzaA().zzd().zzc("Application info is null, first open report might be inaccurate. appId", com.google.android.gms.measurement.internal.zzet.zzn(r8), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x04ae A[Catch: all -> 0x00c3, TryCatch #2 {all -> 0x00c3, blocks: (B:24:0x00a8, B:26:0x00b5, B:30:0x0101, B:32:0x0115, B:34:0x012d, B:36:0x0154, B:39:0x01ac, B:41:0x01b4, B:43:0x01c0, B:47:0x01f4, B:49:0x01ff, B:52:0x020c, B:55:0x021a, B:58:0x0225, B:60:0x0229, B:63:0x024a, B:65:0x024f, B:67:0x026e, B:71:0x0281, B:73:0x02ad, B:76:0x02b5, B:78:0x02c4, B:79:0x03aa, B:81:0x03d6, B:82:0x03d9, B:84:0x0402, B:88:0x04cb, B:89:0x04ce, B:90:0x054b, B:95:0x0417, B:97:0x043c, B:99:0x0444, B:101:0x044a, B:105:0x045d, B:106:0x0470, B:109:0x047c, B:111:0x048a, B:122:0x049b, B:113:0x04ae, B:115:0x04b4, B:116:0x04bc, B:118:0x04c2, B:125:0x0468, B:130:0x0428, B:131:0x02d5, B:133:0x0300, B:134:0x0311, B:136:0x0318, B:138:0x031e, B:140:0x0328, B:142:0x032e, B:144:0x0334, B:146:0x033a, B:148:0x033f, B:151:0x0363, B:156:0x0367, B:157:0x037b, B:158:0x038b, B:159:0x039b, B:160:0x04e4, B:162:0x0514, B:163:0x0517, B:164:0x052d, B:166:0x0531, B:167:0x025e, B:170:0x01d8, B:176:0x00c6, B:178:0x00ca, B:181:0x00db, B:183:0x00ec, B:185:0x00f6, B:189:0x00fe), top: B:23:0x00a8, inners: #0, #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x052d A[Catch: all -> 0x00c3, TryCatch #2 {all -> 0x00c3, blocks: (B:24:0x00a8, B:26:0x00b5, B:30:0x0101, B:32:0x0115, B:34:0x012d, B:36:0x0154, B:39:0x01ac, B:41:0x01b4, B:43:0x01c0, B:47:0x01f4, B:49:0x01ff, B:52:0x020c, B:55:0x021a, B:58:0x0225, B:60:0x0229, B:63:0x024a, B:65:0x024f, B:67:0x026e, B:71:0x0281, B:73:0x02ad, B:76:0x02b5, B:78:0x02c4, B:79:0x03aa, B:81:0x03d6, B:82:0x03d9, B:84:0x0402, B:88:0x04cb, B:89:0x04ce, B:90:0x054b, B:95:0x0417, B:97:0x043c, B:99:0x0444, B:101:0x044a, B:105:0x045d, B:106:0x0470, B:109:0x047c, B:111:0x048a, B:122:0x049b, B:113:0x04ae, B:115:0x04b4, B:116:0x04bc, B:118:0x04c2, B:125:0x0468, B:130:0x0428, B:131:0x02d5, B:133:0x0300, B:134:0x0311, B:136:0x0318, B:138:0x031e, B:140:0x0328, B:142:0x032e, B:144:0x0334, B:146:0x033a, B:148:0x033f, B:151:0x0363, B:156:0x0367, B:157:0x037b, B:158:0x038b, B:159:0x039b, B:160:0x04e4, B:162:0x0514, B:163:0x0517, B:164:0x052d, B:166:0x0531, B:167:0x025e, B:170:0x01d8, B:176:0x00c6, B:178:0x00ca, B:181:0x00db, B:183:0x00ec, B:185:0x00f6, B:189:0x00fe), top: B:23:0x00a8, inners: #0, #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x025e A[Catch: all -> 0x00c3, TryCatch #2 {all -> 0x00c3, blocks: (B:24:0x00a8, B:26:0x00b5, B:30:0x0101, B:32:0x0115, B:34:0x012d, B:36:0x0154, B:39:0x01ac, B:41:0x01b4, B:43:0x01c0, B:47:0x01f4, B:49:0x01ff, B:52:0x020c, B:55:0x021a, B:58:0x0225, B:60:0x0229, B:63:0x024a, B:65:0x024f, B:67:0x026e, B:71:0x0281, B:73:0x02ad, B:76:0x02b5, B:78:0x02c4, B:79:0x03aa, B:81:0x03d6, B:82:0x03d9, B:84:0x0402, B:88:0x04cb, B:89:0x04ce, B:90:0x054b, B:95:0x0417, B:97:0x043c, B:99:0x0444, B:101:0x044a, B:105:0x045d, B:106:0x0470, B:109:0x047c, B:111:0x048a, B:122:0x049b, B:113:0x04ae, B:115:0x04b4, B:116:0x04bc, B:118:0x04c2, B:125:0x0468, B:130:0x0428, B:131:0x02d5, B:133:0x0300, B:134:0x0311, B:136:0x0318, B:138:0x031e, B:140:0x0328, B:142:0x032e, B:144:0x0334, B:146:0x033a, B:148:0x033f, B:151:0x0363, B:156:0x0367, B:157:0x037b, B:158:0x038b, B:159:0x039b, B:160:0x04e4, B:162:0x0514, B:163:0x0517, B:164:0x052d, B:166:0x0531, B:167:0x025e, B:170:0x01d8, B:176:0x00c6, B:178:0x00ca, B:181:0x00db, B:183:0x00ec, B:185:0x00f6, B:189:0x00fe), top: B:23:0x00a8, inners: #0, #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0115 A[Catch: all -> 0x00c3, TryCatch #2 {all -> 0x00c3, blocks: (B:24:0x00a8, B:26:0x00b5, B:30:0x0101, B:32:0x0115, B:34:0x012d, B:36:0x0154, B:39:0x01ac, B:41:0x01b4, B:43:0x01c0, B:47:0x01f4, B:49:0x01ff, B:52:0x020c, B:55:0x021a, B:58:0x0225, B:60:0x0229, B:63:0x024a, B:65:0x024f, B:67:0x026e, B:71:0x0281, B:73:0x02ad, B:76:0x02b5, B:78:0x02c4, B:79:0x03aa, B:81:0x03d6, B:82:0x03d9, B:84:0x0402, B:88:0x04cb, B:89:0x04ce, B:90:0x054b, B:95:0x0417, B:97:0x043c, B:99:0x0444, B:101:0x044a, B:105:0x045d, B:106:0x0470, B:109:0x047c, B:111:0x048a, B:122:0x049b, B:113:0x04ae, B:115:0x04b4, B:116:0x04bc, B:118:0x04c2, B:125:0x0468, B:130:0x0428, B:131:0x02d5, B:133:0x0300, B:134:0x0311, B:136:0x0318, B:138:0x031e, B:140:0x0328, B:142:0x032e, B:144:0x0334, B:146:0x033a, B:148:0x033f, B:151:0x0363, B:156:0x0367, B:157:0x037b, B:158:0x038b, B:159:0x039b, B:160:0x04e4, B:162:0x0514, B:163:0x0517, B:164:0x052d, B:166:0x0531, B:167:0x025e, B:170:0x01d8, B:176:0x00c6, B:178:0x00ca, B:181:0x00db, B:183:0x00ec, B:185:0x00f6, B:189:0x00fe), top: B:23:0x00a8, inners: #0, #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01f4 A[Catch: all -> 0x00c3, TryCatch #2 {all -> 0x00c3, blocks: (B:24:0x00a8, B:26:0x00b5, B:30:0x0101, B:32:0x0115, B:34:0x012d, B:36:0x0154, B:39:0x01ac, B:41:0x01b4, B:43:0x01c0, B:47:0x01f4, B:49:0x01ff, B:52:0x020c, B:55:0x021a, B:58:0x0225, B:60:0x0229, B:63:0x024a, B:65:0x024f, B:67:0x026e, B:71:0x0281, B:73:0x02ad, B:76:0x02b5, B:78:0x02c4, B:79:0x03aa, B:81:0x03d6, B:82:0x03d9, B:84:0x0402, B:88:0x04cb, B:89:0x04ce, B:90:0x054b, B:95:0x0417, B:97:0x043c, B:99:0x0444, B:101:0x044a, B:105:0x045d, B:106:0x0470, B:109:0x047c, B:111:0x048a, B:122:0x049b, B:113:0x04ae, B:115:0x04b4, B:116:0x04bc, B:118:0x04c2, B:125:0x0468, B:130:0x0428, B:131:0x02d5, B:133:0x0300, B:134:0x0311, B:136:0x0318, B:138:0x031e, B:140:0x0328, B:142:0x032e, B:144:0x0334, B:146:0x033a, B:148:0x033f, B:151:0x0363, B:156:0x0367, B:157:0x037b, B:158:0x038b, B:159:0x039b, B:160:0x04e4, B:162:0x0514, B:163:0x0517, B:164:0x052d, B:166:0x0531, B:167:0x025e, B:170:0x01d8, B:176:0x00c6, B:178:0x00ca, B:181:0x00db, B:183:0x00ec, B:185:0x00f6, B:189:0x00fe), top: B:23:0x00a8, inners: #0, #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x024f A[Catch: all -> 0x00c3, TryCatch #2 {all -> 0x00c3, blocks: (B:24:0x00a8, B:26:0x00b5, B:30:0x0101, B:32:0x0115, B:34:0x012d, B:36:0x0154, B:39:0x01ac, B:41:0x01b4, B:43:0x01c0, B:47:0x01f4, B:49:0x01ff, B:52:0x020c, B:55:0x021a, B:58:0x0225, B:60:0x0229, B:63:0x024a, B:65:0x024f, B:67:0x026e, B:71:0x0281, B:73:0x02ad, B:76:0x02b5, B:78:0x02c4, B:79:0x03aa, B:81:0x03d6, B:82:0x03d9, B:84:0x0402, B:88:0x04cb, B:89:0x04ce, B:90:0x054b, B:95:0x0417, B:97:0x043c, B:99:0x0444, B:101:0x044a, B:105:0x045d, B:106:0x0470, B:109:0x047c, B:111:0x048a, B:122:0x049b, B:113:0x04ae, B:115:0x04b4, B:116:0x04bc, B:118:0x04c2, B:125:0x0468, B:130:0x0428, B:131:0x02d5, B:133:0x0300, B:134:0x0311, B:136:0x0318, B:138:0x031e, B:140:0x0328, B:142:0x032e, B:144:0x0334, B:146:0x033a, B:148:0x033f, B:151:0x0363, B:156:0x0367, B:157:0x037b, B:158:0x038b, B:159:0x039b, B:160:0x04e4, B:162:0x0514, B:163:0x0517, B:164:0x052d, B:166:0x0531, B:167:0x025e, B:170:0x01d8, B:176:0x00c6, B:178:0x00ca, B:181:0x00db, B:183:0x00ec, B:185:0x00f6, B:189:0x00fe), top: B:23:0x00a8, inners: #0, #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x026e A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #2 {all -> 0x00c3, blocks: (B:24:0x00a8, B:26:0x00b5, B:30:0x0101, B:32:0x0115, B:34:0x012d, B:36:0x0154, B:39:0x01ac, B:41:0x01b4, B:43:0x01c0, B:47:0x01f4, B:49:0x01ff, B:52:0x020c, B:55:0x021a, B:58:0x0225, B:60:0x0229, B:63:0x024a, B:65:0x024f, B:67:0x026e, B:71:0x0281, B:73:0x02ad, B:76:0x02b5, B:78:0x02c4, B:79:0x03aa, B:81:0x03d6, B:82:0x03d9, B:84:0x0402, B:88:0x04cb, B:89:0x04ce, B:90:0x054b, B:95:0x0417, B:97:0x043c, B:99:0x0444, B:101:0x044a, B:105:0x045d, B:106:0x0470, B:109:0x047c, B:111:0x048a, B:122:0x049b, B:113:0x04ae, B:115:0x04b4, B:116:0x04bc, B:118:0x04c2, B:125:0x0468, B:130:0x0428, B:131:0x02d5, B:133:0x0300, B:134:0x0311, B:136:0x0318, B:138:0x031e, B:140:0x0328, B:142:0x032e, B:144:0x0334, B:146:0x033a, B:148:0x033f, B:151:0x0363, B:156:0x0367, B:157:0x037b, B:158:0x038b, B:159:0x039b, B:160:0x04e4, B:162:0x0514, B:163:0x0517, B:164:0x052d, B:166:0x0531, B:167:0x025e, B:170:0x01d8, B:176:0x00c6, B:178:0x00ca, B:181:0x00db, B:183:0x00ec, B:185:0x00f6, B:189:0x00fe), top: B:23:0x00a8, inners: #0, #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03d6 A[Catch: all -> 0x00c3, TryCatch #2 {all -> 0x00c3, blocks: (B:24:0x00a8, B:26:0x00b5, B:30:0x0101, B:32:0x0115, B:34:0x012d, B:36:0x0154, B:39:0x01ac, B:41:0x01b4, B:43:0x01c0, B:47:0x01f4, B:49:0x01ff, B:52:0x020c, B:55:0x021a, B:58:0x0225, B:60:0x0229, B:63:0x024a, B:65:0x024f, B:67:0x026e, B:71:0x0281, B:73:0x02ad, B:76:0x02b5, B:78:0x02c4, B:79:0x03aa, B:81:0x03d6, B:82:0x03d9, B:84:0x0402, B:88:0x04cb, B:89:0x04ce, B:90:0x054b, B:95:0x0417, B:97:0x043c, B:99:0x0444, B:101:0x044a, B:105:0x045d, B:106:0x0470, B:109:0x047c, B:111:0x048a, B:122:0x049b, B:113:0x04ae, B:115:0x04b4, B:116:0x04bc, B:118:0x04c2, B:125:0x0468, B:130:0x0428, B:131:0x02d5, B:133:0x0300, B:134:0x0311, B:136:0x0318, B:138:0x031e, B:140:0x0328, B:142:0x032e, B:144:0x0334, B:146:0x033a, B:148:0x033f, B:151:0x0363, B:156:0x0367, B:157:0x037b, B:158:0x038b, B:159:0x039b, B:160:0x04e4, B:162:0x0514, B:163:0x0517, B:164:0x052d, B:166:0x0531, B:167:0x025e, B:170:0x01d8, B:176:0x00c6, B:178:0x00ca, B:181:0x00db, B:183:0x00ec, B:185:0x00f6, B:189:0x00fe), top: B:23:0x00a8, inners: #0, #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0402 A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #2 {all -> 0x00c3, blocks: (B:24:0x00a8, B:26:0x00b5, B:30:0x0101, B:32:0x0115, B:34:0x012d, B:36:0x0154, B:39:0x01ac, B:41:0x01b4, B:43:0x01c0, B:47:0x01f4, B:49:0x01ff, B:52:0x020c, B:55:0x021a, B:58:0x0225, B:60:0x0229, B:63:0x024a, B:65:0x024f, B:67:0x026e, B:71:0x0281, B:73:0x02ad, B:76:0x02b5, B:78:0x02c4, B:79:0x03aa, B:81:0x03d6, B:82:0x03d9, B:84:0x0402, B:88:0x04cb, B:89:0x04ce, B:90:0x054b, B:95:0x0417, B:97:0x043c, B:99:0x0444, B:101:0x044a, B:105:0x045d, B:106:0x0470, B:109:0x047c, B:111:0x048a, B:122:0x049b, B:113:0x04ae, B:115:0x04b4, B:116:0x04bc, B:118:0x04c2, B:125:0x0468, B:130:0x0428, B:131:0x02d5, B:133:0x0300, B:134:0x0311, B:136:0x0318, B:138:0x031e, B:140:0x0328, B:142:0x032e, B:144:0x0334, B:146:0x033a, B:148:0x033f, B:151:0x0363, B:156:0x0367, B:157:0x037b, B:158:0x038b, B:159:0x039b, B:160:0x04e4, B:162:0x0514, B:163:0x0517, B:164:0x052d, B:166:0x0531, B:167:0x025e, B:170:0x01d8, B:176:0x00c6, B:178:0x00ca, B:181:0x00db, B:183:0x00ec, B:185:0x00f6, B:189:0x00fe), top: B:23:0x00a8, inners: #0, #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x04cb A[Catch: all -> 0x00c3, TryCatch #2 {all -> 0x00c3, blocks: (B:24:0x00a8, B:26:0x00b5, B:30:0x0101, B:32:0x0115, B:34:0x012d, B:36:0x0154, B:39:0x01ac, B:41:0x01b4, B:43:0x01c0, B:47:0x01f4, B:49:0x01ff, B:52:0x020c, B:55:0x021a, B:58:0x0225, B:60:0x0229, B:63:0x024a, B:65:0x024f, B:67:0x026e, B:71:0x0281, B:73:0x02ad, B:76:0x02b5, B:78:0x02c4, B:79:0x03aa, B:81:0x03d6, B:82:0x03d9, B:84:0x0402, B:88:0x04cb, B:89:0x04ce, B:90:0x054b, B:95:0x0417, B:97:0x043c, B:99:0x0444, B:101:0x044a, B:105:0x045d, B:106:0x0470, B:109:0x047c, B:111:0x048a, B:122:0x049b, B:113:0x04ae, B:115:0x04b4, B:116:0x04bc, B:118:0x04c2, B:125:0x0468, B:130:0x0428, B:131:0x02d5, B:133:0x0300, B:134:0x0311, B:136:0x0318, B:138:0x031e, B:140:0x0328, B:142:0x032e, B:144:0x0334, B:146:0x033a, B:148:0x033f, B:151:0x0363, B:156:0x0367, B:157:0x037b, B:158:0x038b, B:159:0x039b, B:160:0x04e4, B:162:0x0514, B:163:0x0517, B:164:0x052d, B:166:0x0531, B:167:0x025e, B:170:0x01d8, B:176:0x00c6, B:178:0x00ca, B:181:0x00db, B:183:0x00ec, B:185:0x00f6, B:189:0x00fe), top: B:23:0x00a8, inners: #0, #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0417 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzL(zzq zzqVar) {
        long j;
        zzh zzj;
        long j2;
        int i;
        zzaq zzn;
        boolean z;
        long zzc;
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        long j3;
        boolean z2;
        SQLiteDatabase zzh;
        String[] strArr;
        int delete;
        zzaB().zzg();
        zzB();
        Preconditions.checkNotNull(zzqVar);
        Preconditions.checkNotEmpty(zzqVar.zza);
        if (zzak(zzqVar)) {
            zzak zzakVar = this.zze;
            zzal(zzakVar);
            zzh zzj2 = zzakVar.zzj(zzqVar.zza);
            if (zzj2 != null && TextUtils.isEmpty(zzj2.zzA()) && !TextUtils.isEmpty(zzqVar.zzb)) {
                zzj2.zzN(0L);
                zzak zzakVar2 = this.zze;
                zzal(zzakVar2);
                zzakVar2.zzD(zzj2);
                zzfu zzfuVar = this.zzc;
                zzal(zzfuVar);
                zzfuVar.zzm(zzqVar.zza);
            }
            if (!zzqVar.zzh) {
                zzd(zzqVar);
                return;
            }
            long j4 = zzqVar.zzm;
            if (j4 == 0) {
                j4 = zzax().currentTimeMillis();
            }
            long j5 = j4;
            this.zzn.zzg().zzd();
            int i2 = zzqVar.zzn;
            if (i2 != 0 && i2 != 1) {
                zzaA().zzk().zzc("Incorrect app type, assuming installed app. appId, appType", zzet.zzn(zzqVar.zza), Integer.valueOf(i2));
                i2 = 0;
            }
            zzak zzakVar3 = this.zze;
            zzal(zzakVar3);
            zzakVar3.zzw();
            try {
                zzak zzakVar4 = this.zze;
                zzal(zzakVar4);
                zzlm zzp = zzakVar4.zzp(zzqVar.zza, "_npa");
                if (zzp != null && !"auto".equals(zzp.zzb)) {
                    j = 1;
                    zzak zzakVar5 = this.zze;
                    zzal(zzakVar5);
                    zzj = zzakVar5.zzj((String) Preconditions.checkNotNull(zzqVar.zza));
                    if (zzj == null) {
                        j2 = j;
                        if (zzv().zzao(zzqVar.zzb, zzj.zzA(), zzqVar.zzq, zzj.zzt())) {
                            zzaA().zzk().zzb("New GMP App Id passed in. Removing cached database data. appId", zzet.zzn(zzj.zzv()));
                            zzak zzakVar6 = this.zze;
                            zzal(zzakVar6);
                            String zzv = zzj.zzv();
                            zzakVar6.zzW();
                            zzakVar6.zzg();
                            Preconditions.checkNotEmpty(zzv);
                            try {
                                zzh = zzakVar6.zzh();
                                strArr = new String[]{zzv};
                                delete = zzh.delete("events", "app_id=?", strArr) + zzh.delete("user_attributes", "app_id=?", strArr) + zzh.delete("conditional_properties", "app_id=?", strArr) + zzh.delete("apps", "app_id=?", strArr) + zzh.delete("raw_events", "app_id=?", strArr) + zzh.delete("raw_events_metadata", "app_id=?", strArr) + zzh.delete("event_filters", "app_id=?", strArr) + zzh.delete("property_filters", "app_id=?", strArr) + zzh.delete("audience_filter_values", "app_id=?", strArr) + zzh.delete("consent_settings", "app_id=?", strArr);
                                zzpk.zzc();
                                i = i2;
                            } catch (SQLiteException e) {
                                e = e;
                                i = i2;
                            }
                            try {
                                if (zzakVar6.zzt.zzf().zzs(null, zzeg.zzat)) {
                                    delete += zzh.delete("default_event_params", "app_id=?", strArr);
                                }
                                if (delete > 0) {
                                    zzakVar6.zzt.zzaA().zzj().zzc("Deleted application data. app, records", zzv, Integer.valueOf(delete));
                                }
                            } catch (SQLiteException e2) {
                                e = e2;
                                zzakVar6.zzt.zzaA().zzd().zzc("Error deleting application data. appId, error", zzet.zzn(zzv), e);
                                zzj = null;
                                if (zzj != null) {
                                }
                                zzd(zzqVar);
                                if (i != 0) {
                                }
                                if (zzn != null) {
                                }
                                zzak zzakVar7 = this.zze;
                                zzal(zzakVar7);
                                zzakVar7.zzC();
                                zzak zzakVar8 = this.zze;
                                zzal(zzakVar8);
                                zzakVar8.zzx();
                            }
                            zzj = null;
                            if (zzj != null) {
                                boolean z3 = (zzj.zzb() == -2147483648L || zzj.zzb() == zzqVar.zzj) ? false : true;
                                String zzy = zzj.zzy();
                                if (z3 | ((zzj.zzb() != -2147483648L || zzy == null || zzy.equals(zzqVar.zzc)) ? false : true)) {
                                    Bundle bundle = new Bundle();
                                    bundle.putString("_pv", zzy);
                                    zzau zzauVar = new zzau("_au", new zzas(bundle), "auto", j5);
                                    j5 = j5;
                                    zzE(zzauVar, zzqVar);
                                }
                            }
                            zzd(zzqVar);
                            if (i != 0) {
                                zzak zzakVar9 = this.zze;
                                zzal(zzakVar9);
                                zzn = zzakVar9.zzn(zzqVar.zza, "_f");
                                z = false;
                            } else {
                                zzak zzakVar10 = this.zze;
                                zzal(zzakVar10);
                                zzn = zzakVar10.zzn(zzqVar.zza, "_v");
                                z = true;
                            }
                            if (zzn != null) {
                                long j6 = ((j5 / 3600000) + j2) * 3600000;
                                if (z) {
                                    zzW(new zzlk("_fvt", j5, Long.valueOf(j6), "auto"), zzqVar);
                                    zzaB().zzg();
                                    zzB();
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("_c", 1L);
                                    bundle2.putLong("_r", 1L);
                                    bundle2.putLong("_et", 1L);
                                    if (zzqVar.zzp) {
                                        bundle2.putLong("_dac", 1L);
                                    }
                                    zzG(new zzau("_v", new zzas(bundle2), "auto", j5), zzqVar);
                                } else {
                                    zzW(new zzlk("_fot", j5, Long.valueOf(j6), "auto"), zzqVar);
                                    zzaB().zzg();
                                    zzfl zzflVar = (zzfl) Preconditions.checkNotNull(this.zzm);
                                    String str = zzqVar.zza;
                                    if (str != null && !str.isEmpty()) {
                                        zzflVar.zza.zzaB().zzg();
                                        if (!zzflVar.zza()) {
                                            zzflVar.zza.zzaA().zzi().zza("Install Referrer Reporter is not available");
                                        } else {
                                            zzfk zzfkVar = new zzfk(zzflVar, str);
                                            zzflVar.zza.zzaB().zzg();
                                            Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                                            intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                                            PackageManager packageManager = zzflVar.zza.zzaw().getPackageManager();
                                            if (packageManager == null) {
                                                zzflVar.zza.zzaA().zzm().zza("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                                            } else {
                                                List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
                                                if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                                                    zzflVar.zza.zzaA().zzi().zza("Play Service for fetching Install Referrer is unavailable on device");
                                                } else {
                                                    ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                                                    if (serviceInfo != null) {
                                                        String str2 = serviceInfo.packageName;
                                                        if (serviceInfo.name == null || !"com.android.vending".equals(str2) || !zzflVar.zza()) {
                                                            zzflVar.zza.zzaA().zzk().zza("Play Store version 8.3.73 or higher required for Install Referrer");
                                                        } else {
                                                            try {
                                                                zzflVar.zza.zzaA().zzj().zzb("Install Referrer Service is", ConnectionTracker.getInstance().bindService(zzflVar.zza.zzaw(), new Intent(intent), zzfkVar, 1) ? "available" : "not available");
                                                            } catch (RuntimeException e3) {
                                                                zzflVar.zza.zzaA().zzd().zzb("Exception occurred while binding to Install Referrer Service", e3.getMessage());
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        zzaB().zzg();
                                        zzB();
                                        Bundle bundle3 = new Bundle();
                                        long j7 = j2;
                                        bundle3.putLong("_c", j7);
                                        bundle3.putLong("_r", j7);
                                        bundle3.putLong("_uwa", 0L);
                                        bundle3.putLong("_pfo", 0L);
                                        bundle3.putLong("_sys", 0L);
                                        bundle3.putLong("_sysu", 0L);
                                        bundle3.putLong("_et", j7);
                                        if (zzqVar.zzp) {
                                            bundle3.putLong("_dac", j7);
                                        }
                                        String str3 = (String) Preconditions.checkNotNull(zzqVar.zza);
                                        zzak zzakVar11 = this.zze;
                                        zzal(zzakVar11);
                                        Preconditions.checkNotEmpty(str3);
                                        zzakVar11.zzg();
                                        zzakVar11.zzW();
                                        zzc = zzakVar11.zzc(str3, "first_open_count");
                                        if (this.zzn.zzaw().getPackageManager() == null) {
                                            try {
                                                packageInfo = Wrappers.packageManager(this.zzn.zzaw()).getPackageInfo(str3, 0);
                                            } catch (PackageManager.NameNotFoundException e4) {
                                                zzaA().zzd().zzc("Package info is null, first open report might be inaccurate. appId", zzet.zzn(str3), e4);
                                                packageInfo = null;
                                            }
                                            if (packageInfo != null) {
                                                long j8 = packageInfo.firstInstallTime;
                                                if (j8 != 0) {
                                                    if (j8 != packageInfo.lastUpdateTime) {
                                                        applicationInfo = null;
                                                        if (!zzg().zzs(null, zzeg.zzad)) {
                                                            bundle3.putLong("_uwa", 1L);
                                                        } else if (zzc == 0) {
                                                            bundle3.putLong("_uwa", 1L);
                                                            z2 = false;
                                                            zzc = 0;
                                                        }
                                                        z2 = false;
                                                    } else {
                                                        applicationInfo = null;
                                                        z2 = true;
                                                    }
                                                    zzW(new zzlk("_fi", j5, Long.valueOf(true != z2 ? 0L : 1L), "auto"), zzqVar);
                                                    applicationInfo = Wrappers.packageManager(this.zzn.zzaw()).getApplicationInfo(str3, 0);
                                                    if (applicationInfo != null) {
                                                        if ((applicationInfo.flags & 1) != 0) {
                                                            j3 = 1;
                                                            bundle3.putLong("_sys", 1L);
                                                        } else {
                                                            j3 = 1;
                                                        }
                                                        if ((applicationInfo.flags & 128) != 0) {
                                                            bundle3.putLong("_sysu", j3);
                                                        }
                                                    }
                                                }
                                            }
                                            applicationInfo = null;
                                            applicationInfo = Wrappers.packageManager(this.zzn.zzaw()).getApplicationInfo(str3, 0);
                                            if (applicationInfo != null) {
                                            }
                                        } else {
                                            zzaA().zzd().zzb("PackageManager is null, first open report might be inaccurate. appId", zzet.zzn(str3));
                                        }
                                        if (zzc >= 0) {
                                            bundle3.putLong("_pfo", zzc);
                                        }
                                        zzG(new zzau("_f", new zzas(bundle3), "auto", j5), zzqVar);
                                    }
                                    zzflVar.zza.zzaA().zzm().zza("Install Referrer Reporter was called with invalid app package name");
                                    zzaB().zzg();
                                    zzB();
                                    Bundle bundle32 = new Bundle();
                                    long j72 = j2;
                                    bundle32.putLong("_c", j72);
                                    bundle32.putLong("_r", j72);
                                    bundle32.putLong("_uwa", 0L);
                                    bundle32.putLong("_pfo", 0L);
                                    bundle32.putLong("_sys", 0L);
                                    bundle32.putLong("_sysu", 0L);
                                    bundle32.putLong("_et", j72);
                                    if (zzqVar.zzp) {
                                    }
                                    String str32 = (String) Preconditions.checkNotNull(zzqVar.zza);
                                    zzak zzakVar112 = this.zze;
                                    zzal(zzakVar112);
                                    Preconditions.checkNotEmpty(str32);
                                    zzakVar112.zzg();
                                    zzakVar112.zzW();
                                    zzc = zzakVar112.zzc(str32, "first_open_count");
                                    if (this.zzn.zzaw().getPackageManager() == null) {
                                    }
                                    if (zzc >= 0) {
                                    }
                                    zzG(new zzau("_f", new zzas(bundle32), "auto", j5), zzqVar);
                                }
                            } else if (zzqVar.zzi) {
                                zzG(new zzau("_cd", new zzas(new Bundle()), "auto", j5), zzqVar);
                            }
                            zzak zzakVar72 = this.zze;
                            zzal(zzakVar72);
                            zzakVar72.zzC();
                            zzak zzakVar82 = this.zze;
                            zzal(zzakVar82);
                            zzakVar82.zzx();
                        }
                    } else {
                        j2 = j;
                    }
                    i = i2;
                    if (zzj != null) {
                    }
                    zzd(zzqVar);
                    if (i != 0) {
                    }
                    if (zzn != null) {
                    }
                    zzak zzakVar722 = this.zze;
                    zzal(zzakVar722);
                    zzakVar722.zzC();
                    zzak zzakVar822 = this.zze;
                    zzal(zzakVar822);
                    zzakVar822.zzx();
                }
                if (zzqVar.zzr != null) {
                    j = 1;
                    zzlk zzlkVar = new zzlk("_npa", j5, Long.valueOf(true != zzqVar.zzr.booleanValue() ? 0L : 1L), "auto");
                    if (zzp == null || !zzp.zze.equals(zzlkVar.zzd)) {
                        zzW(zzlkVar, zzqVar);
                    }
                } else {
                    j = 1;
                    if (zzp != null) {
                        zzP("_npa", zzqVar);
                    }
                }
                zzak zzakVar52 = this.zze;
                zzal(zzakVar52);
                zzj = zzakVar52.zzj((String) Preconditions.checkNotNull(zzqVar.zza));
                if (zzj == null) {
                }
                i = i2;
                if (zzj != null) {
                }
                zzd(zzqVar);
                if (i != 0) {
                }
                if (zzn != null) {
                }
                zzak zzakVar7222 = this.zze;
                zzal(zzakVar7222);
                zzakVar7222.zzC();
                zzak zzakVar8222 = this.zze;
                zzal(zzakVar8222);
                zzakVar8222.zzx();
            } catch (Throwable th) {
                zzak zzakVar12 = this.zze;
                zzal(zzakVar12);
                zzakVar12.zzx();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzM() {
        this.zzr++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzN(zzac zzacVar) {
        zzq zzac = zzac((String) Preconditions.checkNotNull(zzacVar.zza));
        if (zzac != null) {
            zzO(zzacVar, zzac);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzO(zzac zzacVar, zzq zzqVar) {
        Preconditions.checkNotNull(zzacVar);
        Preconditions.checkNotEmpty(zzacVar.zza);
        Preconditions.checkNotNull(zzacVar.zzc);
        Preconditions.checkNotEmpty(zzacVar.zzc.zzb);
        zzaB().zzg();
        zzB();
        if (zzak(zzqVar)) {
            if (zzqVar.zzh) {
                zzak zzakVar = this.zze;
                zzal(zzakVar);
                zzakVar.zzw();
                try {
                    zzd(zzqVar);
                    String str = (String) Preconditions.checkNotNull(zzacVar.zza);
                    zzak zzakVar2 = this.zze;
                    zzal(zzakVar2);
                    zzac zzk = zzakVar2.zzk(str, zzacVar.zzc.zzb);
                    if (zzk != null) {
                        zzaA().zzc().zzc("Removing conditional user property", zzacVar.zza, this.zzn.zzj().zzf(zzacVar.zzc.zzb));
                        zzak zzakVar3 = this.zze;
                        zzal(zzakVar3);
                        zzakVar3.zza(str, zzacVar.zzc.zzb);
                        if (zzk.zze) {
                            zzak zzakVar4 = this.zze;
                            zzal(zzakVar4);
                            zzakVar4.zzA(str, zzacVar.zzc.zzb);
                        }
                        zzau zzauVar = zzacVar.zzk;
                        if (zzauVar != null) {
                            zzas zzasVar = zzauVar.zzb;
                            zzY((zzau) Preconditions.checkNotNull(zzv().zzz(str, ((zzau) Preconditions.checkNotNull(zzacVar.zzk)).zza, zzasVar != null ? zzasVar.zzc() : null, zzk.zzb, zzacVar.zzk.zzd, true, true)), zzqVar);
                        }
                    } else {
                        zzaA().zzk().zzc("Conditional user property doesn't exist", zzet.zzn(zzacVar.zza), this.zzn.zzj().zzf(zzacVar.zzc.zzb));
                    }
                    zzak zzakVar5 = this.zze;
                    zzal(zzakVar5);
                    zzakVar5.zzC();
                    zzak zzakVar6 = this.zze;
                    zzal(zzakVar6);
                    zzakVar6.zzx();
                    return;
                } catch (Throwable th) {
                    zzak zzakVar7 = this.zze;
                    zzal(zzakVar7);
                    zzakVar7.zzx();
                    throw th;
                }
            }
            zzd(zzqVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzP(String str, zzq zzqVar) {
        zzaB().zzg();
        zzB();
        if (zzak(zzqVar)) {
            if (!zzqVar.zzh) {
                zzd(zzqVar);
                return;
            }
            if (!"_npa".equals(str) || zzqVar.zzr == null) {
                zzaA().zzc().zzb("Removing user property", this.zzn.zzj().zzf(str));
                zzak zzakVar = this.zze;
                zzal(zzakVar);
                zzakVar.zzw();
                try {
                    zzd(zzqVar);
                    if ("_id".equals(str)) {
                        zzak zzakVar2 = this.zze;
                        zzal(zzakVar2);
                        zzakVar2.zzA((String) Preconditions.checkNotNull(zzqVar.zza), "_lair");
                    }
                    zzak zzakVar3 = this.zze;
                    zzal(zzakVar3);
                    zzakVar3.zzA((String) Preconditions.checkNotNull(zzqVar.zza), str);
                    zzak zzakVar4 = this.zze;
                    zzal(zzakVar4);
                    zzakVar4.zzC();
                    zzaA().zzc().zzb("User property removed", this.zzn.zzj().zzf(str));
                    zzak zzakVar5 = this.zze;
                    zzal(zzakVar5);
                    zzakVar5.zzx();
                    return;
                } catch (Throwable th) {
                    zzak zzakVar6 = this.zze;
                    zzal(zzakVar6);
                    zzakVar6.zzx();
                    throw th;
                }
            }
            zzaA().zzc().zza("Falling back to manifest metadata value for ad personalization");
            zzW(new zzlk("_npa", zzax().currentTimeMillis(), Long.valueOf(true != zzqVar.zzr.booleanValue() ? 0L : 1L), "auto"), zzqVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzQ(zzq zzqVar) {
        if (this.zzy != null) {
            ArrayList arrayList = new ArrayList();
            this.zzz = arrayList;
            arrayList.addAll(this.zzy);
        }
        zzak zzakVar = this.zze;
        zzal(zzakVar);
        String str = (String) Preconditions.checkNotNull(zzqVar.zza);
        Preconditions.checkNotEmpty(str);
        zzakVar.zzg();
        zzakVar.zzW();
        try {
            SQLiteDatabase zzh = zzakVar.zzh();
            String[] strArr = {str};
            int delete = zzh.delete("apps", "app_id=?", strArr) + zzh.delete("events", "app_id=?", strArr) + zzh.delete("user_attributes", "app_id=?", strArr) + zzh.delete("conditional_properties", "app_id=?", strArr) + zzh.delete("raw_events", "app_id=?", strArr) + zzh.delete("raw_events_metadata", "app_id=?", strArr) + zzh.delete("queue", "app_id=?", strArr) + zzh.delete("audience_filter_values", "app_id=?", strArr) + zzh.delete("main_event_params", "app_id=?", strArr) + zzh.delete("default_event_params", "app_id=?", strArr);
            if (delete > 0) {
                zzakVar.zzt.zzaA().zzj().zzc("Reset analytics data. app, records", str, Integer.valueOf(delete));
            }
        } catch (SQLiteException e) {
            zzakVar.zzt.zzaA().zzd().zzc("Error resetting analytics data. appId, error", zzet.zzn(str), e);
        }
        if (zzqVar.zzh) {
            zzL(zzqVar);
        }
    }

    public final void zzR(String str, zzir zzirVar) {
        zzaB().zzg();
        String str2 = this.zzE;
        if (str2 == null || str2.equals(str) || zzirVar != null) {
            this.zzE = str;
            this.zzD = zzirVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzS() {
        zzaB().zzg();
        zzak zzakVar = this.zze;
        zzal(zzakVar);
        zzakVar.zzz();
        if (this.zzk.zzc.zza() == 0) {
            this.zzk.zzc.zzb(zzax().currentTimeMillis());
        }
        zzag();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzT(zzac zzacVar) {
        zzq zzac = zzac((String) Preconditions.checkNotNull(zzacVar.zza));
        if (zzac != null) {
            zzU(zzacVar, zzac);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzU(zzac zzacVar, zzq zzqVar) {
        Preconditions.checkNotNull(zzacVar);
        Preconditions.checkNotEmpty(zzacVar.zza);
        Preconditions.checkNotNull(zzacVar.zzb);
        Preconditions.checkNotNull(zzacVar.zzc);
        Preconditions.checkNotEmpty(zzacVar.zzc.zzb);
        zzaB().zzg();
        zzB();
        if (zzak(zzqVar)) {
            if (!zzqVar.zzh) {
                zzd(zzqVar);
                return;
            }
            zzac zzacVar2 = new zzac(zzacVar);
            boolean z = false;
            zzacVar2.zze = false;
            zzak zzakVar = this.zze;
            zzal(zzakVar);
            zzakVar.zzw();
            try {
                zzak zzakVar2 = this.zze;
                zzal(zzakVar2);
                zzac zzk = zzakVar2.zzk((String) Preconditions.checkNotNull(zzacVar2.zza), zzacVar2.zzc.zzb);
                if (zzk != null && !zzk.zzb.equals(zzacVar2.zzb)) {
                    zzaA().zzk().zzd("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.zzn.zzj().zzf(zzacVar2.zzc.zzb), zzacVar2.zzb, zzk.zzb);
                }
                if (zzk == null || !zzk.zze) {
                    if (TextUtils.isEmpty(zzacVar2.zzf)) {
                        zzlk zzlkVar = zzacVar2.zzc;
                        zzacVar2.zzc = new zzlk(zzlkVar.zzb, zzacVar2.zzd, zzlkVar.zza(), zzacVar2.zzc.zzf);
                        zzacVar2.zze = true;
                        z = true;
                    }
                } else {
                    zzacVar2.zzb = zzk.zzb;
                    zzacVar2.zzd = zzk.zzd;
                    zzacVar2.zzh = zzk.zzh;
                    zzacVar2.zzf = zzk.zzf;
                    zzacVar2.zzi = zzk.zzi;
                    zzacVar2.zze = true;
                    zzlk zzlkVar2 = zzacVar2.zzc;
                    zzacVar2.zzc = new zzlk(zzlkVar2.zzb, zzk.zzc.zzc, zzlkVar2.zza(), zzk.zzc.zzf);
                }
                if (zzacVar2.zze) {
                    zzlk zzlkVar3 = zzacVar2.zzc;
                    zzlm zzlmVar = new zzlm((String) Preconditions.checkNotNull(zzacVar2.zza), zzacVar2.zzb, zzlkVar3.zzb, zzlkVar3.zzc, Preconditions.checkNotNull(zzlkVar3.zza()));
                    zzak zzakVar3 = this.zze;
                    zzal(zzakVar3);
                    if (zzakVar3.zzL(zzlmVar)) {
                        zzaA().zzc().zzd("User property updated immediately", zzacVar2.zza, this.zzn.zzj().zzf(zzlmVar.zzc), zzlmVar.zze);
                    } else {
                        zzaA().zzd().zzd("(2)Too many active user properties, ignoring", zzet.zzn(zzacVar2.zza), this.zzn.zzj().zzf(zzlmVar.zzc), zzlmVar.zze);
                    }
                    if (z && zzacVar2.zzi != null) {
                        zzY(new zzau(zzacVar2.zzi, zzacVar2.zzd), zzqVar);
                    }
                }
                zzak zzakVar4 = this.zze;
                zzal(zzakVar4);
                if (zzakVar4.zzK(zzacVar2)) {
                    zzaA().zzc().zzd("Conditional property added", zzacVar2.zza, this.zzn.zzj().zzf(zzacVar2.zzc.zzb), zzacVar2.zzc.zza());
                } else {
                    zzaA().zzd().zzd("Too many conditional properties, ignoring", zzet.zzn(zzacVar2.zza), this.zzn.zzj().zzf(zzacVar2.zzc.zzb), zzacVar2.zzc.zza());
                }
                zzak zzakVar5 = this.zze;
                zzal(zzakVar5);
                zzakVar5.zzC();
                zzak zzakVar6 = this.zze;
                zzal(zzakVar6);
                zzakVar6.zzx();
            } catch (Throwable th) {
                zzak zzakVar7 = this.zze;
                zzal(zzakVar7);
                zzakVar7.zzx();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzV(String str, zzhb zzhbVar) {
        zzaB().zzg();
        zzB();
        this.zzB.put(str, zzhbVar);
        zzak zzakVar = this.zze;
        zzal(zzakVar);
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(zzhbVar);
        zzakVar.zzg();
        zzakVar.zzW();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", zzhbVar.zzi());
        try {
            if (zzakVar.zzh().insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                zzakVar.zzt.zzaA().zzd().zzb("Failed to insert/update consent setting (got -1). appId", zzet.zzn(str));
            }
        } catch (SQLiteException e) {
            zzakVar.zzt.zzaA().zzd().zzc("Error storing consent setting. appId, error", zzet.zzn(str), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzW(zzlk zzlkVar, zzq zzqVar) {
        long j;
        zzaB().zzg();
        zzB();
        if (zzak(zzqVar)) {
            if (!zzqVar.zzh) {
                zzd(zzqVar);
                return;
            }
            int zzl = zzv().zzl(zzlkVar.zzb);
            if (zzl != 0) {
                zzlp zzv = zzv();
                String str = zzlkVar.zzb;
                zzg();
                String zzD = zzv.zzD(str, 24, true);
                String str2 = zzlkVar.zzb;
                zzv().zzO(this.zzF, zzqVar.zza, zzl, "_ev", zzD, str2 != null ? str2.length() : 0);
                return;
            }
            int zzd = zzv().zzd(zzlkVar.zzb, zzlkVar.zza());
            if (zzd != 0) {
                zzlp zzv2 = zzv();
                String str3 = zzlkVar.zzb;
                zzg();
                String zzD2 = zzv2.zzD(str3, 24, true);
                Object zza = zzlkVar.zza();
                if (zza != null && ((zza instanceof String) || (zza instanceof CharSequence))) {
                    r6 = zza.toString().length();
                }
                zzv().zzO(this.zzF, zzqVar.zza, zzd, "_ev", zzD2, r6);
                return;
            }
            Object zzB = zzv().zzB(zzlkVar.zzb, zzlkVar.zza());
            if (zzB == null) {
                return;
            }
            if ("_sid".equals(zzlkVar.zzb)) {
                long j2 = zzlkVar.zzc;
                String str4 = zzlkVar.zzf;
                String str5 = (String) Preconditions.checkNotNull(zzqVar.zza);
                zzak zzakVar = this.zze;
                zzal(zzakVar);
                zzlm zzp = zzakVar.zzp(str5, "_sno");
                if (zzp != null) {
                    Object obj = zzp.zze;
                    if (obj instanceof Long) {
                        j = ((Long) obj).longValue();
                        zzW(new zzlk("_sno", j2, Long.valueOf(j + 1), str4), zzqVar);
                    }
                }
                if (zzp != null) {
                    zzaA().zzk().zzb("Retrieved last session number from database does not contain a valid (long) value", zzp.zze);
                }
                zzak zzakVar2 = this.zze;
                zzal(zzakVar2);
                zzaq zzn = zzakVar2.zzn(str5, "_s");
                if (zzn != null) {
                    j = zzn.zzc;
                    zzaA().zzj().zzb("Backfill the session number. Last used session number", Long.valueOf(j));
                } else {
                    j = 0;
                }
                zzW(new zzlk("_sno", j2, Long.valueOf(j + 1), str4), zzqVar);
            }
            zzlm zzlmVar = new zzlm((String) Preconditions.checkNotNull(zzqVar.zza), (String) Preconditions.checkNotNull(zzlkVar.zzf), zzlkVar.zzb, zzlkVar.zzc, zzB);
            zzaA().zzj().zzc("Setting user property", this.zzn.zzj().zzf(zzlmVar.zzc), zzB);
            zzak zzakVar3 = this.zze;
            zzal(zzakVar3);
            zzakVar3.zzw();
            try {
                if ("_id".equals(zzlmVar.zzc)) {
                    zzak zzakVar4 = this.zze;
                    zzal(zzakVar4);
                    zzlm zzp2 = zzakVar4.zzp(zzqVar.zza, "_id");
                    if (zzp2 != null && !zzlmVar.zze.equals(zzp2.zze)) {
                        zzak zzakVar5 = this.zze;
                        zzal(zzakVar5);
                        zzakVar5.zzA(zzqVar.zza, "_lair");
                    }
                }
                zzd(zzqVar);
                zzak zzakVar6 = this.zze;
                zzal(zzakVar6);
                boolean zzL = zzakVar6.zzL(zzlmVar);
                if (zzg().zzs(null, zzeg.zzaH) && "_sid".equals(zzlkVar.zzb)) {
                    zzlj zzljVar = this.zzi;
                    zzal(zzljVar);
                    long zzd2 = zzljVar.zzd(zzqVar.zzx);
                    zzak zzakVar7 = this.zze;
                    zzal(zzakVar7);
                    zzh zzj = zzakVar7.zzj(zzqVar.zza);
                    if (zzj != null) {
                        zzj.zzaj(zzd2);
                        if (zzj.zzao()) {
                            zzak zzakVar8 = this.zze;
                            zzal(zzakVar8);
                            zzakVar8.zzD(zzj);
                        }
                    }
                }
                zzak zzakVar9 = this.zze;
                zzal(zzakVar9);
                zzakVar9.zzC();
                if (!zzL) {
                    zzaA().zzd().zzc("Too many unique user properties are set. Ignoring user property", this.zzn.zzj().zzf(zzlmVar.zzc), zzlmVar.zze);
                    zzv().zzO(this.zzF, zzqVar.zza, 9, null, null, 0);
                }
                zzak zzakVar10 = this.zze;
                zzal(zzakVar10);
                zzakVar10.zzx();
            } catch (Throwable th) {
                zzak zzakVar11 = this.zze;
                zzal(zzakVar11);
                zzakVar11.zzx();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x052b, code lost:
    
        if (r3 == null) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012e, code lost:
    
        if (r10 == null) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02bc A[Catch: all -> 0x0290, TRY_ENTER, TryCatch #13 {all -> 0x0290, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:35:0x00bd, B:39:0x00e0, B:41:0x00f1, B:67:0x013a, B:70:0x0162, B:73:0x016a, B:82:0x02bf, B:84:0x02c5, B:86:0x02d1, B:87:0x02d5, B:89:0x02db, B:92:0x02ef, B:95:0x02f8, B:97:0x02fe, B:101:0x0323, B:102:0x0313, B:105:0x031d, B:111:0x0326, B:113:0x0341, B:116:0x0351, B:118:0x0375, B:120:0x03ad, B:122:0x03b2, B:124:0x03ba, B:125:0x03bd, B:127:0x03c2, B:128:0x03c5, B:130:0x03d1, B:132:0x03e7, B:135:0x03ed, B:137:0x03fc, B:138:0x040d, B:140:0x0422, B:142:0x042f, B:143:0x0444, B:145:0x044f, B:146:0x0458, B:148:0x043d, B:149:0x04a7, B:181:0x028b, B:195:0x04c1, B:196:0x04c4, B:190:0x02bc, B:240:0x04c5, B:247:0x0501, B:249:0x052e, B:251:0x0534, B:253:0x053f, B:256:0x050f, B:266:0x054a, B:267:0x054d), top: B:2:0x0010, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04c1 A[Catch: all -> 0x0290, TryCatch #13 {all -> 0x0290, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:35:0x00bd, B:39:0x00e0, B:41:0x00f1, B:67:0x013a, B:70:0x0162, B:73:0x016a, B:82:0x02bf, B:84:0x02c5, B:86:0x02d1, B:87:0x02d5, B:89:0x02db, B:92:0x02ef, B:95:0x02f8, B:97:0x02fe, B:101:0x0323, B:102:0x0313, B:105:0x031d, B:111:0x0326, B:113:0x0341, B:116:0x0351, B:118:0x0375, B:120:0x03ad, B:122:0x03b2, B:124:0x03ba, B:125:0x03bd, B:127:0x03c2, B:128:0x03c5, B:130:0x03d1, B:132:0x03e7, B:135:0x03ed, B:137:0x03fc, B:138:0x040d, B:140:0x0422, B:142:0x042f, B:143:0x0444, B:145:0x044f, B:146:0x0458, B:148:0x043d, B:149:0x04a7, B:181:0x028b, B:195:0x04c1, B:196:0x04c4, B:190:0x02bc, B:240:0x04c5, B:247:0x0501, B:249:0x052e, B:251:0x0534, B:253:0x053f, B:256:0x050f, B:266:0x054a, B:267:0x054d), top: B:2:0x0010, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0534 A[Catch: all -> 0x0290, TryCatch #13 {all -> 0x0290, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:35:0x00bd, B:39:0x00e0, B:41:0x00f1, B:67:0x013a, B:70:0x0162, B:73:0x016a, B:82:0x02bf, B:84:0x02c5, B:86:0x02d1, B:87:0x02d5, B:89:0x02db, B:92:0x02ef, B:95:0x02f8, B:97:0x02fe, B:101:0x0323, B:102:0x0313, B:105:0x031d, B:111:0x0326, B:113:0x0341, B:116:0x0351, B:118:0x0375, B:120:0x03ad, B:122:0x03b2, B:124:0x03ba, B:125:0x03bd, B:127:0x03c2, B:128:0x03c5, B:130:0x03d1, B:132:0x03e7, B:135:0x03ed, B:137:0x03fc, B:138:0x040d, B:140:0x0422, B:142:0x042f, B:143:0x0444, B:145:0x044f, B:146:0x0458, B:148:0x043d, B:149:0x04a7, B:181:0x028b, B:195:0x04c1, B:196:0x04c4, B:190:0x02bc, B:240:0x04c5, B:247:0x0501, B:249:0x052e, B:251:0x0534, B:253:0x053f, B:256:0x050f, B:266:0x054a, B:267:0x054d), top: B:2:0x0010, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0136 A[Catch: all -> 0x0034, TryCatch #14 {all -> 0x0034, blocks: (B:6:0x0021, B:13:0x003e, B:18:0x0056, B:22:0x0067, B:26:0x0082, B:31:0x00b4, B:38:0x00c9, B:44:0x00f7, B:50:0x010c, B:51:0x0131, B:61:0x0136, B:62:0x0139, B:80:0x019c), top: B:4:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02c5 A[Catch: all -> 0x0290, TryCatch #13 {all -> 0x0290, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:35:0x00bd, B:39:0x00e0, B:41:0x00f1, B:67:0x013a, B:70:0x0162, B:73:0x016a, B:82:0x02bf, B:84:0x02c5, B:86:0x02d1, B:87:0x02d5, B:89:0x02db, B:92:0x02ef, B:95:0x02f8, B:97:0x02fe, B:101:0x0323, B:102:0x0313, B:105:0x031d, B:111:0x0326, B:113:0x0341, B:116:0x0351, B:118:0x0375, B:120:0x03ad, B:122:0x03b2, B:124:0x03ba, B:125:0x03bd, B:127:0x03c2, B:128:0x03c5, B:130:0x03d1, B:132:0x03e7, B:135:0x03ed, B:137:0x03fc, B:138:0x040d, B:140:0x0422, B:142:0x042f, B:143:0x0444, B:145:0x044f, B:146:0x0458, B:148:0x043d, B:149:0x04a7, B:181:0x028b, B:195:0x04c1, B:196:0x04c4, B:190:0x02bc, B:240:0x04c5, B:247:0x0501, B:249:0x052e, B:251:0x0534, B:253:0x053f, B:256:0x050f, B:266:0x054a, B:267:0x054d), top: B:2:0x0010, inners: #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzX() {
        boolean z;
        Boolean zzj;
        Cursor cursor;
        zzak zzakVar;
        long zzz;
        Cursor cursor2;
        String str;
        Cursor cursor3;
        int i;
        Cursor cursor4;
        List list;
        String str2;
        String str3;
        Cursor cursor5;
        byte[] blob;
        zzlj zzljVar;
        Cursor cursor6;
        zzaB().zzg();
        zzB();
        int i2 = 1;
        this.zzv = true;
        int i3 = 0;
        try {
            this.zzn.zzay();
            zzj = this.zzn.zzt().zzj();
        } catch (Throwable th) {
            th = th;
            z = false;
            this.zzv = z;
            zzae();
            throw th;
        }
        try {
            if (zzj == null) {
                zzaA().zzk().zza("Upload data called on the client side before use of service was decided");
                this.zzv = false;
            } else if (zzj.booleanValue()) {
                zzaA().zzd().zza("Upload called in the client side when service should be used");
                this.zzv = false;
            } else if (this.zza > 0) {
                zzag();
                this.zzv = false;
            } else {
                zzaB().zzg();
                if (this.zzy != null) {
                    zzaA().zzj().zza("Uploading requested multiple times");
                    this.zzv = false;
                } else {
                    zzez zzezVar = this.zzd;
                    zzal(zzezVar);
                    if (zzezVar.zza()) {
                        long currentTimeMillis = zzax().currentTimeMillis();
                        Cursor cursor7 = null;
                        int zze = zzg().zze(null, zzeg.zzR);
                        zzg();
                        long zzz2 = currentTimeMillis - zzag.zzz();
                        for (int i4 = 0; i4 < zze && zzah(null, zzz2); i4++) {
                        }
                        long zza = this.zzk.zzc.zza();
                        if (zza != 0) {
                            zzaA().zzc().zzb("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(currentTimeMillis - zza)));
                        }
                        zzak zzakVar2 = this.zze;
                        zzal(zzakVar2);
                        String zzr = zzakVar2.zzr();
                        long j = -1;
                        if (TextUtils.isEmpty(zzr)) {
                            try {
                                this.zzA = -1L;
                                zzakVar = this.zze;
                                zzal(zzakVar);
                                zzg();
                                zzz = currentTimeMillis - zzag.zzz();
                                zzakVar.zzg();
                                zzakVar.zzW();
                            } catch (Throwable th2) {
                                th = th2;
                                cursor = null;
                            }
                            try {
                                cursor2 = zzakVar.zzh().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(zzz)});
                                try {
                                } catch (SQLiteException e) {
                                    e = e;
                                    zzakVar.zzt.zzaA().zzd().zzb("Error selecting expired configs", e);
                                }
                            } catch (SQLiteException e2) {
                                e = e2;
                                cursor2 = null;
                            } catch (Throwable th3) {
                                th = th3;
                                cursor = null;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                            if (cursor2.moveToFirst()) {
                                str = cursor2.getString(0);
                                cursor2.close();
                                if (!TextUtils.isEmpty(str)) {
                                }
                            } else {
                                zzakVar.zzt.zzaA().zzj().zza("No expired configs for apps with pending events");
                                cursor2.close();
                                str = null;
                                if (!TextUtils.isEmpty(str)) {
                                    zzak zzakVar3 = this.zze;
                                    zzal(zzakVar3);
                                    zzh zzj2 = zzakVar3.zzj(str);
                                    if (zzj2 != null) {
                                        zzD(zzj2);
                                    }
                                }
                            }
                        } else {
                            if (this.zzA == -1) {
                                zzak zzakVar4 = this.zze;
                                zzal(zzakVar4);
                                try {
                                    cursor6 = zzakVar4.zzh().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                    try {
                                        try {
                                            if (cursor6.moveToFirst()) {
                                                j = cursor6.getLong(0);
                                            }
                                        } catch (SQLiteException e3) {
                                            e = e3;
                                            zzakVar4.zzt.zzaA().zzd().zzb("Error querying raw events", e);
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        cursor7 = cursor6;
                                        if (cursor7 != null) {
                                            cursor7.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteException e4) {
                                    e = e4;
                                    cursor6 = null;
                                } catch (Throwable th5) {
                                    th = th5;
                                    if (cursor7 != null) {
                                    }
                                    throw th;
                                }
                                cursor6.close();
                                this.zzA = j;
                            }
                            int zze2 = zzg().zze(zzr, zzeg.zzg);
                            int max = Math.max(0, zzg().zze(zzr, zzeg.zzh));
                            zzak zzakVar5 = this.zze;
                            zzal(zzakVar5);
                            zzakVar5.zzg();
                            zzakVar5.zzW();
                            Preconditions.checkArgument(zze2 > 0);
                            Preconditions.checkArgument(max > 0);
                            Preconditions.checkNotEmpty(zzr);
                            try {
                                Cursor query = zzakVar5.zzh().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{zzr}, null, null, "rowid", String.valueOf(zze2));
                                try {
                                    try {
                                        if (query.moveToFirst()) {
                                            ArrayList arrayList = new ArrayList();
                                            int i5 = 0;
                                            while (true) {
                                                long j2 = query.getLong(i3);
                                                try {
                                                    blob = query.getBlob(i2);
                                                    zzljVar = zzakVar5.zzf.zzi;
                                                    zzal(zzljVar);
                                                    i = i2;
                                                } catch (IOException e5) {
                                                    e = e5;
                                                    i = i2;
                                                    cursor5 = query;
                                                }
                                                try {
                                                    try {
                                                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(blob);
                                                        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                                                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                        byte[] bArr = new byte[1024];
                                                        while (true) {
                                                            int read = gZIPInputStream.read(bArr);
                                                            if (read <= 0) {
                                                                break;
                                                            }
                                                            cursor5 = query;
                                                            try {
                                                                try {
                                                                    byteArrayOutputStream.write(bArr, 0, read);
                                                                    query = cursor5;
                                                                } catch (IOException e6) {
                                                                    e = e6;
                                                                    try {
                                                                        zzljVar.zzt.zzaA().zzd().zzb("Failed to ungzip content", e);
                                                                        throw e;
                                                                        break;
                                                                    } catch (IOException e7) {
                                                                        e = e7;
                                                                        zzakVar5.zzt.zzaA().zzd().zzc("Failed to unzip queued bundle. appId", zzet.zzn(zzr), e);
                                                                        if (cursor5.moveToNext()) {
                                                                            break;
                                                                        }
                                                                        i2 = i;
                                                                        query = cursor5;
                                                                        i3 = 0;
                                                                        cursor5.close();
                                                                        list = arrayList;
                                                                        if (!list.isEmpty()) {
                                                                        }
                                                                        this.zzv = false;
                                                                        zzae();
                                                                    }
                                                                }
                                                            } catch (SQLiteException e8) {
                                                                e = e8;
                                                                cursor4 = cursor5;
                                                                try {
                                                                    zzakVar5.zzt.zzaA().zzd().zzc("Error querying bundles. appId", zzet.zzn(zzr), e);
                                                                    list = Collections.EMPTY_LIST;
                                                                    if (cursor4 != null) {
                                                                    }
                                                                    if (!list.isEmpty()) {
                                                                    }
                                                                    this.zzv = false;
                                                                    zzae();
                                                                } catch (Throwable th6) {
                                                                    th = th6;
                                                                    cursor3 = cursor4;
                                                                    if (cursor3 != null) {
                                                                        cursor3.close();
                                                                    }
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                cursor3 = cursor5;
                                                                if (cursor3 != null) {
                                                                }
                                                                throw th;
                                                            }
                                                        }
                                                        gZIPInputStream.close();
                                                        byteArrayInputStream.close();
                                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                        if (!arrayList.isEmpty() && byteArray.length + i5 > max) {
                                                            cursor5 = query;
                                                            break;
                                                        }
                                                        try {
                                                            com.google.android.gms.internal.measurement.zzgc zzgcVar = (com.google.android.gms.internal.measurement.zzgc) zzlj.zzm(com.google.android.gms.internal.measurement.zzgd.zzu(), byteArray);
                                                            if (!query.isNull(2)) {
                                                                zzgcVar.zzaf(query.getInt(2));
                                                            }
                                                            i5 += byteArray.length;
                                                            arrayList.add(Pair.create((com.google.android.gms.internal.measurement.zzgd) zzgcVar.zzaD(), Long.valueOf(j2)));
                                                        } catch (IOException e9) {
                                                            zzakVar5.zzt.zzaA().zzd().zzc("Failed to merge queued bundle. appId", zzet.zzn(zzr), e9);
                                                        }
                                                        cursor5 = query;
                                                        if (cursor5.moveToNext() || i5 > max) {
                                                            break;
                                                            break;
                                                        } else {
                                                            i2 = i;
                                                            query = cursor5;
                                                            i3 = 0;
                                                        }
                                                    } catch (SQLiteException e10) {
                                                        e = e10;
                                                        cursor5 = query;
                                                        cursor4 = cursor5;
                                                        zzakVar5.zzt.zzaA().zzd().zzc("Error querying bundles. appId", zzet.zzn(zzr), e);
                                                        list = Collections.EMPTY_LIST;
                                                        if (cursor4 != null) {
                                                            cursor4.close();
                                                        }
                                                        if (!list.isEmpty()) {
                                                        }
                                                        this.zzv = false;
                                                        zzae();
                                                    }
                                                } catch (IOException e11) {
                                                    e = e11;
                                                    cursor5 = query;
                                                }
                                            }
                                            cursor5.close();
                                            list = arrayList;
                                        } else {
                                            list = Collections.EMPTY_LIST;
                                            query.close();
                                            i = 1;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        cursor5 = query;
                                    }
                                } catch (SQLiteException e12) {
                                    e = e12;
                                    i = 1;
                                }
                            } catch (SQLiteException e13) {
                                e = e13;
                                i = 1;
                                cursor4 = null;
                            } catch (Throwable th9) {
                                th = th9;
                                cursor3 = null;
                            }
                            if (!list.isEmpty()) {
                                if (zzq(zzr).zzj(zzha.AD_STORAGE)) {
                                    Iterator it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            str3 = null;
                                            break;
                                        }
                                        com.google.android.gms.internal.measurement.zzgd zzgdVar = (com.google.android.gms.internal.measurement.zzgd) ((Pair) it.next()).first;
                                        if (!zzgdVar.zzK().isEmpty()) {
                                            str3 = zzgdVar.zzK();
                                            break;
                                        }
                                    }
                                    if (str3 != null) {
                                        int i6 = 0;
                                        while (true) {
                                            if (i6 >= list.size()) {
                                                break;
                                            }
                                            com.google.android.gms.internal.measurement.zzgd zzgdVar2 = (com.google.android.gms.internal.measurement.zzgd) ((Pair) list.get(i6)).first;
                                            if (!zzgdVar2.zzK().isEmpty() && !zzgdVar2.zzK().equals(str3)) {
                                                list = list.subList(0, i6);
                                                break;
                                            }
                                            i6++;
                                        }
                                    }
                                }
                                com.google.android.gms.internal.measurement.zzga zza2 = com.google.android.gms.internal.measurement.zzgb.zza();
                                int size = list.size();
                                ArrayList arrayList2 = new ArrayList(list.size());
                                int i7 = (zzg().zzt(zzr) && zzq(zzr).zzj(zzha.AD_STORAGE)) ? i : 0;
                                boolean zzj3 = zzq(zzr).zzj(zzha.AD_STORAGE);
                                boolean zzj4 = zzq(zzr).zzj(zzha.ANALYTICS_STORAGE);
                                zzqu.zzc();
                                boolean zzs = zzg().zzs(zzr, zzeg.zzao);
                                for (int i8 = 0; i8 < size; i8++) {
                                    com.google.android.gms.internal.measurement.zzgc zzgcVar2 = (com.google.android.gms.internal.measurement.zzgc) ((com.google.android.gms.internal.measurement.zzgd) ((Pair) list.get(i8)).first).zzbB();
                                    arrayList2.add((Long) ((Pair) list.get(i8)).second);
                                    zzg().zzh();
                                    zzgcVar2.zzam(79000L);
                                    zzgcVar2.zzal(currentTimeMillis);
                                    this.zzn.zzay();
                                    zzgcVar2.zzag(false);
                                    if (i7 == 0) {
                                        zzgcVar2.zzq();
                                    }
                                    if (!zzj3) {
                                        zzgcVar2.zzx();
                                        zzgcVar2.zzt();
                                    }
                                    if (!zzj4) {
                                        zzgcVar2.zzn();
                                    }
                                    zzC(zzr, zzgcVar2);
                                    if (!zzs) {
                                        zzgcVar2.zzy();
                                    }
                                    if (zzg().zzs(zzr, zzeg.zzV)) {
                                        byte[] zzbx = ((com.google.android.gms.internal.measurement.zzgd) zzgcVar2.zzaD()).zzbx();
                                        zzlj zzljVar2 = this.zzi;
                                        zzal(zzljVar2);
                                        zzgcVar2.zzJ(zzljVar2.zzf(zzbx));
                                    }
                                    zza2.zza(zzgcVar2);
                                }
                                if (Log.isLoggable(zzaA().zzr(), 2)) {
                                    zzlj zzljVar3 = this.zzi;
                                    zzal(zzljVar3);
                                    str2 = zzljVar3.zzo((com.google.android.gms.internal.measurement.zzgb) zza2.zzaD());
                                } else {
                                    str2 = null;
                                }
                                zzal(this.zzi);
                                byte[] zzbx2 = ((com.google.android.gms.internal.measurement.zzgb) zza2.zzaD()).zzbx();
                                zzkv zza3 = this.zzl.zza(zzr);
                                try {
                                    Preconditions.checkArgument(!arrayList2.isEmpty());
                                    if (this.zzy != null) {
                                        zzaA().zzd().zza("Set uploading progress before finishing the previous upload");
                                    } else {
                                        this.zzy = new ArrayList(arrayList2);
                                    }
                                    this.zzk.zzd.zzb(currentTimeMillis);
                                    zzaA().zzj().zzd("Uploading data. app, uncompressed size, data", size > 0 ? zza2.zzb(0).zzy() : "?", Integer.valueOf(zzbx2.length), str2);
                                    this.zzu = i;
                                    zzez zzezVar2 = this.zzd;
                                    zzal(zzezVar2);
                                    URL url = new URL(zza3.zza());
                                    Map zzb2 = zza3.zzb();
                                    zzky zzkyVar = new zzky(this, zzr);
                                    zzezVar2.zzg();
                                    zzezVar2.zzW();
                                    Preconditions.checkNotNull(url);
                                    Preconditions.checkNotNull(zzbx2);
                                    Preconditions.checkNotNull(zzkyVar);
                                    zzezVar2.zzt.zzaB().zzo(new zzey(zzezVar2, zzr, url, zzbx2, zzb2, zzkyVar));
                                } catch (MalformedURLException unused) {
                                    zzaA().zzd().zzc("Failed to parse upload URL. Not uploading. appId", zzet.zzn(zzr), zza3.zza());
                                }
                            }
                        }
                        this.zzv = false;
                    } else {
                        zzaA().zzj().zza("Network not connected, ignoring upload request");
                        zzag();
                        this.zzv = false;
                    }
                }
            }
            zzae();
        } catch (Throwable th10) {
            th = th10;
            z = false;
            this.zzv = z;
            zzae();
            throw th;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:309|(2:311|(8:313|314|(1:316)|57|(0)(0)|60|61|(0)(0)))|317|318|319|320|321|314|(0)|57|(0)(0)|60|61|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(52:(2:70|(5:72|(1:74)|75|76|77))|78|(2:80|(5:82|(1:84)|85|86|87))|88|89|(1:91)|92|(2:94|(1:98))|99|(3:100|101|102)|(3:103|104|105)|106|(1:108)|109|(2:111|(1:117)(3:114|115|116))(1:272)|118|(1:120)|121|(1:123)|124|(1:126)|127|(1:133)|134|(1:136)|137|(1:139)|140|(1:144)|145|(1:147)|148|(1:150)(1:271)|(12:(5:154|(4:157|(3:159|160|(2:162|(2:164|166)(1:262))(1:264))(1:268)|263|155)|269|167|(1:169)(29:170|(1:172)|173|(2:177|(2:181|(1:183)))|184|(1:186)|187|(2:189|(1:191))|192|(3:194|(1:196)|197)|198|(1:202)|203|(1:205)|206|(4:209|(2:215|(2:217|218)(1:220))|219|207)|224|225|226|227|228|(2:229|(2:231|(1:233)(1:248))(3:249|250|(1:255)(1:254)))|235|236|237|(1:239)(2:244|245)|240|241|242))|226|227|228|(3:229|(0)(0)|248)|235|236|237|(0)(0)|240|241|242)|270|(0)|173|(3:175|177|(3:179|181|(0)))|184|(0)|187|(0)|192|(0)|198|(2:200|202)|203|(0)|206|(1:207)|224|225) */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x09c6, code lost:
    
        r13 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0a99, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0ab4, code lost:
    
        zzaA().zzd().zzc("Data loss. Failed to insert raw event metadata. appId", com.google.android.gms.measurement.internal.zzet.zzn(r8.zzaq()), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x02c8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x02c9, code lost:
    
        r10.zzt.zzaA().zzd().zzc("Error pruning currencies. appId", com.google.android.gms.measurement.internal.zzet.zzn(r12), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x051f A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x055e A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0622 A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x062f A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x063c A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0675 A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0686 A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x06c7 A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x06ee A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0720 A[Catch: all -> 0x01ba, TRY_LEAVE, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0787 A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x07a8 A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x07cd A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x081d A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x082a A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0844 A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x08af A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x08d0 A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x08ef A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x09bc A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0a66 A[Catch: all -> 0x01ba, SQLiteException -> 0x0a7c, TRY_LEAVE, TryCatch #6 {SQLiteException -> 0x0a7c, blocks: (B:237:0x0a57, B:239:0x0a66), top: B:236:0x0a57, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0a7e  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x09c8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x06f1 A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05d5 A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0346 A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0300 A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03a0 A[Catch: all -> 0x01ba, TryCatch #5 {all -> 0x01ba, blocks: (B:44:0x0194, B:47:0x01a4, B:49:0x01ae, B:52:0x01bd, B:57:0x032e, B:61:0x036a, B:63:0x03a0, B:65:0x03a5, B:66:0x03bc, B:70:0x03cf, B:72:0x03e8, B:74:0x03ed, B:75:0x0404, B:80:0x042b, B:84:0x044c, B:85:0x0463, B:88:0x0474, B:91:0x0491, B:92:0x04a5, B:94:0x04af, B:96:0x04bc, B:98:0x04c2, B:99:0x04cb, B:101:0x04d9, B:104:0x04ee, B:108:0x051f, B:109:0x0534, B:111:0x055e, B:114:0x0576, B:117:0x05b7, B:118:0x05e5, B:120:0x0622, B:121:0x0627, B:123:0x062f, B:124:0x0634, B:126:0x063c, B:127:0x0641, B:129:0x064c, B:131:0x0659, B:133:0x0667, B:134:0x066c, B:136:0x0675, B:137:0x0679, B:139:0x0686, B:140:0x068b, B:142:0x06b4, B:144:0x06bc, B:145:0x06c1, B:147:0x06c7, B:148:0x06ca, B:150:0x06ee, B:152:0x06f7, B:154:0x0700, B:155:0x071a, B:157:0x0720, B:160:0x0736, B:162:0x0742, B:164:0x074f, B:266:0x076c, B:167:0x077c, B:172:0x0787, B:173:0x078a, B:175:0x07a8, B:177:0x07ac, B:179:0x07be, B:181:0x07c2, B:183:0x07cd, B:184:0x07d6, B:186:0x081d, B:187:0x0822, B:189:0x082a, B:191:0x0834, B:192:0x0837, B:194:0x0844, B:196:0x0864, B:197:0x0871, B:198:0x08a7, B:200:0x08af, B:202:0x08b9, B:203:0x08c6, B:205:0x08d0, B:206:0x08dd, B:207:0x08e9, B:209:0x08ef, B:211:0x0929, B:213:0x0939, B:215:0x0943, B:217:0x0956, B:225:0x095c, B:227:0x099f, B:228:0x09aa, B:229:0x09b6, B:231:0x09bc, B:235:0x0a09, B:237:0x0a57, B:239:0x0a66, B:240:0x0ac9, B:245:0x0a80, B:247:0x0a83, B:250:0x09c8, B:252:0x09f4, B:258:0x0a9c, B:259:0x0ab3, B:261:0x0ab4, B:271:0x06f1, B:272:0x05d5, B:275:0x0506, B:279:0x0346, B:280:0x034d, B:282:0x0353, B:289:0x035f, B:292:0x01ce, B:295:0x01da, B:297:0x01f1, B:302:0x020a, B:305:0x0248, B:307:0x024e, B:309:0x025c, B:311:0x026d, B:313:0x0276, B:314:0x02f5, B:316:0x0300, B:318:0x029c, B:320:0x02b6, B:321:0x02dc, B:324:0x02c9, B:325:0x0218, B:328:0x023e), top: B:43:0x0194, inners: #0, #1, #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzY(zzau zzauVar, zzq zzqVar) {
        long longValue;
        String str;
        zzlm zzlmVar;
        zzak zzakVar;
        zzas zzasVar;
        long j;
        long intValue;
        boolean z;
        long j2;
        zzaq zzn;
        zzap zzapVar;
        zzaq zzaqVar;
        com.google.android.gms.internal.measurement.zzgc zzu;
        long j3;
        long j4;
        Map zzc;
        ArrayList arrayList;
        zzhb zzd;
        zzha zzhaVar;
        zzh zzj;
        List zzu2;
        int i;
        zzak zzakVar2;
        com.google.android.gms.internal.measurement.zzgd zzgdVar;
        zzak zzakVar3;
        zzar zzarVar;
        int i2;
        ContentValues contentValues;
        Pair zzd2;
        Object obj;
        ArrayList arrayList2;
        SQLiteDatabase zzh;
        int min;
        Preconditions.checkNotNull(zzqVar);
        Preconditions.checkNotEmpty(zzqVar.zza);
        long nanoTime = System.nanoTime();
        zzaB().zzg();
        zzB();
        String str2 = zzqVar.zza;
        zzal(this.zzi);
        if (!zzlj.zzB(zzauVar, zzqVar)) {
            return;
        }
        if (!zzqVar.zzh) {
            zzd(zzqVar);
            return;
        }
        zzfu zzfuVar = this.zzc;
        zzal(zzfuVar);
        if (zzfuVar.zzr(str2, zzauVar.zza)) {
            zzaA().zzk().zzc("Dropping blocked event. appId", zzet.zzn(str2), this.zzn.zzj().zzd(zzauVar.zza));
            zzfu zzfuVar2 = this.zzc;
            zzal(zzfuVar2);
            if (!zzfuVar2.zzp(str2)) {
                zzfu zzfuVar3 = this.zzc;
                zzal(zzfuVar3);
                if (!zzfuVar3.zzs(str2)) {
                    if ("_err".equals(zzauVar.zza)) {
                        return;
                    }
                    zzv().zzO(this.zzF, str2, 11, "_ev", zzauVar.zza, 0);
                    return;
                }
            }
            zzak zzakVar4 = this.zze;
            zzal(zzakVar4);
            zzh zzj2 = zzakVar4.zzj(str2);
            if (zzj2 != null) {
                long abs = Math.abs(zzax().currentTimeMillis() - Math.max(zzj2.zzl(), zzj2.zzc()));
                zzg();
                if (abs > ((Long) zzeg.zzz.zza(null)).longValue()) {
                    zzaA().zzc().zza("Fetching config for blocked app");
                    zzD(zzj2);
                    return;
                }
                return;
            }
            return;
        }
        zzeu zzb2 = zzeu.zzb(zzauVar);
        zzv().zzN(zzb2, zzg().zzd(str2));
        zzpq.zzc();
        int zzf = zzg().zzs(null, zzeg.zzaA) ? zzg().zzf(str2, zzeg.zzQ, 10, 35) : 0;
        for (String str3 : new TreeSet(zzb2.zzd.keySet())) {
            if ("items".equals(str3)) {
                zzlp zzv = zzv();
                Parcelable[] parcelableArray = zzb2.zzd.getParcelableArray(str3);
                zzpq.zzc();
                zzv.zzM(parcelableArray, zzf, zzg().zzs(null, zzeg.zzaA));
                nanoTime = nanoTime;
            }
        }
        long j5 = nanoTime;
        zzau zza = zzb2.zza();
        if (Log.isLoggable(zzaA().zzr(), 2)) {
            zzaA().zzj().zzb("Logging event", this.zzn.zzj().zzc(zza));
        }
        zzpn.zzc();
        zzg().zzs(null, zzeg.zzax);
        zzak zzakVar5 = this.zze;
        zzal(zzakVar5);
        zzakVar5.zzw();
        try {
            zzd(zzqVar);
            boolean z2 = "ecommerce_purchase".equals(zza.zza) || "purchase".equals(zza.zza) || "refund".equals(zza.zza);
            if (!"_iap".equals(zza.zza)) {
                if (z2) {
                    z2 = true;
                }
                str = "_err";
                boolean zzak = zzlp.zzak(zza.zza);
                boolean equals = str.equals(zza.zza);
                zzv();
                zzasVar = zza.zzb;
                if (zzasVar != null) {
                    j = 0;
                } else {
                    zzar zzarVar2 = new zzar(zzasVar);
                    j = 0;
                    while (zzarVar2.hasNext()) {
                        if (zzasVar.zzf(zzarVar2.next()) instanceof Parcelable[]) {
                            j += ((Parcelable[]) r11).length;
                        }
                    }
                }
                zzak zzakVar6 = this.zze;
                zzal(zzakVar6);
                long j6 = j;
                String str4 = str2;
                zzai zzm = zzakVar6.zzm(zza(), str4, j6 + 1, true, zzak, false, equals, false);
                long j7 = zzm.zzb;
                zzg();
                intValue = j7 - ((Integer) zzeg.zzk.zza(null)).intValue();
                if (intValue <= 0) {
                    if (intValue % 1000 == 1) {
                        zzaA().zzd().zzc("Data loss. Too many events logged. appId, count", zzet.zzn(str4), Long.valueOf(zzm.zzb));
                    }
                    zzak zzakVar7 = this.zze;
                    zzal(zzakVar7);
                    zzakVar7.zzC();
                    zzak zzakVar8 = this.zze;
                    zzal(zzakVar8);
                    zzakVar8.zzx();
                    return;
                }
                if (zzak) {
                    long j8 = zzm.zza;
                    zzg();
                    long intValue2 = j8 - ((Integer) zzeg.zzm.zza(null)).intValue();
                    if (intValue2 > 0) {
                        if (intValue2 % 1000 == 1) {
                            zzaA().zzd().zzc("Data loss. Too many public events logged. appId, count", zzet.zzn(str4), Long.valueOf(zzm.zza));
                        }
                        zzv().zzO(this.zzF, str4, 16, "_ev", zza.zza, 0);
                        zzak zzakVar9 = this.zze;
                        zzal(zzakVar9);
                        zzakVar9.zzC();
                        zzak zzakVar10 = this.zze;
                        zzal(zzakVar10);
                        zzakVar10.zzx();
                        return;
                    }
                }
                if (equals) {
                    long max = zzm.zzd - Math.max(0, Math.min(1000000, zzg().zze(zzqVar.zza, zzeg.zzl)));
                    if (max > 0) {
                        if (max == 1) {
                            zzaA().zzd().zzc("Too many error events logged. appId, count", zzet.zzn(str4), Long.valueOf(zzm.zzd));
                        }
                        zzak zzakVar11 = this.zze;
                        zzal(zzakVar11);
                        zzakVar11.zzC();
                        zzak zzakVar12 = this.zze;
                        zzal(zzakVar12);
                        zzakVar12.zzx();
                        return;
                    }
                }
                Bundle zzc2 = zza.zzb.zzc();
                zzv().zzP(zzc2, "_o", zza.zzc);
                if (zzv().zzaf(str4)) {
                    zzv().zzP(zzc2, "_dbg", 1L);
                    zzv().zzP(zzc2, "_r", 1L);
                }
                if ("_s".equals(zza.zza)) {
                    zzak zzakVar13 = this.zze;
                    zzal(zzakVar13);
                    zzlm zzp = zzakVar13.zzp(zzqVar.zza, "_sno");
                    if (zzp != null && (zzp.zze instanceof Long)) {
                        zzv().zzP(zzc2, "_sno", zzp.zze);
                    }
                }
                zzak zzakVar14 = this.zze;
                zzal(zzakVar14);
                Preconditions.checkNotEmpty(str4);
                zzakVar14.zzg();
                zzakVar14.zzW();
                try {
                    zzh = zzakVar14.zzh();
                    min = Math.min(1000000, zzakVar14.zzt.zzf().zze(str4, zzeg.zzp));
                    z = false;
                } catch (SQLiteException e) {
                    e = e;
                    z = false;
                }
                try {
                    j2 = zzh.delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str4, String.valueOf(Math.max(0, min))});
                } catch (SQLiteException e2) {
                    e = e2;
                    zzakVar14.zzt.zzaA().zzd().zzc("Error deleting over the limit events. appId", zzet.zzn(str4), e);
                    j2 = 0;
                    if (j2 > 0) {
                    }
                    zzap zzapVar2 = new zzap(this.zzn, zza.zzc, str4, zza.zza, zza.zzd, 0L, zzc2);
                    zzak zzakVar15 = this.zze;
                    zzal(zzakVar15);
                    zzn = zzakVar15.zzn(str4, zzapVar2.zzb);
                    if (zzn != null) {
                    }
                    zzak zzakVar16 = this.zze;
                    zzal(zzakVar16);
                    zzakVar16.zzE(zzaqVar);
                    zzaB().zzg();
                    zzB();
                    Preconditions.checkNotNull(zzapVar);
                    Preconditions.checkNotNull(zzqVar);
                    Preconditions.checkNotEmpty(zzapVar.zza);
                    Preconditions.checkArgument(zzapVar.zza.equals(zzqVar.zza));
                    zzu = com.google.android.gms.internal.measurement.zzgd.zzu();
                    zzu.zzad(1);
                    zzu.zzZ("android");
                    if (!TextUtils.isEmpty(zzqVar.zza)) {
                    }
                    if (!TextUtils.isEmpty(zzqVar.zzd)) {
                    }
                    if (!TextUtils.isEmpty(zzqVar.zzc)) {
                    }
                    zzqu.zzc();
                    if (!TextUtils.isEmpty(zzqVar.zzx)) {
                        zzu.zzah(zzqVar.zzx);
                    }
                    j3 = zzqVar.zzj;
                    if (j3 != -2147483648L) {
                    }
                    zzu.zzV(zzqVar.zze);
                    if (!TextUtils.isEmpty(zzqVar.zzb)) {
                    }
                    zzu.zzL(zzq((String) Preconditions.checkNotNull(zzqVar.zza)).zzd(zzhb.zzc(zzqVar.zzv, 100)).zzi());
                    if (zzu.zzar().isEmpty()) {
                        zzu.zzC(zzqVar.zzq);
                    }
                    j4 = zzqVar.zzf;
                    if (j4 != 0) {
                    }
                    zzu.zzP(zzqVar.zzs);
                    zzlj zzljVar = this.zzi;
                    zzal(zzljVar);
                    com.google.android.gms.internal.measurement.zzhf zza2 = com.google.android.gms.internal.measurement.zzhf.zza(zzljVar.zzf.zzn.zzaw().getContentResolver(), com.google.android.gms.internal.measurement.zzhq.zza("com.google.android.gms.measurement"), new Runnable() { // from class: com.google.android.gms.measurement.internal.zzaw
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.google.android.gms.internal.measurement.zzib.zzc();
                        }
                    });
                    if (zza2 != null) {
                    }
                    if (zzc != null) {
                        arrayList2 = new ArrayList();
                        int intValue3 = ((Integer) zzeg.zzP.zza(null)).intValue();
                        while (r15.hasNext()) {
                        }
                        if (arrayList2.isEmpty()) {
                        }
                    }
                    arrayList = null;
                    if (arrayList != null) {
                    }
                    zzd = zzq((String) Preconditions.checkNotNull(zzqVar.zza)).zzd(zzhb.zzc(zzqVar.zzv, 100));
                    zzhaVar = zzha.AD_STORAGE;
                    if (zzd.zzj(zzhaVar)) {
                    }
                    this.zzn.zzg().zzv();
                    zzu.zzN(Build.MODEL);
                    this.zzn.zzg().zzv();
                    zzu.zzY(Build.VERSION.RELEASE);
                    zzu.zzak((int) this.zzn.zzg().zzb());
                    zzu.zzao(this.zzn.zzg().zzc());
                    zzpz.zzc();
                    if (zzg().zzs(null, zzeg.zzaE)) {
                    }
                    if (this.zzn.zzJ()) {
                    }
                    zzak zzakVar17 = this.zze;
                    zzal(zzakVar17);
                    zzj = zzakVar17.zzj(zzqVar.zza);
                    if (zzj == null) {
                    }
                    if (zzd.zzj(zzha.ANALYTICS_STORAGE)) {
                    }
                    if (!TextUtils.isEmpty(zzj.zzz())) {
                    }
                    zzak zzakVar18 = this.zze;
                    zzal(zzakVar18);
                    zzu2 = zzakVar18.zzu(zzqVar.zza);
                    while (i < zzu2.size()) {
                    }
                    zzakVar2 = this.zze;
                    zzal(zzakVar2);
                    zzgdVar = (com.google.android.gms.internal.measurement.zzgd) zzu.zzaD();
                    zzakVar2.zzg();
                    zzakVar2.zzW();
                    Preconditions.checkNotNull(zzgdVar);
                    Preconditions.checkNotEmpty(zzgdVar.zzy());
                    byte[] zzbx = zzgdVar.zzbx();
                    zzlj zzljVar2 = zzakVar2.zzf.zzi;
                    zzal(zzljVar2);
                    long zzf2 = zzljVar2.zzf(zzbx);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", zzgdVar.zzy());
                    contentValues2.put("metadata_fingerprint", Long.valueOf(zzf2));
                    contentValues2.put("metadata", zzbx);
                    zzakVar2.zzh().insertWithOnConflict("raw_events_metadata", null, contentValues2, 4);
                    zzakVar3 = this.zze;
                    zzal(zzakVar3);
                    zzarVar = new zzar(zzapVar.zzf);
                    while (true) {
                        if (zzarVar.hasNext()) {
                        }
                    }
                    zzakVar3.zzg();
                    zzakVar3.zzW();
                    Preconditions.checkNotNull(zzapVar);
                    Preconditions.checkNotEmpty(zzapVar.zza);
                    zzlj zzljVar3 = zzakVar3.zzf.zzi;
                    zzal(zzljVar3);
                    byte[] zzbx2 = zzljVar3.zzl(zzapVar).zzbx();
                    contentValues = new ContentValues();
                    contentValues.put("app_id", zzapVar.zza);
                    contentValues.put("name", zzapVar.zzb);
                    contentValues.put("timestamp", Long.valueOf(zzapVar.zzd));
                    contentValues.put("metadata_fingerprint", Long.valueOf(zzf2));
                    contentValues.put("data", zzbx2);
                    contentValues.put("realtime", Integer.valueOf(i2));
                    try {
                        if (zzakVar3.zzh().insert("raw_events", null, contentValues) == -1) {
                        }
                    } catch (SQLiteException e3) {
                        zzakVar3.zzt.zzaA().zzd().zzc("Error storing raw event. appId", zzet.zzn(zzapVar.zza), e3);
                    }
                    zzak zzakVar19 = this.zze;
                    zzal(zzakVar19);
                    zzakVar19.zzC();
                    zzak zzakVar20 = this.zze;
                    zzal(zzakVar20);
                    zzakVar20.zzx();
                    zzag();
                    zzaA().zzj().zzb("Background event processing time, ms", Long.valueOf(((System.nanoTime() - j5) + 500000) / 1000000));
                    return;
                }
                if (j2 > 0) {
                    zzaA().zzk().zzc("Data lost. Too many events stored on disk, deleted. appId", zzet.zzn(str4), Long.valueOf(j2));
                }
                zzap zzapVar22 = new zzap(this.zzn, zza.zzc, str4, zza.zza, zza.zzd, 0L, zzc2);
                zzak zzakVar152 = this.zze;
                zzal(zzakVar152);
                zzn = zzakVar152.zzn(str4, zzapVar22.zzb);
                if (zzn != null) {
                    zzak zzakVar21 = this.zze;
                    zzal(zzakVar21);
                    if (zzakVar21.zzf(str4) >= zzg().zzb(str4) && zzak) {
                        zzaA().zzd().zzd("Too many event names used, ignoring event. appId, name, supported count", zzet.zzn(str4), this.zzn.zzj().zzd(zzapVar22.zzb), Integer.valueOf(zzg().zzb(str4)));
                        zzv().zzO(this.zzF, str4, 8, null, null, 0);
                        zzak zzakVar22 = this.zze;
                        zzal(zzakVar22);
                        zzakVar22.zzx();
                        return;
                    }
                    zzaqVar = new zzaq(str4, zzapVar22.zzb, 0L, 0L, 0L, zzapVar22.zzd, 0L, null, null, null, null);
                    zzapVar = zzapVar22;
                } else {
                    zzap zza3 = zzapVar22.zza(this.zzn, zzn.zzf);
                    zzaq zzc3 = zzn.zzc(zza3.zzd);
                    zzapVar = zza3;
                    zzaqVar = zzc3;
                }
                zzak zzakVar162 = this.zze;
                zzal(zzakVar162);
                zzakVar162.zzE(zzaqVar);
                zzaB().zzg();
                zzB();
                Preconditions.checkNotNull(zzapVar);
                Preconditions.checkNotNull(zzqVar);
                Preconditions.checkNotEmpty(zzapVar.zza);
                Preconditions.checkArgument(zzapVar.zza.equals(zzqVar.zza));
                zzu = com.google.android.gms.internal.measurement.zzgd.zzu();
                zzu.zzad(1);
                zzu.zzZ("android");
                if (!TextUtils.isEmpty(zzqVar.zza)) {
                    zzu.zzD(zzqVar.zza);
                }
                if (!TextUtils.isEmpty(zzqVar.zzd)) {
                    zzu.zzF(zzqVar.zzd);
                }
                if (!TextUtils.isEmpty(zzqVar.zzc)) {
                    zzu.zzG(zzqVar.zzc);
                }
                zzqu.zzc();
                if (!TextUtils.isEmpty(zzqVar.zzx) && (zzg().zzs(null, zzeg.zzam) || zzg().zzs(zzqVar.zza, zzeg.zzao))) {
                    zzu.zzah(zzqVar.zzx);
                }
                j3 = zzqVar.zzj;
                if (j3 != -2147483648L) {
                    zzu.zzH((int) j3);
                }
                zzu.zzV(zzqVar.zze);
                if (!TextUtils.isEmpty(zzqVar.zzb)) {
                    zzu.zzU(zzqVar.zzb);
                }
                zzu.zzL(zzq((String) Preconditions.checkNotNull(zzqVar.zza)).zzd(zzhb.zzc(zzqVar.zzv, 100)).zzi());
                if (zzu.zzar().isEmpty() && !TextUtils.isEmpty(zzqVar.zzq)) {
                    zzu.zzC(zzqVar.zzq);
                }
                j4 = zzqVar.zzf;
                if (j4 != 0) {
                    zzu.zzM(j4);
                }
                zzu.zzP(zzqVar.zzs);
                zzlj zzljVar4 = this.zzi;
                zzal(zzljVar4);
                com.google.android.gms.internal.measurement.zzhf zza22 = com.google.android.gms.internal.measurement.zzhf.zza(zzljVar4.zzf.zzn.zzaw().getContentResolver(), com.google.android.gms.internal.measurement.zzhq.zza("com.google.android.gms.measurement"), new Runnable() { // from class: com.google.android.gms.measurement.internal.zzaw
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.google.android.gms.internal.measurement.zzib.zzc();
                    }
                });
                zzc = zza22 != null ? Collections.EMPTY_MAP : zza22.zzc();
                try {
                    if (zzc != null && !zzc.isEmpty()) {
                        arrayList2 = new ArrayList();
                        int intValue32 = ((Integer) zzeg.zzP.zza(null)).intValue();
                        for (Map.Entry entry : zzc.entrySet()) {
                            if (((String) entry.getKey()).startsWith("measurement.id.")) {
                                try {
                                    int parseInt = Integer.parseInt((String) entry.getValue());
                                    if (parseInt != 0) {
                                        arrayList2.add(Integer.valueOf(parseInt));
                                        if (arrayList2.size() >= intValue32) {
                                            zzljVar4.zzt.zzaA().zzk().zzb("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList2.size()));
                                            break;
                                        }
                                        continue;
                                    } else {
                                        continue;
                                    }
                                } catch (NumberFormatException e4) {
                                    zzljVar4.zzt.zzaA().zzk().zzb("Experiment ID NumberFormatException", e4);
                                }
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            arrayList = arrayList2;
                            if (arrayList != null) {
                                zzu.zzh(arrayList);
                            }
                            zzd = zzq((String) Preconditions.checkNotNull(zzqVar.zza)).zzd(zzhb.zzc(zzqVar.zzv, 100));
                            zzhaVar = zzha.AD_STORAGE;
                            if (zzd.zzj(zzhaVar) && zzqVar.zzo) {
                                zzd2 = this.zzk.zzd(zzqVar.zza, zzd);
                                if (!TextUtils.isEmpty((CharSequence) zzd2.first) && zzqVar.zzo) {
                                    zzu.zzae((String) zzd2.first);
                                    obj = zzd2.second;
                                    if (obj != null) {
                                        zzu.zzX(((Boolean) obj).booleanValue());
                                    }
                                }
                            }
                            this.zzn.zzg().zzv();
                            zzu.zzN(Build.MODEL);
                            this.zzn.zzg().zzv();
                            zzu.zzY(Build.VERSION.RELEASE);
                            zzu.zzak((int) this.zzn.zzg().zzb());
                            zzu.zzao(this.zzn.zzg().zzc());
                            zzpz.zzc();
                            if (zzg().zzs(null, zzeg.zzaE)) {
                                zzu.zzaj(zzqVar.zzz);
                            }
                            if (this.zzn.zzJ()) {
                                zzu.zzaq();
                                if (!TextUtils.isEmpty(null)) {
                                    zzu.zzO(null);
                                }
                            }
                            zzak zzakVar172 = this.zze;
                            zzal(zzakVar172);
                            zzj = zzakVar172.zzj(zzqVar.zza);
                            if (zzj == null) {
                                zzj = new zzh(this.zzn, zzqVar.zza);
                                zzj.zzJ(zzw(zzd));
                                zzj.zzX(zzqVar.zzk);
                                zzj.zzY(zzqVar.zzb);
                                if (zzd.zzj(zzhaVar)) {
                                    zzj.zzag(this.zzk.zzf(zzqVar.zza, zzqVar.zzo));
                                }
                                zzj.zzac(0L);
                                zzj.zzad(0L);
                                zzj.zzab(0L);
                                zzj.zzL(zzqVar.zzc);
                                zzj.zzM(zzqVar.zzj);
                                zzj.zzK(zzqVar.zzd);
                                zzj.zzZ(zzqVar.zze);
                                zzj.zzU(zzqVar.zzf);
                                zzj.zzae(zzqVar.zzh);
                                zzj.zzV(zzqVar.zzs);
                                zzak zzakVar23 = this.zze;
                                zzal(zzakVar23);
                                zzakVar23.zzD(zzj);
                            }
                            if (zzd.zzj(zzha.ANALYTICS_STORAGE) && !TextUtils.isEmpty(zzj.zzw())) {
                                zzu.zzE((String) Preconditions.checkNotNull(zzj.zzw()));
                            }
                            if (!TextUtils.isEmpty(zzj.zzz())) {
                                zzu.zzT((String) Preconditions.checkNotNull(zzj.zzz()));
                            }
                            zzak zzakVar182 = this.zze;
                            zzal(zzakVar182);
                            zzu2 = zzakVar182.zzu(zzqVar.zza);
                            for (i = 0; i < zzu2.size(); i++) {
                                com.google.android.gms.internal.measurement.zzgl zzd3 = com.google.android.gms.internal.measurement.zzgm.zzd();
                                zzd3.zzf(((zzlm) zzu2.get(i)).zzc);
                                zzd3.zzg(((zzlm) zzu2.get(i)).zzd);
                                zzlj zzljVar5 = this.zzi;
                                zzal(zzljVar5);
                                zzljVar5.zzv(zzd3, ((zzlm) zzu2.get(i)).zze);
                                zzu.zzl(zzd3);
                                if (zzg().zzs(null, zzeg.zzaH) && "_sid".equals(((zzlm) zzu2.get(i)).zzc) && zzj.zzq() != 0) {
                                    zzlj zzljVar6 = this.zzi;
                                    zzal(zzljVar6);
                                    if (zzljVar6.zzd(zzqVar.zzx) != zzj.zzq()) {
                                        zzu.zzy();
                                    }
                                }
                            }
                            zzakVar2 = this.zze;
                            zzal(zzakVar2);
                            zzgdVar = (com.google.android.gms.internal.measurement.zzgd) zzu.zzaD();
                            zzakVar2.zzg();
                            zzakVar2.zzW();
                            Preconditions.checkNotNull(zzgdVar);
                            Preconditions.checkNotEmpty(zzgdVar.zzy());
                            byte[] zzbx3 = zzgdVar.zzbx();
                            zzlj zzljVar22 = zzakVar2.zzf.zzi;
                            zzal(zzljVar22);
                            long zzf22 = zzljVar22.zzf(zzbx3);
                            ContentValues contentValues22 = new ContentValues();
                            contentValues22.put("app_id", zzgdVar.zzy());
                            contentValues22.put("metadata_fingerprint", Long.valueOf(zzf22));
                            contentValues22.put("metadata", zzbx3);
                            zzakVar2.zzh().insertWithOnConflict("raw_events_metadata", null, contentValues22, 4);
                            zzakVar3 = this.zze;
                            zzal(zzakVar3);
                            zzarVar = new zzar(zzapVar.zzf);
                            while (true) {
                                if (zzarVar.hasNext()) {
                                    if ("_r".equals(zzarVar.next())) {
                                        break;
                                    }
                                } else {
                                    zzfu zzfuVar4 = this.zzc;
                                    zzal(zzfuVar4);
                                    boolean zzq = zzfuVar4.zzq(zzapVar.zza, zzapVar.zzb);
                                    zzak zzakVar24 = this.zze;
                                    zzal(zzakVar24);
                                    zzai zzl = zzakVar24.zzl(zza(), zzapVar.zza, false, false, false, false, false);
                                    if (!zzq || zzl.zze >= zzg().zze(zzapVar.zza, zzeg.zzo)) {
                                        i2 = 0;
                                    }
                                }
                            }
                            zzakVar3.zzg();
                            zzakVar3.zzW();
                            Preconditions.checkNotNull(zzapVar);
                            Preconditions.checkNotEmpty(zzapVar.zza);
                            zzlj zzljVar32 = zzakVar3.zzf.zzi;
                            zzal(zzljVar32);
                            byte[] zzbx22 = zzljVar32.zzl(zzapVar).zzbx();
                            contentValues = new ContentValues();
                            contentValues.put("app_id", zzapVar.zza);
                            contentValues.put("name", zzapVar.zzb);
                            contentValues.put("timestamp", Long.valueOf(zzapVar.zzd));
                            contentValues.put("metadata_fingerprint", Long.valueOf(zzf22));
                            contentValues.put("data", zzbx22);
                            contentValues.put("realtime", Integer.valueOf(i2));
                            if (zzakVar3.zzh().insert("raw_events", null, contentValues) == -1) {
                                zzakVar3.zzt.zzaA().zzd().zzb("Failed to insert raw event (got -1). appId", zzet.zzn(zzapVar.zza));
                            } else {
                                this.zza = 0L;
                            }
                            zzak zzakVar192 = this.zze;
                            zzal(zzakVar192);
                            zzakVar192.zzC();
                            zzak zzakVar202 = this.zze;
                            zzal(zzakVar202);
                            zzakVar202.zzx();
                            zzag();
                            zzaA().zzj().zzb("Background event processing time, ms", Long.valueOf(((System.nanoTime() - j5) + 500000) / 1000000));
                            return;
                        }
                    }
                    zzakVar2.zzh().insertWithOnConflict("raw_events_metadata", null, contentValues22, 4);
                    zzakVar3 = this.zze;
                    zzal(zzakVar3);
                    zzarVar = new zzar(zzapVar.zzf);
                    while (true) {
                        if (zzarVar.hasNext()) {
                        }
                    }
                    zzakVar3.zzg();
                    zzakVar3.zzW();
                    Preconditions.checkNotNull(zzapVar);
                    Preconditions.checkNotEmpty(zzapVar.zza);
                    zzlj zzljVar322 = zzakVar3.zzf.zzi;
                    zzal(zzljVar322);
                    byte[] zzbx222 = zzljVar322.zzl(zzapVar).zzbx();
                    contentValues = new ContentValues();
                    contentValues.put("app_id", zzapVar.zza);
                    contentValues.put("name", zzapVar.zzb);
                    contentValues.put("timestamp", Long.valueOf(zzapVar.zzd));
                    contentValues.put("metadata_fingerprint", Long.valueOf(zzf22));
                    contentValues.put("data", zzbx222);
                    contentValues.put("realtime", Integer.valueOf(i2));
                    if (zzakVar3.zzh().insert("raw_events", null, contentValues) == -1) {
                    }
                    zzak zzakVar1922 = this.zze;
                    zzal(zzakVar1922);
                    zzakVar1922.zzC();
                    zzak zzakVar2022 = this.zze;
                    zzal(zzakVar2022);
                    zzakVar2022.zzx();
                    zzag();
                    zzaA().zzj().zzb("Background event processing time, ms", Long.valueOf(((System.nanoTime() - j5) + 500000) / 1000000));
                    return;
                } catch (SQLiteException e5) {
                    zzakVar2.zzt.zzaA().zzd().zzc("Error storing raw event metadata. appId", zzet.zzn(zzgdVar.zzy()), e5);
                    throw e5;
                }
                arrayList = null;
                if (arrayList != null) {
                }
                zzd = zzq((String) Preconditions.checkNotNull(zzqVar.zza)).zzd(zzhb.zzc(zzqVar.zzv, 100));
                zzhaVar = zzha.AD_STORAGE;
                if (zzd.zzj(zzhaVar)) {
                    zzd2 = this.zzk.zzd(zzqVar.zza, zzd);
                    if (!TextUtils.isEmpty((CharSequence) zzd2.first)) {
                        zzu.zzae((String) zzd2.first);
                        obj = zzd2.second;
                        if (obj != null) {
                        }
                    }
                }
                this.zzn.zzg().zzv();
                zzu.zzN(Build.MODEL);
                this.zzn.zzg().zzv();
                zzu.zzY(Build.VERSION.RELEASE);
                zzu.zzak((int) this.zzn.zzg().zzb());
                zzu.zzao(this.zzn.zzg().zzc());
                zzpz.zzc();
                if (zzg().zzs(null, zzeg.zzaE)) {
                }
                if (this.zzn.zzJ()) {
                }
                zzak zzakVar1722 = this.zze;
                zzal(zzakVar1722);
                zzj = zzakVar1722.zzj(zzqVar.zza);
                if (zzj == null) {
                }
                if (zzd.zzj(zzha.ANALYTICS_STORAGE)) {
                    zzu.zzE((String) Preconditions.checkNotNull(zzj.zzw()));
                }
                if (!TextUtils.isEmpty(zzj.zzz())) {
                }
                zzak zzakVar1822 = this.zze;
                zzal(zzakVar1822);
                zzu2 = zzakVar1822.zzu(zzqVar.zza);
                while (i < zzu2.size()) {
                }
                zzakVar2 = this.zze;
                zzal(zzakVar2);
                zzgdVar = (com.google.android.gms.internal.measurement.zzgd) zzu.zzaD();
                zzakVar2.zzg();
                zzakVar2.zzW();
                Preconditions.checkNotNull(zzgdVar);
                Preconditions.checkNotEmpty(zzgdVar.zzy());
                byte[] zzbx32 = zzgdVar.zzbx();
                zzlj zzljVar222 = zzakVar2.zzf.zzi;
                zzal(zzljVar222);
                long zzf222 = zzljVar222.zzf(zzbx32);
                ContentValues contentValues222 = new ContentValues();
                contentValues222.put("app_id", zzgdVar.zzy());
                contentValues222.put("metadata_fingerprint", Long.valueOf(zzf222));
                contentValues222.put("metadata", zzbx32);
            }
            String zzg = zza.zzb.zzg("currency");
            if (z2) {
                double doubleValue = zza.zzb.zzd("value").doubleValue() * 1000000.0d;
                if (doubleValue == 0.0d) {
                    doubleValue = zza.zzb.zze("value").longValue() * 1000000.0d;
                }
                if (doubleValue > 9.223372036854776E18d || doubleValue < -9.223372036854776E18d) {
                    zzaA().zzk().zzc("Data lost. Currency value is too big. appId", zzet.zzn(str2), Double.valueOf(doubleValue));
                    zzak zzakVar25 = this.zze;
                    zzal(zzakVar25);
                    zzakVar25.zzC();
                    zzak zzakVar26 = this.zze;
                    zzal(zzakVar26);
                    zzakVar26.zzx();
                    return;
                }
                longValue = Math.round(doubleValue);
                if ("refund".equals(zza.zza)) {
                    longValue = -longValue;
                }
            } else {
                longValue = zza.zzb.zze("value").longValue();
            }
            if (!TextUtils.isEmpty(zzg)) {
                String upperCase = zzg.toUpperCase(Locale.US);
                if (upperCase.matches("[A-Z]{3}")) {
                    String concat = "_ltv_".concat(upperCase);
                    zzak zzakVar27 = this.zze;
                    zzal(zzakVar27);
                    zzlm zzp2 = zzakVar27.zzp(str2, concat);
                    if (zzp2 != null) {
                        Object obj2 = zzp2.zze;
                        if (obj2 instanceof Long) {
                            str = "_err";
                            zzlmVar = new zzlm(str2, zza.zzc, concat, zzax().currentTimeMillis(), Long.valueOf(((Long) obj2).longValue() + longValue));
                            str2 = str2;
                            zzakVar = this.zze;
                            zzal(zzakVar);
                            if (!zzakVar.zzL(zzlmVar)) {
                                zzaA().zzd().zzd("Too many unique user properties are set. Ignoring user property. appId", zzet.zzn(str2), this.zzn.zzj().zzf(zzlmVar.zzc), zzlmVar.zze);
                                zzv().zzO(this.zzF, str2, 9, null, null, 0);
                            }
                            boolean zzak2 = zzlp.zzak(zza.zza);
                            boolean equals2 = str.equals(zza.zza);
                            zzv();
                            zzasVar = zza.zzb;
                            if (zzasVar != null) {
                            }
                            zzak zzakVar62 = this.zze;
                            zzal(zzakVar62);
                            long j62 = j;
                            String str42 = str2;
                            zzai zzm2 = zzakVar62.zzm(zza(), str42, j62 + 1, true, zzak2, false, equals2, false);
                            long j72 = zzm2.zzb;
                            zzg();
                            intValue = j72 - ((Integer) zzeg.zzk.zza(null)).intValue();
                            if (intValue <= 0) {
                            }
                        }
                    }
                    str = "_err";
                    zzak zzakVar28 = this.zze;
                    zzal(zzakVar28);
                    int zze = zzg().zze(str2, zzeg.zzE) - 1;
                    Preconditions.checkNotEmpty(str2);
                    zzakVar28.zzg();
                    zzakVar28.zzW();
                    zzakVar28.zzh().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str2, str2, String.valueOf(zze)});
                    zzlmVar = new zzlm(str2, zza.zzc, concat, zzax().currentTimeMillis(), Long.valueOf(longValue));
                    str2 = str2;
                    zzakVar = this.zze;
                    zzal(zzakVar);
                    if (!zzakVar.zzL(zzlmVar)) {
                    }
                    boolean zzak22 = zzlp.zzak(zza.zza);
                    boolean equals22 = str.equals(zza.zza);
                    zzv();
                    zzasVar = zza.zzb;
                    if (zzasVar != null) {
                    }
                    zzak zzakVar622 = this.zze;
                    zzal(zzakVar622);
                    long j622 = j;
                    String str422 = str2;
                    zzai zzm22 = zzakVar622.zzm(zza(), str422, j622 + 1, true, zzak22, false, equals22, false);
                    long j722 = zzm22.zzb;
                    zzg();
                    intValue = j722 - ((Integer) zzeg.zzk.zza(null)).intValue();
                    if (intValue <= 0) {
                    }
                }
            }
            str = "_err";
            boolean zzak222 = zzlp.zzak(zza.zza);
            boolean equals222 = str.equals(zza.zza);
            zzv();
            zzasVar = zza.zzb;
            if (zzasVar != null) {
            }
            zzak zzakVar6222 = this.zze;
            zzal(zzakVar6222);
            long j6222 = j;
            String str4222 = str2;
            zzai zzm222 = zzakVar6222.zzm(zza(), str4222, j6222 + 1, true, zzak222, false, equals222, false);
            long j7222 = zzm222.zzb;
            zzg();
            intValue = j7222 - ((Integer) zzeg.zzk.zza(null)).intValue();
            if (intValue <= 0) {
            }
        } catch (Throwable th) {
            zzak zzakVar29 = this.zze;
            zzal(zzakVar29);
            zzakVar29.zzx();
            throw th;
        }
    }

    final boolean zzZ() {
        zzaB().zzg();
        FileLock fileLock = this.zzw;
        if (fileLock == null || !fileLock.isValid()) {
            this.zze.zzt.zzf();
            try {
                FileChannel channel = new RandomAccessFile(new File(this.zzn.zzaw().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
                this.zzx = channel;
                FileLock tryLock = channel.tryLock();
                this.zzw = tryLock;
                if (tryLock != null) {
                    zzaA().zzj().zza("Storage concurrent access okay");
                    return true;
                }
                zzaA().zzd().zza("Storage concurrent data access panic");
                return false;
            } catch (FileNotFoundException e) {
                zzaA().zzd().zzb("Failed to acquire storage lock", e);
                return false;
            } catch (IOException e2) {
                zzaA().zzd().zzb("Failed to access storage lock file", e2);
                return false;
            } catch (OverlappingFileLockException e3) {
                zzaA().zzk().zzb("Storage lock already acquired", e3);
                return false;
            }
        }
        zzaA().zzj().zza("Storage concurrent access okay");
        return true;
    }

    final long zza() {
        long currentTimeMillis = zzax().currentTimeMillis();
        zzkb zzkbVar = this.zzk;
        zzkbVar.zzW();
        zzkbVar.zzg();
        long zza = zzkbVar.zze.zza();
        if (zza == 0) {
            zza = zzkbVar.zzt.zzv().zzG().nextInt(86400000) + 1;
            zzkbVar.zze.zzb(zza);
        }
        return ((((currentTimeMillis + zza) / 1000) / 60) / 60) / 24;
    }

    @Override // com.google.android.gms.measurement.internal.zzgy
    public final zzet zzaA() {
        return ((zzgd) Preconditions.checkNotNull(this.zzn)).zzaA();
    }

    @Override // com.google.android.gms.measurement.internal.zzgy
    public final zzga zzaB() {
        return ((zzgd) Preconditions.checkNotNull(this.zzn)).zzaB();
    }

    @Override // com.google.android.gms.measurement.internal.zzgy
    public final Context zzaw() {
        return this.zzn.zzaw();
    }

    @Override // com.google.android.gms.measurement.internal.zzgy
    public final Clock zzax() {
        return ((zzgd) Preconditions.checkNotNull(this.zzn)).zzax();
    }

    @Override // com.google.android.gms.measurement.internal.zzgy
    public final zzab zzay() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzh zzd(zzq zzqVar) {
        String str;
        zzaB().zzg();
        zzB();
        Preconditions.checkNotNull(zzqVar);
        Preconditions.checkNotEmpty(zzqVar.zza);
        zzlf zzlfVar = null;
        if (!zzqVar.zzw.isEmpty()) {
            this.zzC.put(zzqVar.zza, new zzlg(this, zzqVar.zzw));
        }
        zzak zzakVar = this.zze;
        zzal(zzakVar);
        zzh zzj = zzakVar.zzj(zzqVar.zza);
        zzhb zzd = zzq(zzqVar.zza).zzd(zzhb.zzc(zzqVar.zzv, 100));
        zzha zzhaVar = zzha.AD_STORAGE;
        if (zzd.zzj(zzhaVar)) {
            str = this.zzk.zzf(zzqVar.zza, zzqVar.zzo);
        } else {
            str = "";
        }
        if (zzj == null) {
            zzj = new zzh(this.zzn, zzqVar.zza);
            if (zzd.zzj(zzha.ANALYTICS_STORAGE)) {
                zzj.zzJ(zzw(zzd));
            }
            if (zzd.zzj(zzhaVar)) {
                zzj.zzag(str);
            }
        } else if (!zzd.zzj(zzhaVar) || str == null || str.equals(zzj.zzC())) {
            if (TextUtils.isEmpty(zzj.zzw()) && zzd.zzj(zzha.ANALYTICS_STORAGE)) {
                zzj.zzJ(zzw(zzd));
            }
        } else {
            zzj.zzag(str);
            if (zzqVar.zzo && !"00000000-0000-0000-0000-000000000000".equals(this.zzk.zzd(zzqVar.zza, zzd).first)) {
                zzj.zzJ(zzw(zzd));
                zzak zzakVar2 = this.zze;
                zzal(zzakVar2);
                if (zzakVar2.zzp(zzqVar.zza, "_id") != null) {
                    zzak zzakVar3 = this.zze;
                    zzal(zzakVar3);
                    if (zzakVar3.zzp(zzqVar.zza, "_lair") == null) {
                        zzlm zzlmVar = new zzlm(zzqVar.zza, "auto", "_lair", zzax().currentTimeMillis(), 1L);
                        zzak zzakVar4 = this.zze;
                        zzal(zzakVar4);
                        zzakVar4.zzL(zzlmVar);
                    }
                }
            }
        }
        zzj.zzY(zzqVar.zzb);
        zzj.zzH(zzqVar.zzq);
        if (!TextUtils.isEmpty(zzqVar.zzk)) {
            zzj.zzX(zzqVar.zzk);
        }
        long j = zzqVar.zze;
        if (j != 0) {
            zzj.zzZ(j);
        }
        if (!TextUtils.isEmpty(zzqVar.zzc)) {
            zzj.zzL(zzqVar.zzc);
        }
        zzj.zzM(zzqVar.zzj);
        String str2 = zzqVar.zzd;
        if (str2 != null) {
            zzj.zzK(str2);
        }
        zzj.zzU(zzqVar.zzf);
        zzj.zzae(zzqVar.zzh);
        if (!TextUtils.isEmpty(zzqVar.zzg)) {
            zzj.zzaa(zzqVar.zzg);
        }
        zzj.zzI(zzqVar.zzo);
        zzj.zzaf(zzqVar.zzr);
        zzj.zzV(zzqVar.zzs);
        zzqu.zzc();
        if (zzg().zzs(null, zzeg.zzam) || zzg().zzs(zzqVar.zza, zzeg.zzao)) {
            zzj.zzai(zzqVar.zzx);
        }
        zzop.zzc();
        if (!zzg().zzs(null, zzeg.zzal)) {
            zzop.zzc();
            if (zzg().zzs(null, zzeg.zzak)) {
                zzj.zzah(null);
            }
        } else {
            zzj.zzah(zzqVar.zzt);
        }
        zzrd.zzc();
        if (zzg().zzs(null, zzeg.zzaq)) {
            zzj.zzak(zzqVar.zzy);
        }
        zzpz.zzc();
        if (zzg().zzs(null, zzeg.zzaE)) {
            zzj.zzal(zzqVar.zzz);
        }
        if (zzj.zzao()) {
            zzak zzakVar5 = this.zze;
            zzal(zzakVar5);
            zzakVar5.zzD(zzj);
        }
        return zzj;
    }

    public final zzaa zzf() {
        zzaa zzaaVar = this.zzh;
        zzal(zzaaVar);
        return zzaaVar;
    }

    public final zzag zzg() {
        return ((zzgd) Preconditions.checkNotNull(this.zzn)).zzf();
    }

    public final zzak zzh() {
        zzak zzakVar = this.zze;
        zzal(zzakVar);
        return zzakVar;
    }

    public final zzeo zzi() {
        return this.zzn.zzj();
    }

    public final zzez zzj() {
        zzez zzezVar = this.zzd;
        zzal(zzezVar);
        return zzezVar;
    }

    public final zzfb zzl() {
        zzfb zzfbVar = this.zzf;
        if (zzfbVar != null) {
            return zzfbVar;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    public final zzfu zzm() {
        zzfu zzfuVar = this.zzc;
        zzal(zzfuVar);
        return zzfuVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzgd zzp() {
        return this.zzn;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzhb zzq(String str) {
        String str2;
        zzhb zzhbVar = zzhb.zza;
        zzaB().zzg();
        zzB();
        zzhb zzhbVar2 = (zzhb) this.zzB.get(str);
        if (zzhbVar2 != null) {
            return zzhbVar2;
        }
        zzak zzakVar = this.zze;
        zzal(zzakVar);
        Preconditions.checkNotNull(str);
        zzakVar.zzg();
        zzakVar.zzW();
        Cursor cursor = null;
        try {
            try {
                cursor = zzakVar.zzh().rawQuery("select consent_state from consent_settings where app_id=? limit 1;", new String[]{str});
                if (cursor.moveToFirst()) {
                    str2 = cursor.getString(0);
                    cursor.close();
                } else {
                    cursor.close();
                    str2 = "G1";
                }
                zzhb zzc = zzhb.zzc(str2, 100);
                zzV(str, zzc);
                return zzc;
            } catch (SQLiteException e) {
                zzakVar.zzt.zzaA().zzd().zzc("Database error", "select consent_state from consent_settings where app_id=? limit 1;", e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final zzip zzr() {
        zzip zzipVar = this.zzj;
        zzal(zzipVar);
        return zzipVar;
    }

    public final zzkb zzs() {
        return this.zzk;
    }

    public final zzlj zzu() {
        zzlj zzljVar = this.zzi;
        zzal(zzljVar);
        return zzljVar;
    }

    public final zzlp zzv() {
        return ((zzgd) Preconditions.checkNotNull(this.zzn)).zzv();
    }

    final String zzw(zzhb zzhbVar) {
        if (!zzhbVar.zzj(zzha.ANALYTICS_STORAGE)) {
            return null;
        }
        byte[] bArr = new byte[16];
        zzv().zzG().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzx(zzq zzqVar) {
        try {
            return (String) zzaB().zzh(new zzla(this, zzqVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            zzaA().zzd().zzc("Failed to get app instance id. appId", zzet.zzn(zzqVar.zza), e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzz(Runnable runnable) {
        zzaB().zzg();
        if (this.zzq == null) {
            this.zzq = new ArrayList();
        }
        this.zzq.add(runnable);
    }
}
