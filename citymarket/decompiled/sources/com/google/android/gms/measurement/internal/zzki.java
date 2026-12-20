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
import androidx.collection.a;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzlf;
import com.google.android.gms.internal.measurement.zzlu;
import com.google.android.gms.internal.measurement.zzmg;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.api.client.http.HttpStatusCodes;
import com.google.common.net.HttpHeaders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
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
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.zip.GZIPInputStream;
import org.apache.commons.lang.time.DateUtils;

/* loaded from: classes2.dex */
public final class zzki implements zzgk {
    private static volatile zzki zzb;
    private final Map<String, zzaf> zzA;

    @VisibleForTesting
    long zza;
    private final zzfg zzc;
    private final zzes zzd;
    private zzai zze;
    private zzeu zzf;
    private zzjx zzg;
    private zzy zzh;
    private final zzkk zzi;
    private zzhw zzj;
    private zzjg zzk;
    private final zzka zzl;
    private final zzfp zzm;
    private boolean zzo;
    private List<Runnable> zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;
    private boolean zzt;
    private boolean zzu;
    private FileLock zzv;
    private FileChannel zzw;
    private List<Long> zzx;
    private List<Long> zzy;
    private long zzz;
    private boolean zzn = false;
    private final zzko zzB = new zzkg(this);

    zzki(zzkj zzkjVar, zzfp zzfpVar) {
        Preconditions.checkNotNull(zzkjVar);
        this.zzm = zzfp.zzC(zzkjVar.zza, null, null);
        this.zzz = -1L;
        this.zzl = new zzka(this);
        zzkk zzkkVar = new zzkk(this);
        zzkkVar.zzaa();
        this.zzi = zzkkVar;
        zzes zzesVar = new zzes(this);
        zzesVar.zzaa();
        this.zzd = zzesVar;
        zzfg zzfgVar = new zzfg(this);
        zzfgVar.zzaa();
        this.zzc = zzfgVar;
        this.zzA = new HashMap();
        zzav().zzh(new zzkb(this, zzkjVar));
    }

    static /* synthetic */ void zzX(zzki zzkiVar, zzkj zzkjVar) {
        zzkiVar.zzav().zzg();
        zzai zzaiVar = new zzai(zzkiVar);
        zzaiVar.zzaa();
        zzkiVar.zze = zzaiVar;
        zzkiVar.zzd().zza((zzad) Preconditions.checkNotNull(zzkiVar.zzc));
        zzjg zzjgVar = new zzjg(zzkiVar);
        zzjgVar.zzaa();
        zzkiVar.zzk = zzjgVar;
        zzy zzyVar = new zzy(zzkiVar);
        zzyVar.zzaa();
        zzkiVar.zzh = zzyVar;
        zzhw zzhwVar = new zzhw(zzkiVar);
        zzhwVar.zzaa();
        zzkiVar.zzj = zzhwVar;
        zzjx zzjxVar = new zzjx(zzkiVar);
        zzjxVar.zzaa();
        zzkiVar.zzg = zzjxVar;
        zzkiVar.zzf = new zzeu(zzkiVar);
        if (zzkiVar.zzq != zzkiVar.zzr) {
            zzkiVar.zzau().zzb().zzc("Not all upload components initialized", Integer.valueOf(zzkiVar.zzq), Integer.valueOf(zzkiVar.zzr));
        }
        zzkiVar.zzn = true;
    }

    @VisibleForTesting
    static final void zzZ(com.google.android.gms.internal.measurement.zzdb zzdbVar, int i10, String str) {
        List<com.google.android.gms.internal.measurement.zzdg> zza = zzdbVar.zza();
        for (int i11 = 0; i11 < zza.size(); i11++) {
            if ("_err".equals(zza.get(i11).zzb())) {
                return;
            }
        }
        com.google.android.gms.internal.measurement.zzdf zzn = com.google.android.gms.internal.measurement.zzdg.zzn();
        zzn.zza("_err");
        zzn.zzd(Long.valueOf(i10).longValue());
        com.google.android.gms.internal.measurement.zzdg zzaA = zzn.zzaA();
        com.google.android.gms.internal.measurement.zzdf zzn2 = com.google.android.gms.internal.measurement.zzdg.zzn();
        zzn2.zza("_ev");
        zzn2.zzb(str);
        com.google.android.gms.internal.measurement.zzdg zzaA2 = zzn2.zzaA();
        zzdbVar.zzf(zzaA);
        zzdbVar.zzf(zzaA2);
    }

    public static zzki zza(Context context) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (zzb == null) {
            synchronized (zzki.class) {
                try {
                    if (zzb == null) {
                        zzb = new zzki((zzkj) Preconditions.checkNotNull(new zzkj(context)), null);
                    }
                } finally {
                }
            }
        }
        return zzb;
    }

    @VisibleForTesting
    static final void zzaa(com.google.android.gms.internal.measurement.zzdb zzdbVar, String str) {
        List<com.google.android.gms.internal.measurement.zzdg> zza = zzdbVar.zza();
        for (int i10 = 0; i10 < zza.size(); i10++) {
            if (str.equals(zza.get(i10).zzb())) {
                zzdbVar.zzj(i10);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0682 A[Catch: all -> 0x010f, TryCatch #2 {all -> 0x010f, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x0059, B:12:0x006f, B:15:0x0096, B:17:0x00cc, B:20:0x00de, B:22:0x00e8, B:25:0x06dd, B:26:0x0124, B:28:0x0132, B:31:0x0152, B:33:0x0158, B:35:0x016a, B:37:0x0178, B:39:0x0188, B:41:0x0195, B:46:0x019a, B:49:0x01b3, B:65:0x03e4, B:66:0x03f0, B:69:0x03fa, B:73:0x041d, B:74:0x040c, B:83:0x049b, B:85:0x04a7, B:88:0x04ba, B:90:0x04cc, B:92:0x04d8, B:96:0x0672, B:98:0x067c, B:100:0x0682, B:101:0x0696, B:102:0x069a, B:104:0x06ad, B:105:0x06c2, B:106:0x06cb, B:113:0x0513, B:115:0x0522, B:118:0x0537, B:120:0x0549, B:122:0x0555, B:129:0x058c, B:131:0x05a2, B:133:0x05ae, B:136:0x05c1, B:138:0x05d5, B:141:0x0622, B:142:0x0629, B:144:0x062f, B:146:0x063e, B:147:0x0642, B:149:0x064a, B:151:0x0654, B:152:0x0664, B:155:0x0425, B:157:0x0431, B:159:0x043d, B:163:0x0483, B:164:0x045b, B:167:0x046d, B:169:0x0473, B:171:0x047d, B:176:0x0216, B:179:0x0220, B:181:0x022e, B:183:0x0271, B:184:0x0249, B:186:0x0258, B:193:0x027c, B:195:0x02af, B:196:0x02d9, B:198:0x0310, B:199:0x0317, B:202:0x0323, B:204:0x0359, B:205:0x0374, B:207:0x037a, B:209:0x038a, B:211:0x039e, B:212:0x0393, B:221:0x03a9, B:224:0x03b0, B:225:0x03c8, B:242:0x06f8, B:244:0x0706, B:246:0x0711, B:248:0x0748, B:249:0x071a, B:251:0x0725, B:253:0x072b, B:255:0x0737, B:257:0x0741, B:260:0x074a, B:261:0x0758, B:263:0x075e, B:266:0x0770, B:267:0x077e, B:269:0x0786, B:270:0x07ad, B:272:0x07d2, B:274:0x07e3, B:276:0x07e9, B:278:0x07f5, B:279:0x0826, B:281:0x082c, B:285:0x083c, B:283:0x0840, B:287:0x0843, B:288:0x0846, B:289:0x0854, B:291:0x085a, B:293:0x086a, B:294:0x0871, B:296:0x087d, B:298:0x0884, B:301:0x0887, B:303:0x08c5, B:304:0x08d8, B:306:0x08de, B:309:0x08f6, B:311:0x0911, B:313:0x0928, B:315:0x092d, B:317:0x0931, B:319:0x0935, B:321:0x093f, B:322:0x0949, B:324:0x094d, B:326:0x0953, B:327:0x0963, B:328:0x096c, B:330:0x0bb6, B:331:0x0978, B:396:0x098f, B:334:0x09ab, B:336:0x09cd, B:337:0x09d5, B:339:0x09db, B:343:0x09ed, B:348:0x0a16, B:349:0x0a36, B:351:0x0a42, B:353:0x0a57, B:354:0x0a98, B:357:0x0ab0, B:359:0x0ab7, B:361:0x0ac6, B:363:0x0aca, B:365:0x0ace, B:367:0x0ad2, B:368:0x0ae0, B:370:0x0ae6, B:372:0x0b02, B:373:0x0b07, B:374:0x0bb3, B:376:0x0b21, B:378:0x0b29, B:381:0x0b50, B:383:0x0b7c, B:384:0x0b88, B:387:0x0b9a, B:389:0x0ba4, B:390:0x0b36, B:394:0x0a01, B:400:0x0996, B:402:0x0bbf, B:404:0x0bcc, B:405:0x0bd2, B:406:0x0bda, B:408:0x0be0, B:411:0x0bfa, B:413:0x0c0b, B:414:0x0c7f, B:416:0x0c85, B:418:0x0c9b, B:421:0x0ca2, B:422:0x0cd3, B:423:0x0caa, B:425:0x0cb6, B:426:0x0cbc, B:427:0x0ce3, B:428:0x0cfb, B:431:0x0d03, B:433:0x0d08, B:436:0x0d18, B:438:0x0d32, B:439:0x0d4d, B:441:0x0d56, B:442:0x0d75, B:449:0x0d62, B:450:0x0c23, B:452:0x0c29, B:454:0x0c33, B:455:0x0c3a, B:460:0x0c4a, B:461:0x0c51, B:463:0x0c70, B:464:0x0c77, B:465:0x0c74, B:466:0x0c4e, B:468:0x0c37, B:470:0x078b, B:472:0x0793, B:475:0x0d87), top: B:2:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x069a A[Catch: all -> 0x010f, TryCatch #2 {all -> 0x010f, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x0059, B:12:0x006f, B:15:0x0096, B:17:0x00cc, B:20:0x00de, B:22:0x00e8, B:25:0x06dd, B:26:0x0124, B:28:0x0132, B:31:0x0152, B:33:0x0158, B:35:0x016a, B:37:0x0178, B:39:0x0188, B:41:0x0195, B:46:0x019a, B:49:0x01b3, B:65:0x03e4, B:66:0x03f0, B:69:0x03fa, B:73:0x041d, B:74:0x040c, B:83:0x049b, B:85:0x04a7, B:88:0x04ba, B:90:0x04cc, B:92:0x04d8, B:96:0x0672, B:98:0x067c, B:100:0x0682, B:101:0x0696, B:102:0x069a, B:104:0x06ad, B:105:0x06c2, B:106:0x06cb, B:113:0x0513, B:115:0x0522, B:118:0x0537, B:120:0x0549, B:122:0x0555, B:129:0x058c, B:131:0x05a2, B:133:0x05ae, B:136:0x05c1, B:138:0x05d5, B:141:0x0622, B:142:0x0629, B:144:0x062f, B:146:0x063e, B:147:0x0642, B:149:0x064a, B:151:0x0654, B:152:0x0664, B:155:0x0425, B:157:0x0431, B:159:0x043d, B:163:0x0483, B:164:0x045b, B:167:0x046d, B:169:0x0473, B:171:0x047d, B:176:0x0216, B:179:0x0220, B:181:0x022e, B:183:0x0271, B:184:0x0249, B:186:0x0258, B:193:0x027c, B:195:0x02af, B:196:0x02d9, B:198:0x0310, B:199:0x0317, B:202:0x0323, B:204:0x0359, B:205:0x0374, B:207:0x037a, B:209:0x038a, B:211:0x039e, B:212:0x0393, B:221:0x03a9, B:224:0x03b0, B:225:0x03c8, B:242:0x06f8, B:244:0x0706, B:246:0x0711, B:248:0x0748, B:249:0x071a, B:251:0x0725, B:253:0x072b, B:255:0x0737, B:257:0x0741, B:260:0x074a, B:261:0x0758, B:263:0x075e, B:266:0x0770, B:267:0x077e, B:269:0x0786, B:270:0x07ad, B:272:0x07d2, B:274:0x07e3, B:276:0x07e9, B:278:0x07f5, B:279:0x0826, B:281:0x082c, B:285:0x083c, B:283:0x0840, B:287:0x0843, B:288:0x0846, B:289:0x0854, B:291:0x085a, B:293:0x086a, B:294:0x0871, B:296:0x087d, B:298:0x0884, B:301:0x0887, B:303:0x08c5, B:304:0x08d8, B:306:0x08de, B:309:0x08f6, B:311:0x0911, B:313:0x0928, B:315:0x092d, B:317:0x0931, B:319:0x0935, B:321:0x093f, B:322:0x0949, B:324:0x094d, B:326:0x0953, B:327:0x0963, B:328:0x096c, B:330:0x0bb6, B:331:0x0978, B:396:0x098f, B:334:0x09ab, B:336:0x09cd, B:337:0x09d5, B:339:0x09db, B:343:0x09ed, B:348:0x0a16, B:349:0x0a36, B:351:0x0a42, B:353:0x0a57, B:354:0x0a98, B:357:0x0ab0, B:359:0x0ab7, B:361:0x0ac6, B:363:0x0aca, B:365:0x0ace, B:367:0x0ad2, B:368:0x0ae0, B:370:0x0ae6, B:372:0x0b02, B:373:0x0b07, B:374:0x0bb3, B:376:0x0b21, B:378:0x0b29, B:381:0x0b50, B:383:0x0b7c, B:384:0x0b88, B:387:0x0b9a, B:389:0x0ba4, B:390:0x0b36, B:394:0x0a01, B:400:0x0996, B:402:0x0bbf, B:404:0x0bcc, B:405:0x0bd2, B:406:0x0bda, B:408:0x0be0, B:411:0x0bfa, B:413:0x0c0b, B:414:0x0c7f, B:416:0x0c85, B:418:0x0c9b, B:421:0x0ca2, B:422:0x0cd3, B:423:0x0caa, B:425:0x0cb6, B:426:0x0cbc, B:427:0x0ce3, B:428:0x0cfb, B:431:0x0d03, B:433:0x0d08, B:436:0x0d18, B:438:0x0d32, B:439:0x0d4d, B:441:0x0d56, B:442:0x0d75, B:449:0x0d62, B:450:0x0c23, B:452:0x0c29, B:454:0x0c33, B:455:0x0c3a, B:460:0x0c4a, B:461:0x0c51, B:463:0x0c70, B:464:0x0c77, B:465:0x0c74, B:466:0x0c4e, B:468:0x0c37, B:470:0x078b, B:472:0x0793, B:475:0x0d87), top: B:2:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0513 A[Catch: all -> 0x010f, TryCatch #2 {all -> 0x010f, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x0059, B:12:0x006f, B:15:0x0096, B:17:0x00cc, B:20:0x00de, B:22:0x00e8, B:25:0x06dd, B:26:0x0124, B:28:0x0132, B:31:0x0152, B:33:0x0158, B:35:0x016a, B:37:0x0178, B:39:0x0188, B:41:0x0195, B:46:0x019a, B:49:0x01b3, B:65:0x03e4, B:66:0x03f0, B:69:0x03fa, B:73:0x041d, B:74:0x040c, B:83:0x049b, B:85:0x04a7, B:88:0x04ba, B:90:0x04cc, B:92:0x04d8, B:96:0x0672, B:98:0x067c, B:100:0x0682, B:101:0x0696, B:102:0x069a, B:104:0x06ad, B:105:0x06c2, B:106:0x06cb, B:113:0x0513, B:115:0x0522, B:118:0x0537, B:120:0x0549, B:122:0x0555, B:129:0x058c, B:131:0x05a2, B:133:0x05ae, B:136:0x05c1, B:138:0x05d5, B:141:0x0622, B:142:0x0629, B:144:0x062f, B:146:0x063e, B:147:0x0642, B:149:0x064a, B:151:0x0654, B:152:0x0664, B:155:0x0425, B:157:0x0431, B:159:0x043d, B:163:0x0483, B:164:0x045b, B:167:0x046d, B:169:0x0473, B:171:0x047d, B:176:0x0216, B:179:0x0220, B:181:0x022e, B:183:0x0271, B:184:0x0249, B:186:0x0258, B:193:0x027c, B:195:0x02af, B:196:0x02d9, B:198:0x0310, B:199:0x0317, B:202:0x0323, B:204:0x0359, B:205:0x0374, B:207:0x037a, B:209:0x038a, B:211:0x039e, B:212:0x0393, B:221:0x03a9, B:224:0x03b0, B:225:0x03c8, B:242:0x06f8, B:244:0x0706, B:246:0x0711, B:248:0x0748, B:249:0x071a, B:251:0x0725, B:253:0x072b, B:255:0x0737, B:257:0x0741, B:260:0x074a, B:261:0x0758, B:263:0x075e, B:266:0x0770, B:267:0x077e, B:269:0x0786, B:270:0x07ad, B:272:0x07d2, B:274:0x07e3, B:276:0x07e9, B:278:0x07f5, B:279:0x0826, B:281:0x082c, B:285:0x083c, B:283:0x0840, B:287:0x0843, B:288:0x0846, B:289:0x0854, B:291:0x085a, B:293:0x086a, B:294:0x0871, B:296:0x087d, B:298:0x0884, B:301:0x0887, B:303:0x08c5, B:304:0x08d8, B:306:0x08de, B:309:0x08f6, B:311:0x0911, B:313:0x0928, B:315:0x092d, B:317:0x0931, B:319:0x0935, B:321:0x093f, B:322:0x0949, B:324:0x094d, B:326:0x0953, B:327:0x0963, B:328:0x096c, B:330:0x0bb6, B:331:0x0978, B:396:0x098f, B:334:0x09ab, B:336:0x09cd, B:337:0x09d5, B:339:0x09db, B:343:0x09ed, B:348:0x0a16, B:349:0x0a36, B:351:0x0a42, B:353:0x0a57, B:354:0x0a98, B:357:0x0ab0, B:359:0x0ab7, B:361:0x0ac6, B:363:0x0aca, B:365:0x0ace, B:367:0x0ad2, B:368:0x0ae0, B:370:0x0ae6, B:372:0x0b02, B:373:0x0b07, B:374:0x0bb3, B:376:0x0b21, B:378:0x0b29, B:381:0x0b50, B:383:0x0b7c, B:384:0x0b88, B:387:0x0b9a, B:389:0x0ba4, B:390:0x0b36, B:394:0x0a01, B:400:0x0996, B:402:0x0bbf, B:404:0x0bcc, B:405:0x0bd2, B:406:0x0bda, B:408:0x0be0, B:411:0x0bfa, B:413:0x0c0b, B:414:0x0c7f, B:416:0x0c85, B:418:0x0c9b, B:421:0x0ca2, B:422:0x0cd3, B:423:0x0caa, B:425:0x0cb6, B:426:0x0cbc, B:427:0x0ce3, B:428:0x0cfb, B:431:0x0d03, B:433:0x0d08, B:436:0x0d18, B:438:0x0d32, B:439:0x0d4d, B:441:0x0d56, B:442:0x0d75, B:449:0x0d62, B:450:0x0c23, B:452:0x0c29, B:454:0x0c33, B:455:0x0c3a, B:460:0x0c4a, B:461:0x0c51, B:463:0x0c70, B:464:0x0c77, B:465:0x0c74, B:466:0x0c4e, B:468:0x0c37, B:470:0x078b, B:472:0x0793, B:475:0x0d87), top: B:2:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:336:0x09cd A[Catch: all -> 0x010f, TryCatch #2 {all -> 0x010f, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x0059, B:12:0x006f, B:15:0x0096, B:17:0x00cc, B:20:0x00de, B:22:0x00e8, B:25:0x06dd, B:26:0x0124, B:28:0x0132, B:31:0x0152, B:33:0x0158, B:35:0x016a, B:37:0x0178, B:39:0x0188, B:41:0x0195, B:46:0x019a, B:49:0x01b3, B:65:0x03e4, B:66:0x03f0, B:69:0x03fa, B:73:0x041d, B:74:0x040c, B:83:0x049b, B:85:0x04a7, B:88:0x04ba, B:90:0x04cc, B:92:0x04d8, B:96:0x0672, B:98:0x067c, B:100:0x0682, B:101:0x0696, B:102:0x069a, B:104:0x06ad, B:105:0x06c2, B:106:0x06cb, B:113:0x0513, B:115:0x0522, B:118:0x0537, B:120:0x0549, B:122:0x0555, B:129:0x058c, B:131:0x05a2, B:133:0x05ae, B:136:0x05c1, B:138:0x05d5, B:141:0x0622, B:142:0x0629, B:144:0x062f, B:146:0x063e, B:147:0x0642, B:149:0x064a, B:151:0x0654, B:152:0x0664, B:155:0x0425, B:157:0x0431, B:159:0x043d, B:163:0x0483, B:164:0x045b, B:167:0x046d, B:169:0x0473, B:171:0x047d, B:176:0x0216, B:179:0x0220, B:181:0x022e, B:183:0x0271, B:184:0x0249, B:186:0x0258, B:193:0x027c, B:195:0x02af, B:196:0x02d9, B:198:0x0310, B:199:0x0317, B:202:0x0323, B:204:0x0359, B:205:0x0374, B:207:0x037a, B:209:0x038a, B:211:0x039e, B:212:0x0393, B:221:0x03a9, B:224:0x03b0, B:225:0x03c8, B:242:0x06f8, B:244:0x0706, B:246:0x0711, B:248:0x0748, B:249:0x071a, B:251:0x0725, B:253:0x072b, B:255:0x0737, B:257:0x0741, B:260:0x074a, B:261:0x0758, B:263:0x075e, B:266:0x0770, B:267:0x077e, B:269:0x0786, B:270:0x07ad, B:272:0x07d2, B:274:0x07e3, B:276:0x07e9, B:278:0x07f5, B:279:0x0826, B:281:0x082c, B:285:0x083c, B:283:0x0840, B:287:0x0843, B:288:0x0846, B:289:0x0854, B:291:0x085a, B:293:0x086a, B:294:0x0871, B:296:0x087d, B:298:0x0884, B:301:0x0887, B:303:0x08c5, B:304:0x08d8, B:306:0x08de, B:309:0x08f6, B:311:0x0911, B:313:0x0928, B:315:0x092d, B:317:0x0931, B:319:0x0935, B:321:0x093f, B:322:0x0949, B:324:0x094d, B:326:0x0953, B:327:0x0963, B:328:0x096c, B:330:0x0bb6, B:331:0x0978, B:396:0x098f, B:334:0x09ab, B:336:0x09cd, B:337:0x09d5, B:339:0x09db, B:343:0x09ed, B:348:0x0a16, B:349:0x0a36, B:351:0x0a42, B:353:0x0a57, B:354:0x0a98, B:357:0x0ab0, B:359:0x0ab7, B:361:0x0ac6, B:363:0x0aca, B:365:0x0ace, B:367:0x0ad2, B:368:0x0ae0, B:370:0x0ae6, B:372:0x0b02, B:373:0x0b07, B:374:0x0bb3, B:376:0x0b21, B:378:0x0b29, B:381:0x0b50, B:383:0x0b7c, B:384:0x0b88, B:387:0x0b9a, B:389:0x0ba4, B:390:0x0b36, B:394:0x0a01, B:400:0x0996, B:402:0x0bbf, B:404:0x0bcc, B:405:0x0bd2, B:406:0x0bda, B:408:0x0be0, B:411:0x0bfa, B:413:0x0c0b, B:414:0x0c7f, B:416:0x0c85, B:418:0x0c9b, B:421:0x0ca2, B:422:0x0cd3, B:423:0x0caa, B:425:0x0cb6, B:426:0x0cbc, B:427:0x0ce3, B:428:0x0cfb, B:431:0x0d03, B:433:0x0d08, B:436:0x0d18, B:438:0x0d32, B:439:0x0d4d, B:441:0x0d56, B:442:0x0d75, B:449:0x0d62, B:450:0x0c23, B:452:0x0c29, B:454:0x0c33, B:455:0x0c3a, B:460:0x0c4a, B:461:0x0c51, B:463:0x0c70, B:464:0x0c77, B:465:0x0c74, B:466:0x0c4e, B:468:0x0c37, B:470:0x078b, B:472:0x0793, B:475:0x0d87), top: B:2:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0a16 A[Catch: all -> 0x010f, TryCatch #2 {all -> 0x010f, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x0059, B:12:0x006f, B:15:0x0096, B:17:0x00cc, B:20:0x00de, B:22:0x00e8, B:25:0x06dd, B:26:0x0124, B:28:0x0132, B:31:0x0152, B:33:0x0158, B:35:0x016a, B:37:0x0178, B:39:0x0188, B:41:0x0195, B:46:0x019a, B:49:0x01b3, B:65:0x03e4, B:66:0x03f0, B:69:0x03fa, B:73:0x041d, B:74:0x040c, B:83:0x049b, B:85:0x04a7, B:88:0x04ba, B:90:0x04cc, B:92:0x04d8, B:96:0x0672, B:98:0x067c, B:100:0x0682, B:101:0x0696, B:102:0x069a, B:104:0x06ad, B:105:0x06c2, B:106:0x06cb, B:113:0x0513, B:115:0x0522, B:118:0x0537, B:120:0x0549, B:122:0x0555, B:129:0x058c, B:131:0x05a2, B:133:0x05ae, B:136:0x05c1, B:138:0x05d5, B:141:0x0622, B:142:0x0629, B:144:0x062f, B:146:0x063e, B:147:0x0642, B:149:0x064a, B:151:0x0654, B:152:0x0664, B:155:0x0425, B:157:0x0431, B:159:0x043d, B:163:0x0483, B:164:0x045b, B:167:0x046d, B:169:0x0473, B:171:0x047d, B:176:0x0216, B:179:0x0220, B:181:0x022e, B:183:0x0271, B:184:0x0249, B:186:0x0258, B:193:0x027c, B:195:0x02af, B:196:0x02d9, B:198:0x0310, B:199:0x0317, B:202:0x0323, B:204:0x0359, B:205:0x0374, B:207:0x037a, B:209:0x038a, B:211:0x039e, B:212:0x0393, B:221:0x03a9, B:224:0x03b0, B:225:0x03c8, B:242:0x06f8, B:244:0x0706, B:246:0x0711, B:248:0x0748, B:249:0x071a, B:251:0x0725, B:253:0x072b, B:255:0x0737, B:257:0x0741, B:260:0x074a, B:261:0x0758, B:263:0x075e, B:266:0x0770, B:267:0x077e, B:269:0x0786, B:270:0x07ad, B:272:0x07d2, B:274:0x07e3, B:276:0x07e9, B:278:0x07f5, B:279:0x0826, B:281:0x082c, B:285:0x083c, B:283:0x0840, B:287:0x0843, B:288:0x0846, B:289:0x0854, B:291:0x085a, B:293:0x086a, B:294:0x0871, B:296:0x087d, B:298:0x0884, B:301:0x0887, B:303:0x08c5, B:304:0x08d8, B:306:0x08de, B:309:0x08f6, B:311:0x0911, B:313:0x0928, B:315:0x092d, B:317:0x0931, B:319:0x0935, B:321:0x093f, B:322:0x0949, B:324:0x094d, B:326:0x0953, B:327:0x0963, B:328:0x096c, B:330:0x0bb6, B:331:0x0978, B:396:0x098f, B:334:0x09ab, B:336:0x09cd, B:337:0x09d5, B:339:0x09db, B:343:0x09ed, B:348:0x0a16, B:349:0x0a36, B:351:0x0a42, B:353:0x0a57, B:354:0x0a98, B:357:0x0ab0, B:359:0x0ab7, B:361:0x0ac6, B:363:0x0aca, B:365:0x0ace, B:367:0x0ad2, B:368:0x0ae0, B:370:0x0ae6, B:372:0x0b02, B:373:0x0b07, B:374:0x0bb3, B:376:0x0b21, B:378:0x0b29, B:381:0x0b50, B:383:0x0b7c, B:384:0x0b88, B:387:0x0b9a, B:389:0x0ba4, B:390:0x0b36, B:394:0x0a01, B:400:0x0996, B:402:0x0bbf, B:404:0x0bcc, B:405:0x0bd2, B:406:0x0bda, B:408:0x0be0, B:411:0x0bfa, B:413:0x0c0b, B:414:0x0c7f, B:416:0x0c85, B:418:0x0c9b, B:421:0x0ca2, B:422:0x0cd3, B:423:0x0caa, B:425:0x0cb6, B:426:0x0cbc, B:427:0x0ce3, B:428:0x0cfb, B:431:0x0d03, B:433:0x0d08, B:436:0x0d18, B:438:0x0d32, B:439:0x0d4d, B:441:0x0d56, B:442:0x0d75, B:449:0x0d62, B:450:0x0c23, B:452:0x0c29, B:454:0x0c33, B:455:0x0c3a, B:460:0x0c4a, B:461:0x0c51, B:463:0x0c70, B:464:0x0c77, B:465:0x0c74, B:466:0x0c4e, B:468:0x0c37, B:470:0x078b, B:472:0x0793, B:475:0x0d87), top: B:2:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0a36 A[Catch: all -> 0x010f, TryCatch #2 {all -> 0x010f, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x0059, B:12:0x006f, B:15:0x0096, B:17:0x00cc, B:20:0x00de, B:22:0x00e8, B:25:0x06dd, B:26:0x0124, B:28:0x0132, B:31:0x0152, B:33:0x0158, B:35:0x016a, B:37:0x0178, B:39:0x0188, B:41:0x0195, B:46:0x019a, B:49:0x01b3, B:65:0x03e4, B:66:0x03f0, B:69:0x03fa, B:73:0x041d, B:74:0x040c, B:83:0x049b, B:85:0x04a7, B:88:0x04ba, B:90:0x04cc, B:92:0x04d8, B:96:0x0672, B:98:0x067c, B:100:0x0682, B:101:0x0696, B:102:0x069a, B:104:0x06ad, B:105:0x06c2, B:106:0x06cb, B:113:0x0513, B:115:0x0522, B:118:0x0537, B:120:0x0549, B:122:0x0555, B:129:0x058c, B:131:0x05a2, B:133:0x05ae, B:136:0x05c1, B:138:0x05d5, B:141:0x0622, B:142:0x0629, B:144:0x062f, B:146:0x063e, B:147:0x0642, B:149:0x064a, B:151:0x0654, B:152:0x0664, B:155:0x0425, B:157:0x0431, B:159:0x043d, B:163:0x0483, B:164:0x045b, B:167:0x046d, B:169:0x0473, B:171:0x047d, B:176:0x0216, B:179:0x0220, B:181:0x022e, B:183:0x0271, B:184:0x0249, B:186:0x0258, B:193:0x027c, B:195:0x02af, B:196:0x02d9, B:198:0x0310, B:199:0x0317, B:202:0x0323, B:204:0x0359, B:205:0x0374, B:207:0x037a, B:209:0x038a, B:211:0x039e, B:212:0x0393, B:221:0x03a9, B:224:0x03b0, B:225:0x03c8, B:242:0x06f8, B:244:0x0706, B:246:0x0711, B:248:0x0748, B:249:0x071a, B:251:0x0725, B:253:0x072b, B:255:0x0737, B:257:0x0741, B:260:0x074a, B:261:0x0758, B:263:0x075e, B:266:0x0770, B:267:0x077e, B:269:0x0786, B:270:0x07ad, B:272:0x07d2, B:274:0x07e3, B:276:0x07e9, B:278:0x07f5, B:279:0x0826, B:281:0x082c, B:285:0x083c, B:283:0x0840, B:287:0x0843, B:288:0x0846, B:289:0x0854, B:291:0x085a, B:293:0x086a, B:294:0x0871, B:296:0x087d, B:298:0x0884, B:301:0x0887, B:303:0x08c5, B:304:0x08d8, B:306:0x08de, B:309:0x08f6, B:311:0x0911, B:313:0x0928, B:315:0x092d, B:317:0x0931, B:319:0x0935, B:321:0x093f, B:322:0x0949, B:324:0x094d, B:326:0x0953, B:327:0x0963, B:328:0x096c, B:330:0x0bb6, B:331:0x0978, B:396:0x098f, B:334:0x09ab, B:336:0x09cd, B:337:0x09d5, B:339:0x09db, B:343:0x09ed, B:348:0x0a16, B:349:0x0a36, B:351:0x0a42, B:353:0x0a57, B:354:0x0a98, B:357:0x0ab0, B:359:0x0ab7, B:361:0x0ac6, B:363:0x0aca, B:365:0x0ace, B:367:0x0ad2, B:368:0x0ae0, B:370:0x0ae6, B:372:0x0b02, B:373:0x0b07, B:374:0x0bb3, B:376:0x0b21, B:378:0x0b29, B:381:0x0b50, B:383:0x0b7c, B:384:0x0b88, B:387:0x0b9a, B:389:0x0ba4, B:390:0x0b36, B:394:0x0a01, B:400:0x0996, B:402:0x0bbf, B:404:0x0bcc, B:405:0x0bd2, B:406:0x0bda, B:408:0x0be0, B:411:0x0bfa, B:413:0x0c0b, B:414:0x0c7f, B:416:0x0c85, B:418:0x0c9b, B:421:0x0ca2, B:422:0x0cd3, B:423:0x0caa, B:425:0x0cb6, B:426:0x0cbc, B:427:0x0ce3, B:428:0x0cfb, B:431:0x0d03, B:433:0x0d08, B:436:0x0d18, B:438:0x0d32, B:439:0x0d4d, B:441:0x0d56, B:442:0x0d75, B:449:0x0d62, B:450:0x0c23, B:452:0x0c29, B:454:0x0c33, B:455:0x0c3a, B:460:0x0c4a, B:461:0x0c51, B:463:0x0c70, B:464:0x0c77, B:465:0x0c74, B:466:0x0c4e, B:468:0x0c37, B:470:0x078b, B:472:0x0793, B:475:0x0d87), top: B:2:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0aad  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0ab7 A[Catch: all -> 0x010f, TryCatch #2 {all -> 0x010f, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x0059, B:12:0x006f, B:15:0x0096, B:17:0x00cc, B:20:0x00de, B:22:0x00e8, B:25:0x06dd, B:26:0x0124, B:28:0x0132, B:31:0x0152, B:33:0x0158, B:35:0x016a, B:37:0x0178, B:39:0x0188, B:41:0x0195, B:46:0x019a, B:49:0x01b3, B:65:0x03e4, B:66:0x03f0, B:69:0x03fa, B:73:0x041d, B:74:0x040c, B:83:0x049b, B:85:0x04a7, B:88:0x04ba, B:90:0x04cc, B:92:0x04d8, B:96:0x0672, B:98:0x067c, B:100:0x0682, B:101:0x0696, B:102:0x069a, B:104:0x06ad, B:105:0x06c2, B:106:0x06cb, B:113:0x0513, B:115:0x0522, B:118:0x0537, B:120:0x0549, B:122:0x0555, B:129:0x058c, B:131:0x05a2, B:133:0x05ae, B:136:0x05c1, B:138:0x05d5, B:141:0x0622, B:142:0x0629, B:144:0x062f, B:146:0x063e, B:147:0x0642, B:149:0x064a, B:151:0x0654, B:152:0x0664, B:155:0x0425, B:157:0x0431, B:159:0x043d, B:163:0x0483, B:164:0x045b, B:167:0x046d, B:169:0x0473, B:171:0x047d, B:176:0x0216, B:179:0x0220, B:181:0x022e, B:183:0x0271, B:184:0x0249, B:186:0x0258, B:193:0x027c, B:195:0x02af, B:196:0x02d9, B:198:0x0310, B:199:0x0317, B:202:0x0323, B:204:0x0359, B:205:0x0374, B:207:0x037a, B:209:0x038a, B:211:0x039e, B:212:0x0393, B:221:0x03a9, B:224:0x03b0, B:225:0x03c8, B:242:0x06f8, B:244:0x0706, B:246:0x0711, B:248:0x0748, B:249:0x071a, B:251:0x0725, B:253:0x072b, B:255:0x0737, B:257:0x0741, B:260:0x074a, B:261:0x0758, B:263:0x075e, B:266:0x0770, B:267:0x077e, B:269:0x0786, B:270:0x07ad, B:272:0x07d2, B:274:0x07e3, B:276:0x07e9, B:278:0x07f5, B:279:0x0826, B:281:0x082c, B:285:0x083c, B:283:0x0840, B:287:0x0843, B:288:0x0846, B:289:0x0854, B:291:0x085a, B:293:0x086a, B:294:0x0871, B:296:0x087d, B:298:0x0884, B:301:0x0887, B:303:0x08c5, B:304:0x08d8, B:306:0x08de, B:309:0x08f6, B:311:0x0911, B:313:0x0928, B:315:0x092d, B:317:0x0931, B:319:0x0935, B:321:0x093f, B:322:0x0949, B:324:0x094d, B:326:0x0953, B:327:0x0963, B:328:0x096c, B:330:0x0bb6, B:331:0x0978, B:396:0x098f, B:334:0x09ab, B:336:0x09cd, B:337:0x09d5, B:339:0x09db, B:343:0x09ed, B:348:0x0a16, B:349:0x0a36, B:351:0x0a42, B:353:0x0a57, B:354:0x0a98, B:357:0x0ab0, B:359:0x0ab7, B:361:0x0ac6, B:363:0x0aca, B:365:0x0ace, B:367:0x0ad2, B:368:0x0ae0, B:370:0x0ae6, B:372:0x0b02, B:373:0x0b07, B:374:0x0bb3, B:376:0x0b21, B:378:0x0b29, B:381:0x0b50, B:383:0x0b7c, B:384:0x0b88, B:387:0x0b9a, B:389:0x0ba4, B:390:0x0b36, B:394:0x0a01, B:400:0x0996, B:402:0x0bbf, B:404:0x0bcc, B:405:0x0bd2, B:406:0x0bda, B:408:0x0be0, B:411:0x0bfa, B:413:0x0c0b, B:414:0x0c7f, B:416:0x0c85, B:418:0x0c9b, B:421:0x0ca2, B:422:0x0cd3, B:423:0x0caa, B:425:0x0cb6, B:426:0x0cbc, B:427:0x0ce3, B:428:0x0cfb, B:431:0x0d03, B:433:0x0d08, B:436:0x0d18, B:438:0x0d32, B:439:0x0d4d, B:441:0x0d56, B:442:0x0d75, B:449:0x0d62, B:450:0x0c23, B:452:0x0c29, B:454:0x0c33, B:455:0x0c3a, B:460:0x0c4a, B:461:0x0c51, B:463:0x0c70, B:464:0x0c77, B:465:0x0c74, B:466:0x0c4e, B:468:0x0c37, B:470:0x078b, B:472:0x0793, B:475:0x0d87), top: B:2:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0ae0 A[Catch: all -> 0x010f, TryCatch #2 {all -> 0x010f, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x0059, B:12:0x006f, B:15:0x0096, B:17:0x00cc, B:20:0x00de, B:22:0x00e8, B:25:0x06dd, B:26:0x0124, B:28:0x0132, B:31:0x0152, B:33:0x0158, B:35:0x016a, B:37:0x0178, B:39:0x0188, B:41:0x0195, B:46:0x019a, B:49:0x01b3, B:65:0x03e4, B:66:0x03f0, B:69:0x03fa, B:73:0x041d, B:74:0x040c, B:83:0x049b, B:85:0x04a7, B:88:0x04ba, B:90:0x04cc, B:92:0x04d8, B:96:0x0672, B:98:0x067c, B:100:0x0682, B:101:0x0696, B:102:0x069a, B:104:0x06ad, B:105:0x06c2, B:106:0x06cb, B:113:0x0513, B:115:0x0522, B:118:0x0537, B:120:0x0549, B:122:0x0555, B:129:0x058c, B:131:0x05a2, B:133:0x05ae, B:136:0x05c1, B:138:0x05d5, B:141:0x0622, B:142:0x0629, B:144:0x062f, B:146:0x063e, B:147:0x0642, B:149:0x064a, B:151:0x0654, B:152:0x0664, B:155:0x0425, B:157:0x0431, B:159:0x043d, B:163:0x0483, B:164:0x045b, B:167:0x046d, B:169:0x0473, B:171:0x047d, B:176:0x0216, B:179:0x0220, B:181:0x022e, B:183:0x0271, B:184:0x0249, B:186:0x0258, B:193:0x027c, B:195:0x02af, B:196:0x02d9, B:198:0x0310, B:199:0x0317, B:202:0x0323, B:204:0x0359, B:205:0x0374, B:207:0x037a, B:209:0x038a, B:211:0x039e, B:212:0x0393, B:221:0x03a9, B:224:0x03b0, B:225:0x03c8, B:242:0x06f8, B:244:0x0706, B:246:0x0711, B:248:0x0748, B:249:0x071a, B:251:0x0725, B:253:0x072b, B:255:0x0737, B:257:0x0741, B:260:0x074a, B:261:0x0758, B:263:0x075e, B:266:0x0770, B:267:0x077e, B:269:0x0786, B:270:0x07ad, B:272:0x07d2, B:274:0x07e3, B:276:0x07e9, B:278:0x07f5, B:279:0x0826, B:281:0x082c, B:285:0x083c, B:283:0x0840, B:287:0x0843, B:288:0x0846, B:289:0x0854, B:291:0x085a, B:293:0x086a, B:294:0x0871, B:296:0x087d, B:298:0x0884, B:301:0x0887, B:303:0x08c5, B:304:0x08d8, B:306:0x08de, B:309:0x08f6, B:311:0x0911, B:313:0x0928, B:315:0x092d, B:317:0x0931, B:319:0x0935, B:321:0x093f, B:322:0x0949, B:324:0x094d, B:326:0x0953, B:327:0x0963, B:328:0x096c, B:330:0x0bb6, B:331:0x0978, B:396:0x098f, B:334:0x09ab, B:336:0x09cd, B:337:0x09d5, B:339:0x09db, B:343:0x09ed, B:348:0x0a16, B:349:0x0a36, B:351:0x0a42, B:353:0x0a57, B:354:0x0a98, B:357:0x0ab0, B:359:0x0ab7, B:361:0x0ac6, B:363:0x0aca, B:365:0x0ace, B:367:0x0ad2, B:368:0x0ae0, B:370:0x0ae6, B:372:0x0b02, B:373:0x0b07, B:374:0x0bb3, B:376:0x0b21, B:378:0x0b29, B:381:0x0b50, B:383:0x0b7c, B:384:0x0b88, B:387:0x0b9a, B:389:0x0ba4, B:390:0x0b36, B:394:0x0a01, B:400:0x0996, B:402:0x0bbf, B:404:0x0bcc, B:405:0x0bd2, B:406:0x0bda, B:408:0x0be0, B:411:0x0bfa, B:413:0x0c0b, B:414:0x0c7f, B:416:0x0c85, B:418:0x0c9b, B:421:0x0ca2, B:422:0x0cd3, B:423:0x0caa, B:425:0x0cb6, B:426:0x0cbc, B:427:0x0ce3, B:428:0x0cfb, B:431:0x0d03, B:433:0x0d08, B:436:0x0d18, B:438:0x0d32, B:439:0x0d4d, B:441:0x0d56, B:442:0x0d75, B:449:0x0d62, B:450:0x0c23, B:452:0x0c29, B:454:0x0c33, B:455:0x0c3a, B:460:0x0c4a, B:461:0x0c51, B:463:0x0c70, B:464:0x0c77, B:465:0x0c74, B:466:0x0c4e, B:468:0x0c37, B:470:0x078b, B:472:0x0793, B:475:0x0d87), top: B:2:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0aaf  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03e4 A[Catch: all -> 0x010f, TryCatch #2 {all -> 0x010f, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x0059, B:12:0x006f, B:15:0x0096, B:17:0x00cc, B:20:0x00de, B:22:0x00e8, B:25:0x06dd, B:26:0x0124, B:28:0x0132, B:31:0x0152, B:33:0x0158, B:35:0x016a, B:37:0x0178, B:39:0x0188, B:41:0x0195, B:46:0x019a, B:49:0x01b3, B:65:0x03e4, B:66:0x03f0, B:69:0x03fa, B:73:0x041d, B:74:0x040c, B:83:0x049b, B:85:0x04a7, B:88:0x04ba, B:90:0x04cc, B:92:0x04d8, B:96:0x0672, B:98:0x067c, B:100:0x0682, B:101:0x0696, B:102:0x069a, B:104:0x06ad, B:105:0x06c2, B:106:0x06cb, B:113:0x0513, B:115:0x0522, B:118:0x0537, B:120:0x0549, B:122:0x0555, B:129:0x058c, B:131:0x05a2, B:133:0x05ae, B:136:0x05c1, B:138:0x05d5, B:141:0x0622, B:142:0x0629, B:144:0x062f, B:146:0x063e, B:147:0x0642, B:149:0x064a, B:151:0x0654, B:152:0x0664, B:155:0x0425, B:157:0x0431, B:159:0x043d, B:163:0x0483, B:164:0x045b, B:167:0x046d, B:169:0x0473, B:171:0x047d, B:176:0x0216, B:179:0x0220, B:181:0x022e, B:183:0x0271, B:184:0x0249, B:186:0x0258, B:193:0x027c, B:195:0x02af, B:196:0x02d9, B:198:0x0310, B:199:0x0317, B:202:0x0323, B:204:0x0359, B:205:0x0374, B:207:0x037a, B:209:0x038a, B:211:0x039e, B:212:0x0393, B:221:0x03a9, B:224:0x03b0, B:225:0x03c8, B:242:0x06f8, B:244:0x0706, B:246:0x0711, B:248:0x0748, B:249:0x071a, B:251:0x0725, B:253:0x072b, B:255:0x0737, B:257:0x0741, B:260:0x074a, B:261:0x0758, B:263:0x075e, B:266:0x0770, B:267:0x077e, B:269:0x0786, B:270:0x07ad, B:272:0x07d2, B:274:0x07e3, B:276:0x07e9, B:278:0x07f5, B:279:0x0826, B:281:0x082c, B:285:0x083c, B:283:0x0840, B:287:0x0843, B:288:0x0846, B:289:0x0854, B:291:0x085a, B:293:0x086a, B:294:0x0871, B:296:0x087d, B:298:0x0884, B:301:0x0887, B:303:0x08c5, B:304:0x08d8, B:306:0x08de, B:309:0x08f6, B:311:0x0911, B:313:0x0928, B:315:0x092d, B:317:0x0931, B:319:0x0935, B:321:0x093f, B:322:0x0949, B:324:0x094d, B:326:0x0953, B:327:0x0963, B:328:0x096c, B:330:0x0bb6, B:331:0x0978, B:396:0x098f, B:334:0x09ab, B:336:0x09cd, B:337:0x09d5, B:339:0x09db, B:343:0x09ed, B:348:0x0a16, B:349:0x0a36, B:351:0x0a42, B:353:0x0a57, B:354:0x0a98, B:357:0x0ab0, B:359:0x0ab7, B:361:0x0ac6, B:363:0x0aca, B:365:0x0ace, B:367:0x0ad2, B:368:0x0ae0, B:370:0x0ae6, B:372:0x0b02, B:373:0x0b07, B:374:0x0bb3, B:376:0x0b21, B:378:0x0b29, B:381:0x0b50, B:383:0x0b7c, B:384:0x0b88, B:387:0x0b9a, B:389:0x0ba4, B:390:0x0b36, B:394:0x0a01, B:400:0x0996, B:402:0x0bbf, B:404:0x0bcc, B:405:0x0bd2, B:406:0x0bda, B:408:0x0be0, B:411:0x0bfa, B:413:0x0c0b, B:414:0x0c7f, B:416:0x0c85, B:418:0x0c9b, B:421:0x0ca2, B:422:0x0cd3, B:423:0x0caa, B:425:0x0cb6, B:426:0x0cbc, B:427:0x0ce3, B:428:0x0cfb, B:431:0x0d03, B:433:0x0d08, B:436:0x0d18, B:438:0x0d32, B:439:0x0d4d, B:441:0x0d56, B:442:0x0d75, B:449:0x0d62, B:450:0x0c23, B:452:0x0c29, B:454:0x0c33, B:455:0x0c3a, B:460:0x0c4a, B:461:0x0c51, B:463:0x0c70, B:464:0x0c77, B:465:0x0c74, B:466:0x0c4e, B:468:0x0c37, B:470:0x078b, B:472:0x0793, B:475:0x0d87), top: B:2:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x04a7 A[Catch: all -> 0x010f, TryCatch #2 {all -> 0x010f, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x0059, B:12:0x006f, B:15:0x0096, B:17:0x00cc, B:20:0x00de, B:22:0x00e8, B:25:0x06dd, B:26:0x0124, B:28:0x0132, B:31:0x0152, B:33:0x0158, B:35:0x016a, B:37:0x0178, B:39:0x0188, B:41:0x0195, B:46:0x019a, B:49:0x01b3, B:65:0x03e4, B:66:0x03f0, B:69:0x03fa, B:73:0x041d, B:74:0x040c, B:83:0x049b, B:85:0x04a7, B:88:0x04ba, B:90:0x04cc, B:92:0x04d8, B:96:0x0672, B:98:0x067c, B:100:0x0682, B:101:0x0696, B:102:0x069a, B:104:0x06ad, B:105:0x06c2, B:106:0x06cb, B:113:0x0513, B:115:0x0522, B:118:0x0537, B:120:0x0549, B:122:0x0555, B:129:0x058c, B:131:0x05a2, B:133:0x05ae, B:136:0x05c1, B:138:0x05d5, B:141:0x0622, B:142:0x0629, B:144:0x062f, B:146:0x063e, B:147:0x0642, B:149:0x064a, B:151:0x0654, B:152:0x0664, B:155:0x0425, B:157:0x0431, B:159:0x043d, B:163:0x0483, B:164:0x045b, B:167:0x046d, B:169:0x0473, B:171:0x047d, B:176:0x0216, B:179:0x0220, B:181:0x022e, B:183:0x0271, B:184:0x0249, B:186:0x0258, B:193:0x027c, B:195:0x02af, B:196:0x02d9, B:198:0x0310, B:199:0x0317, B:202:0x0323, B:204:0x0359, B:205:0x0374, B:207:0x037a, B:209:0x038a, B:211:0x039e, B:212:0x0393, B:221:0x03a9, B:224:0x03b0, B:225:0x03c8, B:242:0x06f8, B:244:0x0706, B:246:0x0711, B:248:0x0748, B:249:0x071a, B:251:0x0725, B:253:0x072b, B:255:0x0737, B:257:0x0741, B:260:0x074a, B:261:0x0758, B:263:0x075e, B:266:0x0770, B:267:0x077e, B:269:0x0786, B:270:0x07ad, B:272:0x07d2, B:274:0x07e3, B:276:0x07e9, B:278:0x07f5, B:279:0x0826, B:281:0x082c, B:285:0x083c, B:283:0x0840, B:287:0x0843, B:288:0x0846, B:289:0x0854, B:291:0x085a, B:293:0x086a, B:294:0x0871, B:296:0x087d, B:298:0x0884, B:301:0x0887, B:303:0x08c5, B:304:0x08d8, B:306:0x08de, B:309:0x08f6, B:311:0x0911, B:313:0x0928, B:315:0x092d, B:317:0x0931, B:319:0x0935, B:321:0x093f, B:322:0x0949, B:324:0x094d, B:326:0x0953, B:327:0x0963, B:328:0x096c, B:330:0x0bb6, B:331:0x0978, B:396:0x098f, B:334:0x09ab, B:336:0x09cd, B:337:0x09d5, B:339:0x09db, B:343:0x09ed, B:348:0x0a16, B:349:0x0a36, B:351:0x0a42, B:353:0x0a57, B:354:0x0a98, B:357:0x0ab0, B:359:0x0ab7, B:361:0x0ac6, B:363:0x0aca, B:365:0x0ace, B:367:0x0ad2, B:368:0x0ae0, B:370:0x0ae6, B:372:0x0b02, B:373:0x0b07, B:374:0x0bb3, B:376:0x0b21, B:378:0x0b29, B:381:0x0b50, B:383:0x0b7c, B:384:0x0b88, B:387:0x0b9a, B:389:0x0ba4, B:390:0x0b36, B:394:0x0a01, B:400:0x0996, B:402:0x0bbf, B:404:0x0bcc, B:405:0x0bd2, B:406:0x0bda, B:408:0x0be0, B:411:0x0bfa, B:413:0x0c0b, B:414:0x0c7f, B:416:0x0c85, B:418:0x0c9b, B:421:0x0ca2, B:422:0x0cd3, B:423:0x0caa, B:425:0x0cb6, B:426:0x0cbc, B:427:0x0ce3, B:428:0x0cfb, B:431:0x0d03, B:433:0x0d08, B:436:0x0d18, B:438:0x0d32, B:439:0x0d4d, B:441:0x0d56, B:442:0x0d75, B:449:0x0d62, B:450:0x0c23, B:452:0x0c29, B:454:0x0c33, B:455:0x0c3a, B:460:0x0c4a, B:461:0x0c51, B:463:0x0c70, B:464:0x0c77, B:465:0x0c74, B:466:0x0c4e, B:468:0x0c37, B:470:0x078b, B:472:0x0793, B:475:0x0d87), top: B:2:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0672 A[Catch: all -> 0x010f, TryCatch #2 {all -> 0x010f, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x0059, B:12:0x006f, B:15:0x0096, B:17:0x00cc, B:20:0x00de, B:22:0x00e8, B:25:0x06dd, B:26:0x0124, B:28:0x0132, B:31:0x0152, B:33:0x0158, B:35:0x016a, B:37:0x0178, B:39:0x0188, B:41:0x0195, B:46:0x019a, B:49:0x01b3, B:65:0x03e4, B:66:0x03f0, B:69:0x03fa, B:73:0x041d, B:74:0x040c, B:83:0x049b, B:85:0x04a7, B:88:0x04ba, B:90:0x04cc, B:92:0x04d8, B:96:0x0672, B:98:0x067c, B:100:0x0682, B:101:0x0696, B:102:0x069a, B:104:0x06ad, B:105:0x06c2, B:106:0x06cb, B:113:0x0513, B:115:0x0522, B:118:0x0537, B:120:0x0549, B:122:0x0555, B:129:0x058c, B:131:0x05a2, B:133:0x05ae, B:136:0x05c1, B:138:0x05d5, B:141:0x0622, B:142:0x0629, B:144:0x062f, B:146:0x063e, B:147:0x0642, B:149:0x064a, B:151:0x0654, B:152:0x0664, B:155:0x0425, B:157:0x0431, B:159:0x043d, B:163:0x0483, B:164:0x045b, B:167:0x046d, B:169:0x0473, B:171:0x047d, B:176:0x0216, B:179:0x0220, B:181:0x022e, B:183:0x0271, B:184:0x0249, B:186:0x0258, B:193:0x027c, B:195:0x02af, B:196:0x02d9, B:198:0x0310, B:199:0x0317, B:202:0x0323, B:204:0x0359, B:205:0x0374, B:207:0x037a, B:209:0x038a, B:211:0x039e, B:212:0x0393, B:221:0x03a9, B:224:0x03b0, B:225:0x03c8, B:242:0x06f8, B:244:0x0706, B:246:0x0711, B:248:0x0748, B:249:0x071a, B:251:0x0725, B:253:0x072b, B:255:0x0737, B:257:0x0741, B:260:0x074a, B:261:0x0758, B:263:0x075e, B:266:0x0770, B:267:0x077e, B:269:0x0786, B:270:0x07ad, B:272:0x07d2, B:274:0x07e3, B:276:0x07e9, B:278:0x07f5, B:279:0x0826, B:281:0x082c, B:285:0x083c, B:283:0x0840, B:287:0x0843, B:288:0x0846, B:289:0x0854, B:291:0x085a, B:293:0x086a, B:294:0x0871, B:296:0x087d, B:298:0x0884, B:301:0x0887, B:303:0x08c5, B:304:0x08d8, B:306:0x08de, B:309:0x08f6, B:311:0x0911, B:313:0x0928, B:315:0x092d, B:317:0x0931, B:319:0x0935, B:321:0x093f, B:322:0x0949, B:324:0x094d, B:326:0x0953, B:327:0x0963, B:328:0x096c, B:330:0x0bb6, B:331:0x0978, B:396:0x098f, B:334:0x09ab, B:336:0x09cd, B:337:0x09d5, B:339:0x09db, B:343:0x09ed, B:348:0x0a16, B:349:0x0a36, B:351:0x0a42, B:353:0x0a57, B:354:0x0a98, B:357:0x0ab0, B:359:0x0ab7, B:361:0x0ac6, B:363:0x0aca, B:365:0x0ace, B:367:0x0ad2, B:368:0x0ae0, B:370:0x0ae6, B:372:0x0b02, B:373:0x0b07, B:374:0x0bb3, B:376:0x0b21, B:378:0x0b29, B:381:0x0b50, B:383:0x0b7c, B:384:0x0b88, B:387:0x0b9a, B:389:0x0ba4, B:390:0x0b36, B:394:0x0a01, B:400:0x0996, B:402:0x0bbf, B:404:0x0bcc, B:405:0x0bd2, B:406:0x0bda, B:408:0x0be0, B:411:0x0bfa, B:413:0x0c0b, B:414:0x0c7f, B:416:0x0c85, B:418:0x0c9b, B:421:0x0ca2, B:422:0x0cd3, B:423:0x0caa, B:425:0x0cb6, B:426:0x0cbc, B:427:0x0ce3, B:428:0x0cfb, B:431:0x0d03, B:433:0x0d08, B:436:0x0d18, B:438:0x0d32, B:439:0x0d4d, B:441:0x0d56, B:442:0x0d75, B:449:0x0d62, B:450:0x0c23, B:452:0x0c29, B:454:0x0c33, B:455:0x0c3a, B:460:0x0c4a, B:461:0x0c51, B:463:0x0c70, B:464:0x0c77, B:465:0x0c74, B:466:0x0c4e, B:468:0x0c37, B:470:0x078b, B:472:0x0793, B:475:0x0d87), top: B:2:0x0012, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean zzab(String str, long j10) {
        boolean z10;
        long j11;
        com.google.android.gms.internal.measurement.zzdj zzdjVar;
        zzkh zzkhVar;
        long parseLong;
        int zzk;
        long j12;
        SecureRandom secureRandom;
        com.google.android.gms.internal.measurement.zzdj zzdjVar2;
        zzkh zzkhVar2;
        zzao zzaoVar;
        Long l10;
        long zzab;
        com.google.android.gms.internal.measurement.zzdj zzdjVar3;
        String str2;
        String str3;
        int i10;
        boolean z11;
        String str4;
        com.google.android.gms.internal.measurement.zzdj zzdjVar4;
        int i11;
        com.google.android.gms.internal.measurement.zzdj zzdjVar5;
        boolean z12;
        boolean z13;
        int i12;
        com.google.android.gms.internal.measurement.zzdj zzdjVar6;
        int i13;
        String str5;
        String str6;
        String str7;
        String str8;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        zzek zze;
        String str9;
        Object zzl;
        char c10;
        String str10 = "_si";
        String str11 = "_sc";
        String str12 = "_sn";
        String str13 = "_ai";
        zzai zzaiVar = this.zze;
        zzal(zzaiVar);
        zzaiVar.zzb();
        try {
            zzkh zzkhVar3 = new zzkh(this, null);
            zzai zzaiVar2 = this.zze;
            zzal(zzaiVar2);
            zzaiVar2.zzW(null, j10, this.zzz, zzkhVar3);
            List<com.google.android.gms.internal.measurement.zzdc> list = zzkhVar3.zzc;
            if (list != null && !list.isEmpty()) {
                com.google.android.gms.internal.measurement.zzdj zzbu = zzkhVar3.zza.zzbu();
                zzbu.zzh();
                boolean zzn = zzd().zzn(zzkhVar3.zza.zzA(), zzea.zzT);
                com.google.android.gms.internal.measurement.zzdb zzdbVar = null;
                com.google.android.gms.internal.measurement.zzdb zzdbVar2 = null;
                int i19 = -1;
                int i20 = -1;
                boolean z14 = false;
                int i21 = 0;
                long j13 = 0;
                int i22 = 0;
                while (true) {
                    z10 = z14;
                    String str14 = "_et";
                    j11 = j13;
                    String str15 = str10;
                    String str16 = str11;
                    if (i21 >= zzkhVar3.zzc.size()) {
                        break;
                    }
                    com.google.android.gms.internal.measurement.zzdb zzbu2 = zzkhVar3.zzc.get(i21).zzbu();
                    zzfg zzfgVar = this.zzc;
                    zzal(zzfgVar);
                    int i23 = i21;
                    if (zzfgVar.zzi(zzkhVar3.zza.zzA(), zzbu2.zzk())) {
                        zzau().zze().zzc("Dropping blacklisted raw event. appId", zzem.zzl(zzkhVar3.zza.zzA()), this.zzm.zzm().zzc(zzbu2.zzk()));
                        zzfg zzfgVar2 = this.zzc;
                        zzal(zzfgVar2);
                        if (!zzfgVar2.zzl(zzkhVar3.zza.zzA())) {
                            zzfg zzfgVar3 = this.zzc;
                            zzal(zzfgVar3);
                            if (!zzfgVar3.zzm(zzkhVar3.zza.zzA()) && !"_err".equals(zzbu2.zzk())) {
                                zzq().zzM(this.zzB, zzkhVar3.zza.zzA(), 11, "_ev", zzbu2.zzk(), 0, zzd().zzn(null, zzea.zzay));
                            }
                        }
                        str2 = str13;
                        zzdjVar6 = zzbu;
                        z11 = zzn;
                        i15 = i20;
                        str8 = str15;
                        j13 = j11;
                        str7 = str16;
                        i18 = i23;
                        str6 = str12;
                    } else {
                        if (zzbu2.zzk().equals(zzgm.zza(str13))) {
                            zzbu2.zzl(str13);
                            zzau().zzk().zza("Renaming ad_impression to _ai");
                            if (Log.isLoggable(zzau().zzn(), 5)) {
                                int i24 = 0;
                                while (i24 < zzbu2.zzb()) {
                                    String str17 = str13;
                                    if (FirebaseAnalytics.Param.AD_PLATFORM.equals(zzbu2.zzc(i24).zzb()) && !TextUtils.isEmpty(zzbu2.zzc(i24).zzd()) && "admob".equalsIgnoreCase(zzbu2.zzc(i24).zzd())) {
                                        zzau().zzh().zza("AdMob ad impression logged from app. Potentially duplicative.");
                                    }
                                    i24++;
                                    str13 = str17;
                                }
                            }
                        }
                        str2 = str13;
                        zzfg zzfgVar4 = this.zzc;
                        zzal(zzfgVar4);
                        boolean zzj = zzfgVar4.zzj(zzkhVar3.zza.zzA(), zzbu2.zzk());
                        if (zzj) {
                            str3 = str12;
                            i10 = i19;
                            z11 = zzn;
                        } else {
                            zzal(this.zzi);
                            String zzk2 = zzbu2.zzk();
                            Preconditions.checkNotEmpty(zzk2);
                            z11 = zzn;
                            int hashCode = zzk2.hashCode();
                            str3 = str12;
                            i10 = i19;
                            if (hashCode == 94660) {
                                if (zzk2.equals("_in")) {
                                    c10 = 0;
                                    if (c10 != 0) {
                                    }
                                }
                                c10 = 65535;
                                if (c10 != 0) {
                                }
                            } else if (hashCode != 95025) {
                                if (hashCode == 95027 && zzk2.equals("_ui")) {
                                    c10 = 1;
                                    if (c10 != 0 && c10 != 1 && c10 != 2) {
                                        zzdjVar5 = zzbu;
                                        i11 = i20;
                                        str4 = "_et";
                                        z12 = z10;
                                        z13 = false;
                                        if (z13) {
                                            ArrayList arrayList = new ArrayList(zzbu2.zza());
                                            int i25 = -1;
                                            int i26 = -1;
                                            for (int i27 = 0; i27 < arrayList.size(); i27++) {
                                                if ("value".equals(((com.google.android.gms.internal.measurement.zzdg) arrayList.get(i27)).zzb())) {
                                                    i25 = i27;
                                                } else if (FirebaseAnalytics.Param.CURRENCY.equals(((com.google.android.gms.internal.measurement.zzdg) arrayList.get(i27)).zzb())) {
                                                    i26 = i27;
                                                }
                                            }
                                            if (i25 != -1) {
                                                if (((com.google.android.gms.internal.measurement.zzdg) arrayList.get(i25)).zze() || ((com.google.android.gms.internal.measurement.zzdg) arrayList.get(i25)).zzi()) {
                                                    if (i26 != -1) {
                                                        String zzd = ((com.google.android.gms.internal.measurement.zzdg) arrayList.get(i26)).zzd();
                                                        if (zzd.length() == 3) {
                                                            int i28 = 0;
                                                            while (i28 < zzd.length()) {
                                                                int codePointAt = zzd.codePointAt(i28);
                                                                if (Character.isLetter(codePointAt)) {
                                                                    i28 += Character.charCount(codePointAt);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    zzau().zzh().zza("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                                    zzbu2.zzj(i25);
                                                    zzaa(zzbu2, "_c");
                                                    zzZ(zzbu2, 19, FirebaseAnalytics.Param.CURRENCY);
                                                    break;
                                                }
                                                zzau().zzh().zza("Value must be specified with a numeric type.");
                                                zzbu2.zzj(i25);
                                                zzaa(zzbu2, "_c");
                                                zzZ(zzbu2, 18, "value");
                                            }
                                            if ("_e".equals(zzbu2.zzk())) {
                                                zzdjVar6 = zzdjVar5;
                                                int i29 = i11;
                                                if ("_vs".equals(zzbu2.zzk())) {
                                                    zzal(this.zzi);
                                                    str5 = str4;
                                                    if (zzkk.zzz(zzbu2.zzaA(), str5) == null) {
                                                        if (zzdbVar == null || Math.abs(zzdbVar.zzn() - zzbu2.zzn()) > 1000) {
                                                            zzdbVar2 = zzbu2;
                                                            i19 = i10;
                                                            z10 = z12;
                                                            str8 = str15;
                                                            i15 = i22;
                                                        } else {
                                                            com.google.android.gms.internal.measurement.zzdb clone = zzdbVar.clone();
                                                            if (zzad(clone, zzbu2)) {
                                                                i16 = i10;
                                                                zzdjVar6.zze(i16, clone);
                                                                i17 = i29;
                                                                zzdbVar = null;
                                                                zzdbVar2 = null;
                                                            } else {
                                                                i16 = i10;
                                                                zzdbVar2 = zzbu2;
                                                                i17 = i22;
                                                            }
                                                            i19 = i16;
                                                            i15 = i17;
                                                            z10 = z12;
                                                            str8 = str15;
                                                        }
                                                        str7 = str16;
                                                        str6 = str3;
                                                    } else {
                                                        i13 = i10;
                                                        z10 = z12;
                                                        i11 = i29;
                                                        str8 = str15;
                                                        str7 = str16;
                                                        str6 = str3;
                                                        i19 = i13;
                                                        i15 = i11;
                                                    }
                                                } else {
                                                    i13 = i10;
                                                    str5 = str4;
                                                    if (zzd().zzn(zzkhVar3.zza.zzA(), zzea.zzaj) && "_ab".equals(zzbu2.zzk())) {
                                                        zzal(this.zzi);
                                                        if (zzkk.zzz(zzbu2.zzaA(), str5) == null && zzdbVar != null && Math.abs(zzdbVar.zzn() - zzbu2.zzn()) <= 4000) {
                                                            com.google.android.gms.internal.measurement.zzdb clone2 = zzdbVar.clone();
                                                            zzae(clone2, zzbu2);
                                                            Preconditions.checkArgument("_e".equals(clone2.zzk()));
                                                            zzal(this.zzi);
                                                            str6 = str3;
                                                            com.google.android.gms.internal.measurement.zzdg zzz = zzkk.zzz(clone2.zzaA(), str6);
                                                            zzal(this.zzi);
                                                            str7 = str16;
                                                            com.google.android.gms.internal.measurement.zzdg zzz2 = zzkk.zzz(clone2.zzaA(), str7);
                                                            zzal(this.zzi);
                                                            z10 = z12;
                                                            str8 = str15;
                                                            com.google.android.gms.internal.measurement.zzdg zzz3 = zzkk.zzz(clone2.zzaA(), str8);
                                                            String zzd2 = zzz != null ? zzz.zzd() : "";
                                                            if (TextUtils.isEmpty(zzd2)) {
                                                                i14 = i29;
                                                            } else {
                                                                i14 = i29;
                                                                zzal(this.zzi);
                                                                zzkk.zzx(zzbu2, str6, zzd2);
                                                            }
                                                            String zzd3 = zzz2 != null ? zzz2.zzd() : "";
                                                            if (!TextUtils.isEmpty(zzd3)) {
                                                                zzal(this.zzi);
                                                                zzkk.zzx(zzbu2, str7, zzd3);
                                                            }
                                                            if (zzz3 != null) {
                                                                zzal(this.zzi);
                                                                zzkk.zzx(zzbu2, str8, Long.valueOf(zzz3.zzf()));
                                                            }
                                                            zzdjVar6.zze(i13, clone2);
                                                            i19 = i13;
                                                            i15 = i14;
                                                            zzdbVar = null;
                                                        }
                                                    }
                                                    z10 = z12;
                                                    i11 = i29;
                                                    str8 = str15;
                                                    str7 = str16;
                                                    str6 = str3;
                                                    i19 = i13;
                                                    i15 = i11;
                                                }
                                                if (!z11) {
                                                }
                                                j13 = j11;
                                                i18 = i23;
                                                zzkhVar3.zzc.set(i18, zzbu2.zzaA());
                                                i22++;
                                                zzdjVar6.zzf(zzbu2);
                                            } else {
                                                zzal(this.zzi);
                                                if (zzkk.zzz(zzbu2.zzaA(), "_fr") == null) {
                                                    if (zzdbVar2 == null || Math.abs(zzdbVar2.zzn() - zzbu2.zzn()) > 1000) {
                                                        zzdjVar6 = zzdjVar5;
                                                        i15 = i11;
                                                        zzdbVar = zzbu2;
                                                        z10 = z12;
                                                        str8 = str15;
                                                        i19 = i22;
                                                    } else {
                                                        com.google.android.gms.internal.measurement.zzdb clone3 = zzdbVar2.clone();
                                                        if (zzad(zzbu2, clone3)) {
                                                            zzdjVar6 = zzdjVar5;
                                                            i15 = i11;
                                                            zzdjVar6.zze(i15, clone3);
                                                            i19 = i10;
                                                            zzdbVar = null;
                                                            zzdbVar2 = null;
                                                        } else {
                                                            zzdjVar6 = zzdjVar5;
                                                            i15 = i11;
                                                            zzdbVar = zzbu2;
                                                            i19 = i22;
                                                        }
                                                        z10 = z12;
                                                        str8 = str15;
                                                    }
                                                    str7 = str16;
                                                    str6 = str3;
                                                    str5 = str4;
                                                    if (!z11 && "_e".equals(zzbu2.zzk())) {
                                                        if (zzbu2.zzb() != 0) {
                                                            zze = zzau().zze();
                                                            str9 = "Engagement event does not contain any parameters. appId";
                                                            zzl = zzem.zzl(zzkhVar3.zza.zzA());
                                                        } else {
                                                            zzal(this.zzi);
                                                            Long l11 = (Long) zzkk.zzA(zzbu2.zzaA(), str5);
                                                            if (l11 == null) {
                                                                zze = zzau().zze();
                                                                str9 = "Engagement event does not include duration. appId";
                                                                zzl = zzem.zzl(zzkhVar3.zza.zzA());
                                                            } else {
                                                                j13 = j11 + l11.longValue();
                                                                i18 = i23;
                                                                zzkhVar3.zzc.set(i18, zzbu2.zzaA());
                                                                i22++;
                                                                zzdjVar6.zzf(zzbu2);
                                                            }
                                                        }
                                                        zze.zzb(str9, zzl);
                                                    }
                                                    j13 = j11;
                                                    i18 = i23;
                                                    zzkhVar3.zzc.set(i18, zzbu2.zzaA());
                                                    i22++;
                                                    zzdjVar6.zzf(zzbu2);
                                                } else {
                                                    zzdjVar6 = zzdjVar5;
                                                    z10 = z12;
                                                    str8 = str15;
                                                    str7 = str16;
                                                    str6 = str3;
                                                    i13 = i10;
                                                    str5 = str4;
                                                    i19 = i13;
                                                    i15 = i11;
                                                    if (!z11) {
                                                        if (zzbu2.zzb() != 0) {
                                                        }
                                                        zze.zzb(str9, zzl);
                                                    }
                                                    j13 = j11;
                                                    i18 = i23;
                                                    zzkhVar3.zzc.set(i18, zzbu2.zzaA());
                                                    i22++;
                                                    zzdjVar6.zzf(zzbu2);
                                                }
                                            }
                                        }
                                        if ("_e".equals(zzbu2.zzk())) {
                                        }
                                    }
                                }
                                c10 = 65535;
                                if (c10 != 0) {
                                    zzdjVar5 = zzbu;
                                    i11 = i20;
                                    str4 = "_et";
                                    z12 = z10;
                                    z13 = false;
                                    if (z13) {
                                    }
                                    if ("_e".equals(zzbu2.zzk())) {
                                    }
                                }
                            } else {
                                if (zzk2.equals("_ug")) {
                                    c10 = 2;
                                    if (c10 != 0) {
                                    }
                                }
                                c10 = 65535;
                                if (c10 != 0) {
                                }
                            }
                        }
                        int i30 = 0;
                        boolean z15 = false;
                        boolean z16 = false;
                        while (true) {
                            str4 = str14;
                            if (i30 >= zzbu2.zzb()) {
                                break;
                            }
                            if ("_c".equals(zzbu2.zzc(i30).zzb())) {
                                com.google.android.gms.internal.measurement.zzdf zzbu3 = zzbu2.zzc(i30).zzbu();
                                i12 = i20;
                                zzbu3.zzd(1L);
                                zzbu2.zzd(i30, zzbu3.zzaA());
                                z15 = true;
                            } else {
                                i12 = i20;
                                if ("_r".equals(zzbu2.zzc(i30).zzb())) {
                                    com.google.android.gms.internal.measurement.zzdf zzbu4 = zzbu2.zzc(i30).zzbu();
                                    zzbu4.zzd(1L);
                                    zzbu2.zzd(i30, zzbu4.zzaA());
                                    z16 = true;
                                }
                            }
                            i30++;
                            i20 = i12;
                            str14 = str4;
                        }
                        int i31 = i20;
                        if (z15 || !zzj) {
                            zzdjVar4 = zzbu;
                            i11 = i31;
                        } else {
                            i11 = i31;
                            zzau().zzk().zzb("Marking event as conversion", this.zzm.zzm().zzc(zzbu2.zzk()));
                            com.google.android.gms.internal.measurement.zzdf zzn2 = com.google.android.gms.internal.measurement.zzdg.zzn();
                            zzn2.zza("_c");
                            zzdjVar4 = zzbu;
                            zzn2.zzd(1L);
                            zzbu2.zzg(zzn2);
                        }
                        if (!z16) {
                            zzau().zzk().zzb("Marking event as real-time", this.zzm.zzm().zzc(zzbu2.zzk()));
                            com.google.android.gms.internal.measurement.zzdf zzn3 = com.google.android.gms.internal.measurement.zzdg.zzn();
                            zzn3.zza("_r");
                            zzn3.zzd(1L);
                            zzbu2.zzg(zzn3);
                        }
                        zzai zzaiVar3 = this.zze;
                        zzal(zzaiVar3);
                        zzdjVar5 = zzdjVar4;
                        if (zzaiVar3.zzu(zzu(), zzkhVar3.zza.zzA(), false, false, false, false, true).zze > zzd().zzk(zzkhVar3.zza.zzA(), zzea.zzn)) {
                            zzaa(zzbu2, "_r");
                            z12 = z10;
                        } else {
                            z12 = true;
                        }
                        if (zzkp.zzh(zzbu2.zzk()) && zzj) {
                            zzai zzaiVar4 = this.zze;
                            zzal(zzaiVar4);
                            if (zzaiVar4.zzu(zzu(), zzkhVar3.zza.zzA(), false, false, true, false, false).zzc > zzd().zzk(zzkhVar3.zza.zzA(), zzea.zzm)) {
                                zzau().zze().zzb("Too many conversions. Not logging as conversion. appId", zzem.zzl(zzkhVar3.zza.zzA()));
                                int i32 = 0;
                                boolean z17 = false;
                                int i33 = -1;
                                com.google.android.gms.internal.measurement.zzdf zzdfVar = null;
                                while (i32 < zzbu2.zzb()) {
                                    com.google.android.gms.internal.measurement.zzdg zzc = zzbu2.zzc(i32);
                                    boolean z18 = zzj;
                                    if ("_c".equals(zzc.zzb())) {
                                        zzdfVar = zzc.zzbu();
                                        i33 = i32;
                                    } else if ("_err".equals(zzc.zzb())) {
                                        z17 = true;
                                    }
                                    i32++;
                                    zzj = z18;
                                }
                                z13 = zzj;
                                if (z17) {
                                    if (zzdfVar != null) {
                                        zzbu2.zzj(i33);
                                        if (z13) {
                                        }
                                        if ("_e".equals(zzbu2.zzk())) {
                                        }
                                    } else {
                                        zzdfVar = null;
                                    }
                                }
                                if (zzdfVar != null) {
                                    com.google.android.gms.internal.measurement.zzdf zzdfVar2 = (com.google.android.gms.internal.measurement.zzdf) zzdfVar.clone();
                                    zzdfVar2.zza("_err");
                                    zzdfVar2.zzd(10L);
                                    zzbu2.zzd(i33, zzdfVar2.zzaA());
                                } else {
                                    zzau().zzb().zzb("Did not find conversion parameter. appId", zzem.zzl(zzkhVar3.zza.zzA()));
                                }
                                if (z13) {
                                }
                                if ("_e".equals(zzbu2.zzk())) {
                                }
                            }
                        }
                        z13 = zzj;
                        if (z13) {
                        }
                        if ("_e".equals(zzbu2.zzk())) {
                        }
                    }
                    i21 = i18 + 1;
                    zzbu = zzdjVar6;
                    str12 = str6;
                    str10 = str8;
                    i20 = i15;
                    str11 = str7;
                    z14 = z10;
                    zzn = z11;
                    str13 = str2;
                }
                com.google.android.gms.internal.measurement.zzdj zzdjVar7 = zzbu;
                if (zzn) {
                    int i34 = i22;
                    int i35 = 0;
                    while (i35 < i34) {
                        com.google.android.gms.internal.measurement.zzdc zzd4 = zzdjVar7.zzd(i35);
                        if ("_e".equals(zzd4.zzd())) {
                            zzal(this.zzi);
                            if (zzkk.zzz(zzd4, "_fr") != null) {
                                zzdjVar7.zzi(i35);
                                i34--;
                                i35--;
                                i35++;
                            }
                        }
                        zzal(this.zzi);
                        com.google.android.gms.internal.measurement.zzdg zzz4 = zzkk.zzz(zzd4, "_et");
                        if (zzz4 != null) {
                            Long valueOf = zzz4.zze() ? Long.valueOf(zzz4.zzf()) : null;
                            if (valueOf != null && valueOf.longValue() > 0) {
                                j11 += valueOf.longValue();
                            }
                        }
                        i35++;
                    }
                }
                long j14 = j11;
                zzac(zzdjVar7, j14, false);
                Iterator<com.google.android.gms.internal.measurement.zzdc> it = zzdjVar7.zzb().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if ("_s".equals(it.next().zzd())) {
                        zzai zzaiVar5 = this.zze;
                        zzal(zzaiVar5);
                        zzaiVar5.zzi(zzdjVar7.zzG(), "_se");
                        break;
                    }
                }
                if (zzkk.zzu(zzdjVar7, "_sid") >= 0) {
                    zzac(zzdjVar7, j14, true);
                } else {
                    int zzu = zzkk.zzu(zzdjVar7, "_se");
                    if (zzu >= 0) {
                        zzdjVar7.zzq(zzu);
                        zzau().zzb().zzb("Session engagement user property is in the bundle without session ID. appId", zzem.zzl(zzkhVar3.zza.zzA()));
                    }
                }
                zzkk zzkkVar = this.zzi;
                zzal(zzkkVar);
                zzkkVar.zzs.zzau().zzk().zza("Checking account type status for ad personalization signals");
                zzfg zzfgVar5 = zzkkVar.zzf.zzc;
                zzal(zzfgVar5);
                if (zzfgVar5.zzf(zzdjVar7.zzG())) {
                    zzai zzaiVar6 = zzkkVar.zzf.zze;
                    zzal(zzaiVar6);
                    zzg zzs = zzaiVar6.zzs(zzdjVar7.zzG());
                    if (zzs != null && zzs.zzaf() && zzkkVar.zzs.zzz().zzf()) {
                        zzkkVar.zzs.zzau().zzj().zza("Turning off ad personalization due to account type");
                        com.google.android.gms.internal.measurement.zzdu zzj2 = com.google.android.gms.internal.measurement.zzdv.zzj();
                        zzj2.zzb("_npa");
                        zzj2.zza(zzkkVar.zzs.zzz().zzd());
                        zzj2.zze(1L);
                        com.google.android.gms.internal.measurement.zzdv zzaA = zzj2.zzaA();
                        int i36 = 0;
                        while (true) {
                            if (i36 >= zzdjVar7.zzk()) {
                                zzdjVar7.zzn(zzaA);
                                break;
                            }
                            if ("_npa".equals(zzdjVar7.zzl(i36).zzc())) {
                                zzdjVar7.zzm(i36, zzaA);
                                break;
                            }
                            i36++;
                        }
                    }
                }
                zzdjVar7.zzt(Long.MAX_VALUE);
                zzdjVar7.zzv(Long.MIN_VALUE);
                for (int i37 = 0; i37 < zzdjVar7.zzc(); i37++) {
                    com.google.android.gms.internal.measurement.zzdc zzd5 = zzdjVar7.zzd(i37);
                    if (zzd5.zzf() < zzdjVar7.zzs()) {
                        zzdjVar7.zzt(zzd5.zzf());
                    }
                    if (zzd5.zzf() > zzdjVar7.zzu()) {
                        zzdjVar7.zzv(zzd5.zzf());
                    }
                }
                zzdjVar7.zzac();
                zzdjVar7.zzZ();
                zzy zzyVar = this.zzh;
                zzal(zzyVar);
                zzdjVar7.zzY(zzyVar.zzb(zzdjVar7.zzG(), zzdjVar7.zzb(), zzdjVar7.zzj(), Long.valueOf(zzdjVar7.zzs()), Long.valueOf(zzdjVar7.zzu())));
                if (zzd().zzx(zzkhVar3.zza.zzA())) {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    SecureRandom zzf = zzq().zzf();
                    int i38 = 0;
                    while (i38 < zzdjVar7.zzc()) {
                        com.google.android.gms.internal.measurement.zzdb zzbu5 = zzdjVar7.zzd(i38).zzbu();
                        if (zzbu5.zzk().equals("_ep")) {
                            zzal(this.zzi);
                            String str18 = (String) zzkk.zzA(zzbu5.zzaA(), "_en");
                            zzao zzaoVar2 = (zzao) hashMap.get(str18);
                            if (zzaoVar2 == null) {
                                zzai zzaiVar7 = this.zze;
                                zzal(zzaiVar7);
                                zzaoVar2 = zzaiVar7.zzf(zzkhVar3.zza.zzA(), (String) Preconditions.checkNotNull(str18));
                                if (zzaoVar2 != null) {
                                    hashMap.put(str18, zzaoVar2);
                                }
                            }
                            if (zzaoVar2 != null && zzaoVar2.zzi == null) {
                                Long l12 = zzaoVar2.zzj;
                                if (l12 != null && l12.longValue() > 1) {
                                    zzal(this.zzi);
                                    zzkk.zzx(zzbu5, "_sr", zzaoVar2.zzj);
                                }
                                Boolean bool = zzaoVar2.zzk;
                                if (bool != null && bool.booleanValue()) {
                                    zzal(this.zzi);
                                    zzkk.zzx(zzbu5, "_efs", 1L);
                                }
                                arrayList2.add(zzbu5.zzaA());
                            }
                        } else {
                            zzfg zzfgVar6 = this.zzc;
                            zzal(zzfgVar6);
                            String zzA = zzkhVar3.zza.zzA();
                            String zza = zzfgVar6.zza(zzA, "measurement.account.time_zone_offset_minutes");
                            if (!TextUtils.isEmpty(zza)) {
                                try {
                                    parseLong = Long.parseLong(zza);
                                } catch (NumberFormatException e10) {
                                    zzfgVar6.zzs.zzau().zze().zzc("Unable to parse timezone offset. appId", zzem.zzl(zzA), e10);
                                }
                                long zzab2 = zzq().zzab(zzbu5.zzn(), parseLong);
                                com.google.android.gms.internal.measurement.zzdc zzaA2 = zzbu5.zzaA();
                                long j15 = parseLong;
                                Long l13 = 1L;
                                if (!TextUtils.isEmpty("_dbg")) {
                                    Iterator<com.google.android.gms.internal.measurement.zzdg> it2 = zzaA2.zza().iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                        com.google.android.gms.internal.measurement.zzdg next = it2.next();
                                        Iterator<com.google.android.gms.internal.measurement.zzdg> it3 = it2;
                                        if (!"_dbg".equals(next.zzb())) {
                                            it2 = it3;
                                        } else if (l13.equals(Long.valueOf(next.zzf()))) {
                                            zzk = 1;
                                        }
                                    }
                                }
                                zzfg zzfgVar7 = this.zzc;
                                zzal(zzfgVar7);
                                zzk = zzfgVar7.zzk(zzkhVar3.zza.zzA(), zzbu5.zzk());
                                if (zzk > 0) {
                                    zzau().zze().zzc("Sample rate must be positive. event, rate", zzbu5.zzk(), Integer.valueOf(zzk));
                                    arrayList2.add(zzbu5.zzaA());
                                } else {
                                    zzao zzaoVar3 = (zzao) hashMap.get(zzbu5.zzk());
                                    if (zzaoVar3 == null) {
                                        zzai zzaiVar8 = this.zze;
                                        zzal(zzaiVar8);
                                        zzaoVar3 = zzaiVar8.zzf(zzkhVar3.zza.zzA(), zzbu5.zzk());
                                        if (zzaoVar3 == null) {
                                            j12 = zzab2;
                                            zzau().zze().zzc("Event being bundled has no eventAggregate. appId, eventName", zzkhVar3.zza.zzA(), zzbu5.zzk());
                                            zzaoVar3 = new zzao(zzkhVar3.zza.zzA(), zzbu5.zzk(), 1L, 1L, 1L, zzbu5.zzn(), 0L, null, null, null, null);
                                            zzal(this.zzi);
                                            Long l14 = (Long) zzkk.zzA(zzbu5.zzaA(), "_eid");
                                            Boolean valueOf2 = Boolean.valueOf(l14 == null);
                                            if (zzk != 1) {
                                                arrayList2.add(zzbu5.zzaA());
                                                if (valueOf2.booleanValue() && (zzaoVar3.zzi != null || zzaoVar3.zzj != null || zzaoVar3.zzk != null)) {
                                                    hashMap.put(zzbu5.zzk(), zzaoVar3.zzc(null, null, null));
                                                }
                                            } else {
                                                if (zzf.nextInt(zzk) == 0) {
                                                    zzal(this.zzi);
                                                    Long valueOf3 = Long.valueOf(zzk);
                                                    zzkk.zzx(zzbu5, "_sr", valueOf3);
                                                    arrayList2.add(zzbu5.zzaA());
                                                    if (valueOf2.booleanValue()) {
                                                        zzaoVar3 = zzaoVar3.zzc(null, valueOf3, null);
                                                    }
                                                    hashMap.put(zzbu5.zzk(), zzaoVar3.zzb(zzbu5.zzn(), j12));
                                                    secureRandom = zzf;
                                                    zzdjVar3 = zzdjVar7;
                                                    zzkhVar2 = zzkhVar3;
                                                } else {
                                                    secureRandom = zzf;
                                                    long j16 = j12;
                                                    Long l15 = zzaoVar3.zzh;
                                                    if (l15 != null) {
                                                        zzab = l15.longValue();
                                                        zzdjVar2 = zzdjVar7;
                                                        zzkhVar2 = zzkhVar3;
                                                        zzaoVar = zzaoVar3;
                                                        l10 = l14;
                                                    } else {
                                                        zzdjVar2 = zzdjVar7;
                                                        zzkhVar2 = zzkhVar3;
                                                        zzaoVar = zzaoVar3;
                                                        l10 = l14;
                                                        zzab = zzq().zzab(zzbu5.zzp(), j15);
                                                    }
                                                    if (zzab != j16) {
                                                        zzal(this.zzi);
                                                        zzkk.zzx(zzbu5, "_efs", 1L);
                                                        zzal(this.zzi);
                                                        Long valueOf4 = Long.valueOf(zzk);
                                                        zzkk.zzx(zzbu5, "_sr", valueOf4);
                                                        arrayList2.add(zzbu5.zzaA());
                                                        hashMap.put(zzbu5.zzk(), (valueOf2.booleanValue() ? zzaoVar.zzc(null, valueOf4, Boolean.TRUE) : zzaoVar).zzb(zzbu5.zzn(), j16));
                                                    } else {
                                                        zzao zzaoVar4 = zzaoVar;
                                                        if (valueOf2.booleanValue()) {
                                                            hashMap.put(zzbu5.zzk(), zzaoVar4.zzc(l10, null, null));
                                                        }
                                                    }
                                                    zzdjVar3 = zzdjVar2;
                                                }
                                                zzdjVar3.zze(i38, zzbu5);
                                                i38++;
                                                zzdjVar7 = zzdjVar3;
                                                zzf = secureRandom;
                                                zzkhVar3 = zzkhVar2;
                                            }
                                        }
                                    }
                                    j12 = zzab2;
                                    zzal(this.zzi);
                                    Long l142 = (Long) zzkk.zzA(zzbu5.zzaA(), "_eid");
                                    Boolean valueOf22 = Boolean.valueOf(l142 == null);
                                    if (zzk != 1) {
                                    }
                                }
                            }
                            parseLong = 0;
                            long zzab22 = zzq().zzab(zzbu5.zzn(), parseLong);
                            com.google.android.gms.internal.measurement.zzdc zzaA22 = zzbu5.zzaA();
                            long j152 = parseLong;
                            Long l132 = 1L;
                            if (!TextUtils.isEmpty("_dbg")) {
                            }
                            zzfg zzfgVar72 = this.zzc;
                            zzal(zzfgVar72);
                            zzk = zzfgVar72.zzk(zzkhVar3.zza.zzA(), zzbu5.zzk());
                            if (zzk > 0) {
                            }
                        }
                        zzdjVar7.zze(i38, zzbu5);
                        secureRandom = zzf;
                        zzdjVar3 = zzdjVar7;
                        zzkhVar2 = zzkhVar3;
                        i38++;
                        zzdjVar7 = zzdjVar3;
                        zzf = secureRandom;
                        zzkhVar3 = zzkhVar2;
                    }
                    zzdjVar = zzdjVar7;
                    zzkh zzkhVar4 = zzkhVar3;
                    if (arrayList2.size() < zzdjVar.zzc()) {
                        zzdjVar.zzh();
                        zzdjVar.zzg(arrayList2);
                    }
                    for (Map.Entry entry : hashMap.entrySet()) {
                        zzai zzaiVar9 = this.zze;
                        zzal(zzaiVar9);
                        zzaiVar9.zzh((zzao) entry.getValue());
                    }
                    zzkhVar = zzkhVar4;
                } else {
                    zzdjVar = zzdjVar7;
                    zzkhVar = zzkhVar3;
                }
                String zzA2 = zzkhVar.zza.zzA();
                zzai zzaiVar10 = this.zze;
                zzal(zzaiVar10);
                zzg zzs2 = zzaiVar10.zzs(zzA2);
                if (zzs2 == null) {
                    zzau().zzb().zzb("Bundling raw events w/o app info. appId", zzem.zzl(zzkhVar.zza.zzA()));
                } else if (zzdjVar.zzc() > 0) {
                    long zzr = zzs2.zzr();
                    if (zzr != 0) {
                        zzdjVar.zzy(zzr);
                    } else {
                        zzdjVar.zzz();
                    }
                    long zzp = zzs2.zzp();
                    if (zzp != 0) {
                        zzr = zzp;
                    }
                    if (zzr != 0) {
                        zzdjVar.zzw(zzr);
                    } else {
                        zzdjVar.zzx();
                    }
                    zzs2.zzN();
                    zzdjVar.zzS((int) zzs2.zzI());
                    zzs2.zzq(zzdjVar.zzs());
                    zzs2.zzs(zzdjVar.zzu());
                    String zzab3 = zzs2.zzab();
                    if (zzab3 != null) {
                        zzdjVar.zzT(zzab3);
                    } else {
                        zzdjVar.zzU();
                    }
                    zzai zzaiVar11 = this.zze;
                    zzal(zzaiVar11);
                    zzaiVar11.zzt(zzs2);
                }
                if (zzdjVar.zzc() > 0) {
                    this.zzm.zzat();
                    zzfg zzfgVar8 = this.zzc;
                    zzal(zzfgVar8);
                    com.google.android.gms.internal.measurement.zzcq zzb2 = zzfgVar8.zzb(zzkhVar.zza.zzA());
                    if (zzb2 != null && zzb2.zza()) {
                        zzdjVar.zzad(zzb2.zzb());
                        zzai zzaiVar12 = this.zze;
                        zzal(zzaiVar12);
                        zzaiVar12.zzx((com.google.android.gms.internal.measurement.zzdk) zzdjVar.zzaA(), z10);
                    }
                    if (TextUtils.isEmpty(zzkhVar.zza.zzP())) {
                        zzdjVar.zzad(-1L);
                    } else {
                        zzau().zze().zzb("Did not find measurement config or missing version info. appId", zzem.zzl(zzkhVar.zza.zzA()));
                    }
                    zzai zzaiVar122 = this.zze;
                    zzal(zzaiVar122);
                    zzaiVar122.zzx((com.google.android.gms.internal.measurement.zzdk) zzdjVar.zzaA(), z10);
                }
                zzai zzaiVar13 = this.zze;
                zzal(zzaiVar13);
                List<Long> list2 = zzkhVar.zzb;
                Preconditions.checkNotNull(list2);
                zzaiVar13.zzg();
                zzaiVar13.zzZ();
                StringBuilder sb2 = new StringBuilder("rowid in (");
                for (int i39 = 0; i39 < list2.size(); i39++) {
                    if (i39 != 0) {
                        sb2.append(",");
                    }
                    sb2.append(list2.get(i39).longValue());
                }
                sb2.append(")");
                int delete = zzaiVar13.zze().delete("raw_events", sb2.toString(), null);
                if (delete != list2.size()) {
                    zzaiVar13.zzs.zzau().zzb().zzc("Deleted fewer rows from raw events table than expected", Integer.valueOf(delete), Integer.valueOf(list2.size()));
                }
                zzai zzaiVar14 = this.zze;
                zzal(zzaiVar14);
                try {
                    zzaiVar14.zze().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{zzA2, zzA2});
                } catch (SQLiteException e11) {
                    zzaiVar14.zzs.zzau().zzb().zzc("Failed to remove unused event metadata. appId", zzem.zzl(zzA2), e11);
                }
                zzai zzaiVar15 = this.zze;
                zzal(zzaiVar15);
                zzaiVar15.zzc();
                zzai zzaiVar16 = this.zze;
                zzal(zzaiVar16);
                zzaiVar16.zzd();
                return true;
            }
            zzai zzaiVar17 = this.zze;
            zzal(zzaiVar17);
            zzaiVar17.zzc();
            zzai zzaiVar18 = this.zze;
            zzal(zzaiVar18);
            zzaiVar18.zzd();
            return false;
        } catch (Throwable th) {
            zzai zzaiVar19 = this.zze;
            zzal(zzaiVar19);
            zzaiVar19.zzd();
            throw th;
        }
    }

    @VisibleForTesting
    private final void zzac(com.google.android.gms.internal.measurement.zzdj zzdjVar, long j10, boolean z10) {
        String str = true != z10 ? "_lte" : "_se";
        zzai zzaiVar = this.zze;
        zzal(zzaiVar);
        zzkn zzk = zzaiVar.zzk(zzdjVar.zzG(), str);
        zzkn zzknVar = (zzk == null || zzk.zze == null) ? new zzkn(zzdjVar.zzG(), "auto", str, zzay().currentTimeMillis(), Long.valueOf(j10)) : new zzkn(zzdjVar.zzG(), "auto", str, zzay().currentTimeMillis(), Long.valueOf(((Long) zzk.zze).longValue() + j10));
        com.google.android.gms.internal.measurement.zzdu zzj = com.google.android.gms.internal.measurement.zzdv.zzj();
        zzj.zzb(str);
        zzj.zza(zzay().currentTimeMillis());
        zzj.zze(((Long) zzknVar.zze).longValue());
        com.google.android.gms.internal.measurement.zzdv zzaA = zzj.zzaA();
        int zzu = zzkk.zzu(zzdjVar, str);
        if (zzu >= 0) {
            zzdjVar.zzm(zzu, zzaA);
        } else {
            zzdjVar.zzn(zzaA);
        }
        if (j10 > 0) {
            zzai zzaiVar2 = this.zze;
            zzal(zzaiVar2);
            zzaiVar2.zzj(zzknVar);
            zzau().zzk().zzc("Updated engagement user property. scope, value", true != z10 ? "lifetime" : "session-scoped", zzknVar.zze);
        }
    }

    private final boolean zzad(com.google.android.gms.internal.measurement.zzdb zzdbVar, com.google.android.gms.internal.measurement.zzdb zzdbVar2) {
        Preconditions.checkArgument("_e".equals(zzdbVar.zzk()));
        zzal(this.zzi);
        com.google.android.gms.internal.measurement.zzdg zzz = zzkk.zzz(zzdbVar.zzaA(), "_sc");
        String zzd = zzz == null ? null : zzz.zzd();
        zzal(this.zzi);
        com.google.android.gms.internal.measurement.zzdg zzz2 = zzkk.zzz(zzdbVar2.zzaA(), "_pc");
        String zzd2 = zzz2 != null ? zzz2.zzd() : null;
        if (zzd2 == null || !zzd2.equals(zzd)) {
            return false;
        }
        zzae(zzdbVar, zzdbVar2);
        return true;
    }

    private final void zzae(com.google.android.gms.internal.measurement.zzdb zzdbVar, com.google.android.gms.internal.measurement.zzdb zzdbVar2) {
        Preconditions.checkArgument("_e".equals(zzdbVar.zzk()));
        zzal(this.zzi);
        com.google.android.gms.internal.measurement.zzdg zzz = zzkk.zzz(zzdbVar.zzaA(), "_et");
        if (zzz == null || !zzz.zze() || zzz.zzf() <= 0) {
            return;
        }
        long zzf = zzz.zzf();
        zzal(this.zzi);
        com.google.android.gms.internal.measurement.zzdg zzz2 = zzkk.zzz(zzdbVar2.zzaA(), "_et");
        if (zzz2 != null && zzz2.zzf() > 0) {
            zzf += zzz2.zzf();
        }
        zzal(this.zzi);
        zzkk.zzx(zzdbVar2, "_et", Long.valueOf(zzf));
        zzal(this.zzi);
        zzkk.zzx(zzdbVar, "_fr", 1L);
    }

    private final boolean zzaf() {
        zzav().zzg();
        zzr();
        zzai zzaiVar = this.zze;
        zzal(zzaiVar);
        if (zzaiVar.zzG()) {
            return true;
        }
        zzai zzaiVar2 = this.zze;
        zzal(zzaiVar2);
        return !TextUtils.isEmpty(zzaiVar2.zzy());
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x021c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzag() {
        zzdz<Long> zzdzVar;
        long j10;
        zzav().zzg();
        zzr();
        if (this.zza > 0) {
            long abs = 3600000 - Math.abs(zzay().elapsedRealtime() - this.zza);
            if (abs > 0) {
                zzau().zzk().zzb("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(abs));
                zzj().zzb();
                zzjx zzjxVar = this.zzg;
                zzal(zzjxVar);
                zzjxVar.zzd();
                return;
            }
            this.zza = 0L;
        }
        if (!this.zzm.zzL() || !zzaf()) {
            zzau().zzk().zza("Nothing to upload or uploading impossible");
            zzj().zzb();
            zzjx zzjxVar2 = this.zzg;
            zzal(zzjxVar2);
            zzjxVar2.zzd();
            return;
        }
        long currentTimeMillis = zzay().currentTimeMillis();
        zzd();
        long max = Math.max(0L, zzea.zzz.zzb(null).longValue());
        zzai zzaiVar = this.zze;
        zzal(zzaiVar);
        boolean z10 = true;
        if (!zzaiVar.zzH()) {
            zzai zzaiVar2 = this.zze;
            zzal(zzaiVar2);
            if (!zzaiVar2.zzz()) {
                z10 = false;
            }
        }
        if (z10) {
            String zzu = zzd().zzu();
            if (TextUtils.isEmpty(zzu) || ".none.".equals(zzu)) {
                zzd();
                zzdzVar = zzea.zzt;
            } else {
                zzd();
                zzdzVar = zzea.zzu;
            }
        } else {
            zzd();
            zzdzVar = zzea.zzs;
        }
        long max2 = Math.max(0L, zzdzVar.zzb(null).longValue());
        long zza = this.zzk.zzc.zza();
        long zza2 = this.zzk.zzd.zza();
        zzai zzaiVar3 = this.zze;
        zzal(zzaiVar3);
        boolean z11 = z10;
        long zzD = zzaiVar3.zzD();
        zzai zzaiVar4 = this.zze;
        zzal(zzaiVar4);
        long max3 = Math.max(zzD, zzaiVar4.zzF());
        if (max3 != 0) {
            long abs2 = currentTimeMillis - Math.abs(max3 - currentTimeMillis);
            long abs3 = Math.abs(zza - currentTimeMillis);
            long abs4 = currentTimeMillis - Math.abs(zza2 - currentTimeMillis);
            long max4 = Math.max(currentTimeMillis - abs3, abs4);
            j10 = abs2 + max;
            if (z11 && max4 > 0) {
                j10 = Math.min(abs2, max4) + max2;
            }
            zzkk zzkkVar = this.zzi;
            zzal(zzkkVar);
            if (!zzkkVar.zzq(max4, max2)) {
                j10 = max4 + max2;
            }
            if (abs4 != 0 && abs4 >= abs2) {
                int i10 = 0;
                while (true) {
                    zzd();
                    if (i10 >= Math.min(20, Math.max(0, zzea.zzB.zzb(null).intValue()))) {
                        break;
                    }
                    zzd();
                    j10 += Math.max(0L, zzea.zzA.zzb(null).longValue()) * (1 << i10);
                    if (j10 > abs4) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            if (j10 != 0) {
                zzau().zzk().zza("Next upload time is 0");
                zzj().zzb();
                zzjx zzjxVar3 = this.zzg;
                zzal(zzjxVar3);
                zzjxVar3.zzd();
                return;
            }
            zzes zzesVar = this.zzd;
            zzal(zzesVar);
            if (!zzesVar.zzb()) {
                zzau().zzk().zza("No network");
                zzj().zza();
                zzjx zzjxVar4 = this.zzg;
                zzal(zzjxVar4);
                zzjxVar4.zzd();
                return;
            }
            long zza3 = this.zzk.zzb.zza();
            zzd();
            long max5 = Math.max(0L, zzea.zzq.zzb(null).longValue());
            zzkk zzkkVar2 = this.zzi;
            zzal(zzkkVar2);
            if (!zzkkVar2.zzq(zza3, max5)) {
                j10 = Math.max(j10, zza3 + max5);
            }
            zzj().zzb();
            long currentTimeMillis2 = j10 - zzay().currentTimeMillis();
            if (currentTimeMillis2 <= 0) {
                zzd();
                currentTimeMillis2 = Math.max(0L, zzea.zzv.zzb(null).longValue());
                this.zzk.zzc.zzb(zzay().currentTimeMillis());
            }
            zzau().zzk().zzb("Upload scheduled in approximately ms", Long.valueOf(currentTimeMillis2));
            zzjx zzjxVar5 = this.zzg;
            zzal(zzjxVar5);
            zzjxVar5.zzc(currentTimeMillis2);
            return;
        }
        j10 = 0;
        if (j10 != 0) {
        }
    }

    private final void zzah() {
        zzav().zzg();
        if (this.zzs || this.zzt || this.zzu) {
            zzau().zzk().zzd("Not stopping services. fetch, network, upload", Boolean.valueOf(this.zzs), Boolean.valueOf(this.zzt), Boolean.valueOf(this.zzu));
            return;
        }
        zzau().zzk().zza("Stopping uploading service(s)");
        List<Runnable> list = this.zzp;
        if (list == null) {
            return;
        }
        Iterator<Runnable> it = list.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        ((List) Preconditions.checkNotNull(this.zzp)).clear();
    }

    private final Boolean zzai(zzg zzgVar) {
        try {
            if (zzgVar.zzv() != -2147483648L) {
                if (zzgVar.zzv() == Wrappers.packageManager(this.zzm.zzax()).getPackageInfo(zzgVar.zzc(), 0).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = Wrappers.packageManager(this.zzm.zzax()).getPackageInfo(zzgVar.zzc(), 0).versionName;
                String zzt = zzgVar.zzt();
                if (zzt != null && zzt.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final zzp zzaj(String str) {
        String str2;
        Object obj;
        zzek zzekVar;
        String str3 = str;
        zzai zzaiVar = this.zze;
        zzal(zzaiVar);
        zzg zzs = zzaiVar.zzs(str3);
        if (zzs == null || TextUtils.isEmpty(zzs.zzt())) {
            str2 = "No app data available; dropping";
            zzekVar = zzau().zzj();
            obj = str3;
        } else {
            Boolean zzai = zzai(zzs);
            if (zzai == null || zzai.booleanValue()) {
                String zzf = zzs.zzf();
                String zzt = zzs.zzt();
                long zzv = zzs.zzv();
                String zzx = zzs.zzx();
                long zzz = zzs.zzz();
                long zzB = zzs.zzB();
                boolean zzF = zzs.zzF();
                String zzn = zzs.zzn();
                long zzad = zzs.zzad();
                boolean zzaf = zzs.zzaf();
                String zzh = zzs.zzh();
                Boolean zzah = zzs.zzah();
                long zzD = zzs.zzD();
                List<String> zzaj = zzs.zzaj();
                zzmg.zzb();
                String zzj = zzd().zzn(str3, zzea.zzag) ? zzs.zzj() : null;
                zzlf.zzb();
                return new zzp(str, zzf, zzt, zzv, zzx, zzz, zzB, (String) null, zzF, false, zzn, zzad, 0L, 0, zzaf, false, zzh, zzah, zzD, zzaj, zzj, zzd().zzn(null, zzea.zzaw) ? zzt(str).zzd() : "");
            }
            str2 = "App version does not match; dropping. appId";
            zzekVar = zzau().zzb();
            obj = zzem.zzl(str);
        }
        zzekVar.zzb(str2, obj);
        return null;
    }

    private final boolean zzak(zzp zzpVar) {
        zzmg.zzb();
        return zzd().zzn(zzpVar.zza, zzea.zzag) ? (TextUtils.isEmpty(zzpVar.zzb) && TextUtils.isEmpty(zzpVar.zzu) && TextUtils.isEmpty(zzpVar.zzq)) ? false : true : (TextUtils.isEmpty(zzpVar.zzb) && TextUtils.isEmpty(zzpVar.zzq)) ? false : true;
    }

    private static final zzjz zzal(zzjz zzjzVar) {
        if (zzjzVar == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (zzjzVar.zzY()) {
            return zzjzVar;
        }
        String valueOf = String.valueOf(zzjzVar.getClass());
        StringBuilder sb2 = new StringBuilder(valueOf.length() + 27);
        sb2.append("Component not initialized: ");
        sb2.append(valueOf);
        throw new IllegalStateException(sb2.toString());
    }

    final String zzA(zzaf zzafVar) {
        zzlf.zzb();
        if (!zzd().zzn(null, zzea.zzaw) || zzafVar.zzh()) {
            return zzB();
        }
        return null;
    }

    @Deprecated
    final String zzB() {
        byte[] bArr = new byte[16];
        zzq().zzf().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    /* JADX WARN: Code restructure failed: missing block: B:226:0x011d, code lost:
    
        if (r11 == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x053f, code lost:
    
        if (r4 == 0) goto L236;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0457 A[Catch: all -> 0x0034, MalformedURLException -> 0x04c4, TryCatch #3 {MalformedURLException -> 0x04c4, blocks: (B:98:0x0445, B:100:0x0457, B:101:0x046c, B:103:0x0477, B:104:0x0480, B:106:0x0465), top: B:97:0x0445, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0477 A[Catch: all -> 0x0034, MalformedURLException -> 0x04c4, TryCatch #3 {MalformedURLException -> 0x04c4, blocks: (B:98:0x0445, B:100:0x0457, B:101:0x046c, B:103:0x0477, B:104:0x0480, B:106:0x0465), top: B:97:0x0445, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0465 A[Catch: all -> 0x0034, MalformedURLException -> 0x04c4, TryCatch #3 {MalformedURLException -> 0x04c4, blocks: (B:98:0x0445, B:100:0x0457, B:101:0x046c, B:103:0x0477, B:104:0x0480, B:106:0x0465), top: B:97:0x0445, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0262 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x026d A[ADDED_TO_REGION, EDGE_INSN: B:173:0x026d->B:159:0x026d BREAK  A[LOOP:4: B:140:0x01a8->B:171:0x0265], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02a1 A[Catch: all -> 0x0034, TryCatch #13 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:6:0x002b, B:11:0x0038, B:13:0x003e, B:14:0x0049, B:16:0x0051, B:17:0x0055, B:19:0x0060, B:20:0x006b, B:22:0x0076, B:23:0x0084, B:25:0x00a3, B:27:0x00a9, B:29:0x00ac, B:31:0x00b8, B:32:0x00cf, B:34:0x00e0, B:213:0x00e6, B:219:0x00fb, B:220:0x0120, B:232:0x0125, B:233:0x0128, B:36:0x0129, B:39:0x0151, B:42:0x0159, B:50:0x0193, B:52:0x029b, B:54:0x02a1, B:56:0x02b1, B:58:0x0310, B:60:0x032b, B:62:0x033b, B:65:0x0348, B:67:0x0358, B:70:0x0365, B:72:0x0373, B:77:0x0383, B:79:0x03bd, B:80:0x03c0, B:83:0x03d2, B:85:0x03da, B:86:0x03dd, B:88:0x03e9, B:90:0x03ff, B:93:0x0408, B:95:0x0419, B:96:0x042a, B:98:0x0445, B:100:0x0457, B:101:0x046c, B:103:0x0477, B:104:0x0480, B:106:0x0465, B:107:0x04c4, B:112:0x02bb, B:113:0x02bf, B:115:0x02c5, B:118:0x02d9, B:121:0x02e2, B:123:0x02e8, B:127:0x030d, B:128:0x02fd, B:131:0x0307, B:159:0x026d, B:190:0x0298, B:202:0x04d8, B:203:0x04db, B:237:0x04dc, B:245:0x051c, B:246:0x0542, B:248:0x0548, B:250:0x0553, B:263:0x055e, B:264:0x0561), top: B:2:0x0010, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0383 A[Catch: all -> 0x0034, TryCatch #13 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:6:0x002b, B:11:0x0038, B:13:0x003e, B:14:0x0049, B:16:0x0051, B:17:0x0055, B:19:0x0060, B:20:0x006b, B:22:0x0076, B:23:0x0084, B:25:0x00a3, B:27:0x00a9, B:29:0x00ac, B:31:0x00b8, B:32:0x00cf, B:34:0x00e0, B:213:0x00e6, B:219:0x00fb, B:220:0x0120, B:232:0x0125, B:233:0x0128, B:36:0x0129, B:39:0x0151, B:42:0x0159, B:50:0x0193, B:52:0x029b, B:54:0x02a1, B:56:0x02b1, B:58:0x0310, B:60:0x032b, B:62:0x033b, B:65:0x0348, B:67:0x0358, B:70:0x0365, B:72:0x0373, B:77:0x0383, B:79:0x03bd, B:80:0x03c0, B:83:0x03d2, B:85:0x03da, B:86:0x03dd, B:88:0x03e9, B:90:0x03ff, B:93:0x0408, B:95:0x0419, B:96:0x042a, B:98:0x0445, B:100:0x0457, B:101:0x046c, B:103:0x0477, B:104:0x0480, B:106:0x0465, B:107:0x04c4, B:112:0x02bb, B:113:0x02bf, B:115:0x02c5, B:118:0x02d9, B:121:0x02e2, B:123:0x02e8, B:127:0x030d, B:128:0x02fd, B:131:0x0307, B:159:0x026d, B:190:0x0298, B:202:0x04d8, B:203:0x04db, B:237:0x04dc, B:245:0x051c, B:246:0x0542, B:248:0x0548, B:250:0x0553, B:263:0x055e, B:264:0x0561), top: B:2:0x0010, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0419 A[Catch: all -> 0x0034, TryCatch #13 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:6:0x002b, B:11:0x0038, B:13:0x003e, B:14:0x0049, B:16:0x0051, B:17:0x0055, B:19:0x0060, B:20:0x006b, B:22:0x0076, B:23:0x0084, B:25:0x00a3, B:27:0x00a9, B:29:0x00ac, B:31:0x00b8, B:32:0x00cf, B:34:0x00e0, B:213:0x00e6, B:219:0x00fb, B:220:0x0120, B:232:0x0125, B:233:0x0128, B:36:0x0129, B:39:0x0151, B:42:0x0159, B:50:0x0193, B:52:0x029b, B:54:0x02a1, B:56:0x02b1, B:58:0x0310, B:60:0x032b, B:62:0x033b, B:65:0x0348, B:67:0x0358, B:70:0x0365, B:72:0x0373, B:77:0x0383, B:79:0x03bd, B:80:0x03c0, B:83:0x03d2, B:85:0x03da, B:86:0x03dd, B:88:0x03e9, B:90:0x03ff, B:93:0x0408, B:95:0x0419, B:96:0x042a, B:98:0x0445, B:100:0x0457, B:101:0x046c, B:103:0x0477, B:104:0x0480, B:106:0x0465, B:107:0x04c4, B:112:0x02bb, B:113:0x02bf, B:115:0x02c5, B:118:0x02d9, B:121:0x02e2, B:123:0x02e8, B:127:0x030d, B:128:0x02fd, B:131:0x0307, B:159:0x026d, B:190:0x0298, B:202:0x04d8, B:203:0x04db, B:237:0x04dc, B:245:0x051c, B:246:0x0542, B:248:0x0548, B:250:0x0553, B:263:0x055e, B:264:0x0561), top: B:2:0x0010, inners: #3 }] */
    /* JADX WARN: Type inference failed for: r4v1, types: [long] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v9, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzC() {
        zzai zzaiVar;
        long zzz;
        zzai zzaiVar2;
        Cursor cursor;
        Cursor cursor2;
        long j10;
        Cursor cursor3;
        List emptyList;
        String str;
        boolean z10;
        int i10;
        String str2;
        String zzb2;
        zzek zzb3;
        String str3;
        Object zzl;
        byte[] byteArray;
        zzek zzk;
        String str4;
        zzav().zzg();
        zzr();
        int i11 = 1;
        this.zzu = true;
        int i12 = 0;
        try {
            this.zzm.zzat();
            Boolean zzC = this.zzm.zzy().zzC();
            if (zzC == null) {
                zzk = zzau().zze();
                str4 = "Upload data called on the client side before use of service was decided";
            } else {
                if (!zzC.booleanValue()) {
                    if (this.zza <= 0) {
                        zzav().zzg();
                        if (this.zzx != null) {
                            zzk = zzau().zzk();
                            str4 = "Uploading requested multiple times";
                        } else {
                            zzes zzesVar = this.zzd;
                            zzal(zzesVar);
                            if (zzesVar.zzb()) {
                                ?? currentTimeMillis = zzay().currentTimeMillis();
                                Cursor cursor4 = null;
                                Cursor cursor5 = null;
                                r9 = null;
                                r9 = null;
                                String str5 = null;
                                int zzk2 = zzd().zzk(null, zzea.zzP);
                                zzd();
                                long zzz2 = currentTimeMillis - zzae.zzz();
                                for (int i13 = 0; i13 < zzk2 && zzab(null, zzz2); i13++) {
                                }
                                long zza = this.zzk.zzc.zza();
                                if (zza != 0) {
                                    zzau().zzj().zzb("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(currentTimeMillis - zza)));
                                }
                                zzai zzaiVar3 = this.zze;
                                zzal(zzaiVar3);
                                String zzy = zzaiVar3.zzy();
                                long j11 = -1;
                                if (TextUtils.isEmpty(zzy)) {
                                    try {
                                        this.zzz = -1L;
                                        zzaiVar = this.zze;
                                        zzal(zzaiVar);
                                        zzd();
                                        zzz = currentTimeMillis - zzae.zzz();
                                        zzaiVar.zzg();
                                        zzaiVar.zzZ();
                                    } catch (Throwable th) {
                                        th = th;
                                        cursor4 = currentTimeMillis;
                                    }
                                    try {
                                        currentTimeMillis = zzaiVar.zze().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(zzz)});
                                        try {
                                            if (currentTimeMillis.moveToFirst()) {
                                                str5 = currentTimeMillis.getString(0);
                                            } else {
                                                zzaiVar.zzs.zzau().zzk().zza("No expired configs for apps with pending events");
                                            }
                                        } catch (SQLiteException e10) {
                                            e = e10;
                                            zzaiVar.zzs.zzau().zzb().zzb("Error selecting expired configs", e);
                                        }
                                    } catch (SQLiteException e11) {
                                        e = e11;
                                        currentTimeMillis = 0;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (cursor4 != null) {
                                            cursor4.close();
                                        }
                                        throw th;
                                    }
                                    currentTimeMillis.close();
                                    if (!TextUtils.isEmpty(str5)) {
                                        zzai zzaiVar4 = this.zze;
                                        zzal(zzaiVar4);
                                        zzg zzs = zzaiVar4.zzs(str5);
                                        if (zzs != null) {
                                            zzE(zzs);
                                        }
                                    }
                                } else {
                                    if (this.zzz == -1) {
                                        try {
                                            zzaiVar2 = this.zze;
                                            zzal(zzaiVar2);
                                        } catch (Throwable th3) {
                                            th = th3;
                                            cursor5 = cursor;
                                        }
                                        try {
                                            cursor = zzaiVar2.zze().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                            try {
                                                if (cursor.moveToFirst()) {
                                                    j11 = cursor.getLong(0);
                                                }
                                            } catch (SQLiteException e12) {
                                                e = e12;
                                                zzaiVar2.zzs.zzau().zzb().zzb("Error querying raw events", e);
                                            }
                                        } catch (SQLiteException e13) {
                                            e = e13;
                                            cursor = null;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            if (cursor5 != null) {
                                                cursor5.close();
                                            }
                                            throw th;
                                        }
                                        cursor.close();
                                        this.zzz = j11;
                                    }
                                    int zzk3 = zzd().zzk(zzy, zzea.zzf);
                                    int max = Math.max(0, zzd().zzk(zzy, zzea.zzg));
                                    zzai zzaiVar5 = this.zze;
                                    zzal(zzaiVar5);
                                    zzaiVar5.zzg();
                                    zzaiVar5.zzZ();
                                    Preconditions.checkArgument(zzk3 > 0);
                                    Preconditions.checkArgument(max > 0);
                                    Preconditions.checkNotEmpty(zzy);
                                    try {
                                        cursor3 = zzaiVar5.zze().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{zzy}, null, null, "rowid", String.valueOf(zzk3));
                                        try {
                                            try {
                                                if (cursor3.moveToFirst()) {
                                                    ArrayList arrayList = new ArrayList();
                                                    int i14 = 0;
                                                    long j12 = currentTimeMillis;
                                                    while (true) {
                                                        long j13 = cursor3.getLong(i12);
                                                        try {
                                                            byte[] blob = cursor3.getBlob(i11);
                                                            zzkk zzkkVar = zzaiVar5.zzf.zzi;
                                                            zzal(zzkkVar);
                                                            try {
                                                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(blob);
                                                                GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                                                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                                byte[] bArr = new byte[1024];
                                                                j10 = j12;
                                                                while (true) {
                                                                    try {
                                                                        try {
                                                                            int read = gZIPInputStream.read(bArr);
                                                                            if (read <= 0) {
                                                                                break;
                                                                            } else {
                                                                                byteArrayOutputStream.write(bArr, 0, read);
                                                                            }
                                                                        } catch (IOException e14) {
                                                                            e = e14;
                                                                            try {
                                                                                zzkkVar.zzs.zzau().zzb().zzb("Failed to ungzip content", e);
                                                                                throw e;
                                                                            } catch (IOException e15) {
                                                                                e = e15;
                                                                                zzb3 = zzaiVar5.zzs.zzau().zzb();
                                                                                str3 = "Failed to unzip queued bundle. appId";
                                                                                zzl = zzem.zzl(zzy);
                                                                                zzb3.zzc(str3, zzl, e);
                                                                                if (!cursor3.moveToNext()) {
                                                                                }
                                                                                cursor3.close();
                                                                                emptyList = arrayList;
                                                                                if (!emptyList.isEmpty()) {
                                                                                }
                                                                                this.zzu = false;
                                                                                zzah();
                                                                            }
                                                                        }
                                                                    } catch (SQLiteException e16) {
                                                                        e = e16;
                                                                        zzaiVar5.zzs.zzau().zzb().zzc("Error querying bundles. appId", zzem.zzl(zzy), e);
                                                                        emptyList = Collections.emptyList();
                                                                        if (cursor3 != null) {
                                                                            cursor3.close();
                                                                        }
                                                                        if (!emptyList.isEmpty()) {
                                                                        }
                                                                        this.zzu = false;
                                                                        zzah();
                                                                    }
                                                                }
                                                                gZIPInputStream.close();
                                                                byteArrayInputStream.close();
                                                                byteArray = byteArrayOutputStream.toByteArray();
                                                            } catch (IOException e17) {
                                                                e = e17;
                                                                j10 = j12;
                                                            }
                                                        } catch (IOException e18) {
                                                            e = e18;
                                                            j10 = j12;
                                                        }
                                                        if (!arrayList.isEmpty() && byteArray.length + i14 > max) {
                                                            break;
                                                        }
                                                        try {
                                                            com.google.android.gms.internal.measurement.zzdj zzdjVar = (com.google.android.gms.internal.measurement.zzdj) zzkk.zzt(com.google.android.gms.internal.measurement.zzdk.zzaj(), byteArray);
                                                            if (!cursor3.isNull(2)) {
                                                                zzdjVar.zzah(cursor3.getInt(2));
                                                            }
                                                            i14 += byteArray.length;
                                                            arrayList.add(Pair.create(zzdjVar.zzaA(), Long.valueOf(j13)));
                                                        } catch (IOException e19) {
                                                            e = e19;
                                                            zzb3 = zzaiVar5.zzs.zzau().zzb();
                                                            str3 = "Failed to merge queued bundle. appId";
                                                            zzl = zzem.zzl(zzy);
                                                            zzb3.zzc(str3, zzl, e);
                                                            if (!cursor3.moveToNext()) {
                                                                break;
                                                            }
                                                            j12 = j10;
                                                            i11 = 1;
                                                            i12 = 0;
                                                            cursor3.close();
                                                            emptyList = arrayList;
                                                            if (!emptyList.isEmpty()) {
                                                            }
                                                            this.zzu = false;
                                                            zzah();
                                                        }
                                                        if (!cursor3.moveToNext() || i14 > max) {
                                                            break;
                                                            break;
                                                        } else {
                                                            j12 = j10;
                                                            i11 = 1;
                                                            i12 = 0;
                                                        }
                                                    }
                                                    cursor3.close();
                                                    emptyList = arrayList;
                                                } else {
                                                    emptyList = Collections.emptyList();
                                                    cursor3.close();
                                                    j10 = currentTimeMillis;
                                                }
                                            } catch (SQLiteException e20) {
                                                e = e20;
                                                j10 = currentTimeMillis;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            cursor2 = cursor3;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteException e21) {
                                        e = e21;
                                        j10 = currentTimeMillis;
                                        cursor3 = null;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        cursor2 = null;
                                    }
                                    if (!emptyList.isEmpty()) {
                                        zzlf.zzb();
                                        if (!zzd().zzn(null, zzea.zzaw) || zzt(zzy).zzf()) {
                                            Iterator it = emptyList.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    str = null;
                                                    break;
                                                }
                                                com.google.android.gms.internal.measurement.zzdk zzdkVar = (com.google.android.gms.internal.measurement.zzdk) ((Pair) it.next()).first;
                                                if (!TextUtils.isEmpty(zzdkVar.zzG())) {
                                                    str = zzdkVar.zzG();
                                                    break;
                                                }
                                            }
                                            if (str != null) {
                                                int i15 = 0;
                                                while (true) {
                                                    if (i15 >= emptyList.size()) {
                                                        break;
                                                    }
                                                    com.google.android.gms.internal.measurement.zzdk zzdkVar2 = (com.google.android.gms.internal.measurement.zzdk) ((Pair) emptyList.get(i15)).first;
                                                    if (!TextUtils.isEmpty(zzdkVar2.zzG()) && !zzdkVar2.zzG().equals(str)) {
                                                        emptyList = emptyList.subList(0, i15);
                                                        break;
                                                    }
                                                    i15++;
                                                }
                                            }
                                        }
                                        com.google.android.gms.internal.measurement.zzdh zzc = com.google.android.gms.internal.measurement.zzdi.zzc();
                                        int size = emptyList.size();
                                        ArrayList arrayList2 = new ArrayList(emptyList.size());
                                        try {
                                            if (zzd().zzw(zzy)) {
                                                zzlf.zzb();
                                                if (!zzd().zzn(null, zzea.zzaw) || zzt(zzy).zzf()) {
                                                    z10 = true;
                                                    zzlf.zzb();
                                                    zzae zzd = zzd();
                                                    zzdz<Boolean> zzdzVar = zzea.zzaw;
                                                    boolean z11 = zzd.zzn(null, zzdzVar) || zzt(zzy).zzf();
                                                    zzlf.zzb();
                                                    boolean z12 = zzd().zzn(null, zzdzVar) || zzt(zzy).zzh();
                                                    i10 = 0;
                                                    while (i10 < size) {
                                                        com.google.android.gms.internal.measurement.zzdj zzbu = ((com.google.android.gms.internal.measurement.zzdk) ((Pair) emptyList.get(i10)).first).zzbu();
                                                        arrayList2.add((Long) ((Pair) emptyList.get(i10)).second);
                                                        zzd().zzf();
                                                        zzbu.zzK(39065L);
                                                        long j14 = j10;
                                                        zzbu.zzr(j14);
                                                        this.zzm.zzat();
                                                        zzbu.zzX(false);
                                                        if (!z10) {
                                                            zzbu.zzag();
                                                        }
                                                        zzlf.zzb();
                                                        if (zzd().zzn(null, zzea.zzaw)) {
                                                            if (!z11) {
                                                                zzbu.zzM();
                                                                zzbu.zzO();
                                                            }
                                                            if (!z12) {
                                                                zzbu.zzQ();
                                                            }
                                                        }
                                                        if (zzd().zzn(zzy, zzea.zzV)) {
                                                            byte[] zzbp = zzbu.zzaA().zzbp();
                                                            zzkk zzkkVar2 = this.zzi;
                                                            zzal(zzkkVar2);
                                                            zzbu.zzam(zzkkVar2.zzr(zzbp));
                                                        }
                                                        zzc.zzb(zzbu);
                                                        i10++;
                                                        j10 = j14;
                                                    }
                                                    long j15 = j10;
                                                    if (Log.isLoggable(zzau().zzn(), 2)) {
                                                        str2 = null;
                                                    } else {
                                                        zzkk zzkkVar3 = this.zzi;
                                                        zzal(zzkkVar3);
                                                        str2 = zzkkVar3.zzh(zzc.zzaA());
                                                    }
                                                    zzal(this.zzi);
                                                    byte[] zzbp2 = zzc.zzaA().zzbp();
                                                    zzd();
                                                    zzb2 = zzea.zzp.zzb(null);
                                                    URL url = new URL(zzb2);
                                                    Preconditions.checkArgument(!arrayList2.isEmpty());
                                                    if (this.zzx == null) {
                                                        zzau().zzb().zza("Set uploading progress before finishing the previous upload");
                                                    } else {
                                                        this.zzx = new ArrayList(arrayList2);
                                                    }
                                                    this.zzk.zzd.zzb(j15);
                                                    zzau().zzk().zzd("Uploading data. app, uncompressed size, data", size > 0 ? zzc.zza(0).zzA() : "?", Integer.valueOf(zzbp2.length), str2);
                                                    this.zzt = true;
                                                    zzes zzesVar2 = this.zzd;
                                                    zzal(zzesVar2);
                                                    zzkc zzkcVar = new zzkc(this, zzy);
                                                    zzesVar2.zzg();
                                                    zzesVar2.zzZ();
                                                    Preconditions.checkNotNull(url);
                                                    Preconditions.checkNotNull(zzbp2);
                                                    Preconditions.checkNotNull(zzkcVar);
                                                    zzesVar2.zzs.zzav().zzk(new zzer(zzesVar2, zzy, url, zzbp2, null, zzkcVar));
                                                }
                                            }
                                            URL url2 = new URL(zzb2);
                                            Preconditions.checkArgument(!arrayList2.isEmpty());
                                            if (this.zzx == null) {
                                            }
                                            this.zzk.zzd.zzb(j15);
                                            zzau().zzk().zzd("Uploading data. app, uncompressed size, data", size > 0 ? zzc.zza(0).zzA() : "?", Integer.valueOf(zzbp2.length), str2);
                                            this.zzt = true;
                                            zzes zzesVar22 = this.zzd;
                                            zzal(zzesVar22);
                                            zzkc zzkcVar2 = new zzkc(this, zzy);
                                            zzesVar22.zzg();
                                            zzesVar22.zzZ();
                                            Preconditions.checkNotNull(url2);
                                            Preconditions.checkNotNull(zzbp2);
                                            Preconditions.checkNotNull(zzkcVar2);
                                            zzesVar22.zzs.zzav().zzk(new zzer(zzesVar22, zzy, url2, zzbp2, null, zzkcVar2));
                                        } catch (MalformedURLException unused) {
                                            zzau().zzb().zzc("Failed to parse upload URL. Not uploading. appId", zzem.zzl(zzy), zzb2);
                                        }
                                        z10 = false;
                                        zzlf.zzb();
                                        zzae zzd2 = zzd();
                                        zzdz<Boolean> zzdzVar2 = zzea.zzaw;
                                        if (zzd2.zzn(null, zzdzVar2)) {
                                        }
                                        zzlf.zzb();
                                        if (zzd().zzn(null, zzdzVar2)) {
                                        }
                                        i10 = 0;
                                        while (i10 < size) {
                                        }
                                        long j152 = j10;
                                        if (Log.isLoggable(zzau().zzn(), 2)) {
                                        }
                                        zzal(this.zzi);
                                        byte[] zzbp22 = zzc.zzaA().zzbp();
                                        zzd();
                                        zzb2 = zzea.zzp.zzb(null);
                                    }
                                }
                                this.zzu = false;
                                zzah();
                            }
                            zzau().zzk().zza("Network not connected, ignoring upload request");
                        }
                    }
                    zzag();
                    this.zzu = false;
                    zzah();
                }
                zzk = zzau().zzb();
                str4 = "Upload called in the client side when service should be used";
            }
            zzk.zza(str4);
            this.zzu = false;
            zzah();
        } catch (Throwable th7) {
            this.zzu = false;
            zzah();
            throw th7;
        }
    }

    @VisibleForTesting
    final void zzD(int i10, Throwable th, byte[] bArr, String str) {
        zzai zzaiVar;
        long longValue;
        zzav().zzg();
        zzr();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.zzt = false;
                zzah();
                throw th2;
            }
        }
        List<Long> list = (List) Preconditions.checkNotNull(this.zzx);
        this.zzx = null;
        if (i10 != 200) {
            if (i10 == 204) {
                i10 = HttpStatusCodes.STATUS_CODE_NO_CONTENT;
            }
            zzau().zzk().zzc("Network upload failed. Will retry later. code, error", Integer.valueOf(i10), th);
            this.zzk.zzd.zzb(zzay().currentTimeMillis());
            if (i10 != 503 || i10 == 429) {
                this.zzk.zzb.zzb(zzay().currentTimeMillis());
            }
            zzai zzaiVar2 = this.zze;
            zzal(zzaiVar2);
            zzaiVar2.zzB(list);
            zzag();
            this.zzt = false;
            zzah();
        }
        if (th == null) {
            try {
                this.zzk.zzc.zzb(zzay().currentTimeMillis());
                this.zzk.zzd.zzb(0L);
                zzag();
                zzau().zzk().zzc("Successful upload. Got network response. code, size", Integer.valueOf(i10), Integer.valueOf(bArr.length));
                zzai zzaiVar3 = this.zze;
                zzal(zzaiVar3);
                zzaiVar3.zzb();
                try {
                    for (Long l10 : list) {
                        try {
                            zzaiVar = this.zze;
                            zzal(zzaiVar);
                            longValue = l10.longValue();
                            zzaiVar.zzg();
                            zzaiVar.zzZ();
                            try {
                            } catch (SQLiteException e10) {
                                zzaiVar.zzs.zzau().zzb().zzb("Failed to delete a bundle in a queue table", e10);
                                throw e10;
                            }
                        } catch (SQLiteException e11) {
                            List<Long> list2 = this.zzy;
                            if (list2 == null || !list2.contains(l10)) {
                                throw e11;
                            }
                        }
                        if (zzaiVar.zze().delete("queue", "rowid=?", new String[]{String.valueOf(longValue)}) != 1) {
                            throw new SQLiteException("Deleted fewer rows from queue than expected");
                        }
                    }
                    zzai zzaiVar4 = this.zze;
                    zzal(zzaiVar4);
                    zzaiVar4.zzc();
                    zzai zzaiVar5 = this.zze;
                    zzal(zzaiVar5);
                    zzaiVar5.zzd();
                    this.zzy = null;
                    zzes zzesVar = this.zzd;
                    zzal(zzesVar);
                    if (zzesVar.zzb() && zzaf()) {
                        zzC();
                    } else {
                        this.zzz = -1L;
                        zzag();
                    }
                    this.zza = 0L;
                } catch (Throwable th3) {
                    zzai zzaiVar6 = this.zze;
                    zzal(zzaiVar6);
                    zzaiVar6.zzd();
                    throw th3;
                }
            } catch (SQLiteException e12) {
                zzau().zzb().zzb("Database error while trying to delete uploaded bundles", e12);
                this.zza = zzay().elapsedRealtime();
                zzau().zzk().zzb("Disable upload, time", Long.valueOf(this.zza));
            }
            this.zzt = false;
            zzah();
        }
        zzau().zzk().zzc("Network upload failed. Will retry later. code, error", Integer.valueOf(i10), th);
        this.zzk.zzd.zzb(zzay().currentTimeMillis());
        if (i10 != 503) {
        }
        this.zzk.zzb.zzb(zzay().currentTimeMillis());
        zzai zzaiVar22 = this.zze;
        zzal(zzaiVar22);
        zzaiVar22.zzB(list);
        zzag();
        this.zzt = false;
        zzah();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a3, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzE(zzg zzgVar) {
        zzav().zzg();
        zzmg.zzb();
        zzae zzd = zzd();
        String zzc = zzgVar.zzc();
        zzdz<Boolean> zzdzVar = zzea.zzag;
        if (zzd.zzn(zzc, zzdzVar)) {
            if (TextUtils.isEmpty(zzgVar.zzf()) && TextUtils.isEmpty(zzgVar.zzj()) && TextUtils.isEmpty(zzgVar.zzh())) {
                zzF((String) Preconditions.checkNotNull(zzgVar.zzc()), HttpStatusCodes.STATUS_CODE_NO_CONTENT, null, null, null);
                return;
            }
        } else if (TextUtils.isEmpty(zzgVar.zzf()) && TextUtils.isEmpty(zzgVar.zzh())) {
            zzF((String) Preconditions.checkNotNull(zzgVar.zzc()), HttpStatusCodes.STATUS_CODE_NO_CONTENT, null, null, null);
            return;
        }
        zzka zzkaVar = this.zzl;
        Uri.Builder builder = new Uri.Builder();
        String zzf = zzgVar.zzf();
        if (TextUtils.isEmpty(zzf)) {
            zzmg.zzb();
            if (zzkaVar.zzs.zzc().zzn(zzgVar.zzc(), zzdzVar)) {
                zzf = zzgVar.zzj();
            }
            zzf = zzgVar.zzh();
        }
        a aVar = null;
        Uri.Builder encodedAuthority = builder.scheme(zzea.zzd.zzb(null)).encodedAuthority(zzea.zze.zzb(null));
        String valueOf = String.valueOf(zzf);
        Uri.Builder appendQueryParameter = encodedAuthority.path(valueOf.length() != 0 ? "config/app/".concat(valueOf) : new String("config/app/")).appendQueryParameter("app_instance_id", zzgVar.zzd()).appendQueryParameter("platform", "android");
        zzkaVar.zzs.zzc().zzf();
        appendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(39065L));
        String uri = builder.build().toString();
        try {
            String str = (String) Preconditions.checkNotNull(zzgVar.zzc());
            URL url = new URL(uri);
            zzau().zzk().zzb("Fetching remote configuration", str);
            zzfg zzfgVar = this.zzc;
            zzal(zzfgVar);
            com.google.android.gms.internal.measurement.zzcq zzb2 = zzfgVar.zzb(str);
            zzfg zzfgVar2 = this.zzc;
            zzal(zzfgVar2);
            String zzc2 = zzfgVar2.zzc(str);
            if (zzb2 != null && !TextUtils.isEmpty(zzc2)) {
                aVar = new a();
                aVar.put(HttpHeaders.IF_MODIFIED_SINCE, zzc2);
            }
            this.zzs = true;
            zzes zzesVar = this.zzd;
            zzal(zzesVar);
            zzkd zzkdVar = new zzkd(this);
            zzesVar.zzg();
            zzesVar.zzZ();
            Preconditions.checkNotNull(url);
            Preconditions.checkNotNull(zzkdVar);
            zzesVar.zzs.zzav().zzk(new zzer(zzesVar, str, url, null, aVar, zzkdVar));
        } catch (MalformedURLException unused) {
            zzau().zzb().zzc("Failed to parse config URL. Not fetching. appId", zzem.zzl(zzgVar.zzc()), uri);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:5:0x0030, B:13:0x004f, B:14:0x0162, B:25:0x006c, B:29:0x00be, B:30:0x00af, B:33:0x00c6, B:35:0x00d2, B:37:0x00d8, B:41:0x00e5, B:44:0x011a, B:46:0x012f, B:47:0x014e, B:49:0x0159, B:51:0x015f, B:52:0x013d, B:53:0x00fe, B:55:0x0109), top: B:4:0x0030, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012f A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:5:0x0030, B:13:0x004f, B:14:0x0162, B:25:0x006c, B:29:0x00be, B:30:0x00af, B:33:0x00c6, B:35:0x00d2, B:37:0x00d8, B:41:0x00e5, B:44:0x011a, B:46:0x012f, B:47:0x014e, B:49:0x0159, B:51:0x015f, B:52:0x013d, B:53:0x00fe, B:55:0x0109), top: B:4:0x0030, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013d A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:5:0x0030, B:13:0x004f, B:14:0x0162, B:25:0x006c, B:29:0x00be, B:30:0x00af, B:33:0x00c6, B:35:0x00d2, B:37:0x00d8, B:41:0x00e5, B:44:0x011a, B:46:0x012f, B:47:0x014e, B:49:0x0159, B:51:0x015f, B:52:0x013d, B:53:0x00fe, B:55:0x0109), top: B:4:0x0030, outer: #1 }] */
    @VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzF(String str, int i10, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        boolean z10;
        zzai zzaiVar;
        zzes zzesVar;
        zzav().zzg();
        zzr();
        Preconditions.checkNotEmpty(str);
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.zzs = false;
                zzah();
                throw th2;
            }
        }
        zzek zzk = zzau().zzk();
        Integer valueOf = Integer.valueOf(bArr.length);
        zzk.zzb("onConfigFetched. Response size", valueOf);
        zzai zzaiVar2 = this.zze;
        zzal(zzaiVar2);
        zzaiVar2.zzb();
        try {
            zzai zzaiVar3 = this.zze;
            zzal(zzaiVar3);
            zzg zzs = zzaiVar3.zzs(str);
            if (i10 != 200 && i10 != 204) {
                if (i10 == 304) {
                    i10 = HttpStatusCodes.STATUS_CODE_NOT_MODIFIED;
                }
                z10 = false;
                if (zzs == null) {
                    zzau().zze().zzb("App does not exist in onConfigFetched. appId", zzem.zzl(str));
                } else {
                    if (!z10 && i10 != 404) {
                        zzs.zzM(zzay().currentTimeMillis());
                        zzai zzaiVar4 = this.zze;
                        zzal(zzaiVar4);
                        zzaiVar4.zzt(zzs);
                        zzau().zzk().zzc("Fetching config failed. code, error", Integer.valueOf(i10), th);
                        zzfg zzfgVar = this.zzc;
                        zzal(zzfgVar);
                        zzfgVar.zzd(str);
                        this.zzk.zzd.zzb(zzay().currentTimeMillis());
                        if (i10 == 503 || i10 == 429) {
                            this.zzk.zzb.zzb(zzay().currentTimeMillis());
                        }
                        zzag();
                    }
                    List<String> list = map != null ? map.get(HttpHeaders.LAST_MODIFIED) : null;
                    String str2 = (list == null || list.size() <= 0) ? null : list.get(0);
                    if (i10 != 404 && i10 != 304) {
                        zzfg zzfgVar2 = this.zzc;
                        zzal(zzfgVar2);
                        if (!zzfgVar2.zzh(str, bArr, str2)) {
                            zzaiVar = this.zze;
                            zzal(zzaiVar);
                            zzaiVar.zzd();
                            this.zzs = false;
                            zzah();
                        }
                        zzs.zzK(zzay().currentTimeMillis());
                        zzai zzaiVar5 = this.zze;
                        zzal(zzaiVar5);
                        zzaiVar5.zzt(zzs);
                        if (i10 != 404) {
                            zzau().zzh().zzb("Config not found. Using empty config. appId", str);
                        } else {
                            zzau().zzk().zzc("Successfully fetched config. Got network response. code, size", Integer.valueOf(i10), valueOf);
                        }
                        zzesVar = this.zzd;
                        zzal(zzesVar);
                        if (zzesVar.zzb() && zzaf()) {
                            zzC();
                        }
                        zzag();
                    }
                    zzfg zzfgVar3 = this.zzc;
                    zzal(zzfgVar3);
                    if (zzfgVar3.zzb(str) == null) {
                        zzfg zzfgVar4 = this.zzc;
                        zzal(zzfgVar4);
                        if (!zzfgVar4.zzh(str, null, null)) {
                            zzaiVar = this.zze;
                            zzal(zzaiVar);
                            zzaiVar.zzd();
                            this.zzs = false;
                            zzah();
                        }
                    }
                    zzs.zzK(zzay().currentTimeMillis());
                    zzai zzaiVar52 = this.zze;
                    zzal(zzaiVar52);
                    zzaiVar52.zzt(zzs);
                    if (i10 != 404) {
                    }
                    zzesVar = this.zzd;
                    zzal(zzesVar);
                    if (zzesVar.zzb()) {
                        zzC();
                    }
                    zzag();
                }
                zzai zzaiVar6 = this.zze;
                zzal(zzaiVar6);
                zzaiVar6.zzc();
                zzaiVar = this.zze;
                zzal(zzaiVar);
                zzaiVar.zzd();
                this.zzs = false;
                zzah();
            }
            if (th == null) {
                z10 = true;
                if (zzs == null) {
                }
                zzai zzaiVar62 = this.zze;
                zzal(zzaiVar62);
                zzaiVar62.zzc();
                zzaiVar = this.zze;
                zzal(zzaiVar);
                zzaiVar.zzd();
                this.zzs = false;
                zzah();
            }
            z10 = false;
            if (zzs == null) {
            }
            zzai zzaiVar622 = this.zze;
            zzal(zzaiVar622);
            zzaiVar622.zzc();
            zzaiVar = this.zze;
            zzal(zzaiVar);
            zzaiVar.zzd();
            this.zzs = false;
            zzah();
        } catch (Throwable th3) {
            zzai zzaiVar7 = this.zze;
            zzal(zzaiVar7);
            zzaiVar7.zzd();
            throw th3;
        }
    }

    final void zzG(Runnable runnable) {
        zzav().zzg();
        if (this.zzp == null) {
            this.zzp = new ArrayList();
        }
        this.zzp.add(runnable);
    }

    @VisibleForTesting
    final void zzH() {
        zzek zzb2;
        Integer valueOf;
        Integer valueOf2;
        String str;
        zzav().zzg();
        zzr();
        if (this.zzo) {
            return;
        }
        this.zzo = true;
        if (zzI()) {
            FileChannel fileChannel = this.zzw;
            zzav().zzg();
            int i10 = 0;
            if (fileChannel == null || !fileChannel.isOpen()) {
                zzau().zzb().zza("Bad channel to read from");
            } else {
                ByteBuffer allocate = ByteBuffer.allocate(4);
                try {
                    fileChannel.position(0L);
                    int read = fileChannel.read(allocate);
                    if (read == 4) {
                        allocate.flip();
                        i10 = allocate.getInt();
                    } else if (read != -1) {
                        zzau().zze().zzb("Unexpected data length. Bytes read", Integer.valueOf(read));
                    }
                } catch (IOException e10) {
                    zzau().zzb().zzb("Failed to read from channel", e10);
                }
            }
            int zzm = this.zzm.zzA().zzm();
            zzav().zzg();
            if (i10 > zzm) {
                zzb2 = zzau().zzb();
                valueOf = Integer.valueOf(i10);
                valueOf2 = Integer.valueOf(zzm);
                str = "Panic: can't downgrade version. Previous, current version";
            } else {
                if (i10 >= zzm) {
                    return;
                }
                FileChannel fileChannel2 = this.zzw;
                zzav().zzg();
                if (fileChannel2 == null || !fileChannel2.isOpen()) {
                    zzau().zzb().zza("Bad channel to read from");
                } else {
                    ByteBuffer allocate2 = ByteBuffer.allocate(4);
                    allocate2.putInt(zzm);
                    allocate2.flip();
                    try {
                        fileChannel2.truncate(0L);
                        zzd().zzn(null, zzea.zzap);
                        fileChannel2.write(allocate2);
                        fileChannel2.force(true);
                        if (fileChannel2.size() != 4) {
                            zzau().zzb().zzb("Error writing to channel. Bytes written", Long.valueOf(fileChannel2.size()));
                        }
                        zzb2 = zzau().zzk();
                        valueOf = Integer.valueOf(i10);
                        valueOf2 = Integer.valueOf(zzm);
                        str = "Storage version upgraded. Previous, current version";
                    } catch (IOException e11) {
                        zzau().zzb().zzb("Failed to write to channel", e11);
                    }
                }
                zzb2 = zzau().zzb();
                valueOf = Integer.valueOf(i10);
                valueOf2 = Integer.valueOf(zzm);
                str = "Storage version upgrade failed. Previous, current version";
            }
            zzb2.zzc(str, valueOf, valueOf2);
        }
    }

    @VisibleForTesting
    final boolean zzI() {
        zzek zze;
        String str;
        FileLock fileLock;
        zzav().zzg();
        if (zzd().zzn(null, zzea.zzaf) && (fileLock = this.zzv) != null && fileLock.isValid()) {
            zzau().zzk().zza("Storage concurrent access okay");
            return true;
        }
        this.zze.zzs.zzc();
        try {
            FileChannel channel = new RandomAccessFile(new File(this.zzm.zzax().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
            this.zzw = channel;
            FileLock tryLock = channel.tryLock();
            this.zzv = tryLock;
            if (tryLock != null) {
                zzau().zzk().zza("Storage concurrent access okay");
                return true;
            }
            zzau().zzb().zza("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e10) {
            e = e10;
            zze = zzau().zzb();
            str = "Failed to acquire storage lock";
            zze.zzb(str, e);
            return false;
        } catch (IOException e11) {
            e = e11;
            zze = zzau().zzb();
            str = "Failed to access storage lock file";
            zze.zzb(str, e);
            return false;
        } catch (OverlappingFileLockException e12) {
            e = e12;
            zze = zzau().zze();
            str = "Storage lock already acquired";
            zze.zzb(str, e);
            return false;
        }
    }

    @VisibleForTesting
    final void zzJ(zzp zzpVar) {
        if (this.zzx != null) {
            ArrayList arrayList = new ArrayList();
            this.zzy = arrayList;
            arrayList.addAll(this.zzx);
        }
        zzai zzaiVar = this.zze;
        zzal(zzaiVar);
        String str = (String) Preconditions.checkNotNull(zzpVar.zza);
        Preconditions.checkNotEmpty(str);
        zzaiVar.zzg();
        zzaiVar.zzZ();
        try {
            SQLiteDatabase zze = zzaiVar.zze();
            String[] strArr = {str};
            int delete = zze.delete("apps", "app_id=?", strArr) + zze.delete("events", "app_id=?", strArr) + zze.delete("user_attributes", "app_id=?", strArr) + zze.delete("conditional_properties", "app_id=?", strArr) + zze.delete("raw_events", "app_id=?", strArr) + zze.delete("raw_events_metadata", "app_id=?", strArr) + zze.delete("queue", "app_id=?", strArr) + zze.delete("audience_filter_values", "app_id=?", strArr) + zze.delete("main_event_params", "app_id=?", strArr) + zze.delete("default_event_params", "app_id=?", strArr);
            if (delete > 0) {
                zzaiVar.zzs.zzau().zzk().zzc("Reset analytics data. app, records", str, Integer.valueOf(delete));
            }
        } catch (SQLiteException e10) {
            zzaiVar.zzs.zzau().zzb().zzc("Error resetting analytics data. appId, error", zzem.zzl(str), e10);
        }
        if (zzpVar.zzh) {
            zzP(zzpVar);
        }
    }

    final void zzK(zzkl zzklVar, zzp zzpVar) {
        long j10;
        zzav().zzg();
        zzr();
        if (zzak(zzpVar)) {
            if (!zzpVar.zzh) {
                zzU(zzpVar);
                return;
            }
            int zzo = zzq().zzo(zzklVar.zzb);
            zzkp zzq = zzq();
            if (zzo != 0) {
                String str = zzklVar.zzb;
                zzd();
                String zzC = zzq.zzC(str, 24, true);
                String str2 = zzklVar.zzb;
                zzq().zzM(this.zzB, zzpVar.zza, zzo, "_ev", zzC, str2 != null ? str2.length() : 0, zzd().zzn(null, zzea.zzay));
                return;
            }
            int zzJ = zzq.zzJ(zzklVar.zzb, zzklVar.zza());
            if (zzJ != 0) {
                zzkp zzq2 = zzq();
                String str3 = zzklVar.zzb;
                zzd();
                String zzC2 = zzq2.zzC(str3, 24, true);
                Object zza = zzklVar.zza();
                zzq().zzM(this.zzB, zzpVar.zza, zzJ, "_ev", zzC2, (zza == null || !((zza instanceof String) || (zza instanceof CharSequence))) ? 0 : String.valueOf(zza).length(), zzd().zzn(null, zzea.zzay));
                return;
            }
            Object zzK = zzq().zzK(zzklVar.zzb, zzklVar.zza());
            if (zzK == null) {
                return;
            }
            if ("_sid".equals(zzklVar.zzb)) {
                long j11 = zzklVar.zzc;
                String str4 = zzklVar.zzf;
                String str5 = (String) Preconditions.checkNotNull(zzpVar.zza);
                zzai zzaiVar = this.zze;
                zzal(zzaiVar);
                zzkn zzk = zzaiVar.zzk(str5, "_sno");
                if (zzk != null) {
                    Object obj = zzk.zze;
                    if (obj instanceof Long) {
                        j10 = ((Long) obj).longValue();
                        zzK(new zzkl("_sno", j11, Long.valueOf(j10 + 1), str4), zzpVar);
                    }
                }
                if (zzk != null) {
                    zzau().zze().zzb("Retrieved last session number from database does not contain a valid (long) value", zzk.zze);
                }
                zzai zzaiVar2 = this.zze;
                zzal(zzaiVar2);
                zzao zzf = zzaiVar2.zzf(str5, "_s");
                if (zzf != null) {
                    j10 = zzf.zzc;
                    zzau().zzk().zzb("Backfill the session number. Last used session number", Long.valueOf(j10));
                } else {
                    j10 = 0;
                }
                zzK(new zzkl("_sno", j11, Long.valueOf(j10 + 1), str4), zzpVar);
            }
            zzkn zzknVar = new zzkn((String) Preconditions.checkNotNull(zzpVar.zza), (String) Preconditions.checkNotNull(zzklVar.zzf), zzklVar.zzb, zzklVar.zzc, zzK);
            zzau().zzk().zzc("Setting user property", this.zzm.zzm().zze(zzknVar.zzc), zzK);
            zzai zzaiVar3 = this.zze;
            zzal(zzaiVar3);
            zzaiVar3.zzb();
            try {
                zzU(zzpVar);
                zzai zzaiVar4 = this.zze;
                zzal(zzaiVar4);
                boolean zzj = zzaiVar4.zzj(zzknVar);
                zzai zzaiVar5 = this.zze;
                zzal(zzaiVar5);
                zzaiVar5.zzc();
                if (!zzj) {
                    zzau().zzb().zzc("Too many unique user properties are set. Ignoring user property", this.zzm.zzm().zze(zzknVar.zzc), zzknVar.zze);
                    zzq().zzM(this.zzB, zzpVar.zza, 9, null, null, 0, zzd().zzn(null, zzea.zzay));
                }
            } finally {
                zzai zzaiVar6 = this.zze;
                zzal(zzaiVar6);
                zzaiVar6.zzd();
            }
        }
    }

    final void zzL(zzkl zzklVar, zzp zzpVar) {
        zzav().zzg();
        zzr();
        if (zzak(zzpVar)) {
            if (!zzpVar.zzh) {
                zzU(zzpVar);
                return;
            }
            if ("_npa".equals(zzklVar.zzb) && zzpVar.zzr != null) {
                zzau().zzj().zza("Falling back to manifest metadata value for ad personalization");
                zzK(new zzkl("_npa", zzay().currentTimeMillis(), Long.valueOf(true != zzpVar.zzr.booleanValue() ? 0L : 1L), "auto"), zzpVar);
                return;
            }
            zzau().zzj().zzb("Removing user property", this.zzm.zzm().zze(zzklVar.zzb));
            zzai zzaiVar = this.zze;
            zzal(zzaiVar);
            zzaiVar.zzb();
            try {
                zzU(zzpVar);
                zzai zzaiVar2 = this.zze;
                zzal(zzaiVar2);
                zzaiVar2.zzi((String) Preconditions.checkNotNull(zzpVar.zza), zzklVar.zzb);
                zzai zzaiVar3 = this.zze;
                zzal(zzaiVar3);
                zzaiVar3.zzc();
                zzau().zzj().zzb("User property removed", this.zzm.zzm().zze(zzklVar.zzb));
            } finally {
                zzai zzaiVar4 = this.zze;
                zzal(zzaiVar4);
                zzaiVar4.zzd();
            }
        }
    }

    final void zzM() {
        this.zzq++;
    }

    final void zzN() {
        this.zzr++;
    }

    final zzfp zzO() {
        return this.zzm;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(3:94|95|96)|(3:97|98|99)|(2:101|(8:103|(3:105|(1:128)|109)(1:129)|110|(1:112)(1:127)|113|114|115|(4:117|(1:119)(1:123)|120|(1:122))))|130|114|115|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x04a0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x04a1, code lost:
    
        zzau().zzb().zzc("Application info is null, first open report might be inaccurate. appId", com.google.android.gms.measurement.internal.zzem.zzl(r3), r0);
        r0 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0439 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x011a, B:32:0x012d, B:34:0x0143, B:36:0x016a, B:38:0x01b9, B:42:0x01cf, B:44:0x01e5, B:46:0x01f0, B:49:0x0203, B:52:0x0211, B:55:0x021c, B:57:0x021f, B:58:0x0240, B:60:0x0245, B:62:0x0264, B:65:0x0278, B:67:0x02a2, B:70:0x02aa, B:72:0x02b9, B:73:0x02c5, B:74:0x0396, B:76:0x03c8, B:77:0x03cb, B:79:0x03f4, B:84:0x04d2, B:85:0x04d7, B:86:0x0539, B:88:0x0547, B:89:0x0567, B:90:0x0586, B:95:0x040d, B:98:0x0418, B:101:0x0439, B:103:0x0441, B:105:0x0449, B:110:0x0465, B:113:0x0471, B:115:0x0491, B:117:0x04b5, B:119:0x04bb, B:120:0x04c3, B:122:0x04c9, B:126:0x04a1, B:128:0x045c, B:133:0x0423, B:137:0x02ca, B:139:0x02f5, B:140:0x0302, B:142:0x0309, B:144:0x030f, B:146:0x0319, B:148:0x031f, B:150:0x0325, B:152:0x032b, B:154:0x0330, B:159:0x0353, B:162:0x0358, B:163:0x036c, B:164:0x037a, B:165:0x0388, B:166:0x04ee, B:168:0x0522, B:169:0x0525, B:170:0x056b, B:172:0x056f, B:173:0x0254, B:178:0x00c7, B:180:0x00cb, B:183:0x00da, B:185:0x00f5, B:187:0x00ff, B:191:0x010a), top: B:23:0x00a4, inners: #1, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x04b5 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x011a, B:32:0x012d, B:34:0x0143, B:36:0x016a, B:38:0x01b9, B:42:0x01cf, B:44:0x01e5, B:46:0x01f0, B:49:0x0203, B:52:0x0211, B:55:0x021c, B:57:0x021f, B:58:0x0240, B:60:0x0245, B:62:0x0264, B:65:0x0278, B:67:0x02a2, B:70:0x02aa, B:72:0x02b9, B:73:0x02c5, B:74:0x0396, B:76:0x03c8, B:77:0x03cb, B:79:0x03f4, B:84:0x04d2, B:85:0x04d7, B:86:0x0539, B:88:0x0547, B:89:0x0567, B:90:0x0586, B:95:0x040d, B:98:0x0418, B:101:0x0439, B:103:0x0441, B:105:0x0449, B:110:0x0465, B:113:0x0471, B:115:0x0491, B:117:0x04b5, B:119:0x04bb, B:120:0x04c3, B:122:0x04c9, B:126:0x04a1, B:128:0x045c, B:133:0x0423, B:137:0x02ca, B:139:0x02f5, B:140:0x0302, B:142:0x0309, B:144:0x030f, B:146:0x0319, B:148:0x031f, B:150:0x0325, B:152:0x032b, B:154:0x0330, B:159:0x0353, B:162:0x0358, B:163:0x036c, B:164:0x037a, B:165:0x0388, B:166:0x04ee, B:168:0x0522, B:169:0x0525, B:170:0x056b, B:172:0x056f, B:173:0x0254, B:178:0x00c7, B:180:0x00cb, B:183:0x00da, B:185:0x00f5, B:187:0x00ff, B:191:0x010a), top: B:23:0x00a4, inners: #1, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x056b A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x011a, B:32:0x012d, B:34:0x0143, B:36:0x016a, B:38:0x01b9, B:42:0x01cf, B:44:0x01e5, B:46:0x01f0, B:49:0x0203, B:52:0x0211, B:55:0x021c, B:57:0x021f, B:58:0x0240, B:60:0x0245, B:62:0x0264, B:65:0x0278, B:67:0x02a2, B:70:0x02aa, B:72:0x02b9, B:73:0x02c5, B:74:0x0396, B:76:0x03c8, B:77:0x03cb, B:79:0x03f4, B:84:0x04d2, B:85:0x04d7, B:86:0x0539, B:88:0x0547, B:89:0x0567, B:90:0x0586, B:95:0x040d, B:98:0x0418, B:101:0x0439, B:103:0x0441, B:105:0x0449, B:110:0x0465, B:113:0x0471, B:115:0x0491, B:117:0x04b5, B:119:0x04bb, B:120:0x04c3, B:122:0x04c9, B:126:0x04a1, B:128:0x045c, B:133:0x0423, B:137:0x02ca, B:139:0x02f5, B:140:0x0302, B:142:0x0309, B:144:0x030f, B:146:0x0319, B:148:0x031f, B:150:0x0325, B:152:0x032b, B:154:0x0330, B:159:0x0353, B:162:0x0358, B:163:0x036c, B:164:0x037a, B:165:0x0388, B:166:0x04ee, B:168:0x0522, B:169:0x0525, B:170:0x056b, B:172:0x056f, B:173:0x0254, B:178:0x00c7, B:180:0x00cb, B:183:0x00da, B:185:0x00f5, B:187:0x00ff, B:191:0x010a), top: B:23:0x00a4, inners: #1, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0254 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x011a, B:32:0x012d, B:34:0x0143, B:36:0x016a, B:38:0x01b9, B:42:0x01cf, B:44:0x01e5, B:46:0x01f0, B:49:0x0203, B:52:0x0211, B:55:0x021c, B:57:0x021f, B:58:0x0240, B:60:0x0245, B:62:0x0264, B:65:0x0278, B:67:0x02a2, B:70:0x02aa, B:72:0x02b9, B:73:0x02c5, B:74:0x0396, B:76:0x03c8, B:77:0x03cb, B:79:0x03f4, B:84:0x04d2, B:85:0x04d7, B:86:0x0539, B:88:0x0547, B:89:0x0567, B:90:0x0586, B:95:0x040d, B:98:0x0418, B:101:0x0439, B:103:0x0441, B:105:0x0449, B:110:0x0465, B:113:0x0471, B:115:0x0491, B:117:0x04b5, B:119:0x04bb, B:120:0x04c3, B:122:0x04c9, B:126:0x04a1, B:128:0x045c, B:133:0x0423, B:137:0x02ca, B:139:0x02f5, B:140:0x0302, B:142:0x0309, B:144:0x030f, B:146:0x0319, B:148:0x031f, B:150:0x0325, B:152:0x032b, B:154:0x0330, B:159:0x0353, B:162:0x0358, B:163:0x036c, B:164:0x037a, B:165:0x0388, B:166:0x04ee, B:168:0x0522, B:169:0x0525, B:170:0x056b, B:172:0x056f, B:173:0x0254, B:178:0x00c7, B:180:0x00cb, B:183:0x00da, B:185:0x00f5, B:187:0x00ff, B:191:0x010a), top: B:23:0x00a4, inners: #1, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01b9 A[Catch: all -> 0x00c4, SQLiteException -> 0x01ce, TRY_LEAVE, TryCatch #5 {SQLiteException -> 0x01ce, blocks: (B:36:0x016a, B:38:0x01b9), top: B:35:0x016a, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01e5 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x011a, B:32:0x012d, B:34:0x0143, B:36:0x016a, B:38:0x01b9, B:42:0x01cf, B:44:0x01e5, B:46:0x01f0, B:49:0x0203, B:52:0x0211, B:55:0x021c, B:57:0x021f, B:58:0x0240, B:60:0x0245, B:62:0x0264, B:65:0x0278, B:67:0x02a2, B:70:0x02aa, B:72:0x02b9, B:73:0x02c5, B:74:0x0396, B:76:0x03c8, B:77:0x03cb, B:79:0x03f4, B:84:0x04d2, B:85:0x04d7, B:86:0x0539, B:88:0x0547, B:89:0x0567, B:90:0x0586, B:95:0x040d, B:98:0x0418, B:101:0x0439, B:103:0x0441, B:105:0x0449, B:110:0x0465, B:113:0x0471, B:115:0x0491, B:117:0x04b5, B:119:0x04bb, B:120:0x04c3, B:122:0x04c9, B:126:0x04a1, B:128:0x045c, B:133:0x0423, B:137:0x02ca, B:139:0x02f5, B:140:0x0302, B:142:0x0309, B:144:0x030f, B:146:0x0319, B:148:0x031f, B:150:0x0325, B:152:0x032b, B:154:0x0330, B:159:0x0353, B:162:0x0358, B:163:0x036c, B:164:0x037a, B:165:0x0388, B:166:0x04ee, B:168:0x0522, B:169:0x0525, B:170:0x056b, B:172:0x056f, B:173:0x0254, B:178:0x00c7, B:180:0x00cb, B:183:0x00da, B:185:0x00f5, B:187:0x00ff, B:191:0x010a), top: B:23:0x00a4, inners: #1, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x021f A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x011a, B:32:0x012d, B:34:0x0143, B:36:0x016a, B:38:0x01b9, B:42:0x01cf, B:44:0x01e5, B:46:0x01f0, B:49:0x0203, B:52:0x0211, B:55:0x021c, B:57:0x021f, B:58:0x0240, B:60:0x0245, B:62:0x0264, B:65:0x0278, B:67:0x02a2, B:70:0x02aa, B:72:0x02b9, B:73:0x02c5, B:74:0x0396, B:76:0x03c8, B:77:0x03cb, B:79:0x03f4, B:84:0x04d2, B:85:0x04d7, B:86:0x0539, B:88:0x0547, B:89:0x0567, B:90:0x0586, B:95:0x040d, B:98:0x0418, B:101:0x0439, B:103:0x0441, B:105:0x0449, B:110:0x0465, B:113:0x0471, B:115:0x0491, B:117:0x04b5, B:119:0x04bb, B:120:0x04c3, B:122:0x04c9, B:126:0x04a1, B:128:0x045c, B:133:0x0423, B:137:0x02ca, B:139:0x02f5, B:140:0x0302, B:142:0x0309, B:144:0x030f, B:146:0x0319, B:148:0x031f, B:150:0x0325, B:152:0x032b, B:154:0x0330, B:159:0x0353, B:162:0x0358, B:163:0x036c, B:164:0x037a, B:165:0x0388, B:166:0x04ee, B:168:0x0522, B:169:0x0525, B:170:0x056b, B:172:0x056f, B:173:0x0254, B:178:0x00c7, B:180:0x00cb, B:183:0x00da, B:185:0x00f5, B:187:0x00ff, B:191:0x010a), top: B:23:0x00a4, inners: #1, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0245 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x011a, B:32:0x012d, B:34:0x0143, B:36:0x016a, B:38:0x01b9, B:42:0x01cf, B:44:0x01e5, B:46:0x01f0, B:49:0x0203, B:52:0x0211, B:55:0x021c, B:57:0x021f, B:58:0x0240, B:60:0x0245, B:62:0x0264, B:65:0x0278, B:67:0x02a2, B:70:0x02aa, B:72:0x02b9, B:73:0x02c5, B:74:0x0396, B:76:0x03c8, B:77:0x03cb, B:79:0x03f4, B:84:0x04d2, B:85:0x04d7, B:86:0x0539, B:88:0x0547, B:89:0x0567, B:90:0x0586, B:95:0x040d, B:98:0x0418, B:101:0x0439, B:103:0x0441, B:105:0x0449, B:110:0x0465, B:113:0x0471, B:115:0x0491, B:117:0x04b5, B:119:0x04bb, B:120:0x04c3, B:122:0x04c9, B:126:0x04a1, B:128:0x045c, B:133:0x0423, B:137:0x02ca, B:139:0x02f5, B:140:0x0302, B:142:0x0309, B:144:0x030f, B:146:0x0319, B:148:0x031f, B:150:0x0325, B:152:0x032b, B:154:0x0330, B:159:0x0353, B:162:0x0358, B:163:0x036c, B:164:0x037a, B:165:0x0388, B:166:0x04ee, B:168:0x0522, B:169:0x0525, B:170:0x056b, B:172:0x056f, B:173:0x0254, B:178:0x00c7, B:180:0x00cb, B:183:0x00da, B:185:0x00f5, B:187:0x00ff, B:191:0x010a), top: B:23:0x00a4, inners: #1, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0264 A[Catch: all -> 0x00c4, TRY_LEAVE, TryCatch #0 {all -> 0x00c4, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x011a, B:32:0x012d, B:34:0x0143, B:36:0x016a, B:38:0x01b9, B:42:0x01cf, B:44:0x01e5, B:46:0x01f0, B:49:0x0203, B:52:0x0211, B:55:0x021c, B:57:0x021f, B:58:0x0240, B:60:0x0245, B:62:0x0264, B:65:0x0278, B:67:0x02a2, B:70:0x02aa, B:72:0x02b9, B:73:0x02c5, B:74:0x0396, B:76:0x03c8, B:77:0x03cb, B:79:0x03f4, B:84:0x04d2, B:85:0x04d7, B:86:0x0539, B:88:0x0547, B:89:0x0567, B:90:0x0586, B:95:0x040d, B:98:0x0418, B:101:0x0439, B:103:0x0441, B:105:0x0449, B:110:0x0465, B:113:0x0471, B:115:0x0491, B:117:0x04b5, B:119:0x04bb, B:120:0x04c3, B:122:0x04c9, B:126:0x04a1, B:128:0x045c, B:133:0x0423, B:137:0x02ca, B:139:0x02f5, B:140:0x0302, B:142:0x0309, B:144:0x030f, B:146:0x0319, B:148:0x031f, B:150:0x0325, B:152:0x032b, B:154:0x0330, B:159:0x0353, B:162:0x0358, B:163:0x036c, B:164:0x037a, B:165:0x0388, B:166:0x04ee, B:168:0x0522, B:169:0x0525, B:170:0x056b, B:172:0x056f, B:173:0x0254, B:178:0x00c7, B:180:0x00cb, B:183:0x00da, B:185:0x00f5, B:187:0x00ff, B:191:0x010a), top: B:23:0x00a4, inners: #1, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03c8 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x011a, B:32:0x012d, B:34:0x0143, B:36:0x016a, B:38:0x01b9, B:42:0x01cf, B:44:0x01e5, B:46:0x01f0, B:49:0x0203, B:52:0x0211, B:55:0x021c, B:57:0x021f, B:58:0x0240, B:60:0x0245, B:62:0x0264, B:65:0x0278, B:67:0x02a2, B:70:0x02aa, B:72:0x02b9, B:73:0x02c5, B:74:0x0396, B:76:0x03c8, B:77:0x03cb, B:79:0x03f4, B:84:0x04d2, B:85:0x04d7, B:86:0x0539, B:88:0x0547, B:89:0x0567, B:90:0x0586, B:95:0x040d, B:98:0x0418, B:101:0x0439, B:103:0x0441, B:105:0x0449, B:110:0x0465, B:113:0x0471, B:115:0x0491, B:117:0x04b5, B:119:0x04bb, B:120:0x04c3, B:122:0x04c9, B:126:0x04a1, B:128:0x045c, B:133:0x0423, B:137:0x02ca, B:139:0x02f5, B:140:0x0302, B:142:0x0309, B:144:0x030f, B:146:0x0319, B:148:0x031f, B:150:0x0325, B:152:0x032b, B:154:0x0330, B:159:0x0353, B:162:0x0358, B:163:0x036c, B:164:0x037a, B:165:0x0388, B:166:0x04ee, B:168:0x0522, B:169:0x0525, B:170:0x056b, B:172:0x056f, B:173:0x0254, B:178:0x00c7, B:180:0x00cb, B:183:0x00da, B:185:0x00f5, B:187:0x00ff, B:191:0x010a), top: B:23:0x00a4, inners: #1, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03f4 A[Catch: all -> 0x00c4, TRY_LEAVE, TryCatch #0 {all -> 0x00c4, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x011a, B:32:0x012d, B:34:0x0143, B:36:0x016a, B:38:0x01b9, B:42:0x01cf, B:44:0x01e5, B:46:0x01f0, B:49:0x0203, B:52:0x0211, B:55:0x021c, B:57:0x021f, B:58:0x0240, B:60:0x0245, B:62:0x0264, B:65:0x0278, B:67:0x02a2, B:70:0x02aa, B:72:0x02b9, B:73:0x02c5, B:74:0x0396, B:76:0x03c8, B:77:0x03cb, B:79:0x03f4, B:84:0x04d2, B:85:0x04d7, B:86:0x0539, B:88:0x0547, B:89:0x0567, B:90:0x0586, B:95:0x040d, B:98:0x0418, B:101:0x0439, B:103:0x0441, B:105:0x0449, B:110:0x0465, B:113:0x0471, B:115:0x0491, B:117:0x04b5, B:119:0x04bb, B:120:0x04c3, B:122:0x04c9, B:126:0x04a1, B:128:0x045c, B:133:0x0423, B:137:0x02ca, B:139:0x02f5, B:140:0x0302, B:142:0x0309, B:144:0x030f, B:146:0x0319, B:148:0x031f, B:150:0x0325, B:152:0x032b, B:154:0x0330, B:159:0x0353, B:162:0x0358, B:163:0x036c, B:164:0x037a, B:165:0x0388, B:166:0x04ee, B:168:0x0522, B:169:0x0525, B:170:0x056b, B:172:0x056f, B:173:0x0254, B:178:0x00c7, B:180:0x00cb, B:183:0x00da, B:185:0x00f5, B:187:0x00ff, B:191:0x010a), top: B:23:0x00a4, inners: #1, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x04d2 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x011a, B:32:0x012d, B:34:0x0143, B:36:0x016a, B:38:0x01b9, B:42:0x01cf, B:44:0x01e5, B:46:0x01f0, B:49:0x0203, B:52:0x0211, B:55:0x021c, B:57:0x021f, B:58:0x0240, B:60:0x0245, B:62:0x0264, B:65:0x0278, B:67:0x02a2, B:70:0x02aa, B:72:0x02b9, B:73:0x02c5, B:74:0x0396, B:76:0x03c8, B:77:0x03cb, B:79:0x03f4, B:84:0x04d2, B:85:0x04d7, B:86:0x0539, B:88:0x0547, B:89:0x0567, B:90:0x0586, B:95:0x040d, B:98:0x0418, B:101:0x0439, B:103:0x0441, B:105:0x0449, B:110:0x0465, B:113:0x0471, B:115:0x0491, B:117:0x04b5, B:119:0x04bb, B:120:0x04c3, B:122:0x04c9, B:126:0x04a1, B:128:0x045c, B:133:0x0423, B:137:0x02ca, B:139:0x02f5, B:140:0x0302, B:142:0x0309, B:144:0x030f, B:146:0x0319, B:148:0x031f, B:150:0x0325, B:152:0x032b, B:154:0x0330, B:159:0x0353, B:162:0x0358, B:163:0x036c, B:164:0x037a, B:165:0x0388, B:166:0x04ee, B:168:0x0522, B:169:0x0525, B:170:0x056b, B:172:0x056f, B:173:0x0254, B:178:0x00c7, B:180:0x00cb, B:183:0x00da, B:185:0x00f5, B:187:0x00ff, B:191:0x010a), top: B:23:0x00a4, inners: #1, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0547 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x011a, B:32:0x012d, B:34:0x0143, B:36:0x016a, B:38:0x01b9, B:42:0x01cf, B:44:0x01e5, B:46:0x01f0, B:49:0x0203, B:52:0x0211, B:55:0x021c, B:57:0x021f, B:58:0x0240, B:60:0x0245, B:62:0x0264, B:65:0x0278, B:67:0x02a2, B:70:0x02aa, B:72:0x02b9, B:73:0x02c5, B:74:0x0396, B:76:0x03c8, B:77:0x03cb, B:79:0x03f4, B:84:0x04d2, B:85:0x04d7, B:86:0x0539, B:88:0x0547, B:89:0x0567, B:90:0x0586, B:95:0x040d, B:98:0x0418, B:101:0x0439, B:103:0x0441, B:105:0x0449, B:110:0x0465, B:113:0x0471, B:115:0x0491, B:117:0x04b5, B:119:0x04bb, B:120:0x04c3, B:122:0x04c9, B:126:0x04a1, B:128:0x045c, B:133:0x0423, B:137:0x02ca, B:139:0x02f5, B:140:0x0302, B:142:0x0309, B:144:0x030f, B:146:0x0319, B:148:0x031f, B:150:0x0325, B:152:0x032b, B:154:0x0330, B:159:0x0353, B:162:0x0358, B:163:0x036c, B:164:0x037a, B:165:0x0388, B:166:0x04ee, B:168:0x0522, B:169:0x0525, B:170:0x056b, B:172:0x056f, B:173:0x0254, B:178:0x00c7, B:180:0x00cb, B:183:0x00da, B:185:0x00f5, B:187:0x00ff, B:191:0x010a), top: B:23:0x00a4, inners: #1, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x040d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzP(zzp zzpVar) {
        zzkn zzk;
        String str;
        String str2;
        zzg zzs;
        String str3;
        zzao zzf;
        boolean z10;
        zzas zzasVar;
        String str4;
        zzek zzf2;
        String str5;
        long zzE;
        String str6;
        PackageInfo packageInfo;
        String str7;
        String str8;
        String str9;
        int i10;
        String str10;
        ApplicationInfo applicationInfo;
        long j10;
        boolean z11;
        boolean z12;
        String zzt;
        zzai zzaiVar;
        String zzc;
        int delete;
        zzav().zzg();
        zzr();
        Preconditions.checkNotNull(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        if (zzak(zzpVar)) {
            zzai zzaiVar2 = this.zze;
            zzal(zzaiVar2);
            zzg zzs2 = zzaiVar2.zzs(zzpVar.zza);
            if (zzs2 != null && TextUtils.isEmpty(zzs2.zzf()) && !TextUtils.isEmpty(zzpVar.zzb)) {
                zzs2.zzK(0L);
                zzai zzaiVar3 = this.zze;
                zzal(zzaiVar3);
                zzaiVar3.zzt(zzs2);
                zzfg zzfgVar = this.zzc;
                zzal(zzfgVar);
                zzfgVar.zze(zzpVar.zza);
            }
            if (!zzpVar.zzh) {
                zzU(zzpVar);
                return;
            }
            long j11 = zzpVar.zzm;
            if (j11 == 0) {
                j11 = zzay().currentTimeMillis();
            }
            this.zzm.zzz().zze();
            int i11 = zzpVar.zzn;
            if (i11 != 0 && i11 != 1) {
                zzau().zze().zzc("Incorrect app type, assuming installed app. appId, appType", zzem.zzl(zzpVar.zza), Integer.valueOf(i11));
                i11 = 0;
            }
            zzai zzaiVar4 = this.zze;
            zzal(zzaiVar4);
            zzaiVar4.zzb();
            try {
                zzai zzaiVar5 = this.zze;
                zzal(zzaiVar5);
                zzk = zzaiVar5.zzk(zzpVar.zza, "_npa");
            } catch (Throwable th) {
                zzai zzaiVar6 = this.zze;
                zzal(zzaiVar6);
                zzaiVar6.zzd();
                throw th;
            }
            if (zzk != null && !"auto".equals(zzk.zzb)) {
                str = "_sysu";
                str2 = "_sys";
                zzai zzaiVar7 = this.zze;
                zzal(zzaiVar7);
                zzs = zzaiVar7.zzs((String) Preconditions.checkNotNull(zzpVar.zza));
                if (zzs != null && zzq().zzB(zzpVar.zzb, zzs.zzf(), zzpVar.zzq, zzs.zzh())) {
                    zzau().zze().zzb("New GMP App Id passed in. Removing cached database data. appId", zzem.zzl(zzs.zzc()));
                    zzaiVar = this.zze;
                    zzal(zzaiVar);
                    zzc = zzs.zzc();
                    zzaiVar.zzZ();
                    zzaiVar.zzg();
                    Preconditions.checkNotEmpty(zzc);
                    try {
                        SQLiteDatabase zze = zzaiVar.zze();
                        String[] strArr = {zzc};
                        delete = zze.delete("events", "app_id=?", strArr) + zze.delete("user_attributes", "app_id=?", strArr) + zze.delete("conditional_properties", "app_id=?", strArr) + zze.delete("apps", "app_id=?", strArr) + zze.delete("raw_events", "app_id=?", strArr) + zze.delete("raw_events_metadata", "app_id=?", strArr) + zze.delete("event_filters", "app_id=?", strArr) + zze.delete("property_filters", "app_id=?", strArr) + zze.delete("audience_filter_values", "app_id=?", strArr) + zze.delete("consent_settings", "app_id=?", strArr);
                        if (delete > 0) {
                            zzaiVar.zzs.zzau().zzk().zzc("Deleted application data. app, records", zzc, Integer.valueOf(delete));
                        }
                    } catch (SQLiteException e10) {
                        zzaiVar.zzs.zzau().zzb().zzc("Error deleting application data. appId, error", zzem.zzl(zzc), e10);
                    }
                    zzs = null;
                }
                if (zzs == null) {
                    if (zzs.zzv() != -2147483648L) {
                        str3 = "_pfo";
                        if (zzs.zzv() != zzpVar.zzj) {
                            z12 = true;
                            zzt = zzs.zzt();
                            if (((zzs.zzv() == -2147483648L || zzt == null || zzt.equals(zzpVar.zzc)) ? false : true) | z12) {
                                Bundle bundle = new Bundle();
                                bundle.putString("_pv", zzt);
                                zzy(new zzas("_au", new zzaq(bundle), "auto", j11), zzpVar);
                            }
                        }
                    } else {
                        str3 = "_pfo";
                    }
                    z12 = false;
                    zzt = zzs.zzt();
                    if (((zzs.zzv() == -2147483648L || zzt == null || zzt.equals(zzpVar.zzc)) ? false : true) | z12) {
                    }
                } else {
                    str3 = "_pfo";
                }
                zzU(zzpVar);
                if (i11 != 0) {
                    zzai zzaiVar8 = this.zze;
                    zzal(zzaiVar8);
                    zzf = zzaiVar8.zzf(zzpVar.zza, "_f");
                    z10 = false;
                } else {
                    zzai zzaiVar9 = this.zze;
                    zzal(zzaiVar9);
                    zzf = zzaiVar9.zzf(zzpVar.zza, "_v");
                    z10 = true;
                }
                if (zzf == null) {
                    if (zzpVar.zzi) {
                        zzasVar = new zzas("_cd", new zzaq(new Bundle()), "auto", j11);
                        zzx(zzasVar, zzpVar);
                    }
                    zzai zzaiVar10 = this.zze;
                    zzal(zzaiVar10);
                    zzaiVar10.zzc();
                    zzai zzaiVar11 = this.zze;
                    zzal(zzaiVar11);
                    zzaiVar11.zzd();
                    return;
                }
                long j12 = ((j11 / 3600000) + 1) * 3600000;
                if (z10) {
                    zzK(new zzkl("_fvt", j11, Long.valueOf(j12), "auto"), zzpVar);
                    zzav().zzg();
                    zzr();
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("_c", 1L);
                    bundle2.putLong("_r", 1L);
                    str4 = "_et";
                    bundle2.putLong(str4, 1L);
                    if (zzpVar.zzp) {
                        bundle2.putLong("_dac", 1L);
                    }
                    zzx(new zzas("_v", new zzaq(bundle2), "auto", j11), zzpVar);
                } else {
                    zzK(new zzkl("_fot", j11, Long.valueOf(j12), "auto"), zzpVar);
                    zzav().zzg();
                    zzfe zzfeVar = (zzfe) Preconditions.checkNotNull(this.zzm.zzi());
                    String str11 = zzpVar.zza;
                    if (str11 != null && !str11.isEmpty()) {
                        zzfeVar.zza.zzav().zzg();
                        if (zzfeVar.zza()) {
                            zzfd zzfdVar = new zzfd(zzfeVar, str11);
                            zzfeVar.zza.zzav().zzg();
                            Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                            intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                            PackageManager packageManager = zzfeVar.zza.zzax().getPackageManager();
                            if (packageManager == null) {
                                zzf2 = zzfeVar.zza.zzau().zzf();
                                str5 = "Failed to obtain Package Manager to verify binding conditions for Install Referrer";
                            } else {
                                List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
                                if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                                    zzf2 = zzfeVar.zza.zzau().zzi();
                                    str5 = "Play Service for fetching Install Referrer is unavailable on device";
                                } else {
                                    ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                                    if (serviceInfo != null) {
                                        String str12 = serviceInfo.packageName;
                                        if (serviceInfo.name != null && "com.android.vending".equals(str12) && zzfeVar.zza()) {
                                            try {
                                                zzfeVar.zza.zzau().zzk().zzb("Install Referrer Service is", true != ConnectionTracker.getInstance().bindService(zzfeVar.zza.zzax(), new Intent(intent), zzfdVar, 1) ? "not available" : "available");
                                            } catch (Exception e11) {
                                                zzfeVar.zza.zzau().zzb().zzb("Exception occurred while binding to Install Referrer Service", e11.getMessage());
                                            }
                                        } else {
                                            zzf2 = zzfeVar.zza.zzau().zze();
                                            str5 = "Play Store version 8.3.73 or higher required for Install Referrer";
                                        }
                                    }
                                    zzav().zzg();
                                    zzr();
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("_c", 1L);
                                    bundle3.putLong("_r", 1L);
                                    bundle3.putLong("_uwa", 0L);
                                    String str13 = str3;
                                    bundle3.putLong(str13, 0L);
                                    String str14 = str2;
                                    bundle3.putLong(str14, 0L);
                                    String str15 = str;
                                    bundle3.putLong(str15, 0L);
                                    bundle3.putLong("_et", 1L);
                                    if (zzpVar.zzp) {
                                        bundle3.putLong("_dac", 1L);
                                    }
                                    String str16 = (String) Preconditions.checkNotNull(zzpVar.zza);
                                    zzai zzaiVar12 = this.zze;
                                    zzal(zzaiVar12);
                                    Preconditions.checkNotEmpty(str16);
                                    zzaiVar12.zzg();
                                    zzaiVar12.zzZ();
                                    zzE = zzaiVar12.zzE(str16, "first_open_count");
                                    if (this.zzm.zzax().getPackageManager() == null) {
                                        zzau().zzb().zzb("PackageManager is null, first open report might be inaccurate. appId", zzem.zzl(str16));
                                        str7 = "_et";
                                        str10 = str13;
                                    } else {
                                        try {
                                        } catch (PackageManager.NameNotFoundException e12) {
                                            e = e12;
                                        }
                                        try {
                                            packageInfo = Wrappers.packageManager(this.zzm.zzax()).getPackageInfo(str16, 0);
                                            str6 = str15;
                                        } catch (PackageManager.NameNotFoundException e13) {
                                            e = e13;
                                            str6 = str15;
                                            zzau().zzb().zzc("Package info is null, first open report might be inaccurate. appId", zzem.zzl(str16), e);
                                            packageInfo = null;
                                            if (packageInfo != null) {
                                            }
                                            str7 = "_et";
                                            str8 = str14;
                                            str9 = str6;
                                            i10 = 0;
                                            str10 = str13;
                                            applicationInfo = Wrappers.packageManager(this.zzm.zzax()).getApplicationInfo(str16, i10);
                                            if (applicationInfo != null) {
                                            }
                                            if (zzE >= 0) {
                                            }
                                            zzx(new zzas("_f", new zzaq(bundle3), "auto", j11), zzpVar);
                                            str4 = str7;
                                            if (!zzd().zzn(zzpVar.zza, zzea.zzT)) {
                                            }
                                            zzai zzaiVar102 = this.zze;
                                            zzal(zzaiVar102);
                                            zzaiVar102.zzc();
                                            zzai zzaiVar112 = this.zze;
                                            zzal(zzaiVar112);
                                            zzaiVar112.zzd();
                                            return;
                                        }
                                        if (packageInfo != null) {
                                            long j13 = packageInfo.firstInstallTime;
                                            if (j13 != 0) {
                                                if (j13 != packageInfo.lastUpdateTime) {
                                                    if (!zzd().zzn(null, zzea.zzak) || zzE == 0) {
                                                        bundle3.putLong("_uwa", 1L);
                                                    }
                                                    z11 = false;
                                                } else {
                                                    z11 = true;
                                                }
                                                str9 = str6;
                                                str8 = str14;
                                                str7 = "_et";
                                                str10 = str13;
                                                i10 = 0;
                                                zzK(new zzkl("_fi", j11, Long.valueOf(true != z11 ? 0L : 1L), "auto"), zzpVar);
                                                applicationInfo = Wrappers.packageManager(this.zzm.zzax()).getApplicationInfo(str16, i10);
                                                if (applicationInfo != null) {
                                                    if ((applicationInfo.flags & 1) != 0) {
                                                        j10 = 1;
                                                        bundle3.putLong(str8, 1L);
                                                    } else {
                                                        j10 = 1;
                                                    }
                                                    if ((applicationInfo.flags & 128) != 0) {
                                                        bundle3.putLong(str9, j10);
                                                    }
                                                }
                                            }
                                        }
                                        str7 = "_et";
                                        str8 = str14;
                                        str9 = str6;
                                        i10 = 0;
                                        str10 = str13;
                                        applicationInfo = Wrappers.packageManager(this.zzm.zzax()).getApplicationInfo(str16, i10);
                                        if (applicationInfo != null) {
                                        }
                                    }
                                    if (zzE >= 0) {
                                        bundle3.putLong(str10, zzE);
                                    }
                                    zzx(new zzas("_f", new zzaq(bundle3), "auto", j11), zzpVar);
                                    str4 = str7;
                                }
                            }
                        } else {
                            zzf2 = zzfeVar.zza.zzau().zzi();
                            str5 = "Install Referrer Reporter is not available";
                        }
                        zzf2.zza(str5);
                        zzav().zzg();
                        zzr();
                        Bundle bundle32 = new Bundle();
                        bundle32.putLong("_c", 1L);
                        bundle32.putLong("_r", 1L);
                        bundle32.putLong("_uwa", 0L);
                        String str132 = str3;
                        bundle32.putLong(str132, 0L);
                        String str142 = str2;
                        bundle32.putLong(str142, 0L);
                        String str152 = str;
                        bundle32.putLong(str152, 0L);
                        bundle32.putLong("_et", 1L);
                        if (zzpVar.zzp) {
                        }
                        String str162 = (String) Preconditions.checkNotNull(zzpVar.zza);
                        zzai zzaiVar122 = this.zze;
                        zzal(zzaiVar122);
                        Preconditions.checkNotEmpty(str162);
                        zzaiVar122.zzg();
                        zzaiVar122.zzZ();
                        zzE = zzaiVar122.zzE(str162, "first_open_count");
                        if (this.zzm.zzax().getPackageManager() == null) {
                        }
                        if (zzE >= 0) {
                        }
                        zzx(new zzas("_f", new zzaq(bundle32), "auto", j11), zzpVar);
                        str4 = str7;
                    }
                    zzf2 = zzfeVar.zza.zzau().zzf();
                    str5 = "Install Referrer Reporter was called with invalid app package name";
                    zzf2.zza(str5);
                    zzav().zzg();
                    zzr();
                    Bundle bundle322 = new Bundle();
                    bundle322.putLong("_c", 1L);
                    bundle322.putLong("_r", 1L);
                    bundle322.putLong("_uwa", 0L);
                    String str1322 = str3;
                    bundle322.putLong(str1322, 0L);
                    String str1422 = str2;
                    bundle322.putLong(str1422, 0L);
                    String str1522 = str;
                    bundle322.putLong(str1522, 0L);
                    bundle322.putLong("_et", 1L);
                    if (zzpVar.zzp) {
                    }
                    String str1622 = (String) Preconditions.checkNotNull(zzpVar.zza);
                    zzai zzaiVar1222 = this.zze;
                    zzal(zzaiVar1222);
                    Preconditions.checkNotEmpty(str1622);
                    zzaiVar1222.zzg();
                    zzaiVar1222.zzZ();
                    zzE = zzaiVar1222.zzE(str1622, "first_open_count");
                    if (this.zzm.zzax().getPackageManager() == null) {
                    }
                    if (zzE >= 0) {
                    }
                    zzx(new zzas("_f", new zzaq(bundle322), "auto", j11), zzpVar);
                    str4 = str7;
                }
                if (!zzd().zzn(zzpVar.zza, zzea.zzT)) {
                    Bundle bundle4 = new Bundle();
                    bundle4.putLong(str4, 1L);
                    bundle4.putLong("_fr", 1L);
                    zzasVar = new zzas("_e", new zzaq(bundle4), "auto", j11);
                    zzx(zzasVar, zzpVar);
                }
                zzai zzaiVar1022 = this.zze;
                zzal(zzaiVar1022);
                zzaiVar1022.zzc();
                zzai zzaiVar1122 = this.zze;
                zzal(zzaiVar1122);
                zzaiVar1122.zzd();
                return;
                zzai zzaiVar62 = this.zze;
                zzal(zzaiVar62);
                zzaiVar62.zzd();
                throw th;
            }
            Boolean bool = zzpVar.zzr;
            if (bool != null) {
                str = "_sysu";
                str2 = "_sys";
                zzkl zzklVar = new zzkl("_npa", j11, Long.valueOf(true != bool.booleanValue() ? 0L : 1L), "auto");
                if (zzk == null || !zzk.zze.equals(zzklVar.zzd)) {
                    zzK(zzklVar, zzpVar);
                }
            } else {
                str = "_sysu";
                str2 = "_sys";
                if (zzk != null) {
                    zzL(new zzkl("_npa", j11, null, "auto"), zzpVar);
                }
            }
            zzai zzaiVar72 = this.zze;
            zzal(zzaiVar72);
            zzs = zzaiVar72.zzs((String) Preconditions.checkNotNull(zzpVar.zza));
            if (zzs != null) {
                zzau().zze().zzb("New GMP App Id passed in. Removing cached database data. appId", zzem.zzl(zzs.zzc()));
                zzaiVar = this.zze;
                zzal(zzaiVar);
                zzc = zzs.zzc();
                zzaiVar.zzZ();
                zzaiVar.zzg();
                Preconditions.checkNotEmpty(zzc);
                SQLiteDatabase zze2 = zzaiVar.zze();
                String[] strArr2 = {zzc};
                delete = zze2.delete("events", "app_id=?", strArr2) + zze2.delete("user_attributes", "app_id=?", strArr2) + zze2.delete("conditional_properties", "app_id=?", strArr2) + zze2.delete("apps", "app_id=?", strArr2) + zze2.delete("raw_events", "app_id=?", strArr2) + zze2.delete("raw_events_metadata", "app_id=?", strArr2) + zze2.delete("event_filters", "app_id=?", strArr2) + zze2.delete("property_filters", "app_id=?", strArr2) + zze2.delete("audience_filter_values", "app_id=?", strArr2) + zze2.delete("consent_settings", "app_id=?", strArr2);
                if (delete > 0) {
                }
                zzs = null;
            }
            if (zzs == null) {
            }
            zzU(zzpVar);
            if (i11 != 0) {
            }
            if (zzf == null) {
            }
            zzai zzaiVar622 = this.zze;
            zzal(zzaiVar622);
            zzaiVar622.zzd();
            throw th;
        }
    }

    final void zzQ(zzaa zzaaVar) {
        zzp zzaj = zzaj((String) Preconditions.checkNotNull(zzaaVar.zza));
        if (zzaj != null) {
            zzR(zzaaVar, zzaj);
        }
    }

    final void zzR(zzaa zzaaVar, zzp zzpVar) {
        zzek zzb2;
        String str;
        Object zzl;
        String zze;
        Object zza;
        zzek zzb3;
        String str2;
        Object zzl2;
        String zze2;
        Object obj;
        zzas zzasVar;
        Preconditions.checkNotNull(zzaaVar);
        Preconditions.checkNotEmpty(zzaaVar.zza);
        Preconditions.checkNotNull(zzaaVar.zzb);
        Preconditions.checkNotNull(zzaaVar.zzc);
        Preconditions.checkNotEmpty(zzaaVar.zzc.zzb);
        zzav().zzg();
        zzr();
        if (zzak(zzpVar)) {
            if (!zzpVar.zzh) {
                zzU(zzpVar);
                return;
            }
            zzaa zzaaVar2 = new zzaa(zzaaVar);
            boolean z10 = false;
            zzaaVar2.zze = false;
            zzai zzaiVar = this.zze;
            zzal(zzaiVar);
            zzaiVar.zzb();
            try {
                zzai zzaiVar2 = this.zze;
                zzal(zzaiVar2);
                zzaa zzo = zzaiVar2.zzo((String) Preconditions.checkNotNull(zzaaVar2.zza), zzaaVar2.zzc.zzb);
                if (zzo != null && !zzo.zzb.equals(zzaaVar2.zzb)) {
                    zzau().zze().zzd("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.zzm.zzm().zze(zzaaVar2.zzc.zzb), zzaaVar2.zzb, zzo.zzb);
                }
                if (zzo != null && zzo.zze) {
                    zzaaVar2.zzb = zzo.zzb;
                    zzaaVar2.zzd = zzo.zzd;
                    zzaaVar2.zzh = zzo.zzh;
                    zzaaVar2.zzf = zzo.zzf;
                    zzaaVar2.zzi = zzo.zzi;
                    zzaaVar2.zze = true;
                    zzkl zzklVar = zzaaVar2.zzc;
                    zzaaVar2.zzc = new zzkl(zzklVar.zzb, zzo.zzc.zzc, zzklVar.zza(), zzo.zzc.zzf);
                } else if (TextUtils.isEmpty(zzaaVar2.zzf)) {
                    zzkl zzklVar2 = zzaaVar2.zzc;
                    zzaaVar2.zzc = new zzkl(zzklVar2.zzb, zzaaVar2.zzd, zzklVar2.zza(), zzaaVar2.zzc.zzf);
                    zzaaVar2.zze = true;
                    z10 = true;
                }
                if (zzaaVar2.zze) {
                    zzkl zzklVar3 = zzaaVar2.zzc;
                    zzkn zzknVar = new zzkn((String) Preconditions.checkNotNull(zzaaVar2.zza), zzaaVar2.zzb, zzklVar3.zzb, zzklVar3.zzc, Preconditions.checkNotNull(zzklVar3.zza()));
                    zzai zzaiVar3 = this.zze;
                    zzal(zzaiVar3);
                    if (zzaiVar3.zzj(zzknVar)) {
                        zzb3 = zzau().zzj();
                        str2 = "User property updated immediately";
                        zzl2 = zzaaVar2.zza;
                        zze2 = this.zzm.zzm().zze(zzknVar.zzc);
                        obj = zzknVar.zze;
                    } else {
                        zzb3 = zzau().zzb();
                        str2 = "(2)Too many active user properties, ignoring";
                        zzl2 = zzem.zzl(zzaaVar2.zza);
                        zze2 = this.zzm.zzm().zze(zzknVar.zzc);
                        obj = zzknVar.zze;
                    }
                    zzb3.zzd(str2, zzl2, zze2, obj);
                    if (z10 && (zzasVar = zzaaVar2.zzi) != null) {
                        zzz(new zzas(zzasVar, zzaaVar2.zzd), zzpVar);
                    }
                }
                zzai zzaiVar4 = this.zze;
                zzal(zzaiVar4);
                if (zzaiVar4.zzn(zzaaVar2)) {
                    zzb2 = zzau().zzj();
                    str = "Conditional property added";
                    zzl = zzaaVar2.zza;
                    zze = this.zzm.zzm().zze(zzaaVar2.zzc.zzb);
                    zza = zzaaVar2.zzc.zza();
                } else {
                    zzb2 = zzau().zzb();
                    str = "Too many conditional properties, ignoring";
                    zzl = zzem.zzl(zzaaVar2.zza);
                    zze = this.zzm.zzm().zze(zzaaVar2.zzc.zzb);
                    zza = zzaaVar2.zzc.zza();
                }
                zzb2.zzd(str, zzl, zze, zza);
                zzai zzaiVar5 = this.zze;
                zzal(zzaiVar5);
                zzaiVar5.zzc();
                zzai zzaiVar6 = this.zze;
                zzal(zzaiVar6);
                zzaiVar6.zzd();
            } catch (Throwable th) {
                zzai zzaiVar7 = this.zze;
                zzal(zzaiVar7);
                zzaiVar7.zzd();
                throw th;
            }
        }
    }

    final void zzS(zzaa zzaaVar) {
        zzp zzaj = zzaj((String) Preconditions.checkNotNull(zzaaVar.zza));
        if (zzaj != null) {
            zzT(zzaaVar, zzaj);
        }
    }

    final void zzT(zzaa zzaaVar, zzp zzpVar) {
        Preconditions.checkNotNull(zzaaVar);
        Preconditions.checkNotEmpty(zzaaVar.zza);
        Preconditions.checkNotNull(zzaaVar.zzc);
        Preconditions.checkNotEmpty(zzaaVar.zzc.zzb);
        zzav().zzg();
        zzr();
        if (zzak(zzpVar)) {
            if (!zzpVar.zzh) {
                zzU(zzpVar);
                return;
            }
            zzai zzaiVar = this.zze;
            zzal(zzaiVar);
            zzaiVar.zzb();
            try {
                zzU(zzpVar);
                String str = (String) Preconditions.checkNotNull(zzaaVar.zza);
                zzai zzaiVar2 = this.zze;
                zzal(zzaiVar2);
                zzaa zzo = zzaiVar2.zzo(str, zzaaVar.zzc.zzb);
                if (zzo != null) {
                    zzau().zzj().zzc("Removing conditional user property", zzaaVar.zza, this.zzm.zzm().zze(zzaaVar.zzc.zzb));
                    zzai zzaiVar3 = this.zze;
                    zzal(zzaiVar3);
                    zzaiVar3.zzp(str, zzaaVar.zzc.zzb);
                    if (zzo.zze) {
                        zzai zzaiVar4 = this.zze;
                        zzal(zzaiVar4);
                        zzaiVar4.zzi(str, zzaaVar.zzc.zzb);
                    }
                    zzas zzasVar = zzaaVar.zzk;
                    if (zzasVar != null) {
                        zzaq zzaqVar = zzasVar.zzb;
                        zzz((zzas) Preconditions.checkNotNull(zzq().zzV(str, ((zzas) Preconditions.checkNotNull(zzaaVar.zzk)).zza, zzaqVar != null ? zzaqVar.zzf() : null, zzo.zzb, zzaaVar.zzk.zzd, true, false)), zzpVar);
                    }
                } else {
                    zzau().zze().zzc("Conditional user property doesn't exist", zzem.zzl(zzaaVar.zza), this.zzm.zzm().zze(zzaaVar.zzc.zzb));
                }
                zzai zzaiVar5 = this.zze;
                zzal(zzaiVar5);
                zzaiVar5.zzc();
                zzai zzaiVar6 = this.zze;
                zzal(zzaiVar6);
                zzaiVar6.zzd();
            } catch (Throwable th) {
                zzai zzaiVar7 = this.zze;
                zzal(zzaiVar7);
                zzaiVar7.zzd();
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x038e, code lost:
    
        if (r6 == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0251, code lost:
    
        if (r1.zzh() != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0226, code lost:
    
        if (r1.zzh() != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x009a, code lost:
    
        if (r2.zzf() != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ff, code lost:
    
        if (r2.zzh() != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01e4, code lost:
    
        if (r1.zzf() != false) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0272  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final zzg zzU(zzp zzpVar) {
        String zzB;
        boolean z10;
        long j10;
        String str;
        long j11;
        String zzB2;
        zzav().zzg();
        zzr();
        Preconditions.checkNotNull(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        zzai zzaiVar = this.zze;
        zzal(zzaiVar);
        zzg zzs = zzaiVar.zzs(zzpVar.zza);
        zzaf zzafVar = zzaf.zza;
        zzlf.zzb();
        zzae zzd = zzd();
        zzdz<Boolean> zzdzVar = zzea.zzaw;
        zzaf zzk = zzd.zzn(null, zzdzVar) ? zzt(zzpVar.zza).zzk(zzaf.zzc(zzpVar.zzv)) : zzafVar;
        zzlf.zzb();
        String zzf = (!zzd().zzn(null, zzdzVar) || zzk.zzf()) ? this.zzk.zzf(zzpVar.zza) : "";
        zzlu.zzb();
        if (zzd().zzn(null, zzea.zzal)) {
            if (zzs == null) {
                zzs = new zzg(this.zzm, zzpVar.zza);
                zzlf.zzb();
                if (!zzd().zzn(null, zzdzVar)) {
                    zzs.zze(zzB());
                } else if (zzk.zzh()) {
                    zzs.zze(zzA(zzk));
                }
                zzs.zzm(zzf);
            } else {
                zzlf.zzb();
                if ((zzd().zzn(null, zzdzVar) && !zzk.zzf()) || zzf == null || zzf.equals(zzs.zzl())) {
                    zzlf.zzb();
                    if (zzd().zzn(null, zzdzVar)) {
                        if (TextUtils.isEmpty(zzs.zzd())) {
                        }
                    }
                } else {
                    zzs.zzm(zzf);
                    zzlf.zzb();
                    if (!zzd().zzn(null, zzdzVar)) {
                        zzB2 = zzB();
                        zzs.zze(zzB2);
                    }
                }
                zzB2 = zzA(zzk);
                zzs.zze(zzB2);
            }
            zzs.zzg(zzpVar.zzb);
            zzs.zzi(zzpVar.zzq);
            zzmg.zzb();
            if (zzd().zzn(zzs.zzc(), zzea.zzag)) {
                zzs.zzk(zzpVar.zzu);
            }
            if (!TextUtils.isEmpty(zzpVar.zzk)) {
                zzs.zzo(zzpVar.zzk);
            }
            long j12 = zzpVar.zze;
            if (j12 != 0) {
                zzs.zzA(j12);
            }
            if (!TextUtils.isEmpty(zzpVar.zzc)) {
                zzs.zzu(zzpVar.zzc);
            }
            zzs.zzw(zzpVar.zzj);
            String str2 = zzpVar.zzd;
            if (str2 != null) {
                zzs.zzy(str2);
            }
            zzs.zzC(zzpVar.zzf);
            zzs.zzG(zzpVar.zzh);
            if (!TextUtils.isEmpty(zzpVar.zzg)) {
                zzs.zzac(zzpVar.zzg);
            }
            if (!zzd().zzn(null, zzea.zzat)) {
                zzs.zzae(zzpVar.zzl);
            }
            zzs.zzag(zzpVar.zzo);
            zzs.zzai(zzpVar.zzr);
            zzs.zzE(zzpVar.zzs);
            if (zzs.zza()) {
                zzai zzaiVar2 = this.zze;
                zzal(zzaiVar2);
                zzaiVar2.zzt(zzs);
            }
            return zzs;
        }
        String str3 = (String) Preconditions.checkNotNull(zzpVar.zza);
        zzlf.zzb();
        if (zzd().zzn(null, zzdzVar)) {
            zzafVar = zzt(str3).zzk(zzaf.zzc(zzpVar.zzv));
        }
        boolean z11 = true;
        if (zzs == null) {
            zzs = new zzg(this.zzm, str3);
            zzlf.zzb();
            if (!zzd().zzn(null, zzdzVar)) {
                zzs.zze(zzB());
            } else if (zzafVar.zzh()) {
                zzs.zze(zzA(zzafVar));
            }
            zzs.zzm(zzf);
        } else {
            zzlf.zzb();
            if ((zzd().zzn(null, zzdzVar) && !zzafVar.zzf()) || zzf == null || zzf.equals(zzs.zzl())) {
                zzlf.zzb();
                boolean zzn = zzd().zzn(null, zzdzVar);
                z10 = false;
                if (zzn) {
                    if (TextUtils.isEmpty(zzs.zzd())) {
                    }
                }
                if (!TextUtils.equals(zzpVar.zzb, zzs.zzf())) {
                    zzs.zzg(zzpVar.zzb);
                    z10 = true;
                }
                if (!TextUtils.equals(zzpVar.zzq, zzs.zzh())) {
                    zzs.zzi(zzpVar.zzq);
                    z10 = true;
                }
                zzmg.zzb();
                if (zzd().zzn(zzs.zzc(), zzea.zzag) && !TextUtils.equals(zzpVar.zzu, zzs.zzj())) {
                    zzs.zzk(zzpVar.zzu);
                    z10 = true;
                }
                if (!TextUtils.isEmpty(zzpVar.zzk) && !zzpVar.zzk.equals(zzs.zzn())) {
                    zzs.zzo(zzpVar.zzk);
                    z10 = true;
                }
                j10 = zzpVar.zze;
                if (j10 != 0 && j10 != zzs.zzz()) {
                    zzs.zzA(zzpVar.zze);
                    z10 = true;
                }
                if (!TextUtils.isEmpty(zzpVar.zzc) && !zzpVar.zzc.equals(zzs.zzt())) {
                    zzs.zzu(zzpVar.zzc);
                    z10 = true;
                }
                if (zzpVar.zzj != zzs.zzv()) {
                    zzs.zzw(zzpVar.zzj);
                    z10 = true;
                }
                str = zzpVar.zzd;
                if (str != null && !str.equals(zzs.zzx())) {
                    zzs.zzy(zzpVar.zzd);
                    z10 = true;
                }
                if (zzpVar.zzf != zzs.zzB()) {
                    zzs.zzC(zzpVar.zzf);
                    z10 = true;
                }
                if (zzpVar.zzh != zzs.zzF()) {
                    zzs.zzG(zzpVar.zzh);
                    z10 = true;
                }
                if (!TextUtils.isEmpty(zzpVar.zzg) && !zzpVar.zzg.equals(zzs.zzaa())) {
                    zzs.zzac(zzpVar.zzg);
                    z10 = true;
                }
                if (!zzd().zzn(null, zzea.zzat) && zzpVar.zzl != zzs.zzad()) {
                    zzs.zzae(zzpVar.zzl);
                    z10 = true;
                }
                if (zzpVar.zzo != zzs.zzaf()) {
                    zzs.zzag(zzpVar.zzo);
                    z10 = true;
                }
                if (zzpVar.zzr == zzs.zzah()) {
                    zzs.zzai(zzpVar.zzr);
                } else {
                    z11 = z10;
                }
                j11 = zzpVar.zzs;
                if (j11 == 0 && j11 != zzs.zzD()) {
                    zzs.zzE(zzpVar.zzs);
                }
                zzai zzaiVar3 = this.zze;
                zzal(zzaiVar3);
                zzaiVar3.zzt(zzs);
                return zzs;
            }
            zzs.zzm(zzf);
            zzlf.zzb();
            if (!zzd().zzn(null, zzdzVar)) {
                zzB = zzB();
                zzs.zze(zzB);
            }
            zzB = zzA(zzafVar);
            zzs.zze(zzB);
        }
        z10 = true;
        if (!TextUtils.equals(zzpVar.zzb, zzs.zzf())) {
        }
        if (!TextUtils.equals(zzpVar.zzq, zzs.zzh())) {
        }
        zzmg.zzb();
        if (zzd().zzn(zzs.zzc(), zzea.zzag)) {
            zzs.zzk(zzpVar.zzu);
            z10 = true;
        }
        if (!TextUtils.isEmpty(zzpVar.zzk)) {
            zzs.zzo(zzpVar.zzk);
            z10 = true;
        }
        j10 = zzpVar.zze;
        if (j10 != 0) {
            zzs.zzA(zzpVar.zze);
            z10 = true;
        }
        if (!TextUtils.isEmpty(zzpVar.zzc)) {
            zzs.zzu(zzpVar.zzc);
            z10 = true;
        }
        if (zzpVar.zzj != zzs.zzv()) {
        }
        str = zzpVar.zzd;
        if (str != null) {
            zzs.zzy(zzpVar.zzd);
            z10 = true;
        }
        if (zzpVar.zzf != zzs.zzB()) {
        }
        if (zzpVar.zzh != zzs.zzF()) {
        }
        if (!TextUtils.isEmpty(zzpVar.zzg)) {
            zzs.zzac(zzpVar.zzg);
            z10 = true;
        }
        if (!zzd().zzn(null, zzea.zzat)) {
            zzs.zzae(zzpVar.zzl);
            z10 = true;
        }
        if (zzpVar.zzo != zzs.zzaf()) {
        }
        if (zzpVar.zzr == zzs.zzah()) {
        }
        j11 = zzpVar.zzs;
        if (j11 == 0) {
        }
    }

    final String zzV(zzp zzpVar) {
        try {
            return (String) zzav().zze(new zzke(this, zzpVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            zzau().zzb().zzc("Failed to get app instance id. appId", zzem.zzl(zzpVar.zza), e10);
            return null;
        }
    }

    final void zzW(boolean z10) {
        zzag();
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final zzz zzat() {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final zzem zzau() {
        return ((zzfp) Preconditions.checkNotNull(this.zzm)).zzau();
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final zzfm zzav() {
        return ((zzfp) Preconditions.checkNotNull(this.zzm)).zzav();
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final Context zzax() {
        return this.zzm.zzax();
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final Clock zzay() {
        return ((zzfp) Preconditions.checkNotNull(this.zzm)).zzay();
    }

    protected final void zzc() {
        zzav().zzg();
        zzai zzaiVar = this.zze;
        zzal(zzaiVar);
        zzaiVar.zzA();
        if (this.zzk.zzc.zza() == 0) {
            this.zzk.zzc.zzb(zzay().currentTimeMillis());
        }
        zzag();
    }

    public final zzae zzd() {
        return ((zzfp) Preconditions.checkNotNull(this.zzm)).zzc();
    }

    public final zzfg zzf() {
        zzfg zzfgVar = this.zzc;
        zzal(zzfgVar);
        return zzfgVar;
    }

    public final zzes zzh() {
        zzes zzesVar = this.zzd;
        zzal(zzesVar);
        return zzesVar;
    }

    public final zzai zzi() {
        zzai zzaiVar = this.zze;
        zzal(zzaiVar);
        return zzaiVar;
    }

    public final zzeu zzj() {
        zzeu zzeuVar = this.zzf;
        if (zzeuVar != null) {
            return zzeuVar;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    public final zzy zzk() {
        zzy zzyVar = this.zzh;
        zzal(zzyVar);
        return zzyVar;
    }

    public final zzhw zzl() {
        zzhw zzhwVar = this.zzj;
        zzal(zzhwVar);
        return zzhwVar;
    }

    public final zzkk zzm() {
        zzkk zzkkVar = this.zzi;
        zzal(zzkkVar);
        return zzkkVar;
    }

    public final zzjg zzn() {
        return this.zzk;
    }

    public final zzeh zzo() {
        return this.zzm.zzm();
    }

    public final zzkp zzq() {
        return ((zzfp) Preconditions.checkNotNull(this.zzm)).zzl();
    }

    final void zzr() {
        if (!this.zzn) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    final void zzs(String str, zzaf zzafVar) {
        zzlf.zzb();
        zzae zzd = zzd();
        zzdz<Boolean> zzdzVar = zzea.zzaw;
        if (zzd.zzn(null, zzdzVar)) {
            zzav().zzg();
            zzr();
            this.zzA.put(str, zzafVar);
            zzai zzaiVar = this.zze;
            zzal(zzaiVar);
            zzlf.zzb();
            if (zzaiVar.zzs.zzc().zzn(null, zzdzVar)) {
                Preconditions.checkNotNull(str);
                Preconditions.checkNotNull(zzafVar);
                zzaiVar.zzg();
                zzaiVar.zzZ();
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", str);
                contentValues.put("consent_state", zzafVar.zzd());
                try {
                    if (zzaiVar.zze().insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                        zzaiVar.zzs.zzau().zzb().zzb("Failed to insert/update consent setting (got -1). appId", zzem.zzl(str));
                    }
                } catch (SQLiteException e10) {
                    zzaiVar.zzs.zzau().zzb().zzc("Error storing consent setting. appId, error", zzem.zzl(str), e10);
                }
            }
        }
    }

    final zzaf zzt(String str) {
        String str2;
        zzaf zzafVar = zzaf.zza;
        zzlf.zzb();
        Cursor cursor = null;
        if (zzd().zzn(null, zzea.zzaw)) {
            zzav().zzg();
            zzr();
            zzafVar = this.zzA.get(str);
            if (zzafVar == null) {
                zzai zzaiVar = this.zze;
                zzal(zzaiVar);
                Preconditions.checkNotNull(str);
                zzaiVar.zzg();
                zzaiVar.zzZ();
                try {
                    try {
                        cursor = zzaiVar.zze().rawQuery("select consent_state from consent_settings where app_id=? limit 1;", new String[]{str});
                        if (cursor.moveToFirst()) {
                            str2 = cursor.getString(0);
                            cursor.close();
                        } else {
                            cursor.close();
                            str2 = "G1";
                        }
                        zzaf zzc = zzaf.zzc(str2);
                        zzs(str, zzc);
                        return zzc;
                    } catch (SQLiteException e10) {
                        zzaiVar.zzs.zzau().zzb().zzc("Database error", "select consent_state from consent_settings where app_id=? limit 1;", e10);
                        throw e10;
                    }
                } catch (Throwable th) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
        }
        return zzafVar;
    }

    final long zzu() {
        long currentTimeMillis = zzay().currentTimeMillis();
        zzjg zzjgVar = this.zzk;
        zzjgVar.zzZ();
        zzjgVar.zzg();
        long zza = zzjgVar.zze.zza();
        if (zza == 0) {
            zza = zzjgVar.zzs.zzl().zzf().nextInt(DateUtils.MILLIS_IN_DAY) + 1;
            zzjgVar.zze.zzb(zza);
        }
        return ((((currentTimeMillis + zza) / 1000) / 60) / 60) / 24;
    }

    final void zzv(zzas zzasVar, String str) {
        zzai zzaiVar = this.zze;
        zzal(zzaiVar);
        zzg zzs = zzaiVar.zzs(str);
        if (zzs == null || TextUtils.isEmpty(zzs.zzt())) {
            zzau().zzj().zzb("No app data available; dropping event", str);
            return;
        }
        Boolean zzai = zzai(zzs);
        if (zzai == null) {
            if (!"_ui".equals(zzasVar.zza)) {
                zzau().zze().zzb("Could not find package. appId", zzem.zzl(str));
            }
        } else if (!zzai.booleanValue()) {
            zzau().zzb().zzb("App version does not match; dropping event. appId", zzem.zzl(str));
            return;
        }
        String zzf = zzs.zzf();
        String zzt = zzs.zzt();
        long zzv = zzs.zzv();
        String zzx = zzs.zzx();
        long zzz = zzs.zzz();
        long zzB = zzs.zzB();
        boolean zzF = zzs.zzF();
        String zzn = zzs.zzn();
        long zzad = zzs.zzad();
        boolean zzaf = zzs.zzaf();
        String zzh = zzs.zzh();
        Boolean zzah = zzs.zzah();
        long zzD = zzs.zzD();
        List<String> zzaj = zzs.zzaj();
        zzmg.zzb();
        String zzj = zzd().zzn(zzs.zzc(), zzea.zzag) ? zzs.zzj() : null;
        zzlf.zzb();
        zzx(zzasVar, new zzp(str, zzf, zzt, zzv, zzx, zzz, zzB, (String) null, zzF, false, zzn, zzad, 0L, 0, zzaf, false, zzh, zzah, zzD, zzaj, zzj, zzd().zzn(null, zzea.zzaw) ? zzt(str).zzd() : ""));
    }

    final void zzx(zzas zzasVar, zzp zzpVar) {
        Preconditions.checkNotEmpty(zzpVar.zza);
        zzen zza = zzen.zza(zzasVar);
        zzkp zzq = zzq();
        Bundle bundle = zza.zzd;
        zzai zzaiVar = this.zze;
        zzal(zzaiVar);
        zzq.zzH(bundle, zzaiVar.zzK(zzpVar.zza));
        zzq().zzG(zza, zzd().zzd(zzpVar.zza));
        zzas zzb2 = zza.zzb();
        if (zzd().zzn(null, zzea.zzab) && Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(zzb2.zza) && "referrer API v2".equals(zzb2.zzb.zzd("_cis"))) {
            String zzd = zzb2.zzb.zzd("gclid");
            if (!TextUtils.isEmpty(zzd)) {
                zzK(new zzkl("_lgclid", zzb2.zzd, zzd, "auto"), zzpVar);
            }
        }
        zzy(zzb2, zzpVar);
    }

    final void zzy(zzas zzasVar, zzp zzpVar) {
        List<zzaa> zzr;
        List<zzaa> zzr2;
        List<zzaa> zzr3;
        zzek zzb2;
        String str;
        Object zzl;
        String zze;
        Object obj;
        zzas zzasVar2 = zzasVar;
        Preconditions.checkNotNull(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        zzav().zzg();
        zzr();
        String str2 = zzpVar.zza;
        long j10 = zzasVar2.zzd;
        zzal(this.zzi);
        if (zzkk.zzy(zzasVar, zzpVar)) {
            if (!zzpVar.zzh) {
                zzU(zzpVar);
                return;
            }
            List<String> list = zzpVar.zzt;
            if (list != null) {
                if (!list.contains(zzasVar2.zza)) {
                    zzau().zzj().zzd("Dropping non-safelisted event. appId, event name, origin", str2, zzasVar2.zza, zzasVar2.zzc);
                    return;
                } else {
                    Bundle zzf = zzasVar2.zzb.zzf();
                    zzf.putLong("ga_safelisted", 1L);
                    zzasVar2 = new zzas(zzasVar2.zza, new zzaq(zzf), zzasVar2.zzc, zzasVar2.zzd);
                }
            }
            zzai zzaiVar = this.zze;
            zzal(zzaiVar);
            zzaiVar.zzb();
            try {
                zzai zzaiVar2 = this.zze;
                zzal(zzaiVar2);
                Preconditions.checkNotEmpty(str2);
                zzaiVar2.zzg();
                zzaiVar2.zzZ();
                if (j10 < 0) {
                    zzaiVar2.zzs.zzau().zze().zzc("Invalid time querying timed out conditional properties", zzem.zzl(str2), Long.valueOf(j10));
                    zzr = Collections.emptyList();
                } else {
                    zzr = zzaiVar2.zzr("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j10)});
                }
                for (zzaa zzaaVar : zzr) {
                    if (zzaaVar != null) {
                        zzau().zzk().zzd("User property timed out", zzaaVar.zza, this.zzm.zzm().zze(zzaaVar.zzc.zzb), zzaaVar.zzc.zza());
                        zzas zzasVar3 = zzaaVar.zzg;
                        if (zzasVar3 != null) {
                            zzz(new zzas(zzasVar3, j10), zzpVar);
                        }
                        zzai zzaiVar3 = this.zze;
                        zzal(zzaiVar3);
                        zzaiVar3.zzp(str2, zzaaVar.zzc.zzb);
                    }
                }
                zzai zzaiVar4 = this.zze;
                zzal(zzaiVar4);
                Preconditions.checkNotEmpty(str2);
                zzaiVar4.zzg();
                zzaiVar4.zzZ();
                if (j10 < 0) {
                    zzaiVar4.zzs.zzau().zze().zzc("Invalid time querying expired conditional properties", zzem.zzl(str2), Long.valueOf(j10));
                    zzr2 = Collections.emptyList();
                } else {
                    zzr2 = zzaiVar4.zzr("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j10)});
                }
                ArrayList arrayList = new ArrayList(zzr2.size());
                for (zzaa zzaaVar2 : zzr2) {
                    if (zzaaVar2 != null) {
                        zzau().zzk().zzd("User property expired", zzaaVar2.zza, this.zzm.zzm().zze(zzaaVar2.zzc.zzb), zzaaVar2.zzc.zza());
                        zzai zzaiVar5 = this.zze;
                        zzal(zzaiVar5);
                        zzaiVar5.zzi(str2, zzaaVar2.zzc.zzb);
                        zzas zzasVar4 = zzaaVar2.zzk;
                        if (zzasVar4 != null) {
                            arrayList.add(zzasVar4);
                        }
                        zzai zzaiVar6 = this.zze;
                        zzal(zzaiVar6);
                        zzaiVar6.zzp(str2, zzaaVar2.zzc.zzb);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    zzz(new zzas((zzas) it.next(), j10), zzpVar);
                }
                zzai zzaiVar7 = this.zze;
                zzal(zzaiVar7);
                String str3 = zzasVar2.zza;
                Preconditions.checkNotEmpty(str2);
                Preconditions.checkNotEmpty(str3);
                zzaiVar7.zzg();
                zzaiVar7.zzZ();
                if (j10 < 0) {
                    zzaiVar7.zzs.zzau().zze().zzd("Invalid time querying triggered conditional properties", zzem.zzl(str2), zzaiVar7.zzs.zzm().zzc(str3), Long.valueOf(j10));
                    zzr3 = Collections.emptyList();
                } else {
                    zzr3 = zzaiVar7.zzr("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str3, String.valueOf(j10)});
                }
                ArrayList arrayList2 = new ArrayList(zzr3.size());
                for (zzaa zzaaVar3 : zzr3) {
                    if (zzaaVar3 != null) {
                        zzkl zzklVar = zzaaVar3.zzc;
                        zzkn zzknVar = new zzkn((String) Preconditions.checkNotNull(zzaaVar3.zza), zzaaVar3.zzb, zzklVar.zzb, j10, Preconditions.checkNotNull(zzklVar.zza()));
                        zzai zzaiVar8 = this.zze;
                        zzal(zzaiVar8);
                        if (zzaiVar8.zzj(zzknVar)) {
                            zzb2 = zzau().zzk();
                            str = "User property triggered";
                            zzl = zzaaVar3.zza;
                            zze = this.zzm.zzm().zze(zzknVar.zzc);
                            obj = zzknVar.zze;
                        } else {
                            zzb2 = zzau().zzb();
                            str = "Too many active user properties, ignoring";
                            zzl = zzem.zzl(zzaaVar3.zza);
                            zze = this.zzm.zzm().zze(zzknVar.zzc);
                            obj = zzknVar.zze;
                        }
                        zzb2.zzd(str, zzl, zze, obj);
                        zzas zzasVar5 = zzaaVar3.zzi;
                        if (zzasVar5 != null) {
                            arrayList2.add(zzasVar5);
                        }
                        zzaaVar3.zzc = new zzkl(zzknVar);
                        zzaaVar3.zze = true;
                        zzai zzaiVar9 = this.zze;
                        zzal(zzaiVar9);
                        zzaiVar9.zzn(zzaaVar3);
                    }
                }
                zzz(zzasVar2, zzpVar);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    zzz(new zzas((zzas) it2.next(), j10), zzpVar);
                }
                zzai zzaiVar10 = this.zze;
                zzal(zzaiVar10);
                zzaiVar10.zzc();
                zzai zzaiVar11 = this.zze;
                zzal(zzaiVar11);
                zzaiVar11.zzd();
            } catch (Throwable th) {
                zzai zzaiVar12 = this.zze;
                zzal(zzaiVar12);
                zzaiVar12.zzd();
                throw th;
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:(36:157|(4:160|(3:162|163|(3:165|166|(3:168|169|171)(1:278))(1:280))(1:285)|279|158)|286|172|(1:174)|(1:176)|177|(2:271|(2:275|(1:277)))|181|(1:183)|184|(2:186|(1:188))|189|(10:191|(1:193)(1:206)|194|195|(6:197|(1:199)|200|201|(1:203)|204)|205|200|201|(0)|204)|207|(1:270)|211|(1:213)|214|(3:217|218|215)|219|220|221|222|223|224|225|226|(2:227|(2:229|(1:231)(1:247))(3:248|249|(1:254)(1:253)))|233|234|235|(1:237)(2:242|243)|238|239|240)|224|225|226|(3:227|(0)(0)|247)|233|234|235|(0)(0)|238|239|240) */
    /* JADX WARN: Can't wrap try/catch for region: R(17:329|(1:331)(1:351)|332|333|(2:335|(8:337|338|339|(1:341)|56|(0)(0)|59|(0)(0)))|342|343|344|345|346|338|339|(0)|56|(0)(0)|59|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(33:137|(1:141)|142|(2:148|149)|150|(1:152)|153|(12:(36:157|(4:160|(3:162|163|(3:165|166|(3:168|169|171)(1:278))(1:280))(1:285)|279|158)|286|172|(1:174)|(1:176)|177|(2:271|(2:275|(1:277)))|181|(1:183)|184|(2:186|(1:188))|189|(10:191|(1:193)(1:206)|194|195|(6:197|(1:199)|200|201|(1:203)|204)|205|200|201|(0)|204)|207|(1:270)|211|(1:213)|214|(3:217|218|215)|219|220|221|222|223|224|225|226|(2:227|(2:229|(1:231)(1:247))(3:248|249|(1:254)(1:253)))|233|234|235|(1:237)(2:242|243)|238|239|240)|224|225|226|(3:227|(0)(0)|247)|233|234|235|(0)(0)|238|239|240)|287|(0)|177|(1:179)|271|(3:273|275|(0))|181|(0)|184|(0)|189|(0)|207|(1:209)|268|270|211|(0)|214|(1:215)|219|220|221|222|223) */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0a44, code lost:
    
        r17 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0afc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0b04, code lost:
    
        r2.zzs.zzau().zzb().zzc("Error storing raw event. appId", com.google.android.gms.measurement.internal.zzem.zzl(r5.zza), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0b24, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0b1a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0b40, code lost:
    
        zzau().zzb().zzc("Data loss. Failed to insert raw event metadata. appId", com.google.android.gms.measurement.internal.zzem.zzl(r16.zzG()), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0b20, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0b21, code lost:
    
        r16 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x02e0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x02e2, code lost:
    
        r11.zzs.zzau().zzb().zzc("Error pruning currencies. appId", com.google.android.gms.measurement.internal.zzem.zzl(r10), r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x056a A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x05a4 A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0675 A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0682 A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x068f A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x069d A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x06ae A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x06c3 A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x06f1 A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0747 A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x078b A[Catch: all -> 0x019d, TRY_LEAVE, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x07e8  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x07ec A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0815 A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0889 A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0896 A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x08bb A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x093f A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x095f A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0986 A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x09a5 A[Catch: all -> 0x019d, TRY_LEAVE, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0a3a A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0ae6 A[Catch: all -> 0x019d, SQLiteException -> 0x0afc, TRY_LEAVE, TryCatch #6 {SQLiteException -> 0x0afc, blocks: (B:235:0x0ad7, B:237:0x0ae6), top: B:234:0x0ad7, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0aff  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0a47 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x082d A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x083c A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x072a A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0628 A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0377 A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:341:0x031d A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x03d5 A[Catch: all -> 0x019d, TryCatch #7 {all -> 0x019d, blocks: (B:42:0x0178, B:45:0x0187, B:47:0x0191, B:50:0x01a1, B:56:0x035f, B:59:0x0397, B:61:0x03d5, B:63:0x03da, B:64:0x03f1, B:68:0x0404, B:70:0x041c, B:72:0x0423, B:73:0x043a, B:78:0x046f, B:82:0x0492, B:83:0x04a9, B:86:0x04ba, B:89:0x04d7, B:90:0x04eb, B:92:0x04f5, B:94:0x0502, B:96:0x0508, B:97:0x0511, B:99:0x051f, B:102:0x0534, B:107:0x056a, B:108:0x057f, B:110:0x05a4, B:113:0x05bc, B:116:0x060a, B:117:0x0636, B:119:0x0675, B:120:0x067a, B:122:0x0682, B:123:0x0687, B:125:0x068f, B:126:0x0694, B:128:0x069d, B:129:0x06a1, B:131:0x06ae, B:132:0x06b3, B:134:0x06c3, B:135:0x06e0, B:137:0x06f1, B:139:0x06fb, B:141:0x0703, B:142:0x0708, B:144:0x0712, B:146:0x071c, B:148:0x0724, B:149:0x0726, B:150:0x073f, B:152:0x0747, B:153:0x074a, B:155:0x0762, B:157:0x076b, B:158:0x0785, B:160:0x078b, B:163:0x079f, B:166:0x07ab, B:169:0x07b8, B:283:0x07d2, B:172:0x07e2, B:176:0x07ec, B:177:0x07ef, B:179:0x0815, B:181:0x0845, B:183:0x0889, B:184:0x088e, B:186:0x0896, B:188:0x08ab, B:189:0x08ae, B:191:0x08bb, B:193:0x08d2, B:194:0x08d6, B:195:0x08df, B:197:0x08f7, B:201:0x090d, B:203:0x093f, B:204:0x0944, B:205:0x0901, B:206:0x08da, B:207:0x0951, B:209:0x095f, B:211:0x097c, B:213:0x0986, B:214:0x0993, B:215:0x099f, B:217:0x09a5, B:220:0x09d5, B:222:0x0a1b, B:225:0x0a25, B:226:0x0a28, B:227:0x0a34, B:229:0x0a3a, B:233:0x0a89, B:235:0x0ad7, B:237:0x0ae6, B:238:0x0b55, B:243:0x0b01, B:246:0x0b04, B:249:0x0a47, B:251:0x0a73, B:265:0x0b40, B:258:0x0b28, B:259:0x0b3f, B:268:0x0965, B:270:0x096f, B:271:0x081b, B:273:0x082d, B:275:0x0831, B:277:0x083c, B:288:0x072a, B:290:0x0734, B:292:0x073c, B:293:0x0628, B:297:0x0550, B:301:0x0377, B:302:0x037e, B:304:0x0384, B:307:0x0390, B:312:0x01b6, B:315:0x01c2, B:317:0x01d9, B:322:0x01f7, B:325:0x0237, B:327:0x023d, B:329:0x024b, B:331:0x0253, B:333:0x025f, B:335:0x026a, B:337:0x0279, B:339:0x0312, B:341:0x031d, B:343:0x02ab, B:345:0x02c5, B:346:0x02f5, B:350:0x02e2, B:351:0x0259, B:353:0x0205, B:358:0x022d), top: B:41:0x0178, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0402  */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzz(zzas zzasVar, zzp zzpVar) {
        boolean z10;
        String str;
        long longValue;
        long j10;
        String str2;
        zzkn zzknVar;
        zzkn zzknVar2;
        zzai zzaiVar;
        zzaq zzaqVar;
        long j11;
        long intValue;
        long j12;
        zzao zzf;
        zzao zza;
        com.google.android.gms.internal.measurement.zzdj zzdjVar;
        long j13;
        String str3;
        long j14;
        Map<String, String> zza2;
        ArrayList arrayList;
        zzaf zzk;
        zzae zzd;
        zzdz<Boolean> zzdzVar;
        Pair<String, Boolean> zzc;
        Object obj;
        zzae zzd2;
        zzdz<Boolean> zzdzVar2;
        zzg zzs;
        List<zzkn> zzl;
        int i10;
        zzai zzaiVar2;
        com.google.android.gms.internal.measurement.zzdk zzdkVar;
        zzai zzaiVar3;
        zzap zzapVar;
        int i11;
        ContentValues contentValues;
        String sb2;
        Preconditions.checkNotNull(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        long nanoTime = System.nanoTime();
        zzav().zzg();
        zzr();
        String str4 = zzpVar.zza;
        zzal(this.zzi);
        if (!zzkk.zzy(zzasVar, zzpVar)) {
            return;
        }
        if (!zzpVar.zzh) {
            zzU(zzpVar);
            return;
        }
        zzfg zzfgVar = this.zzc;
        zzal(zzfgVar);
        if (zzfgVar.zzi(str4, zzasVar.zza)) {
            zzau().zze().zzc("Dropping blacklisted event. appId", zzem.zzl(str4), this.zzm.zzm().zzc(zzasVar.zza));
            zzfg zzfgVar2 = this.zzc;
            zzal(zzfgVar2);
            if (!zzfgVar2.zzl(str4)) {
                zzfg zzfgVar3 = this.zzc;
                zzal(zzfgVar3);
                if (!zzfgVar3.zzm(str4)) {
                    if ("_err".equals(zzasVar.zza)) {
                        return;
                    }
                    zzq().zzM(this.zzB, str4, 11, "_ev", zzasVar.zza, 0, zzd().zzn(null, zzea.zzay));
                    return;
                }
            }
            zzai zzaiVar4 = this.zze;
            zzal(zzaiVar4);
            zzg zzs2 = zzaiVar4.zzs(str4);
            if (zzs2 != null) {
                long abs = Math.abs(zzay().currentTimeMillis() - Math.max(zzs2.zzL(), zzs2.zzJ()));
                zzd();
                if (abs > zzea.zzy.zzb(null).longValue()) {
                    zzau().zzj().zza("Fetching config for blacklisted app");
                    zzE(zzs2);
                    return;
                }
                return;
            }
            return;
        }
        zzen zza3 = zzen.zza(zzasVar);
        zzq().zzG(zza3, zzd().zzd(str4));
        zzas zzb2 = zza3.zzb();
        if (Log.isLoggable(zzau().zzn(), 2)) {
            zzek zzk2 = zzau().zzk();
            zzeh zzm = this.zzm.zzm();
            if (zzm.zzb()) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("origin=");
                sb3.append(zzb2.zzc);
                sb3.append(",name=");
                sb3.append(zzm.zzc(zzb2.zza));
                sb3.append(",params=");
                zzaq zzaqVar2 = zzb2.zzb;
                sb3.append(zzaqVar2 == null ? null : !zzm.zzb() ? zzaqVar2.toString() : zzm.zzf(zzaqVar2.zzf()));
                sb2 = sb3.toString();
            } else {
                sb2 = zzb2.toString();
            }
            zzk2.zzb("Logging event", sb2);
        }
        zzai zzaiVar5 = this.zze;
        zzal(zzaiVar5);
        zzaiVar5.zzb();
        try {
            zzU(zzpVar);
            z10 = FirebaseAnalytics.Event.ECOMMERCE_PURCHASE.equals(zzb2.zza) || FirebaseAnalytics.Event.PURCHASE.equals(zzb2.zza) || FirebaseAnalytics.Event.REFUND.equals(zzb2.zza);
        } catch (Throwable th) {
            zzai zzaiVar6 = this.zze;
            zzal(zzaiVar6);
            zzaiVar6.zzd();
            throw th;
        }
        if (!"_iap".equals(zzb2.zza)) {
            if (!z10) {
                j10 = nanoTime;
                str2 = "_err";
                boolean zzh = zzkp.zzh(zzb2.zza);
                boolean equals = str2.equals(zzb2.zza);
                zzq();
                zzaqVar = zzb2.zzb;
                if (zzaqVar != null) {
                    j11 = 0;
                } else {
                    zzap zzapVar2 = new zzap(zzaqVar);
                    j11 = 0;
                    while (zzapVar2.hasNext()) {
                        if (zzaqVar.zza(zzapVar2.next()) instanceof Parcelable[]) {
                            j11 += ((Parcelable[]) r13).length;
                        }
                    }
                }
                zzai zzaiVar7 = this.zze;
                zzal(zzaiVar7);
                zzag zzv = zzaiVar7.zzv(zzu(), str4, j11 + 1, true, zzh, false, equals, false);
                long j15 = zzv.zzb;
                zzd();
                intValue = j15 - zzea.zzj.zzb(null).intValue();
                if (intValue <= 0) {
                    if (intValue % 1000 == 1) {
                        zzau().zzb().zzc("Data loss. Too many events logged. appId, count", zzem.zzl(str4), Long.valueOf(zzv.zzb));
                    }
                    zzai zzaiVar8 = this.zze;
                    zzal(zzaiVar8);
                    zzaiVar8.zzc();
                    zzai zzaiVar9 = this.zze;
                    zzal(zzaiVar9);
                    zzaiVar9.zzd();
                    return;
                }
                if (zzh) {
                    long j16 = zzv.zza;
                    zzd();
                    long intValue2 = j16 - zzea.zzl.zzb(null).intValue();
                    if (intValue2 > 0) {
                        if (intValue2 % 1000 == 1) {
                            zzau().zzb().zzc("Data loss. Too many public events logged. appId, count", zzem.zzl(str4), Long.valueOf(zzv.zza));
                        }
                        zzq().zzM(this.zzB, str4, 16, "_ev", zzb2.zza, 0, zzd().zzn(null, zzea.zzay));
                        zzai zzaiVar10 = this.zze;
                        zzal(zzaiVar10);
                        zzaiVar10.zzc();
                        zzai zzaiVar11 = this.zze;
                        zzal(zzaiVar11);
                        zzaiVar11.zzd();
                        return;
                    }
                }
                if (equals) {
                    long max = zzv.zzd - Math.max(0, Math.min(1000000, zzd().zzk(zzpVar.zza, zzea.zzk)));
                    if (max > 0) {
                        if (max == 1) {
                            zzau().zzb().zzc("Too many error events logged. appId, count", zzem.zzl(str4), Long.valueOf(zzv.zzd));
                        }
                        zzai zzaiVar12 = this.zze;
                        zzal(zzaiVar12);
                        zzaiVar12.zzc();
                        zzai zzaiVar13 = this.zze;
                        zzal(zzaiVar13);
                        zzaiVar13.zzd();
                        return;
                    }
                }
                Bundle zzf2 = zzb2.zzb.zzf();
                zzq().zzL(zzf2, "_o", zzb2.zzc);
                if (zzq().zzT(str4)) {
                    zzq().zzL(zzf2, "_dbg", 1L);
                    zzq().zzL(zzf2, "_r", 1L);
                }
                if ("_s".equals(zzb2.zza)) {
                    zzai zzaiVar14 = this.zze;
                    zzal(zzaiVar14);
                    zzkn zzk3 = zzaiVar14.zzk(zzpVar.zza, "_sno");
                    if (zzk3 != null && (zzk3.zze instanceof Long)) {
                        zzq().zzL(zzf2, "_sno", zzk3.zze);
                    }
                }
                zzai zzaiVar15 = this.zze;
                zzal(zzaiVar15);
                Preconditions.checkNotEmpty(str4);
                zzaiVar15.zzg();
                zzaiVar15.zzZ();
                try {
                    try {
                        j12 = zzaiVar15.zze().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str4, String.valueOf(Math.max(0, Math.min(1000000, zzaiVar15.zzs.zzc().zzk(str4, zzea.zzo))))});
                    } catch (SQLiteException e10) {
                        e = e10;
                        zzaiVar15.zzs.zzau().zzb().zzc("Error deleting over the limit events. appId", zzem.zzl(str4), e);
                        j12 = 0;
                        if (j12 > 0) {
                        }
                        zzfp zzfpVar = this.zzm;
                        String str5 = zzb2.zzc;
                        String str6 = zzb2.zza;
                        long j17 = zzb2.zzd;
                        zzan zzanVar = new zzan(zzfpVar, str5, str4, str6, j17, 0L, zzf2);
                        zzai zzaiVar16 = this.zze;
                        zzal(zzaiVar16);
                        zzf = zzaiVar16.zzf(str4, zzanVar.zzb);
                        if (zzf != null) {
                        }
                        zzai zzaiVar17 = this.zze;
                        zzal(zzaiVar17);
                        zzaiVar17.zzh(zza);
                        zzav().zzg();
                        zzr();
                        Preconditions.checkNotNull(zzanVar);
                        Preconditions.checkNotNull(zzpVar);
                        Preconditions.checkNotEmpty(zzanVar.zza);
                        Preconditions.checkArgument(zzanVar.zza.equals(zzpVar.zza));
                        com.google.android.gms.internal.measurement.zzdj zzaj = com.google.android.gms.internal.measurement.zzdk.zzaj();
                        zzaj.zza(1);
                        zzaj.zzA("android");
                        if (!TextUtils.isEmpty(zzpVar.zza)) {
                        }
                        if (!TextUtils.isEmpty(zzpVar.zzd)) {
                        }
                        if (!TextUtils.isEmpty(zzpVar.zzc)) {
                        }
                        j13 = zzpVar.zzj;
                        if (j13 != -2147483648L) {
                        }
                        zzaj.zzJ(zzpVar.zze);
                        if (!TextUtils.isEmpty(zzpVar.zzb)) {
                        }
                        zzlf.zzb();
                        if (zzd().zzn(null, zzea.zzaw)) {
                        }
                        zzmg.zzb();
                        if (zzd().zzn(zzpVar.zza, zzea.zzag)) {
                        }
                        zzai zzaiVar62 = this.zze;
                        zzal(zzaiVar62);
                        zzaiVar62.zzd();
                        throw th;
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                }
                if (j12 > 0) {
                    zzau().zze().zzc("Data lost. Too many events stored on disk, deleted. appId", zzem.zzl(str4), Long.valueOf(j12));
                }
                zzfp zzfpVar2 = this.zzm;
                String str52 = zzb2.zzc;
                String str62 = zzb2.zza;
                long j172 = zzb2.zzd;
                zzan zzanVar2 = new zzan(zzfpVar2, str52, str4, str62, j172, 0L, zzf2);
                zzai zzaiVar162 = this.zze;
                zzal(zzaiVar162);
                zzf = zzaiVar162.zzf(str4, zzanVar2.zzb);
                if (zzf != null) {
                    zzai zzaiVar18 = this.zze;
                    zzal(zzaiVar18);
                    if (zzaiVar18.zzI(str4) >= zzd().zze(str4) && zzh) {
                        zzau().zzb().zzd("Too many event names used, ignoring event. appId, name, supported count", zzem.zzl(str4), this.zzm.zzm().zzc(zzanVar2.zzb), Integer.valueOf(zzd().zze(str4)));
                        zzq().zzM(this.zzB, str4, 8, null, null, 0, zzd().zzn(null, zzea.zzay));
                        zzai zzaiVar19 = this.zze;
                        zzal(zzaiVar19);
                        zzaiVar19.zzd();
                        return;
                    }
                    zzdjVar = 0;
                    zza = new zzao(str4, zzanVar2.zzb, 0L, 0L, 0L, zzanVar2.zzd, 0L, null, null, null, null);
                } else {
                    zzanVar2 = zzanVar2.zza(this.zzm, zzf.zzf);
                    zza = zzf.zza(zzanVar2.zzd);
                    zzdjVar = j172;
                }
                zzai zzaiVar172 = this.zze;
                zzal(zzaiVar172);
                zzaiVar172.zzh(zza);
                zzav().zzg();
                zzr();
                Preconditions.checkNotNull(zzanVar2);
                Preconditions.checkNotNull(zzpVar);
                Preconditions.checkNotEmpty(zzanVar2.zza);
                Preconditions.checkArgument(zzanVar2.zza.equals(zzpVar.zza));
                com.google.android.gms.internal.measurement.zzdj zzaj2 = com.google.android.gms.internal.measurement.zzdk.zzaj();
                zzaj2.zza(1);
                zzaj2.zzA("android");
                if (!TextUtils.isEmpty(zzpVar.zza)) {
                    zzaj2.zzH(zzpVar.zza);
                }
                if (!TextUtils.isEmpty(zzpVar.zzd)) {
                    zzaj2.zzF(zzpVar.zzd);
                }
                if (!TextUtils.isEmpty(zzpVar.zzc)) {
                    zzaj2.zzI(zzpVar.zzc);
                }
                j13 = zzpVar.zzj;
                if (j13 != -2147483648L) {
                    zzaj2.zzab((int) j13);
                }
                zzaj2.zzJ(zzpVar.zze);
                if (!TextUtils.isEmpty(zzpVar.zzb)) {
                    zzaj2.zzW(zzpVar.zzb);
                }
                zzlf.zzb();
                if (zzd().zzn(null, zzea.zzaw)) {
                    zzaj2.zzap(zzt((String) Preconditions.checkNotNull(zzpVar.zza)).zzk(zzaf.zzc(zzpVar.zzv)).zzd());
                }
                zzmg.zzb();
                if (zzd().zzn(zzpVar.zza, zzea.zzag)) {
                    if (TextUtils.isEmpty(zzaj2.zzV()) && !TextUtils.isEmpty(zzpVar.zzq)) {
                        str3 = zzpVar.zzq;
                        zzaj2.zzai(str3);
                    }
                    j14 = zzpVar.zzf;
                    if (j14 != 0) {
                    }
                    zzaj2.zzal(zzpVar.zzs);
                    zzkk zzkkVar = this.zzi;
                    zzal(zzkkVar);
                    zza2 = zzea.zza(zzkkVar.zzf.zzm.zzax());
                    if (zza2 != null) {
                        arrayList = new ArrayList();
                        int intValue3 = zzea.zzO.zzb(null).intValue();
                        while (r8.hasNext()) {
                        }
                        if (arrayList.size() == 0) {
                        }
                        if (arrayList != null) {
                        }
                        zzk = zzt((String) Preconditions.checkNotNull(zzpVar.zza)).zzk(zzaf.zzc(zzpVar.zzv));
                        zzlf.zzb();
                        zzd = zzd();
                        zzdzVar = zzea.zzaw;
                        if (zzd.zzn(null, zzdzVar)) {
                        }
                        zzc = this.zzk.zzc(zzpVar.zza, zzk);
                        if (!TextUtils.isEmpty((CharSequence) zzc.first)) {
                        }
                        this.zzm.zzz().zzv();
                        zzaj2.zzC(Build.MODEL);
                        this.zzm.zzz().zzv();
                        zzaj2.zzB(Build.VERSION.RELEASE);
                        zzaj2.zzE((int) this.zzm.zzz().zzb());
                        zzaj2.zzD(this.zzm.zzz().zzc());
                        zzd2 = zzd();
                        zzdzVar2 = zzea.zzat;
                        if (!zzd2.zzn(null, zzdzVar2)) {
                        }
                        if (this.zzm.zzF()) {
                        }
                        zzai zzaiVar20 = this.zze;
                        zzal(zzaiVar20);
                        zzs = zzaiVar20.zzs(zzpVar.zza);
                        if (zzs == null) {
                        }
                        zzlf.zzb();
                        if (zzd().zzn(null, zzdzVar)) {
                        }
                        zzaj2.zzP((String) Preconditions.checkNotNull(zzs.zzd()));
                        if (!TextUtils.isEmpty(zzs.zzn())) {
                        }
                        zzai zzaiVar21 = this.zze;
                        zzal(zzaiVar21);
                        zzl = zzaiVar21.zzl(zzpVar.zza);
                        while (i10 < zzl.size()) {
                        }
                        zzaiVar2 = this.zze;
                        zzal(zzaiVar2);
                        zzdkVar = (com.google.android.gms.internal.measurement.zzdk) zzaj2.zzaA();
                        zzaiVar2.zzg();
                        zzaiVar2.zzZ();
                        Preconditions.checkNotNull(zzdkVar);
                        Preconditions.checkNotEmpty(zzdkVar.zzA());
                        byte[] zzbp = zzdkVar.zzbp();
                        zzkk zzkkVar2 = zzaiVar2.zzf.zzi;
                        zzal(zzkkVar2);
                        long zzr = zzkkVar2.zzr(zzbp);
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("app_id", zzdkVar.zzA());
                        contentValues2.put("metadata_fingerprint", Long.valueOf(zzr));
                        contentValues2.put("metadata", zzbp);
                        zzaiVar2.zze().insertWithOnConflict("raw_events_metadata", null, contentValues2, 4);
                        zzaiVar3 = this.zze;
                        zzal(zzaiVar3);
                        zzapVar = new zzap(zzanVar2.zzf);
                        while (true) {
                            if (!zzapVar.hasNext()) {
                            }
                        }
                        zzaiVar3.zzg();
                        zzaiVar3.zzZ();
                        Preconditions.checkNotNull(zzanVar2);
                        Preconditions.checkNotEmpty(zzanVar2.zza);
                        zzkk zzkkVar3 = zzaiVar3.zzf.zzi;
                        zzal(zzkkVar3);
                        byte[] zzbp2 = zzkkVar3.zzf(zzanVar2).zzbp();
                        contentValues = new ContentValues();
                        contentValues.put("app_id", zzanVar2.zza);
                        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, zzanVar2.zzb);
                        contentValues.put("timestamp", Long.valueOf(zzanVar2.zzd));
                        contentValues.put("metadata_fingerprint", Long.valueOf(zzr));
                        contentValues.put("data", zzbp2);
                        contentValues.put("realtime", Integer.valueOf(i11));
                        if (zzaiVar3.zze().insert("raw_events", null, contentValues) != -1) {
                        }
                        zzai zzaiVar22 = this.zze;
                        zzal(zzaiVar22);
                        zzaiVar22.zzc();
                        zzai zzaiVar23 = this.zze;
                        zzal(zzaiVar23);
                        zzaiVar23.zzd();
                        zzag();
                        zzau().zzk().zzb("Background event processing time, ms", Long.valueOf(((System.nanoTime() - j10) + 500000) / 1000000));
                        return;
                    }
                    arrayList = null;
                    if (arrayList != null) {
                    }
                    zzk = zzt((String) Preconditions.checkNotNull(zzpVar.zza)).zzk(zzaf.zzc(zzpVar.zzv));
                    zzlf.zzb();
                    zzd = zzd();
                    zzdzVar = zzea.zzaw;
                    if (zzd.zzn(null, zzdzVar)) {
                    }
                    zzc = this.zzk.zzc(zzpVar.zza, zzk);
                    if (!TextUtils.isEmpty((CharSequence) zzc.first)) {
                    }
                    this.zzm.zzz().zzv();
                    zzaj2.zzC(Build.MODEL);
                    this.zzm.zzz().zzv();
                    zzaj2.zzB(Build.VERSION.RELEASE);
                    zzaj2.zzE((int) this.zzm.zzz().zzb());
                    zzaj2.zzD(this.zzm.zzz().zzc());
                    zzd2 = zzd();
                    zzdzVar2 = zzea.zzat;
                    if (!zzd2.zzn(null, zzdzVar2)) {
                    }
                    if (this.zzm.zzF()) {
                    }
                    zzai zzaiVar202 = this.zze;
                    zzal(zzaiVar202);
                    zzs = zzaiVar202.zzs(zzpVar.zza);
                    if (zzs == null) {
                    }
                    zzlf.zzb();
                    if (zzd().zzn(null, zzdzVar)) {
                    }
                    zzaj2.zzP((String) Preconditions.checkNotNull(zzs.zzd()));
                    if (!TextUtils.isEmpty(zzs.zzn())) {
                    }
                    zzai zzaiVar212 = this.zze;
                    zzal(zzaiVar212);
                    zzl = zzaiVar212.zzl(zzpVar.zza);
                    while (i10 < zzl.size()) {
                    }
                    zzaiVar2 = this.zze;
                    zzal(zzaiVar2);
                    zzdkVar = (com.google.android.gms.internal.measurement.zzdk) zzaj2.zzaA();
                    zzaiVar2.zzg();
                    zzaiVar2.zzZ();
                    Preconditions.checkNotNull(zzdkVar);
                    Preconditions.checkNotEmpty(zzdkVar.zzA());
                    byte[] zzbp3 = zzdkVar.zzbp();
                    zzkk zzkkVar22 = zzaiVar2.zzf.zzi;
                    zzal(zzkkVar22);
                    long zzr2 = zzkkVar22.zzr(zzbp3);
                    ContentValues contentValues22 = new ContentValues();
                    contentValues22.put("app_id", zzdkVar.zzA());
                    contentValues22.put("metadata_fingerprint", Long.valueOf(zzr2));
                    contentValues22.put("metadata", zzbp3);
                    zzaiVar2.zze().insertWithOnConflict("raw_events_metadata", null, contentValues22, 4);
                    zzaiVar3 = this.zze;
                    zzal(zzaiVar3);
                    zzapVar = new zzap(zzanVar2.zzf);
                    while (true) {
                        if (!zzapVar.hasNext()) {
                        }
                    }
                    zzaiVar3.zzg();
                    zzaiVar3.zzZ();
                    Preconditions.checkNotNull(zzanVar2);
                    Preconditions.checkNotEmpty(zzanVar2.zza);
                    zzkk zzkkVar32 = zzaiVar3.zzf.zzi;
                    zzal(zzkkVar32);
                    byte[] zzbp22 = zzkkVar32.zzf(zzanVar2).zzbp();
                    contentValues = new ContentValues();
                    contentValues.put("app_id", zzanVar2.zza);
                    contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, zzanVar2.zzb);
                    contentValues.put("timestamp", Long.valueOf(zzanVar2.zzd));
                    contentValues.put("metadata_fingerprint", Long.valueOf(zzr2));
                    contentValues.put("data", zzbp22);
                    contentValues.put("realtime", Integer.valueOf(i11));
                    if (zzaiVar3.zze().insert("raw_events", null, contentValues) != -1) {
                    }
                    zzai zzaiVar222 = this.zze;
                    zzal(zzaiVar222);
                    zzaiVar222.zzc();
                    zzai zzaiVar232 = this.zze;
                    zzal(zzaiVar232);
                    zzaiVar232.zzd();
                    zzag();
                    zzau().zzk().zzb("Background event processing time, ms", Long.valueOf(((System.nanoTime() - j10) + 500000) / 1000000));
                    return;
                }
                if (TextUtils.isEmpty(zzaj2.zzV()) && !TextUtils.isEmpty(zzpVar.zzu)) {
                    zzaj2.zzao(zzpVar.zzu);
                }
                if (TextUtils.isEmpty(zzaj2.zzV()) && TextUtils.isEmpty(zzaj2.zzan()) && !TextUtils.isEmpty(zzpVar.zzq)) {
                    str3 = zzpVar.zzq;
                    zzaj2.zzai(str3);
                }
                j14 = zzpVar.zzf;
                if (j14 != 0) {
                    zzaj2.zzR(j14);
                }
                zzaj2.zzal(zzpVar.zzs);
                zzkk zzkkVar4 = this.zzi;
                zzal(zzkkVar4);
                zza2 = zzea.zza(zzkkVar4.zzf.zzm.zzax());
                try {
                    if (zza2 != null && zza2.size() != 0) {
                        arrayList = new ArrayList();
                        int intValue32 = zzea.zzO.zzb(null).intValue();
                        for (Map.Entry<String, String> entry : zza2.entrySet()) {
                            if (entry.getKey().startsWith("measurement.id.")) {
                                try {
                                    int parseInt = Integer.parseInt(entry.getValue());
                                    if (parseInt != 0) {
                                        arrayList.add(Integer.valueOf(parseInt));
                                        if (arrayList.size() >= intValue32) {
                                            zzkkVar4.zzs.zzau().zze().zzb("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                                            break;
                                        }
                                        continue;
                                    } else {
                                        continue;
                                    }
                                } catch (NumberFormatException e12) {
                                    zzkkVar4.zzs.zzau().zze().zzb("Experiment ID NumberFormatException", e12);
                                }
                            }
                        }
                        if (arrayList.size() == 0) {
                        }
                        if (arrayList != null) {
                            zzaj2.zzak(arrayList);
                        }
                        zzk = zzt((String) Preconditions.checkNotNull(zzpVar.zza)).zzk(zzaf.zzc(zzpVar.zzv));
                        zzlf.zzb();
                        zzd = zzd();
                        zzdzVar = zzea.zzaw;
                        if (zzd.zzn(null, zzdzVar) || zzk.zzf()) {
                            zzc = this.zzk.zzc(zzpVar.zza, zzk);
                            if (!TextUtils.isEmpty((CharSequence) zzc.first) && zzpVar.zzo) {
                                zzaj2.zzL((String) zzc.first);
                                obj = zzc.second;
                                if (obj != null) {
                                    zzaj2.zzN(((Boolean) obj).booleanValue());
                                }
                            }
                        }
                        this.zzm.zzz().zzv();
                        zzaj2.zzC(Build.MODEL);
                        this.zzm.zzz().zzv();
                        zzaj2.zzB(Build.VERSION.RELEASE);
                        zzaj2.zzE((int) this.zzm.zzz().zzb());
                        zzaj2.zzD(this.zzm.zzz().zzc());
                        zzd2 = zzd();
                        zzdzVar2 = zzea.zzat;
                        if (!zzd2.zzn(null, zzdzVar2)) {
                            zzaj2.zzae(zzpVar.zzl);
                        }
                        if (this.zzm.zzF()) {
                            zzlf.zzb();
                            zzd().zzn(null, zzdzVar);
                            zzaj2.zzG();
                            if (!TextUtils.isEmpty(null)) {
                                zzaj2.zzaf(null);
                            }
                        }
                        zzai zzaiVar2022 = this.zze;
                        zzal(zzaiVar2022);
                        zzs = zzaiVar2022.zzs(zzpVar.zza);
                        if (zzs == null) {
                            zzs = new zzg(this.zzm, zzpVar.zza);
                            zzlf.zzb();
                            zzs.zze(zzd().zzn(null, zzdzVar) ? zzA(zzk) : zzB());
                            zzs.zzo(zzpVar.zzk);
                            zzs.zzg(zzpVar.zzb);
                            zzlf.zzb();
                            if (zzd().zzn(null, zzdzVar)) {
                                if (zzk.zzf()) {
                                }
                                zzs.zzH(0L);
                                zzs.zzq(0L);
                                zzs.zzs(0L);
                                zzs.zzu(zzpVar.zzc);
                                zzs.zzw(zzpVar.zzj);
                                zzs.zzy(zzpVar.zzd);
                                zzs.zzA(zzpVar.zze);
                                zzs.zzC(zzpVar.zzf);
                                zzs.zzG(zzpVar.zzh);
                                if (!zzd().zzn(null, zzdzVar2)) {
                                    zzs.zzae(zzpVar.zzl);
                                }
                                zzs.zzE(zzpVar.zzs);
                                zzai zzaiVar24 = this.zze;
                                zzal(zzaiVar24);
                                zzaiVar24.zzt(zzs);
                            }
                            zzs.zzm(this.zzk.zzf(zzpVar.zza));
                            zzs.zzH(0L);
                            zzs.zzq(0L);
                            zzs.zzs(0L);
                            zzs.zzu(zzpVar.zzc);
                            zzs.zzw(zzpVar.zzj);
                            zzs.zzy(zzpVar.zzd);
                            zzs.zzA(zzpVar.zze);
                            zzs.zzC(zzpVar.zzf);
                            zzs.zzG(zzpVar.zzh);
                            if (!zzd().zzn(null, zzdzVar2)) {
                            }
                            zzs.zzE(zzpVar.zzs);
                            zzai zzaiVar242 = this.zze;
                            zzal(zzaiVar242);
                            zzaiVar242.zzt(zzs);
                        }
                        zzlf.zzb();
                        if ((zzd().zzn(null, zzdzVar) || zzk.zzh()) && !TextUtils.isEmpty(zzs.zzd())) {
                            zzaj2.zzP((String) Preconditions.checkNotNull(zzs.zzd()));
                        }
                        if (!TextUtils.isEmpty(zzs.zzn())) {
                            zzaj2.zzaa((String) Preconditions.checkNotNull(zzs.zzn()));
                        }
                        zzai zzaiVar2122 = this.zze;
                        zzal(zzaiVar2122);
                        zzl = zzaiVar2122.zzl(zzpVar.zza);
                        for (i10 = 0; i10 < zzl.size(); i10++) {
                            com.google.android.gms.internal.measurement.zzdu zzj = com.google.android.gms.internal.measurement.zzdv.zzj();
                            zzj.zzb(zzl.get(i10).zzc);
                            zzj.zza(zzl.get(i10).zzd);
                            zzkk zzkkVar5 = this.zzi;
                            zzal(zzkkVar5);
                            zzkkVar5.zzc(zzj, zzl.get(i10).zze);
                            zzaj2.zzo(zzj);
                        }
                        zzaiVar2 = this.zze;
                        zzal(zzaiVar2);
                        zzdkVar = (com.google.android.gms.internal.measurement.zzdk) zzaj2.zzaA();
                        zzaiVar2.zzg();
                        zzaiVar2.zzZ();
                        Preconditions.checkNotNull(zzdkVar);
                        Preconditions.checkNotEmpty(zzdkVar.zzA());
                        byte[] zzbp32 = zzdkVar.zzbp();
                        zzkk zzkkVar222 = zzaiVar2.zzf.zzi;
                        zzal(zzkkVar222);
                        long zzr22 = zzkkVar222.zzr(zzbp32);
                        ContentValues contentValues222 = new ContentValues();
                        contentValues222.put("app_id", zzdkVar.zzA());
                        contentValues222.put("metadata_fingerprint", Long.valueOf(zzr22));
                        contentValues222.put("metadata", zzbp32);
                        zzaiVar2.zze().insertWithOnConflict("raw_events_metadata", null, contentValues222, 4);
                        zzaiVar3 = this.zze;
                        zzal(zzaiVar3);
                        zzapVar = new zzap(zzanVar2.zzf);
                        while (true) {
                            if (!zzapVar.hasNext()) {
                                if ("_r".equals(zzapVar.next())) {
                                    break;
                                }
                            } else {
                                zzfg zzfgVar4 = this.zzc;
                                zzal(zzfgVar4);
                                boolean zzj2 = zzfgVar4.zzj(zzanVar2.zza, zzanVar2.zzb);
                                zzai zzaiVar25 = this.zze;
                                zzal(zzaiVar25);
                                zzag zzu = zzaiVar25.zzu(zzu(), zzanVar2.zza, false, false, false, false, false);
                                if (!zzj2 || zzu.zze >= zzd().zzk(zzanVar2.zza, zzea.zzn)) {
                                    i11 = 0;
                                }
                            }
                        }
                        zzaiVar3.zzg();
                        zzaiVar3.zzZ();
                        Preconditions.checkNotNull(zzanVar2);
                        Preconditions.checkNotEmpty(zzanVar2.zza);
                        zzkk zzkkVar322 = zzaiVar3.zzf.zzi;
                        zzal(zzkkVar322);
                        byte[] zzbp222 = zzkkVar322.zzf(zzanVar2).zzbp();
                        contentValues = new ContentValues();
                        contentValues.put("app_id", zzanVar2.zza);
                        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, zzanVar2.zzb);
                        contentValues.put("timestamp", Long.valueOf(zzanVar2.zzd));
                        contentValues.put("metadata_fingerprint", Long.valueOf(zzr22));
                        contentValues.put("data", zzbp222);
                        contentValues.put("realtime", Integer.valueOf(i11));
                        if (zzaiVar3.zze().insert("raw_events", null, contentValues) != -1) {
                            zzaiVar3.zzs.zzau().zzb().zzb("Failed to insert raw event (got -1). appId", zzem.zzl(zzanVar2.zza));
                        } else {
                            this.zza = 0L;
                        }
                        zzai zzaiVar2222 = this.zze;
                        zzal(zzaiVar2222);
                        zzaiVar2222.zzc();
                        zzai zzaiVar2322 = this.zze;
                        zzal(zzaiVar2322);
                        zzaiVar2322.zzd();
                        zzag();
                        zzau().zzk().zzb("Background event processing time, ms", Long.valueOf(((System.nanoTime() - j10) + 500000) / 1000000));
                        return;
                    }
                    zzaiVar2.zze().insertWithOnConflict("raw_events_metadata", null, contentValues222, 4);
                    zzaiVar3 = this.zze;
                    zzal(zzaiVar3);
                    zzapVar = new zzap(zzanVar2.zzf);
                    while (true) {
                        if (!zzapVar.hasNext()) {
                        }
                    }
                    zzaiVar3.zzg();
                    zzaiVar3.zzZ();
                    Preconditions.checkNotNull(zzanVar2);
                    Preconditions.checkNotEmpty(zzanVar2.zza);
                    zzkk zzkkVar3222 = zzaiVar3.zzf.zzi;
                    zzal(zzkkVar3222);
                    byte[] zzbp2222 = zzkkVar3222.zzf(zzanVar2).zzbp();
                    contentValues = new ContentValues();
                    contentValues.put("app_id", zzanVar2.zza);
                    contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, zzanVar2.zzb);
                    contentValues.put("timestamp", Long.valueOf(zzanVar2.zzd));
                    contentValues.put("metadata_fingerprint", Long.valueOf(zzr22));
                    contentValues.put("data", zzbp2222);
                    contentValues.put("realtime", Integer.valueOf(i11));
                    if (zzaiVar3.zze().insert("raw_events", null, contentValues) != -1) {
                    }
                    zzai zzaiVar22222 = this.zze;
                    zzal(zzaiVar22222);
                    zzaiVar22222.zzc();
                    zzai zzaiVar23222 = this.zze;
                    zzal(zzaiVar23222);
                    zzaiVar23222.zzd();
                    zzag();
                    zzau().zzk().zzb("Background event processing time, ms", Long.valueOf(((System.nanoTime() - j10) + 500000) / 1000000));
                    return;
                } catch (SQLiteException e13) {
                    e = e13;
                    SQLiteException sQLiteException = e;
                    zzaiVar2.zzs.zzau().zzb().zzc("Error storing raw event metadata. appId", zzem.zzl(zzdkVar.zzA()), sQLiteException);
                    throw sQLiteException;
                }
                arrayList = null;
                if (arrayList != null) {
                }
                zzk = zzt((String) Preconditions.checkNotNull(zzpVar.zza)).zzk(zzaf.zzc(zzpVar.zzv));
                zzlf.zzb();
                zzd = zzd();
                zzdzVar = zzea.zzaw;
                if (zzd.zzn(null, zzdzVar)) {
                }
                zzc = this.zzk.zzc(zzpVar.zza, zzk);
                if (!TextUtils.isEmpty((CharSequence) zzc.first)) {
                    zzaj2.zzL((String) zzc.first);
                    obj = zzc.second;
                    if (obj != null) {
                    }
                }
                this.zzm.zzz().zzv();
                zzaj2.zzC(Build.MODEL);
                this.zzm.zzz().zzv();
                zzaj2.zzB(Build.VERSION.RELEASE);
                zzaj2.zzE((int) this.zzm.zzz().zzb());
                zzaj2.zzD(this.zzm.zzz().zzc());
                zzd2 = zzd();
                zzdzVar2 = zzea.zzat;
                if (!zzd2.zzn(null, zzdzVar2)) {
                }
                if (this.zzm.zzF()) {
                }
                zzai zzaiVar20222 = this.zze;
                zzal(zzaiVar20222);
                zzs = zzaiVar20222.zzs(zzpVar.zza);
                if (zzs == null) {
                }
                zzlf.zzb();
                if (zzd().zzn(null, zzdzVar)) {
                }
                zzaj2.zzP((String) Preconditions.checkNotNull(zzs.zzd()));
                if (!TextUtils.isEmpty(zzs.zzn())) {
                }
                zzai zzaiVar21222 = this.zze;
                zzal(zzaiVar21222);
                zzl = zzaiVar21222.zzl(zzpVar.zza);
                while (i10 < zzl.size()) {
                }
                zzaiVar2 = this.zze;
                zzal(zzaiVar2);
                zzdkVar = (com.google.android.gms.internal.measurement.zzdk) zzaj2.zzaA();
                zzaiVar2.zzg();
                zzaiVar2.zzZ();
                Preconditions.checkNotNull(zzdkVar);
                Preconditions.checkNotEmpty(zzdkVar.zzA());
                byte[] zzbp322 = zzdkVar.zzbp();
                zzkk zzkkVar2222 = zzaiVar2.zzf.zzi;
                zzal(zzkkVar2222);
                long zzr222 = zzkkVar2222.zzr(zzbp322);
                ContentValues contentValues2222 = new ContentValues();
                contentValues2222.put("app_id", zzdkVar.zzA());
                contentValues2222.put("metadata_fingerprint", Long.valueOf(zzr222));
                contentValues2222.put("metadata", zzbp322);
                zzai zzaiVar622 = this.zze;
                zzal(zzaiVar622);
                zzaiVar622.zzd();
                throw th;
            }
            z10 = true;
        }
        String zzd3 = zzb2.zzb.zzd(FirebaseAnalytics.Param.CURRENCY);
        if (z10) {
            double doubleValue = zzb2.zzb.zzc("value").doubleValue() * 1000000.0d;
            if (doubleValue == 0.0d) {
                str = "_err";
                doubleValue = zzb2.zzb.zzb("value").longValue() * 1000000.0d;
            } else {
                str = "_err";
            }
            if (doubleValue > 9.223372036854776E18d || doubleValue < -9.223372036854776E18d) {
                zzau().zze().zzc("Data lost. Currency value is too big. appId", zzem.zzl(str4), Double.valueOf(doubleValue));
                zzai zzaiVar26 = this.zze;
                zzal(zzaiVar26);
                zzaiVar26.zzc();
                zzai zzaiVar27 = this.zze;
                zzal(zzaiVar27);
                zzaiVar27.zzd();
                return;
            }
            longValue = Math.round(doubleValue);
            if (FirebaseAnalytics.Event.REFUND.equals(zzb2.zza)) {
                longValue = -longValue;
            }
        } else {
            str = "_err";
            longValue = zzb2.zzb.zzb("value").longValue();
        }
        if (!TextUtils.isEmpty(zzd3)) {
            String upperCase = zzd3.toUpperCase(Locale.US);
            if (upperCase.matches("[A-Z]{3}")) {
                String concat = upperCase.length() != 0 ? "_ltv_".concat(upperCase) : new String("_ltv_");
                zzai zzaiVar28 = this.zze;
                zzal(zzaiVar28);
                zzkn zzk4 = zzaiVar28.zzk(str4, concat);
                if (zzk4 != null) {
                    Object obj2 = zzk4.zze;
                    if (obj2 instanceof Long) {
                        j10 = nanoTime;
                        str2 = str;
                        zzknVar = new zzkn(str4, zzb2.zzc, concat, zzay().currentTimeMillis(), Long.valueOf(((Long) obj2).longValue() + longValue));
                        zzknVar2 = zzknVar;
                        zzaiVar = this.zze;
                        zzal(zzaiVar);
                        if (!zzaiVar.zzj(zzknVar2)) {
                            zzau().zzb().zzd("Too many unique user properties are set. Ignoring user property. appId", zzem.zzl(str4), this.zzm.zzm().zze(zzknVar2.zzc), zzknVar2.zze);
                            zzq().zzM(this.zzB, str4, 9, null, null, 0, zzd().zzn(null, zzea.zzay));
                        }
                        boolean zzh2 = zzkp.zzh(zzb2.zza);
                        boolean equals2 = str2.equals(zzb2.zza);
                        zzq();
                        zzaqVar = zzb2.zzb;
                        if (zzaqVar != null) {
                        }
                        zzai zzaiVar72 = this.zze;
                        zzal(zzaiVar72);
                        zzag zzv2 = zzaiVar72.zzv(zzu(), str4, j11 + 1, true, zzh2, false, equals2, false);
                        long j152 = zzv2.zzb;
                        zzd();
                        intValue = j152 - zzea.zzj.zzb(null).intValue();
                        if (intValue <= 0) {
                        }
                    }
                }
                j10 = nanoTime;
                str2 = str;
                zzai zzaiVar29 = this.zze;
                zzal(zzaiVar29);
                int zzk5 = zzd().zzk(str4, zzea.zzD) - 1;
                Preconditions.checkNotEmpty(str4);
                zzaiVar29.zzg();
                zzaiVar29.zzZ();
                zzaiVar29.zze().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str4, str4, String.valueOf(zzk5)});
                zzknVar = new zzkn(str4, zzb2.zzc, concat, zzay().currentTimeMillis(), Long.valueOf(longValue));
                zzknVar2 = zzknVar;
                zzaiVar = this.zze;
                zzal(zzaiVar);
                if (!zzaiVar.zzj(zzknVar2)) {
                }
                boolean zzh22 = zzkp.zzh(zzb2.zza);
                boolean equals22 = str2.equals(zzb2.zza);
                zzq();
                zzaqVar = zzb2.zzb;
                if (zzaqVar != null) {
                }
                zzai zzaiVar722 = this.zze;
                zzal(zzaiVar722);
                zzag zzv22 = zzaiVar722.zzv(zzu(), str4, j11 + 1, true, zzh22, false, equals22, false);
                long j1522 = zzv22.zzb;
                zzd();
                intValue = j1522 - zzea.zzj.zzb(null).intValue();
                if (intValue <= 0) {
                }
            }
        }
        j10 = nanoTime;
        str2 = str;
        boolean zzh222 = zzkp.zzh(zzb2.zza);
        boolean equals222 = str2.equals(zzb2.zza);
        zzq();
        zzaqVar = zzb2.zzb;
        if (zzaqVar != null) {
        }
        zzai zzaiVar7222 = this.zze;
        zzal(zzaiVar7222);
        zzag zzv222 = zzaiVar7222.zzv(zzu(), str4, j11 + 1, true, zzh222, false, equals222, false);
        long j15222 = zzv222.zzb;
        zzd();
        intValue = j15222 - zzea.zzj.zzb(null).intValue();
        if (intValue <= 0) {
        }
    }
}
