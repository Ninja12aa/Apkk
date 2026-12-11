package com.google.android.gms.measurement.internal;

import android.app.BroadcastOptions;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.brentvatne.exoplayer.ReactExoplayerView;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzaeh;
import com.google.android.gms.internal.measurement.zzahh;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.common.net.HttpHeaders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import expo.modules.interfaces.permissions.PermissionsResponse;
import io.sentry.protocol.App;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: com.google.android.gms:play-services-measurement@@23.2.0 */
/* loaded from: classes3.dex */
public final class zzpg implements zzjg {
    private static volatile zzpg zzb;
    private List zzA;
    private long zzB;
    private final Map zzC;
    private final Map zzD;
    private final Map zzE;
    private zzlu zzG;
    private String zzH;
    private zzaz zzI;
    private long zzJ;
    long zza;
    private final zzht zzc;
    private final zzgz zzd;
    private zzaw zze;
    private zzhb zzf;
    private zzok zzg;
    private zzad zzh;
    private final zzpk zzi;
    private zzlp zzj;
    private zznn zzk;
    private final zzou zzl;
    private zzhk zzm;
    private final zzic zzn;
    private boolean zzp;
    private List zzq;
    private int zzs;
    private int zzt;
    private boolean zzu;
    private boolean zzv;
    private boolean zzw;
    private FileLock zzx;
    private FileChannel zzy;
    private List zzz;
    private final AtomicBoolean zzo = new AtomicBoolean(false);
    private final Deque zzr = new LinkedList();
    private final Map zzF = new HashMap();
    private final zzpo zzK = new zzpb(this);

    zzpg(zzph zzphVar, zzic zzicVar) {
        Preconditions.checkNotNull(zzphVar);
        this.zzn = zzic.zzy(zzphVar.zza, null, null, null);
        this.zzB = -1L;
        this.zzl = new zzou(this);
        zzpk zzpkVar = new zzpk(this);
        zzpkVar.zzaz();
        this.zzi = zzpkVar;
        zzgz zzgzVar = new zzgz(this);
        zzgzVar.zzaz();
        this.zzd = zzgzVar;
        zzht zzhtVar = new zzht(this);
        zzhtVar.zzaz();
        this.zzc = zzhtVar;
        this.zzC = new HashMap();
        this.zzD = new HashMap();
        this.zzE = new HashMap();
        zzaX().zzj(new zzov(this, zzphVar));
    }

    public static zzpg zza(Context context) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (zzb == null) {
            synchronized (zzpg.class) {
                if (zzb == null) {
                    zzb = new zzpg((zzph) Preconditions.checkNotNull(new zzph(context)), null);
                }
            }
        }
        return zzb;
    }

    static final void zzaB(com.google.android.gms.internal.measurement.zzhr zzhrVar, int i, String str) {
        List zza = zzhrVar.zza();
        for (int i2 = 0; i2 < zza.size(); i2++) {
            if ("_err".equals(((com.google.android.gms.internal.measurement.zzhw) zza.get(i2)).zzb())) {
                return;
            }
        }
        com.google.android.gms.internal.measurement.zzhv zzn = com.google.android.gms.internal.measurement.zzhw.zzn();
        zzn.zzb("_err");
        zzn.zzf(Long.valueOf(i).longValue());
        com.google.android.gms.internal.measurement.zzhw zzhwVar = (com.google.android.gms.internal.measurement.zzhw) zzn.zzbd();
        com.google.android.gms.internal.measurement.zzhv zzn2 = com.google.android.gms.internal.measurement.zzhw.zzn();
        zzn2.zzb("_ev");
        zzn2.zzd(str);
        com.google.android.gms.internal.measurement.zzhw zzhwVar2 = (com.google.android.gms.internal.measurement.zzhw) zzn2.zzbd();
        zzhrVar.zzf(zzhwVar);
        zzhrVar.zzf(zzhwVar2);
    }

    static final void zzaC(com.google.android.gms.internal.measurement.zzhr zzhrVar, String str) {
        List zza = zzhrVar.zza();
        for (int i = 0; i < zza.size(); i++) {
            if (str.equals(((com.google.android.gms.internal.measurement.zzhw) zza.get(i)).zzb())) {
                zzhrVar.zzj(i);
                return;
            }
        }
    }

    private final int zzaD(String str, zzan zzanVar) {
        zzjk zzjkVar;
        zzji zzB;
        zzht zzhtVar = this.zzc;
        if (zzhtVar.zzy(str) == null) {
            zzanVar.zzc(zzjk.AD_PERSONALIZATION, zzam.FAILSAFE);
            return 1;
        }
        zzh zzu = zzj().zzu(str);
        if (zzu != null && zze.zzc(zzu.zzaH()).zza() == zzji.POLICY && (zzB = zzhtVar.zzB(str, (zzjkVar = zzjk.AD_PERSONALIZATION))) != zzji.UNINITIALIZED) {
            zzanVar.zzc(zzjkVar, zzam.REMOTE_ENFORCED_DEFAULT);
            return zzB == zzji.GRANTED ? 0 : 1;
        }
        zzjk zzjkVar2 = zzjk.AD_PERSONALIZATION;
        zzanVar.zzc(zzjkVar2, zzam.REMOTE_DEFAULT);
        return zzhtVar.zzw(str, zzjkVar2) ? 0 : 1;
    }

    private final Map zzaE(com.google.android.gms.internal.measurement.zzhs zzhsVar) {
        HashMap hashMap = new HashMap();
        zzp();
        for (Map.Entry entry : zzpk.zzL(zzhsVar, "gad_").entrySet()) {
            hashMap.put((String) entry.getKey(), String.valueOf(entry.getValue()));
        }
        return hashMap;
    }

    private final zzaz zzaF() {
        if (this.zzI == null) {
            this.zzI = new zzoy(this, this.zzn);
        }
        return this.zzI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzaG, reason: merged with bridge method [inline-methods] */
    public final void zzaw() {
        zzaX().zzg();
        if (this.zzr.isEmpty() || zzaF().zzc()) {
            return;
        }
        long max = Math.max(0L, ((Integer) zzfy.zzaA.zzb(null)).intValue() - (zzba().elapsedRealtime() - this.zzJ));
        zzaW().zzk().zzb("Scheduling notify next app runnable, delay in ms", Long.valueOf(max));
        zzaF().zzb(max);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    private final boolean zzaH(java.lang.String r44, long r45) {
        /*
            Method dump skipped, instructions count: 3652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzpg.zzaH(java.lang.String, long):boolean");
    }

    private final void zzaI(com.google.android.gms.internal.measurement.zzic zzicVar, long j, boolean z) {
        Object obj;
        String str = true != z ? "_lte" : "_se";
        zzpn zzm = zzj().zzm(zzicVar.zzK(), str);
        zzpn zzpnVar = (zzm == null || (obj = zzm.zze) == null) ? new zzpn(zzicVar.zzK(), "auto", str, zzba().currentTimeMillis(), Long.valueOf(j)) : new zzpn(zzicVar.zzK(), "auto", str, zzba().currentTimeMillis(), Long.valueOf(((Long) obj).longValue() + j));
        com.google.android.gms.internal.measurement.zzit zzm2 = com.google.android.gms.internal.measurement.zziu.zzm();
        zzm2.zzb(str);
        zzm2.zza(zzba().currentTimeMillis());
        Object obj2 = zzpnVar.zze;
        zzm2.zze(((Long) obj2).longValue());
        com.google.android.gms.internal.measurement.zziu zziuVar = (com.google.android.gms.internal.measurement.zziu) zzm2.zzbd();
        int zzx = zzpk.zzx(zzicVar, str);
        if (zzx >= 0) {
            zzicVar.zzn(zzx, zziuVar);
        } else {
            zzicVar.zzo(zziuVar);
        }
        if (j > 0) {
            zzj().zzl(zzpnVar);
            zzaW().zzk().zzc("Updated engagement user property. scope, value", true != z ? "lifetime" : "session-scoped", obj2);
        }
    }

    private final boolean zzaJ(com.google.android.gms.internal.measurement.zzhr zzhrVar, com.google.android.gms.internal.measurement.zzhr zzhrVar2) {
        Preconditions.checkArgument("_e".equals(zzhrVar.zzk()));
        zzp();
        com.google.android.gms.internal.measurement.zzhw zzI = zzpk.zzI((com.google.android.gms.internal.measurement.zzhs) zzhrVar.zzbd(), "_sc");
        String zzd = zzI == null ? null : zzI.zzd();
        zzp();
        com.google.android.gms.internal.measurement.zzhw zzI2 = zzpk.zzI((com.google.android.gms.internal.measurement.zzhs) zzhrVar2.zzbd(), "_pc");
        String zzd2 = zzI2 != null ? zzI2.zzd() : null;
        if (zzd2 == null || !zzd2.equals(zzd)) {
            return false;
        }
        Preconditions.checkArgument("_e".equals(zzhrVar.zzk()));
        zzp();
        com.google.android.gms.internal.measurement.zzhw zzI3 = zzpk.zzI((com.google.android.gms.internal.measurement.zzhs) zzhrVar.zzbd(), "_et");
        if (zzI3 == null || !zzI3.zze() || zzI3.zzf() <= 0) {
            return true;
        }
        long zzf = zzI3.zzf();
        zzp();
        com.google.android.gms.internal.measurement.zzhw zzI4 = zzpk.zzI((com.google.android.gms.internal.measurement.zzhs) zzhrVar2.zzbd(), "_et");
        if (zzI4 != null && zzI4.zzf() > 0) {
            zzf += zzI4.zzf();
        }
        zzp();
        zzpk.zzF(zzhrVar2, "_et", Long.valueOf(zzf));
        zzp();
        zzpk.zzF(zzhrVar, "_fr", 1L);
        return true;
    }

    private final void zzaK(com.google.android.gms.internal.measurement.zzhr zzhrVar, String str, String str2) {
        ArrayList arrayList = new ArrayList(zzhrVar.zza());
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (str.equals(((com.google.android.gms.internal.measurement.zzhw) arrayList.get(i)).zzb())) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        double zzk = zzhrVar.zzc(i).zzk() * 1000000.0d;
        if (zzk == ReactExoplayerView.DEFAULT_MIN_BUFFER_MEMORY_RESERVE) {
            zzk = zzhrVar.zzc(i).zzf() * 1000000.0d;
        }
        if (zzk > 9.223372036854776E18d || zzk < -9.223372036854776E18d) {
            zzaW().zze().zzc("Data lost. Purchase " + str + " is too big. appId", zzgu.zzl(str2), Double.valueOf(zzk));
            return;
        }
        zzhrVar.zzj(i);
        com.google.android.gms.internal.measurement.zzhv zzn = com.google.android.gms.internal.measurement.zzhw.zzn();
        zzn.zzb(str);
        zzn.zzf(Math.round(zzk));
        zzhrVar.zzf((com.google.android.gms.internal.measurement.zzhw) zzn.zzbd());
    }

    private final boolean zzaL() {
        zzaX().zzg();
        zzu();
        return zzj().zzP() || !TextUtils.isEmpty(zzj().zzF());
    }

    private final void zzaM() {
        long max;
        long j;
        zzaX().zzg();
        zzu();
        if (this.zza > 0) {
            long abs = 3600000 - Math.abs(zzba().elapsedRealtime() - this.zza);
            if (abs > 0) {
                zzaW().zzk().zzb("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(abs));
                zzk().zzb();
                zzl().zzf();
                return;
            }
            this.zza = 0L;
        }
        if (!this.zzn.zzH() || !zzaL()) {
            zzaW().zzk().zza("Nothing to upload or uploading impossible");
            zzk().zzb();
            zzl().zzf();
            return;
        }
        long currentTimeMillis = zzba().currentTimeMillis();
        zzd();
        long max2 = Math.max(0L, ((Long) zzfy.zzO.zzb(null)).longValue());
        boolean z = true;
        if (!zzj().zzR() && !zzj().zzG()) {
            z = false;
        }
        if (z) {
            String zzA = zzd().zzA();
            if (TextUtils.isEmpty(zzA) || ".none.".equals(zzA)) {
                zzd();
                max = Math.max(0L, ((Long) zzfy.zzI.zzb(null)).longValue());
            } else {
                zzd();
                max = Math.max(0L, ((Long) zzfy.zzJ.zzb(null)).longValue());
            }
        } else {
            zzd();
            max = Math.max(0L, ((Long) zzfy.zzH.zzb(null)).longValue());
        }
        long zza = this.zzk.zzd.zza();
        long zza2 = this.zzk.zze.zza();
        long j2 = 0;
        boolean z2 = z;
        long max3 = Math.max(zzj().zzM(), zzj().zzO());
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
            if (!zzp().zzs(max4, max)) {
                j = max4 + max;
            }
            if (abs4 != 0 && abs4 >= abs2) {
                int i = 0;
                while (true) {
                    zzd();
                    if (i >= Math.min(20, Math.max(0, ((Integer) zzfy.zzQ.zzb(null)).intValue()))) {
                        j = 0;
                        break;
                    }
                    zzd();
                    j += Math.max(j2, ((Long) zzfy.zzP.zzb(null)).longValue()) * (1 << i);
                    if (j > abs4) {
                        break;
                    }
                    i++;
                    j2 = 0;
                }
            }
            j2 = 0;
        }
        if (j == j2) {
            zzaW().zzk().zza("Next upload time is 0");
            zzk().zzb();
            zzl().zzf();
            return;
        }
        if (!zzi().zzb()) {
            zzaW().zzk().zza("No network");
            zzk().zza();
            zzl().zzf();
            return;
        }
        long zza3 = this.zzk.zzc.zza();
        zzd();
        long max5 = Math.max(0L, ((Long) zzfy.zzF.zzb(null)).longValue());
        if (!zzp().zzs(zza3, max5)) {
            j = Math.max(j, zza3 + max5);
        }
        zzk().zzb();
        long currentTimeMillis2 = j - zzba().currentTimeMillis();
        if (currentTimeMillis2 <= 0) {
            zzd();
            currentTimeMillis2 = Math.max(0L, ((Long) zzfy.zzK.zzb(null)).longValue());
            this.zzk.zzd.zzb(zzba().currentTimeMillis());
        }
        zzaW().zzk().zzb("Upload scheduled in approximately ms", Long.valueOf(currentTimeMillis2));
        zzl().zzd(currentTimeMillis2);
    }

    private final void zzaN() {
        zzaX().zzg();
        if (this.zzu || this.zzv || this.zzw) {
            zzaW().zzk().zzd("Not stopping services. fetch, network, upload", Boolean.valueOf(this.zzu), Boolean.valueOf(this.zzv), Boolean.valueOf(this.zzw));
            return;
        }
        zzaW().zzk().zza("Stopping uploading service(s)");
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

    private final Boolean zzaO(zzh zzhVar) {
        try {
            if (zzhVar.zzt() != -2147483648L) {
                if (zzhVar.zzt() == Wrappers.packageManager(this.zzn.zzaZ()).getPackageInfo(zzhVar.zzc(), 0).versionCode) {
                    return true;
                }
            } else {
                String str = Wrappers.packageManager(this.zzn.zzaZ()).getPackageInfo(zzhVar.zzc(), 0).versionName;
                String zzr = zzhVar.zzr();
                if (zzr != null && zzr.equals(str)) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final zzr zzaP(String str) {
        zzh zzu = zzj().zzu(str);
        if (zzu == null || TextUtils.isEmpty(zzu.zzr())) {
            zzaW().zzj().zzb("No app data available; dropping", str);
            return null;
        }
        Boolean zzaO = zzaO(zzu);
        if (zzaO == null || zzaO.booleanValue()) {
            return new zzr(str, zzu.zzf(), zzu.zzr(), zzu.zzt(), zzu.zzv(), zzu.zzx(), zzu.zzz(), (String) null, zzu.zzD(), false, zzu.zzl(), 0L, 0, zzu.zzac(), false, zzu.zzae(), zzu.zzB(), zzu.zzag(), zzB(str).zzl(), "", (String) null, zzu.zzai(), zzu.zzak(), zzB(str).zzb(), zzx(str).zze(), zzu.zzao(), zzu.zzaw(), zzu.zzay(), zzu.zzaH(), 0L, zzu.zzaL(), 0L);
        }
        zzaW().zzb().zzb("App version does not match; dropping. appId", zzgu.zzl(str));
        return null;
    }

    private final boolean zzaQ(String str, String str2) {
        zzbd zzf = zzj().zzf(str, str2);
        return zzf == null || zzf.zzc < 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzaR(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT < 34) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
        }
    }

    private static final boolean zzaS(zzr zzrVar) {
        return !TextUtils.isEmpty(zzrVar.zzb);
    }

    private static final zzos zzaT(zzos zzosVar) {
        if (zzosVar == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (zzosVar.zzax()) {
            return zzosVar;
        }
        String valueOf = String.valueOf(zzosVar.getClass());
        String.valueOf(valueOf);
        throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(valueOf)));
    }

    private static final Boolean zzaU(zzr zzrVar) {
        Boolean bool = zzrVar.zzp;
        String str = zzrVar.zzC;
        if (!TextUtils.isEmpty(str)) {
            zzji zza = zze.zzc(str).zza();
            zzji zzjiVar = zzji.UNINITIALIZED;
            int ordinal = zza.ordinal();
            if (ordinal == 0 || ordinal == 1) {
                return null;
            }
            if (ordinal == 2) {
                return true;
            }
            if (ordinal == 3) {
                return false;
            }
        }
        return bool;
    }

    final void zzA(String str, zzjl zzjlVar) {
        zzaX().zzg();
        zzu();
        this.zzC.put(str, zzjlVar);
        zzj().zzaa(str, zzjlVar);
    }

    final zzjl zzB(String str) {
        zzjl zzjlVar = zzjl.zza;
        zzaX().zzg();
        zzu();
        zzjl zzjlVar2 = (zzjl) this.zzC.get(str);
        if (zzjlVar2 == null) {
            zzjlVar2 = zzj().zzY(str);
            if (zzjlVar2 == null) {
                zzjlVar2 = zzjl.zza;
            }
            zzA(str, zzjlVar2);
        }
        return zzjlVar2;
    }

    final long zzC() {
        long currentTimeMillis = zzba().currentTimeMillis();
        zznn zznnVar = this.zzk;
        zznnVar.zzay();
        zznnVar.zzg();
        zzhe zzheVar = zznnVar.zzf;
        long zza = zzheVar.zza();
        if (zza == 0) {
            zza = zznnVar.zzu.zzk().zzf().nextInt(86400000) + 1;
            zzheVar.zzb(zza);
        }
        return ((((currentTimeMillis + zza) / 1000) / 60) / 60) / 24;
    }

    final void zzD(zzbh zzbhVar, String str) {
        zzh zzu = zzj().zzu(str);
        if (zzu == null || TextUtils.isEmpty(zzu.zzr())) {
            zzaW().zzj().zzb("No app data available; dropping event", str);
            return;
        }
        Boolean zzaO = zzaO(zzu);
        if (zzaO == null) {
            if (!"_ui".equals(zzbhVar.zza)) {
                zzaW().zze().zzb("Could not find package. appId", zzgu.zzl(str));
            }
        } else if (!zzaO.booleanValue()) {
            zzaW().zzb().zzb("App version does not match; dropping event. appId", zzgu.zzl(str));
            return;
        }
        zzE(zzbhVar, new zzr(str, zzu.zzf(), zzu.zzr(), zzu.zzt(), zzu.zzv(), zzu.zzx(), zzu.zzz(), (String) null, zzu.zzD(), false, zzu.zzl(), 0L, 0, zzu.zzac(), false, zzu.zzae(), zzu.zzB(), zzu.zzag(), zzB(str).zzl(), "", (String) null, zzu.zzai(), zzu.zzak(), zzB(str).zzb(), zzx(str).zze(), zzu.zzao(), zzu.zzaw(), zzu.zzay(), zzu.zzaH(), 0L, zzu.zzaL(), 0L));
    }

    final void zzE(zzbh zzbhVar, zzr zzrVar) {
        String str = zzrVar.zza;
        Preconditions.checkNotEmpty(str);
        zzgv zza = zzgv.zza(zzbhVar);
        zzt().zzK(zza.zze, zzj().zzV(str));
        zzt().zzI(zza, zzd().zzd(str));
        zzbh zzb2 = zza.zzb();
        if (!zzd().zzp(null, zzfy.zzaZ) && Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(zzb2.zza)) {
            zzbf zzbfVar = zzb2.zzb;
            if ("referrer API v2".equals(zzbfVar.zzd("_cis"))) {
                String zzd = zzbfVar.zzd("gclid");
                if (!TextUtils.isEmpty(zzd)) {
                    zzad(new zzpl("_lgclid", zzb2.zzd, zzd, "auto"), zzrVar);
                }
            }
        }
        zzF(zzb2, zzrVar);
    }

    final void zzF(zzbh zzbhVar, zzr zzrVar) {
        char c;
        List zzt;
        List zzt2;
        List<zzah> zzt3;
        String str;
        Preconditions.checkNotNull(zzrVar);
        String str2 = zzrVar.zza;
        Preconditions.checkNotEmpty(str2);
        zzaX().zzg();
        zzu();
        long j = zzbhVar.zzd;
        long j2 = zzbhVar.zze;
        zzgv zza = zzgv.zza(zzbhVar);
        zzaX().zzg();
        zzlu zzluVar = this.zzG;
        if (zzluVar == null || (str = this.zzH) == null || !str.equals(str2)) {
            zzluVar = null;
        }
        zzpp.zzay(zzluVar, zza.zze, false);
        zzbh zzb2 = zza.zzb();
        zzp();
        if (zzpk.zzG(zzb2, zzrVar)) {
            if (!zzrVar.zzh) {
                zzap(zzrVar);
                return;
            }
            List list = zzrVar.zzr;
            if (list != null) {
                String str3 = zzb2.zza;
                if (!list.contains(str3)) {
                    zzaW().zzj().zzd("Dropping non-safelisted event. appId, event name, origin", str2, str3, zzb2.zzc);
                    return;
                }
                Bundle zzf = zzb2.zzb.zzf();
                c = 0;
                zzf.putLong("ga_safelisted", 1L);
                zzb2 = new zzbh(str3, new zzbf(zzf), zzb2.zzc, zzb2.zzd, zzb2.zze);
            } else {
                c = 0;
            }
            zzj().zzb();
            try {
                String str4 = zzb2.zza;
                if ("_s".equals(str4) && !zzj().zzQ(str2, "_s") && zzb2.zzb.zzb("_sid").longValue() != 0) {
                    if (!zzj().zzQ(str2, "_f") && !zzj().zzQ(str2, "_v")) {
                        zzj().zzX(str2, Long.valueOf(zzba().currentTimeMillis() - 15000), "_sid", zzG(str2, zzb2));
                    }
                    zzj().zzX(str2, null, "_sid", zzG(str2, zzb2));
                }
                zzaw zzj = zzj();
                Preconditions.checkNotEmpty(str2);
                zzj.zzg();
                zzj.zzay();
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                boolean z = true;
                if (i < 0) {
                    zzj.zzu.zzaW().zze().zzc("Invalid time querying timed out conditional properties", zzgu.zzl(str2), Long.valueOf(j));
                    zzt = Collections.emptyList();
                } else {
                    String[] strArr = new String[2];
                    strArr[c] = str2;
                    strArr[1] = String.valueOf(j);
                    zzt = zzj.zzt("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", strArr);
                }
                Iterator it = zzt.iterator();
                while (it.hasNext()) {
                    zzah zzahVar = (zzah) it.next();
                    if (zzahVar != null) {
                        boolean z2 = z;
                        Iterator it2 = it;
                        zzaW().zzk().zzd("User property timed out", zzahVar.zza, this.zzn.zzl().zzc(zzahVar.zzc.zzb), zzahVar.zzc.zza());
                        zzbh zzbhVar2 = zzahVar.zzg;
                        if (zzbhVar2 != null) {
                            zzH(new zzbh(zzbhVar2, j, j2), zzrVar);
                        }
                        zzj().zzr(str2, zzahVar.zzc.zzb);
                        z = z2;
                        it = it2;
                    }
                }
                boolean z3 = z;
                zzaw zzj2 = zzj();
                Preconditions.checkNotEmpty(str2);
                zzj2.zzg();
                zzj2.zzay();
                if (i < 0) {
                    zzj2.zzu.zzaW().zze().zzc("Invalid time querying expired conditional properties", zzgu.zzl(str2), Long.valueOf(j));
                    zzt2 = Collections.emptyList();
                } else {
                    String[] strArr2 = new String[2];
                    strArr2[c] = str2;
                    strArr2[z3 ? 1 : 0] = String.valueOf(j);
                    zzt2 = zzj2.zzt("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", strArr2);
                }
                ArrayList arrayList = new ArrayList(zzt2.size());
                Iterator it3 = zzt2.iterator();
                while (it3.hasNext()) {
                    zzah zzahVar2 = (zzah) it3.next();
                    if (zzahVar2 != null) {
                        Iterator it4 = it3;
                        int i2 = i;
                        zzaW().zzk().zzd("User property expired", zzahVar2.zza, this.zzn.zzl().zzc(zzahVar2.zzc.zzb), zzahVar2.zzc.zza());
                        zzj().zzk(str2, zzahVar2.zzc.zzb);
                        zzbh zzbhVar3 = zzahVar2.zzk;
                        if (zzbhVar3 != null) {
                            arrayList.add(zzbhVar3);
                        }
                        zzj().zzr(str2, zzahVar2.zzc.zzb);
                        it3 = it4;
                        i = i2;
                    }
                }
                int i3 = i;
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    zzH(new zzbh((zzbh) it5.next(), j, j2), zzrVar);
                    j2 = j2;
                }
                long j3 = j2;
                zzaw zzj3 = zzj();
                Preconditions.checkNotEmpty(str2);
                Preconditions.checkNotEmpty(str4);
                zzj3.zzg();
                zzj3.zzay();
                if (i3 < 0) {
                    zzic zzicVar = zzj3.zzu;
                    zzicVar.zzaW().zze().zzd("Invalid time querying triggered conditional properties", zzgu.zzl(str2), zzicVar.zzl().zza(str4), Long.valueOf(j));
                    zzt3 = Collections.emptyList();
                } else {
                    String[] strArr3 = new String[3];
                    strArr3[c] = str2;
                    strArr3[z3 ? 1 : 0] = str4;
                    strArr3[2] = String.valueOf(j);
                    zzt3 = zzj3.zzt("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", strArr3);
                }
                ArrayList arrayList2 = new ArrayList(zzt3.size());
                for (zzah zzahVar3 : zzt3) {
                    if (zzahVar3 != null) {
                        zzpl zzplVar = zzahVar3.zzc;
                        long j4 = j;
                        zzpn zzpnVar = new zzpn((String) Preconditions.checkNotNull(zzahVar3.zza), zzahVar3.zzb, zzplVar.zzb, j4, Preconditions.checkNotNull(zzplVar.zza()));
                        j = j4;
                        if (zzj().zzl(zzpnVar)) {
                            zzaW().zzk().zzd("User property triggered", zzahVar3.zza, this.zzn.zzl().zzc(zzpnVar.zzc), zzpnVar.zze);
                        } else {
                            zzaW().zzb().zzd("Too many active user properties, ignoring", zzgu.zzl(zzahVar3.zza), this.zzn.zzl().zzc(zzpnVar.zzc), zzpnVar.zze);
                        }
                        zzbh zzbhVar4 = zzahVar3.zzi;
                        if (zzbhVar4 != null) {
                            arrayList2.add(zzbhVar4);
                        }
                        zzahVar3.zzc = new zzpl(zzpnVar);
                        boolean z4 = z3 ? 1 : 0;
                        zzahVar3.zze = z4;
                        zzj().zzp(zzahVar3);
                        z3 = z4;
                    }
                }
                zzH(zzb2, zzrVar);
                Iterator it6 = arrayList2.iterator();
                while (it6.hasNext()) {
                    long j5 = j3;
                    zzH(new zzbh((zzbh) it6.next(), j, j5), zzrVar);
                    j3 = j5;
                }
                zzj().zzc();
            } finally {
                zzj().zzd();
            }
        }
    }

    final Bundle zzG(String str, zzbh zzbhVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("_sid", zzbhVar.zzb.zzb("_sid").longValue());
        zzpn zzm = zzj().zzm(str, "_sno");
        if (zzm != null) {
            Object obj = zzm.zze;
            if (obj instanceof Long) {
                bundle.putLong("_sno", ((Long) obj).longValue());
            }
        }
        return bundle;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:323|(10:328|329|330|(1:332)|57|(0)(0)|60|(0)(0)|66|67)|333|334|335|336|337|338|339|340|329|330|(0)|57|(0)(0)|60|(0)(0)|66|67) */
    /* JADX WARN: Can't wrap try/catch for region: R(50:(2:69|(3:71|(1:73)|74))|75|(2:77|(3:79|(1:81)|82))|83|84|(1:86)|87|(2:91|(1:93))|94|(6:95|96|97|98|99|100)|101|(1:103)|104|(2:106|(2:112|113)(1:111))(1:288)|114|(1:116)|117|(1:119)|120|(1:122)|123|(1:125)|126|(1:128)|129|(1:131)|132|(6:136|(1:140)|141|(1:143)(1:176)|144|(1:146)(15:147|(1:149)(1:175)|150|(1:152)(1:174)|153|(1:155)(1:173)|156|(1:158)(1:172)|159|(1:161)(1:171)|162|(1:164)(1:170)|165|(1:167)(1:169)|168))|177|(1:179)|180|(1:182)|183|(1:187)|188|(12:(2:192|(28:195|(1:197)|198|(28:206|(1:208)(1:285)|209|(1:211)|212|213|(2:215|(1:217))|218|(3:220|(1:222)|223)(1:284)|224|(1:228)|229|(1:231)|232|(4:235|(2:245|246)(2:239|(2:241|242)(1:244))|243|233)|247|248|249|250|251|(2:252|(2:254|(1:256)(1:271))(3:272|273|(1:277)))|258|259|260|(1:262)(2:267|268)|263|264|265)|286|213|(0)|218|(0)(0)|224|(2:226|228)|229|(0)|232|(1:233)|247|248|249|250|251|(3:252|(0)(0)|271)|258|259|260|(0)(0)|263|264|265))|249|250|251|(3:252|(0)(0)|271)|258|259|260|(0)(0)|263|264|265)|287|286|213|(0)|218|(0)(0)|224|(0)|229|(0)|232|(1:233)|247|248) */
    /* JADX WARN: Can't wrap try/catch for region: R(53:290|291|101|(0)|104|(0)(0)|114|(0)|117|(0)|120|(0)|123|(0)|126|(0)|129|(0)|132|(7:134|136|(2:138|140)|141|(0)(0)|144|(0)(0))|177|(0)|180|(0)|183|(2:185|187)|188|(3:190|192|(28:195|(0)|198|(31:200|202|204|206|(0)(0)|209|(0)|212|213|(0)|218|(0)(0)|224|(0)|229|(0)|232|(1:233)|247|248|249|250|251|(3:252|(0)(0)|271)|258|259|260|(0)(0)|263|264|265)|286|213|(0)|218|(0)(0)|224|(0)|229|(0)|232|(1:233)|247|248|249|250|251|(3:252|(0)(0)|271)|258|259|260|(0)(0)|263|264|265))|287|286|213|(0)|218|(0)(0)|224|(0)|229|(0)|232|(1:233)|247|248|249|250|251|(3:252|(0)(0)|271)|258|259|260|(0)(0)|263|264|265) */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x09c5, code lost:
    
        r14 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0a85, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0a86, code lost:
    
        r2.zzu.zzaW().zzb().zzc("Error storing raw event. appId", com.google.android.gms.measurement.internal.zzgu.zzl(r8.zza), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x0ab5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x0ab6, code lost:
    
        zzaW().zzb().zzc("Data loss. Failed to insert raw event metadata. appId", com.google.android.gms.measurement.internal.zzgu.zzl(r9.zzK()), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x0296, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x029b, code lost:
    
        r13.zzu.zzaW().zzb().zzc("Error pruning currencies. appId", com.google.android.gms.measurement.internal.zzgu.zzl(r10), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x0298, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0299, code lost:
    
        r47 = 2;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x04e1 A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0521 A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x05df A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x05ea A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x05f5 A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0600 A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x060c A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x061d A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x068b A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0700 A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0719 A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x077c A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x07c1 A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x07e5 A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x083b A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0852 A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x08b5 A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x08d6 A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x08f2 A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x09b8 A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0a6c A[Catch: SQLiteException -> 0x0a85, all -> 0x0afc, TRY_LEAVE, TryCatch #4 {SQLiteException -> 0x0a85, blocks: (B:260:0x0a5b, B:262:0x0a6c), top: B:259:0x0a5b, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0a80  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x09c7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x059a A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0317 A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x019c A[Catch: all -> 0x0afc, TRY_ENTER, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0207 A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x02d3 A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x01f7 A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x037a A[Catch: all -> 0x0afc, TryCatch #7 {all -> 0x0afc, blocks: (B:43:0x0155, B:46:0x0166, B:48:0x016e, B:52:0x0178, B:57:0x0303, B:60:0x0339, B:62:0x037a, B:64:0x037f, B:65:0x0396, B:69:0x03a1, B:71:0x03ba, B:73:0x03bf, B:74:0x03d6, B:77:0x03f4, B:81:0x0416, B:82:0x042d, B:83:0x0436, B:86:0x0453, B:87:0x0467, B:89:0x046f, B:91:0x047b, B:93:0x0481, B:94:0x0488, B:96:0x0495, B:99:0x04bb, B:103:0x04e1, B:104:0x04f6, B:106:0x0521, B:109:0x0538, B:111:0x0542, B:113:0x057f, B:114:0x05a8, B:116:0x05df, B:117:0x05e2, B:119:0x05ea, B:120:0x05ed, B:122:0x05f5, B:123:0x05f8, B:125:0x0600, B:126:0x0603, B:128:0x060c, B:129:0x0610, B:131:0x061d, B:132:0x0620, B:134:0x0654, B:136:0x065e, B:140:0x0675, B:144:0x0682, B:147:0x068b, B:150:0x069c, B:153:0x06aa, B:156:0x06b8, B:159:0x06c6, B:162:0x06d4, B:165:0x06e0, B:168:0x06ee, B:177:0x06fa, B:179:0x0700, B:180:0x0703, B:182:0x0719, B:183:0x0723, B:185:0x0730, B:187:0x073a, B:188:0x073d, B:190:0x0759, B:192:0x075d, B:195:0x0771, B:197:0x077c, B:198:0x0787, B:200:0x0793, B:202:0x079f, B:204:0x07a9, B:206:0x07af, B:208:0x07c1, B:209:0x07df, B:211:0x07e5, B:212:0x07ee, B:213:0x0801, B:215:0x083b, B:217:0x0845, B:218:0x0848, B:220:0x0852, B:222:0x086e, B:223:0x0877, B:224:0x08ad, B:226:0x08b5, B:228:0x08bf, B:229:0x08cc, B:231:0x08d6, B:232:0x08e3, B:233:0x08ec, B:235:0x08f2, B:237:0x092e, B:239:0x0938, B:241:0x094a, B:248:0x0955, B:250:0x099a, B:251:0x09a5, B:252:0x09b2, B:254:0x09b8, B:258:0x0a05, B:260:0x0a5b, B:262:0x0a6c, B:263:0x0acb, B:268:0x0a82, B:270:0x0a86, B:273:0x09c7, B:275:0x09f3, B:280:0x0a9d, B:281:0x0ab4, B:283:0x0ab6, B:288:0x059a, B:291:0x04c8, B:295:0x0317, B:296:0x031e, B:298:0x0324, B:301:0x0333, B:306:0x018c, B:309:0x019c, B:311:0x01b1, B:316:0x01cd, B:319:0x0201, B:321:0x0207, B:323:0x0215, B:325:0x022a, B:328:0x0231, B:330:0x02c9, B:332:0x02d3, B:333:0x025a, B:335:0x027c, B:338:0x0282, B:340:0x02af, B:343:0x029b, B:348:0x01d9, B:350:0x01f7), top: B:42:0x0155, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x039f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void zzH(com.google.android.gms.measurement.internal.zzbh r47, com.google.android.gms.measurement.internal.zzr r48) {
        /*
            Method dump skipped, instructions count: 2821
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzpg.zzH(com.google.android.gms.measurement.internal.zzbh, com.google.android.gms.measurement.internal.zzr):void");
    }

    final void zzI(zzh zzhVar, com.google.android.gms.internal.measurement.zzic zzicVar) {
        com.google.android.gms.internal.measurement.zziu zziuVar;
        zzaX().zzg();
        zzu();
        zzan zzd = zzan.zzd(zzicVar.zzaA());
        String zzc = zzhVar.zzc();
        zzaX().zzg();
        zzu();
        zzjl zzB = zzB(zzc);
        zzji zzjiVar = zzji.UNINITIALIZED;
        int ordinal = zzB.zzp().ordinal();
        if (ordinal == 1) {
            zzd.zzc(zzjk.AD_STORAGE, zzam.REMOTE_ENFORCED_DEFAULT);
        } else if (ordinal == 2 || ordinal == 3) {
            zzd.zzb(zzjk.AD_STORAGE, zzB.zzb());
        } else {
            zzd.zzc(zzjk.AD_STORAGE, zzam.FAILSAFE);
        }
        int ordinal2 = zzB.zzq().ordinal();
        if (ordinal2 == 1) {
            zzd.zzc(zzjk.ANALYTICS_STORAGE, zzam.REMOTE_ENFORCED_DEFAULT);
        } else if (ordinal2 == 2 || ordinal2 == 3) {
            zzd.zzb(zzjk.ANALYTICS_STORAGE, zzB.zzb());
        } else {
            zzd.zzc(zzjk.ANALYTICS_STORAGE, zzam.FAILSAFE);
        }
        String zzc2 = zzhVar.zzc();
        zzaX().zzg();
        zzu();
        zzba zzz = zzz(zzc2, zzx(zzc2), zzB(zzc2), zzd);
        zzicVar.zzaD(((Boolean) Preconditions.checkNotNull(zzz.zzj())).booleanValue());
        if (!TextUtils.isEmpty(zzz.zzk())) {
            zzicVar.zzaF(zzz.zzk());
        }
        zzaX().zzg();
        zzu();
        Iterator it = zzicVar.zzk().iterator();
        while (true) {
            if (it.hasNext()) {
                zziuVar = (com.google.android.gms.internal.measurement.zziu) it.next();
                if ("_npa".equals(zziuVar.zzc())) {
                    break;
                }
            } else {
                zziuVar = null;
                break;
            }
        }
        if (zziuVar != null) {
            zzjk zzjkVar = zzjk.AD_PERSONALIZATION;
            if (zzd.zza(zzjkVar) == zzam.UNSET) {
                zzpn zzm = zzj().zzm(zzhVar.zzc(), "_npa");
                if (zzm != null) {
                    String str = zzm.zzb;
                    if ("tcf".equals(str)) {
                        zzd.zzc(zzjkVar, zzam.TCF);
                    } else if (App.TYPE.equals(str)) {
                        zzd.zzc(zzjkVar, zzam.API);
                    } else {
                        zzd.zzc(zzjkVar, zzam.MANIFEST);
                    }
                } else {
                    Boolean zzae = zzhVar.zzae();
                    if (zzae == null || ((zzae.booleanValue() && zziuVar.zzh() != 1) || !(zzae.booleanValue() || zziuVar.zzh() == 0))) {
                        zzd.zzc(zzjkVar, zzam.API);
                    } else {
                        zzd.zzc(zzjkVar, zzam.MANIFEST);
                    }
                }
            }
        } else {
            int zzaD = zzaD(zzhVar.zzc(), zzd);
            com.google.android.gms.internal.measurement.zzit zzm2 = com.google.android.gms.internal.measurement.zziu.zzm();
            zzm2.zzb("_npa");
            zzm2.zza(zzba().currentTimeMillis());
            zzm2.zze(zzaD);
            zzicVar.zzo((com.google.android.gms.internal.measurement.zziu) zzm2.zzbd());
            zzaW().zzk().zzc("Setting user property", "non_personalized_ads(_npa)", Integer.valueOf(zzaD));
        }
        zzicVar.zzaB(zzd.toString());
        boolean zzz2 = this.zzc.zzz(zzhVar.zzc());
        List zzb2 = zzicVar.zzb();
        int i = 0;
        for (int i2 = 0; i2 < zzb2.size(); i2++) {
            if ("_tcf".equals(((com.google.android.gms.internal.measurement.zzhs) zzb2.get(i2)).zzd())) {
                com.google.android.gms.internal.measurement.zzhr zzhrVar = (com.google.android.gms.internal.measurement.zzhr) ((com.google.android.gms.internal.measurement.zzhs) zzb2.get(i2)).zzco();
                List zza = zzhrVar.zza();
                int i3 = 0;
                while (true) {
                    if (i3 >= zza.size()) {
                        break;
                    }
                    if ("_tcfd".equals(((com.google.android.gms.internal.measurement.zzhw) zza.get(i3)).zzb())) {
                        String zzd2 = ((com.google.android.gms.internal.measurement.zzhw) zza.get(i3)).zzd();
                        if (zzz2 && zzd2.length() > 4) {
                            char[] charArray = zzd2.toCharArray();
                            int i4 = 1;
                            while (true) {
                                if (i4 >= 64) {
                                    break;
                                }
                                if (charArray[4] == "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i4)) {
                                    i = i4;
                                    break;
                                }
                                i4++;
                            }
                            charArray[4] = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i | 1);
                            zzd2 = String.valueOf(charArray);
                        }
                        com.google.android.gms.internal.measurement.zzhv zzn = com.google.android.gms.internal.measurement.zzhw.zzn();
                        zzn.zzb("_tcfd");
                        zzn.zzd(zzd2);
                        zzhrVar.zze(i3, zzn);
                    } else {
                        i3++;
                    }
                }
                zzicVar.zzf(i2, zzhrVar);
                return;
            }
        }
    }

    final void zzJ(zzh zzhVar, com.google.android.gms.internal.measurement.zzic zzicVar) {
        zzaX().zzg();
        zzu();
        com.google.android.gms.internal.measurement.zzgx zzt = com.google.android.gms.internal.measurement.zzha.zzt();
        byte[] zzaJ = zzhVar.zzaJ();
        if (zzaJ != null) {
            try {
                zzt = (com.google.android.gms.internal.measurement.zzgx) zzpk.zzw(zzt, zzaJ);
            } catch (zzaeh unused) {
                zzaW().zze().zzb("Failed to parse locally stored ad campaign info. appId", zzgu.zzl(zzhVar.zzc()));
            }
        }
        for (com.google.android.gms.internal.measurement.zzhs zzhsVar : zzicVar.zzb()) {
            if (zzhsVar.zzd().equals(Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN)) {
                String str = (String) zzpk.zzN(zzhsVar, "gclid", "");
                String str2 = (String) zzpk.zzN(zzhsVar, "gbraid", "");
                String str3 = (String) zzpk.zzN(zzhsVar, "gad_source", "");
                String str4 = (String) zzpk.zzN(zzhsVar, "deep_link_url", "");
                String[] split = ((String) zzfy.zzbb.zzb(null)).split(",");
                zzp();
                if (!zzpk.zzK(zzhsVar, split).isEmpty()) {
                    long longValue = ((Long) zzpk.zzN(zzhsVar, "click_timestamp", 0L)).longValue();
                    if (longValue <= 0) {
                        longValue = zzhsVar.zzf();
                    }
                    if ("referrer API v2".equals(zzpk.zzM(zzhsVar, "_cis"))) {
                        if (longValue > zzt.zzo()) {
                            if (str.isEmpty()) {
                                zzt.zzj();
                            } else {
                                zzt.zzi(str);
                            }
                            if (str2.isEmpty()) {
                                zzt.zzl();
                            } else {
                                zzt.zzk(str2);
                            }
                            if (str3.isEmpty()) {
                                zzt.zzn();
                            } else {
                                zzt.zzm(str3);
                            }
                            zzt.zzp(longValue);
                            zzt.zzs();
                            zzt.zzt(zzaE(zzhsVar));
                        }
                    } else if (longValue > zzt.zzg()) {
                        if (str.isEmpty()) {
                            zzt.zzb();
                        } else {
                            zzt.zza(str);
                        }
                        if (str2.isEmpty()) {
                            zzt.zzd();
                        } else {
                            zzt.zzc(str2);
                        }
                        if (str3.isEmpty()) {
                            zzt.zzf();
                        } else {
                            zzt.zze(str3);
                        }
                        if (zzd().zzp(null, zzfy.zzba)) {
                            if (str4.isEmpty()) {
                                zzt.zzv();
                            } else {
                                zzt.zzu(str4);
                            }
                        }
                        zzt.zzh(longValue);
                        zzt.zzq();
                        zzt.zzr(zzaE(zzhsVar));
                    }
                }
            }
        }
        if (!((com.google.android.gms.internal.measurement.zzha) zzt.zzbd()).equals(com.google.android.gms.internal.measurement.zzha.zzu())) {
            zzicVar.zzaM((com.google.android.gms.internal.measurement.zzha) zzt.zzbd());
        }
        zzhVar.zzaI(((com.google.android.gms.internal.measurement.zzha) zzt.zzbd()).zzcd());
        if (zzhVar.zza()) {
            zzj().zzv(zzhVar, false, false);
        }
        if (zzd().zzp(null, zzfy.zzba)) {
            for (int i = 0; i < zzicVar.zzc(); i++) {
                com.google.android.gms.internal.measurement.zzhs zzd = zzicVar.zzd(i);
                if (Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(zzd.zzd())) {
                    com.google.android.gms.internal.measurement.zzhr zzhrVar = (com.google.android.gms.internal.measurement.zzhr) zzd.zzco();
                    List zza = zzhrVar.zza();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= zza.size()) {
                            break;
                        }
                        if ("deep_link_url".equals(((com.google.android.gms.internal.measurement.zzhw) zza.get(i2)).zzb())) {
                            zzhrVar.zzj(i2);
                            zzicVar.zzf(i, zzhrVar);
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        if (zzd().zzp(null, zzfy.zzaZ)) {
            zzj().zzk(zzhVar.zzc(), "_lgclid");
        }
    }

    final String zzK(zzjl zzjlVar) {
        if (!zzjlVar.zzo(zzjk.ANALYTICS_STORAGE)) {
            return null;
        }
        byte[] bArr = new byte[16];
        zzt().zzf().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    final void zzL(List list) {
        Preconditions.checkArgument(!list.isEmpty());
        if (this.zzz != null) {
            zzaW().zzb().zza("Set uploading progress before finishing the previous upload");
        } else {
            this.zzz = new ArrayList(list);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0128, code lost:
    
        r12.zzB = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0110, code lost:
    
        if (r8 != null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0125, code lost:
    
        if (r8 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0171, code lost:
    
        if (r0 != 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0173, code lost:
    
        r0.close();
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0198, code lost:
    
        r0 = android.text.TextUtils.isEmpty(r8);
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x019c, code lost:
    
        if (r0 != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x019e, code lost:
    
        r0 = zzj().zzu(r8);
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01a6, code lost:
    
        if (r0 == null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01a8, code lost:
    
        zzX(r0);
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017b, code lost:
    
        if (r0 != 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0195, code lost:
    
        if (r0 != 0) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v15, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0195 -> B:60:0x0173). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0195 -> B:61:0x0198). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void zzM() {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzpg.zzM():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:268:0x0474, code lost:
    
        if (r17 == null) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0447, code lost:
    
        r17.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x0445, code lost:
    
        if (r17 != null) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x01df, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x0206, code lost:
    
        if (r10 != null) goto L94;
     */
    /* JADX WARN: Removed duplicated region for block: B:226:0x09b5  */
    /* JADX WARN: Removed duplicated region for block: B:231:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:341:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0a04  */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v58 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void zzN(java.lang.String r33, long r34) {
        /*
            Method dump skipped, instructions count: 2568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzpg.zzN(java.lang.String, long):void");
    }

    final boolean zzO(String str, String str2) {
        zzh zzu = zzj().zzu(str);
        if (zzu != null && zzt().zzad(str, zzu.zzay())) {
            this.zzF.remove(str2);
            return true;
        }
        zzpe zzpeVar = (zzpe) this.zzF.get(str2);
        if (zzpeVar == null) {
            return true;
        }
        return zzpeVar.zzb();
    }

    final void zzP(String str) {
        com.google.android.gms.internal.measurement.zzib zzd;
        zzaX().zzg();
        zzu();
        this.zzw = true;
        try {
            zzic zzicVar = this.zzn;
            zzicVar.zzaV();
            Boolean zzJ = zzicVar.zzt().zzJ();
            if (zzJ == null) {
                zzaW().zze().zza("Upload data called on the client side before use of service was decided");
            } else if (zzJ.booleanValue()) {
                zzaW().zzb().zza("Upload called in the client side when service should be used");
            } else if (this.zza > 0) {
                zzaM();
            } else if (!zzi().zzb()) {
                zzaW().zzk().zza("Network not connected, ignoring upload request");
                zzaM();
            } else if (zzj().zzD(str)) {
                zzaw zzj = zzj();
                Preconditions.checkNotEmpty(str);
                zzj.zzg();
                zzj.zzay();
                List zzC = zzj.zzC(str, zzoo.zza(zzls.GOOGLE_SIGNAL), 1);
                zzpj zzpjVar = zzC.isEmpty() ? null : (zzpj) zzC.get(0);
                if (zzpjVar != null && (zzd = zzpjVar.zzd()) != null) {
                    zzaW().zzk().zzd("[sgtm] Uploading data from upload queue. appId, type, url", str, zzpjVar.zzf(), zzpjVar.zze());
                    byte[] zzcd = zzd.zzcd();
                    if (Log.isLoggable(zzaW().zzn(), 2)) {
                        zzaW().zzk().zzd("[sgtm] Uploading data from upload queue. appId, uncompressed size, data", str, Integer.valueOf(zzcd.length), zzp().zzi(zzd));
                    }
                    zzot zza = zzpjVar.zza();
                    this.zzv = true;
                    zzi().zzc(str, zza, zzd, new zzox(this, str, zzpjVar));
                }
            } else {
                zzaW().zzk().zzb("[sgtm] Upload queue has no batches for appId", str);
            }
        } finally {
            this.zzw = false;
            zzaN();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x007f  */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void zzQ(java.lang.String r4, int r5, java.lang.Throwable r6, byte[] r7, com.google.android.gms.measurement.internal.zzpj r8) {
        /*
            r3 = this;
            com.google.android.gms.measurement.internal.zzhz r0 = r3.zzaX()
            r0.zzg()
            r3.zzu()
            r0 = 0
            if (r7 != 0) goto L13
            byte[] r7 = new byte[r0]     // Catch: java.lang.Throwable -> L10
            goto L13
        L10:
            r4 = move-exception
            goto L9b
        L13:
            r1 = 200(0xc8, float:2.8E-43)
            if (r5 == r1) goto L1c
            r1 = 204(0xcc, float:2.86E-43)
            if (r5 != r1) goto L5a
            r5 = r1
        L1c:
            if (r6 != 0) goto L5a
            com.google.android.gms.measurement.internal.zzaw r6 = r3.zzj()     // Catch: java.lang.Throwable -> L10
            long r7 = r8.zzc()     // Catch: java.lang.Throwable -> L10
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Throwable -> L10
            r6.zzE(r7)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.zzgu r6 = r3.zzaW()     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.zzgs r6 = r6.zzk()     // Catch: java.lang.Throwable -> L10
            java.lang.String r7 = "Successfully uploaded batch from upload queue. appId, status"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L10
            r6.zzc(r7, r4, r5)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.zzgz r5 = r3.zzi()     // Catch: java.lang.Throwable -> L10
            boolean r5 = r5.zzb()     // Catch: java.lang.Throwable -> L10
            if (r5 == 0) goto L56
            com.google.android.gms.measurement.internal.zzaw r5 = r3.zzj()     // Catch: java.lang.Throwable -> L10
            boolean r5 = r5.zzD(r4)     // Catch: java.lang.Throwable -> L10
            if (r5 == 0) goto L56
            r3.zzP(r4)     // Catch: java.lang.Throwable -> L10
            goto L95
        L56:
            r3.zzaM()     // Catch: java.lang.Throwable -> L10
            goto L95
        L5a:
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Throwable -> L10
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L10
            r1.<init>(r7, r2)     // Catch: java.lang.Throwable -> L10
            int r7 = r1.length()     // Catch: java.lang.Throwable -> L10
            r2 = 32
            int r7 = java.lang.Math.min(r2, r7)     // Catch: java.lang.Throwable -> L10
            java.lang.String r7 = r1.substring(r0, r7)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.zzgu r1 = r3.zzaW()     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.zzgs r1 = r1.zzh()     // Catch: java.lang.Throwable -> L10
            java.lang.String r2 = "Network upload failed. Will retry later. appId, status, error"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L10
            if (r6 != 0) goto L80
            r6 = r7
        L80:
            r1.zzd(r2, r4, r5, r6)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.zzaw r4 = r3.zzj()     // Catch: java.lang.Throwable -> L10
            long r5 = r8.zzc()     // Catch: java.lang.Throwable -> L10
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L10
            r4.zzK(r5)     // Catch: java.lang.Throwable -> L10
            r3.zzaM()     // Catch: java.lang.Throwable -> L10
        L95:
            r3.zzv = r0
            r3.zzaN()
            return
        L9b:
            r3.zzv = r0
            r3.zzaN()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzpg.zzQ(java.lang.String, int, java.lang.Throwable, byte[], com.google.android.gms.measurement.internal.zzpj):void");
    }

    final void zzR(String str, boolean z, Long l, Long l2) {
        zzh zzu = zzj().zzu(str);
        if (zzu != null) {
            zzu.zzar(z);
            zzu.zzat(l);
            zzu.zzav(l2);
            if (zzu.zza()) {
                zzj().zzv(zzu, false, false);
            }
        }
    }

    final void zzS(String str, com.google.android.gms.internal.measurement.zzic zzicVar) {
        int zzx;
        int indexOf;
        Set zzl = zzh().zzl(str);
        if (zzl != null) {
            zzicVar.zzaw(zzl);
        }
        if (zzh().zzq(str)) {
            zzicVar.zzG();
        }
        if (zzh().zzr(str)) {
            String zzD = zzicVar.zzD();
            if (!TextUtils.isEmpty(zzD) && (indexOf = zzD.indexOf(".")) != -1) {
                zzicVar.zzE(zzD.substring(0, indexOf));
            }
        }
        if (zzh().zzs(str) && (zzx = zzpk.zzx(zzicVar, "_id")) != -1) {
            zzicVar.zzr(zzx);
        }
        if (zzh().zzt(str)) {
            zzicVar.zzan();
        }
        if (zzh().zzu(str)) {
            zzicVar.zzX();
            if (zzB(str).zzo(zzjk.ANALYTICS_STORAGE)) {
                Map map = this.zzE;
                zzpd zzpdVar = (zzpd) map.get(str);
                if (zzpdVar == null || zzpdVar.zzb + zzd().zzl(str, zzfy.zzaj) < zzba().elapsedRealtime()) {
                    zzpdVar = new zzpd(this, (byte[]) null);
                    map.put(str, zzpdVar);
                }
                zzicVar.zzax(zzpdVar.zza);
            }
        }
        if (zzh().zzv(str)) {
            zzicVar.zzav();
        }
    }

    final void zzT(com.google.android.gms.internal.measurement.zzic zzicVar, zzpc zzpcVar) {
        for (int i = 0; i < zzicVar.zzc(); i++) {
            com.google.android.gms.internal.measurement.zzhr zzhrVar = (com.google.android.gms.internal.measurement.zzhr) zzicVar.zzd(i).zzco();
            Iterator it = zzhrVar.zza().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if ("_c".equals(((com.google.android.gms.internal.measurement.zzhw) it.next()).zzb())) {
                    if (zzpcVar.zza.zzar() >= zzd().zzm(zzpcVar.zza.zzA(), zzfy.zzak)) {
                        int zzm = zzd().zzm(zzpcVar.zza.zzA(), zzfy.zzax);
                        String str = null;
                        if (zzm <= 0) {
                            if (zzd().zzp(zzpcVar.zza.zzA(), zzfy.zzaQ)) {
                                str = zzt().zzaz();
                                com.google.android.gms.internal.measurement.zzhv zzn = com.google.android.gms.internal.measurement.zzhw.zzn();
                                zzn.zzb("_tu");
                                zzn.zzd(str);
                                zzhrVar.zzf((com.google.android.gms.internal.measurement.zzhw) zzn.zzbd());
                            }
                            com.google.android.gms.internal.measurement.zzhv zzn2 = com.google.android.gms.internal.measurement.zzhw.zzn();
                            zzn2.zzb("_tr");
                            zzn2.zzf(1L);
                            zzhrVar.zzf((com.google.android.gms.internal.measurement.zzhw) zzn2.zzbd());
                            zzoh zzf = zzp().zzf(zzpcVar.zza.zzA(), zzicVar, zzhrVar, str);
                            if (zzf != null) {
                                zzaW().zzk().zzc("Generated trigger URI. appId, uri", zzpcVar.zza.zzA(), zzf.zza);
                                zzj().zzZ(zzpcVar.zza.zzA(), zzf);
                                Deque deque = this.zzr;
                                if (!deque.contains(zzpcVar.zza.zzA())) {
                                    deque.add(zzpcVar.zza.zzA());
                                }
                            }
                        } else if (zzj().zzw(zzC(), zzpcVar.zza.zzA(), false, false, false, false, false, false, true).zzg > zzm) {
                            com.google.android.gms.internal.measurement.zzhv zzn3 = com.google.android.gms.internal.measurement.zzhw.zzn();
                            zzn3.zzb("_tnr");
                            zzn3.zzf(1L);
                            zzhrVar.zzf((com.google.android.gms.internal.measurement.zzhw) zzn3.zzbd());
                        } else {
                            if (zzd().zzp(zzpcVar.zza.zzA(), zzfy.zzaQ)) {
                                str = zzt().zzaz();
                                com.google.android.gms.internal.measurement.zzhv zzn4 = com.google.android.gms.internal.measurement.zzhw.zzn();
                                zzn4.zzb("_tu");
                                zzn4.zzd(str);
                                zzhrVar.zzf((com.google.android.gms.internal.measurement.zzhw) zzn4.zzbd());
                            }
                            com.google.android.gms.internal.measurement.zzhv zzn5 = com.google.android.gms.internal.measurement.zzhw.zzn();
                            zzn5.zzb("_tr");
                            zzn5.zzf(1L);
                            zzhrVar.zzf((com.google.android.gms.internal.measurement.zzhw) zzn5.zzbd());
                            zzoh zzf2 = zzp().zzf(zzpcVar.zza.zzA(), zzicVar, zzhrVar, str);
                            if (zzf2 != null) {
                                zzaW().zzk().zzc("Generated trigger URI. appId, uri", zzpcVar.zza.zzA(), zzf2.zza);
                                zzj().zzZ(zzpcVar.zza.zzA(), zzf2);
                                Deque deque2 = this.zzr;
                                if (!deque2.contains(zzpcVar.zza.zzA())) {
                                    deque2.add(zzpcVar.zza.zzA());
                                }
                            }
                        }
                    }
                    zzicVar.zze(i, (com.google.android.gms.internal.measurement.zzhs) zzhrVar.zzbd());
                }
            }
        }
    }

    final void zzU(String str, com.google.android.gms.internal.measurement.zzhv zzhvVar, Bundle bundle, String str2) {
        List listOf = zzd().zzp(str2, zzfy.zzba) ? CollectionUtils.listOf((Object[]) new String[]{"_o", "_sn", "_sc", "_si", "deep_link_url"}) : CollectionUtils.listOf((Object[]) new String[]{"_o", "_sn", "_sc", "_si"});
        long zzf = (zzpp.zzac(zzhvVar.zza()) || zzpp.zzac(str)) ? zzd().zzf(str2, true) : zzd().zze(str2, true);
        long codePointCount = zzhvVar.zzc().codePointCount(0, zzhvVar.zzc().length());
        zzpp zzt = zzt();
        String zza = zzhvVar.zza();
        zzd();
        String zzE = zzt.zzE(zza, 40, true);
        if (codePointCount <= zzf || listOf.contains(zzhvVar.zza())) {
            return;
        }
        if ("_ev".equals(zzhvVar.zza())) {
            bundle.putString("_ev", zzt().zzE(zzhvVar.zzc(), zzd().zzf(str2, true), true));
            return;
        }
        zzaW().zzh().zzc("Param value is too long; discarded. Name, value length", zzE, Long.valueOf(codePointCount));
        if (bundle.getLong("_err") == 0) {
            bundle.putLong("_err", 4L);
            if (bundle.getString("_ev") == null) {
                bundle.putString("_ev", zzE);
                bundle.putLong("_el", codePointCount);
            }
        }
        bundle.remove(zzhvVar.zza());
    }

    final boolean zzV(com.google.android.gms.internal.measurement.zzhr zzhrVar) {
        ArrayList arrayList = new ArrayList(zzhrVar.zza());
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if ("value".equals(((com.google.android.gms.internal.measurement.zzhw) arrayList.get(i3)).zzb())) {
                i = i3;
            } else if (FirebaseAnalytics.Param.CURRENCY.equals(((com.google.android.gms.internal.measurement.zzhw) arrayList.get(i3)).zzb())) {
                i2 = i3;
            }
        }
        if (i == -1) {
            if (!zzd().zzp(null, zzfy.zzbf) || !"_iap".equals(zzhrVar.zzk())) {
                return true;
            }
            zzaC(zzhrVar, "_c");
            zzaB(zzhrVar, 18, "value");
            return false;
        }
        if (!((com.google.android.gms.internal.measurement.zzhw) arrayList.get(i)).zze() && !((com.google.android.gms.internal.measurement.zzhw) arrayList.get(i)).zzj()) {
            zzaW().zzh().zza("Value must be specified with a numeric type.");
            zzhrVar.zzj(i);
            zzaC(zzhrVar, "_c");
            zzaB(zzhrVar, 18, "value");
            return false;
        }
        if (i2 != -1) {
            String zzd = ((com.google.android.gms.internal.measurement.zzhw) arrayList.get(i2)).zzd();
            if (zzd.length() == 3) {
                int i4 = 0;
                while (i4 < zzd.length()) {
                    int codePointAt = zzd.codePointAt(i4);
                    if (Character.isLetter(codePointAt)) {
                        i4 += Character.charCount(codePointAt);
                    }
                }
                return true;
            }
        }
        zzaW().zzh().zza("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
        zzhrVar.zzj(i);
        zzaC(zzhrVar, "_c");
        zzaB(zzhrVar, 19, FirebaseAnalytics.Param.CURRENCY);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0044, code lost:
    
        if (r21 != null) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void zzW(boolean r19, int r20, java.lang.Throwable r21, byte[] r22, java.lang.String r23, java.util.List r24, java.util.Map r25) {
        /*
            Method dump skipped, instructions count: 683
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzpg.zzW(boolean, int, java.lang.Throwable, byte[], java.lang.String, java.util.List, java.util.Map):void");
    }

    final void zzX(zzh zzhVar) {
        zzaX().zzg();
        if (TextUtils.isEmpty(zzhVar.zzf())) {
            zzY((String) Preconditions.checkNotNull(zzhVar.zzc()), 204, null, null, null);
            return;
        }
        String str = (String) Preconditions.checkNotNull(zzhVar.zzc());
        zzaW().zzk().zzb("Fetching remote configuration", str);
        com.google.android.gms.internal.measurement.zzgl zzb2 = zzh().zzb(str);
        String zzd = zzh().zzd(str);
        ArrayMap arrayMap = null;
        if (zzb2 != null) {
            if (!TextUtils.isEmpty(zzd)) {
                ArrayMap arrayMap2 = new ArrayMap();
                arrayMap2.put(HttpHeaders.IF_MODIFIED_SINCE, zzd);
                arrayMap = arrayMap2;
            }
            String zze = zzh().zze(str);
            if (!TextUtils.isEmpty(zze)) {
                if (arrayMap == null) {
                    arrayMap = new ArrayMap();
                }
                arrayMap.put(HttpHeaders.IF_NONE_MATCH, zze);
            }
        }
        this.zzu = true;
        zzi().zzd(zzhVar, arrayMap, new zzgw() { // from class: com.google.android.gms.measurement.internal.zzpf
            @Override // com.google.android.gms.measurement.internal.zzgw
            public final /* synthetic */ void zza(String str2, int i, Throwable th, byte[] bArr, Map map) {
                zzpg.this.zzY(str2, i, th, bArr, map);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b A[Catch: all -> 0x0178, TryCatch #1 {all -> 0x0178, blocks: (B:8:0x003f, B:16:0x005b, B:17:0x0164, B:27:0x0075, B:31:0x00c5, B:32:0x00b6, B:33:0x00ca, B:37:0x00e1, B:38:0x00fa, B:40:0x010e, B:41:0x012d, B:43:0x0137, B:45:0x013d, B:46:0x0141, B:48:0x014b, B:50:0x0159, B:51:0x0161, B:52:0x011c, B:53:0x00e9, B:55:0x00f3), top: B:7:0x003f, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010e A[Catch: all -> 0x0178, TryCatch #1 {all -> 0x0178, blocks: (B:8:0x003f, B:16:0x005b, B:17:0x0164, B:27:0x0075, B:31:0x00c5, B:32:0x00b6, B:33:0x00ca, B:37:0x00e1, B:38:0x00fa, B:40:0x010e, B:41:0x012d, B:43:0x0137, B:45:0x013d, B:46:0x0141, B:48:0x014b, B:50:0x0159, B:51:0x0161, B:52:0x011c, B:53:0x00e9, B:55:0x00f3), top: B:7:0x003f, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011c A[Catch: all -> 0x0178, TryCatch #1 {all -> 0x0178, blocks: (B:8:0x003f, B:16:0x005b, B:17:0x0164, B:27:0x0075, B:31:0x00c5, B:32:0x00b6, B:33:0x00ca, B:37:0x00e1, B:38:0x00fa, B:40:0x010e, B:41:0x012d, B:43:0x0137, B:45:0x013d, B:46:0x0141, B:48:0x014b, B:50:0x0159, B:51:0x0161, B:52:0x011c, B:53:0x00e9, B:55:0x00f3), top: B:7:0x003f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void zzY(java.lang.String r8, int r9, java.lang.Throwable r10, byte[] r11, java.util.Map r12) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzpg.zzY(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    final void zzZ(Runnable runnable) {
        zzaX().zzg();
        if (this.zzq == null) {
            this.zzq = new ArrayList();
        }
        this.zzq.add(runnable);
    }

    final /* synthetic */ void zzaA(long j) {
        this.zzJ = j;
    }

    @Override // com.google.android.gms.measurement.internal.zzjg
    public final zzae zzaV() {
        return this.zzn.zzaV();
    }

    @Override // com.google.android.gms.measurement.internal.zzjg
    public final zzgu zzaW() {
        return ((zzic) Preconditions.checkNotNull(this.zzn)).zzaW();
    }

    @Override // com.google.android.gms.measurement.internal.zzjg
    public final zzhz zzaX() {
        return ((zzic) Preconditions.checkNotNull(this.zzn)).zzaX();
    }

    @Override // com.google.android.gms.measurement.internal.zzjg
    public final Context zzaZ() {
        return this.zzn.zzaZ();
    }

    final void zzaa() {
        zzaX().zzg();
        zzu();
        if (this.zzp) {
            return;
        }
        this.zzp = true;
        if (zzab()) {
            FileChannel fileChannel = this.zzy;
            zzaX().zzg();
            int i = 0;
            if (fileChannel == null || !fileChannel.isOpen()) {
                zzaW().zzb().zza("Bad channel to read from");
            } else {
                ByteBuffer allocate = ByteBuffer.allocate(4);
                try {
                    fileChannel.position(0L);
                    int read = fileChannel.read(allocate);
                    if (read == 4) {
                        allocate.flip();
                        i = allocate.getInt();
                    } else if (read != -1) {
                        zzaW().zze().zzb("Unexpected data length. Bytes read", Integer.valueOf(read));
                    }
                } catch (IOException e) {
                    zzaW().zzb().zzb("Failed to read from channel", e);
                }
            }
            int zzm = this.zzn.zzv().zzm();
            zzaX().zzg();
            if (i > zzm) {
                zzaW().zzb().zzc("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i), Integer.valueOf(zzm));
                return;
            }
            if (i < zzm) {
                FileChannel fileChannel2 = this.zzy;
                zzaX().zzg();
                if (fileChannel2 == null || !fileChannel2.isOpen()) {
                    zzaW().zzb().zza("Bad channel to read from");
                } else {
                    ByteBuffer allocate2 = ByteBuffer.allocate(4);
                    allocate2.putInt(zzm);
                    allocate2.flip();
                    try {
                        fileChannel2.truncate(0L);
                        fileChannel2.write(allocate2);
                        fileChannel2.force(true);
                        if (fileChannel2.size() != 4) {
                            zzaW().zzb().zzb("Error writing to channel. Bytes written", Long.valueOf(fileChannel2.size()));
                        }
                        zzaW().zzk().zzc("Storage version upgraded. Previous, current version", Integer.valueOf(i), Integer.valueOf(zzm));
                        return;
                    } catch (IOException e2) {
                        zzaW().zzb().zzb("Failed to write to channel", e2);
                    }
                }
                zzaW().zzb().zzc("Storage version upgrade failed. Previous, current version", Integer.valueOf(i), Integer.valueOf(zzm));
            }
        }
    }

    final boolean zzab() {
        zzaX().zzg();
        FileLock fileLock = this.zzx;
        if (fileLock != null && fileLock.isValid()) {
            zzaW().zzk().zza("Storage concurrent access okay");
            return true;
        }
        this.zze.zzu.zzc();
        File filesDir = this.zzn.zzaZ().getFilesDir();
        com.google.android.gms.internal.measurement.zzby.zza();
        int i = com.google.android.gms.internal.measurement.zzcd.zza;
        try {
            FileChannel channel = new RandomAccessFile(new File(new File(filesDir, "google_app_measurement.db").getPath()), "rw").getChannel();
            this.zzy = channel;
            FileLock tryLock = channel.tryLock();
            this.zzx = tryLock;
            if (tryLock != null) {
                zzaW().zzk().zza("Storage concurrent access okay");
                return true;
            }
            zzaW().zzb().zza("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e) {
            zzaW().zzb().zzb("Failed to acquire storage lock", e);
            return false;
        } catch (IOException e2) {
            zzaW().zzb().zzb("Failed to access storage lock file", e2);
            return false;
        } catch (OverlappingFileLockException e3) {
            zzaW().zze().zzb("Storage lock already acquired", e3);
            return false;
        }
    }

    final void zzac(zzr zzrVar) {
        if (this.zzz != null) {
            ArrayList arrayList = new ArrayList();
            this.zzA = arrayList;
            arrayList.addAll(this.zzz);
        }
        zzaw zzj = zzj();
        String str = (String) Preconditions.checkNotNull(zzrVar.zza);
        Preconditions.checkNotEmpty(str);
        zzj.zzg();
        zzj.zzay();
        try {
            SQLiteDatabase zze = zzj.zze();
            String[] strArr = {str};
            int delete = zze.delete("apps", "app_id=?", strArr) + zze.delete("events", "app_id=?", strArr) + zze.delete("events_snapshot", "app_id=?", strArr) + zze.delete("user_attributes", "app_id=?", strArr) + zze.delete("conditional_properties", "app_id=?", strArr) + zze.delete("raw_events", "app_id=?", strArr) + zze.delete("raw_events_metadata", "app_id=?", strArr) + zze.delete("queue", "app_id=?", strArr) + zze.delete("audience_filter_values", "app_id=?", strArr) + zze.delete("main_event_params", "app_id=?", strArr) + zze.delete("default_event_params", "app_id=?", strArr) + zze.delete("trigger_uris", "app_id=?", strArr) + zze.delete("upload_queue", "app_id=?", strArr);
            zzahh.zza();
            zzic zzicVar = zzj.zzu;
            if (zzicVar.zzc().zzp(null, zzfy.zzbc)) {
                delete += zze.delete("no_data_mode_events", "app_id=?", strArr);
            }
            int delete2 = delete + zze.delete("diagnostic_signals", "app_id=?", strArr);
            if (delete2 > 0) {
                zzicVar.zzaW().zzk().zzc("Reset analytics data. app, records", str, Integer.valueOf(delete2));
            }
        } catch (SQLiteException e) {
            zzj.zzu.zzaW().zzb().zzc("Error resetting analytics data. appId, error", zzgu.zzl(str), e);
        }
        if (zzrVar.zzh) {
            zzai(zzrVar);
        }
    }

    final void zzad(zzpl zzplVar, zzr zzrVar) {
        zzpn zzm;
        long j;
        zzaX().zzg();
        zzu();
        if (zzaS(zzrVar)) {
            if (!zzrVar.zzh) {
                zzap(zzrVar);
                return;
            }
            zzpp zzt = zzt();
            String str = zzplVar.zzb;
            int zzs = zzt.zzs(str);
            if (zzs != 0) {
                zzpp zzt2 = zzt();
                zzd();
                zzt().zzP(this.zzK, zzrVar.zza, zzs, "_ev", zzt2.zzE(str, 24, true), str != null ? str.length() : 0);
                return;
            }
            int zzM = zzt().zzM(str, zzplVar.zza());
            if (zzM != 0) {
                zzpp zzt3 = zzt();
                zzd();
                String zzE = zzt3.zzE(str, 24, true);
                Object zza = zzplVar.zza();
                if (zza != null && ((zza instanceof String) || (zza instanceof CharSequence))) {
                    r13 = zza.toString().length();
                }
                zzt().zzP(this.zzK, zzrVar.zza, zzM, "_ev", zzE, r13);
                return;
            }
            Object zzN = zzt().zzN(str, zzplVar.zza());
            if (zzN != null) {
                if ("_sid".equals(str)) {
                    long j2 = zzplVar.zzc;
                    String str2 = zzplVar.zzf;
                    String str3 = (String) Preconditions.checkNotNull(zzrVar.zza);
                    zzpn zzm2 = zzj().zzm(str3, "_sno");
                    if (zzm2 != null) {
                        Object obj = zzm2.zze;
                        if (obj instanceof Long) {
                            j = ((Long) obj).longValue();
                            zzad(new zzpl("_sno", j2, Long.valueOf(j + 1), str2), zzrVar);
                        }
                    }
                    if (zzm2 != null) {
                        zzaW().zze().zzb("Retrieved last session number from database does not contain a valid (long) value", zzm2.zze);
                    }
                    zzbd zzf = zzj().zzf(str3, "_s");
                    if (zzf != null) {
                        zzgs zzk = zzaW().zzk();
                        long j3 = zzf.zzc;
                        zzk.zzb("Backfill the session number. Last used session number", Long.valueOf(j3));
                        j = j3;
                    } else {
                        j = 0;
                    }
                    zzad(new zzpl("_sno", j2, Long.valueOf(j + 1), str2), zzrVar);
                }
                String str4 = zzrVar.zza;
                zzpn zzpnVar = new zzpn((String) Preconditions.checkNotNull(str4), (String) Preconditions.checkNotNull(zzplVar.zzf), str, zzplVar.zzc, zzN);
                zzgs zzk2 = zzaW().zzk();
                zzic zzicVar = this.zzn;
                String str5 = zzpnVar.zzc;
                zzk2.zzc("Setting user property", zzicVar.zzl().zzc(str5), zzN);
                zzj().zzb();
                try {
                    if ("_id".equals(str5) && (zzm = zzj().zzm(str4, "_id")) != null && !zzpnVar.zze.equals(zzm.zze)) {
                        zzj().zzk(str4, "_lair");
                    }
                    zzap(zzrVar);
                    boolean zzl = zzj().zzl(zzpnVar);
                    if ("_sid".equals(str)) {
                        long zzu = zzp().zzu(zzrVar.zzu);
                        zzh zzu2 = zzj().zzu(str4);
                        if (zzu2 != null) {
                            zzu2.zzan(zzu);
                            if (zzu2.zza()) {
                                zzj().zzv(zzu2, false, false);
                            }
                        }
                    }
                    zzj().zzc();
                    if (!zzl) {
                        zzaW().zzb().zzc("Too many unique user properties are set. Ignoring user property", zzicVar.zzl().zzc(str5), zzpnVar.zze);
                        zzt().zzP(this.zzK, str4, 9, null, null, 0);
                    }
                } finally {
                    zzj().zzd();
                }
            }
        }
    }

    final void zzae(String str, zzr zzrVar) {
        zzaX().zzg();
        zzu();
        if (zzaS(zzrVar)) {
            if (!zzrVar.zzh) {
                zzap(zzrVar);
                return;
            }
            Boolean zzaU = zzaU(zzrVar);
            if ("_npa".equals(str) && zzaU != null) {
                zzaW().zzj().zza("Falling back to manifest metadata value for ad personalization");
                zzad(new zzpl("_npa", zzba().currentTimeMillis(), Long.valueOf(true != zzaU.booleanValue() ? 0L : 1L), "auto"), zzrVar);
                return;
            }
            zzgs zzj = zzaW().zzj();
            zzic zzicVar = this.zzn;
            zzj.zzb("Removing user property", zzicVar.zzl().zzc(str));
            zzj().zzb();
            try {
                zzap(zzrVar);
                if ("_id".equals(str)) {
                    zzj().zzk((String) Preconditions.checkNotNull(zzrVar.zza), "_lair");
                }
                zzj().zzk((String) Preconditions.checkNotNull(zzrVar.zza), str);
                zzj().zzc();
                zzaW().zzj().zzb("User property removed", zzicVar.zzl().zzc(str));
            } finally {
                zzj().zzd();
            }
        }
    }

    final void zzaf() {
        this.zzs++;
    }

    final void zzag() {
        this.zzt++;
    }

    final zzic zzah() {
        return this.zzn;
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x00eb, code lost:
    
        if (true == r14.booleanValue()) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x00ed, code lost:
    
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x00f1, code lost:
    
        r18 = new com.google.android.gms.measurement.internal.zzpl("_npa", r20, java.lang.Long.valueOf(r14), "auto");
        r14 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x00fe, code lost:
    
        if (r13 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0108, code lost:
    
        if (r13.zze.equals(r18.zzd) != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x010a, code lost:
    
        zzad(r18, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x00f0, code lost:
    
        r14 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0434 A[Catch: all -> 0x0467, TryCatch #2 {all -> 0x0467, blocks: (B:31:0x00c1, B:33:0x00d3, B:37:0x0115, B:39:0x0122, B:40:0x012b, B:42:0x0130, B:44:0x0149, B:47:0x015e, B:49:0x0183, B:52:0x018b, B:54:0x019a, B:55:0x027f, B:57:0x02ab, B:58:0x02ae, B:60:0x02d6, B:64:0x03ae, B:65:0x03b1, B:66:0x0458, B:71:0x02eb, B:73:0x030e, B:75:0x0316, B:77:0x0320, B:81:0x0333, B:82:0x034a, B:85:0x0356, B:87:0x036a, B:89:0x038f, B:91:0x0397, B:92:0x039f, B:94:0x03a5, B:98:0x037b, B:101:0x0340, B:106:0x02fa, B:107:0x01ab, B:109:0x01d6, B:110:0x01e5, B:112:0x01ec, B:114:0x01f2, B:116:0x01fc, B:118:0x0206, B:120:0x020c, B:122:0x0212, B:124:0x0217, B:127:0x0235, B:131:0x023a, B:132:0x024e, B:133:0x025e, B:134:0x026e, B:135:0x03d7, B:137:0x040e, B:138:0x0411, B:139:0x0434, B:141:0x043a, B:142:0x013c, B:143:0x0128, B:145:0x00e3, B:148:0x00f1, B:150:0x0100, B:152:0x010a, B:156:0x0112), top: B:30:0x00c1, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x013c A[Catch: all -> 0x0467, TryCatch #2 {all -> 0x0467, blocks: (B:31:0x00c1, B:33:0x00d3, B:37:0x0115, B:39:0x0122, B:40:0x012b, B:42:0x0130, B:44:0x0149, B:47:0x015e, B:49:0x0183, B:52:0x018b, B:54:0x019a, B:55:0x027f, B:57:0x02ab, B:58:0x02ae, B:60:0x02d6, B:64:0x03ae, B:65:0x03b1, B:66:0x0458, B:71:0x02eb, B:73:0x030e, B:75:0x0316, B:77:0x0320, B:81:0x0333, B:82:0x034a, B:85:0x0356, B:87:0x036a, B:89:0x038f, B:91:0x0397, B:92:0x039f, B:94:0x03a5, B:98:0x037b, B:101:0x0340, B:106:0x02fa, B:107:0x01ab, B:109:0x01d6, B:110:0x01e5, B:112:0x01ec, B:114:0x01f2, B:116:0x01fc, B:118:0x0206, B:120:0x020c, B:122:0x0212, B:124:0x0217, B:127:0x0235, B:131:0x023a, B:132:0x024e, B:133:0x025e, B:134:0x026e, B:135:0x03d7, B:137:0x040e, B:138:0x0411, B:139:0x0434, B:141:0x043a, B:142:0x013c, B:143:0x0128, B:145:0x00e3, B:148:0x00f1, B:150:0x0100, B:152:0x010a, B:156:0x0112), top: B:30:0x00c1, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0128 A[Catch: all -> 0x0467, TryCatch #2 {all -> 0x0467, blocks: (B:31:0x00c1, B:33:0x00d3, B:37:0x0115, B:39:0x0122, B:40:0x012b, B:42:0x0130, B:44:0x0149, B:47:0x015e, B:49:0x0183, B:52:0x018b, B:54:0x019a, B:55:0x027f, B:57:0x02ab, B:58:0x02ae, B:60:0x02d6, B:64:0x03ae, B:65:0x03b1, B:66:0x0458, B:71:0x02eb, B:73:0x030e, B:75:0x0316, B:77:0x0320, B:81:0x0333, B:82:0x034a, B:85:0x0356, B:87:0x036a, B:89:0x038f, B:91:0x0397, B:92:0x039f, B:94:0x03a5, B:98:0x037b, B:101:0x0340, B:106:0x02fa, B:107:0x01ab, B:109:0x01d6, B:110:0x01e5, B:112:0x01ec, B:114:0x01f2, B:116:0x01fc, B:118:0x0206, B:120:0x020c, B:122:0x0212, B:124:0x0217, B:127:0x0235, B:131:0x023a, B:132:0x024e, B:133:0x025e, B:134:0x026e, B:135:0x03d7, B:137:0x040e, B:138:0x0411, B:139:0x0434, B:141:0x043a, B:142:0x013c, B:143:0x0128, B:145:0x00e3, B:148:0x00f1, B:150:0x0100, B:152:0x010a, B:156:0x0112), top: B:30:0x00c1, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0122 A[Catch: all -> 0x0467, TryCatch #2 {all -> 0x0467, blocks: (B:31:0x00c1, B:33:0x00d3, B:37:0x0115, B:39:0x0122, B:40:0x012b, B:42:0x0130, B:44:0x0149, B:47:0x015e, B:49:0x0183, B:52:0x018b, B:54:0x019a, B:55:0x027f, B:57:0x02ab, B:58:0x02ae, B:60:0x02d6, B:64:0x03ae, B:65:0x03b1, B:66:0x0458, B:71:0x02eb, B:73:0x030e, B:75:0x0316, B:77:0x0320, B:81:0x0333, B:82:0x034a, B:85:0x0356, B:87:0x036a, B:89:0x038f, B:91:0x0397, B:92:0x039f, B:94:0x03a5, B:98:0x037b, B:101:0x0340, B:106:0x02fa, B:107:0x01ab, B:109:0x01d6, B:110:0x01e5, B:112:0x01ec, B:114:0x01f2, B:116:0x01fc, B:118:0x0206, B:120:0x020c, B:122:0x0212, B:124:0x0217, B:127:0x0235, B:131:0x023a, B:132:0x024e, B:133:0x025e, B:134:0x026e, B:135:0x03d7, B:137:0x040e, B:138:0x0411, B:139:0x0434, B:141:0x043a, B:142:0x013c, B:143:0x0128, B:145:0x00e3, B:148:0x00f1, B:150:0x0100, B:152:0x010a, B:156:0x0112), top: B:30:0x00c1, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0130 A[Catch: all -> 0x0467, TryCatch #2 {all -> 0x0467, blocks: (B:31:0x00c1, B:33:0x00d3, B:37:0x0115, B:39:0x0122, B:40:0x012b, B:42:0x0130, B:44:0x0149, B:47:0x015e, B:49:0x0183, B:52:0x018b, B:54:0x019a, B:55:0x027f, B:57:0x02ab, B:58:0x02ae, B:60:0x02d6, B:64:0x03ae, B:65:0x03b1, B:66:0x0458, B:71:0x02eb, B:73:0x030e, B:75:0x0316, B:77:0x0320, B:81:0x0333, B:82:0x034a, B:85:0x0356, B:87:0x036a, B:89:0x038f, B:91:0x0397, B:92:0x039f, B:94:0x03a5, B:98:0x037b, B:101:0x0340, B:106:0x02fa, B:107:0x01ab, B:109:0x01d6, B:110:0x01e5, B:112:0x01ec, B:114:0x01f2, B:116:0x01fc, B:118:0x0206, B:120:0x020c, B:122:0x0212, B:124:0x0217, B:127:0x0235, B:131:0x023a, B:132:0x024e, B:133:0x025e, B:134:0x026e, B:135:0x03d7, B:137:0x040e, B:138:0x0411, B:139:0x0434, B:141:0x043a, B:142:0x013c, B:143:0x0128, B:145:0x00e3, B:148:0x00f1, B:150:0x0100, B:152:0x010a, B:156:0x0112), top: B:30:0x00c1, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0149 A[Catch: all -> 0x0467, TRY_LEAVE, TryCatch #2 {all -> 0x0467, blocks: (B:31:0x00c1, B:33:0x00d3, B:37:0x0115, B:39:0x0122, B:40:0x012b, B:42:0x0130, B:44:0x0149, B:47:0x015e, B:49:0x0183, B:52:0x018b, B:54:0x019a, B:55:0x027f, B:57:0x02ab, B:58:0x02ae, B:60:0x02d6, B:64:0x03ae, B:65:0x03b1, B:66:0x0458, B:71:0x02eb, B:73:0x030e, B:75:0x0316, B:77:0x0320, B:81:0x0333, B:82:0x034a, B:85:0x0356, B:87:0x036a, B:89:0x038f, B:91:0x0397, B:92:0x039f, B:94:0x03a5, B:98:0x037b, B:101:0x0340, B:106:0x02fa, B:107:0x01ab, B:109:0x01d6, B:110:0x01e5, B:112:0x01ec, B:114:0x01f2, B:116:0x01fc, B:118:0x0206, B:120:0x020c, B:122:0x0212, B:124:0x0217, B:127:0x0235, B:131:0x023a, B:132:0x024e, B:133:0x025e, B:134:0x026e, B:135:0x03d7, B:137:0x040e, B:138:0x0411, B:139:0x0434, B:141:0x043a, B:142:0x013c, B:143:0x0128, B:145:0x00e3, B:148:0x00f1, B:150:0x0100, B:152:0x010a, B:156:0x0112), top: B:30:0x00c1, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02ab A[Catch: all -> 0x0467, TryCatch #2 {all -> 0x0467, blocks: (B:31:0x00c1, B:33:0x00d3, B:37:0x0115, B:39:0x0122, B:40:0x012b, B:42:0x0130, B:44:0x0149, B:47:0x015e, B:49:0x0183, B:52:0x018b, B:54:0x019a, B:55:0x027f, B:57:0x02ab, B:58:0x02ae, B:60:0x02d6, B:64:0x03ae, B:65:0x03b1, B:66:0x0458, B:71:0x02eb, B:73:0x030e, B:75:0x0316, B:77:0x0320, B:81:0x0333, B:82:0x034a, B:85:0x0356, B:87:0x036a, B:89:0x038f, B:91:0x0397, B:92:0x039f, B:94:0x03a5, B:98:0x037b, B:101:0x0340, B:106:0x02fa, B:107:0x01ab, B:109:0x01d6, B:110:0x01e5, B:112:0x01ec, B:114:0x01f2, B:116:0x01fc, B:118:0x0206, B:120:0x020c, B:122:0x0212, B:124:0x0217, B:127:0x0235, B:131:0x023a, B:132:0x024e, B:133:0x025e, B:134:0x026e, B:135:0x03d7, B:137:0x040e, B:138:0x0411, B:139:0x0434, B:141:0x043a, B:142:0x013c, B:143:0x0128, B:145:0x00e3, B:148:0x00f1, B:150:0x0100, B:152:0x010a, B:156:0x0112), top: B:30:0x00c1, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02d6 A[Catch: all -> 0x0467, TRY_LEAVE, TryCatch #2 {all -> 0x0467, blocks: (B:31:0x00c1, B:33:0x00d3, B:37:0x0115, B:39:0x0122, B:40:0x012b, B:42:0x0130, B:44:0x0149, B:47:0x015e, B:49:0x0183, B:52:0x018b, B:54:0x019a, B:55:0x027f, B:57:0x02ab, B:58:0x02ae, B:60:0x02d6, B:64:0x03ae, B:65:0x03b1, B:66:0x0458, B:71:0x02eb, B:73:0x030e, B:75:0x0316, B:77:0x0320, B:81:0x0333, B:82:0x034a, B:85:0x0356, B:87:0x036a, B:89:0x038f, B:91:0x0397, B:92:0x039f, B:94:0x03a5, B:98:0x037b, B:101:0x0340, B:106:0x02fa, B:107:0x01ab, B:109:0x01d6, B:110:0x01e5, B:112:0x01ec, B:114:0x01f2, B:116:0x01fc, B:118:0x0206, B:120:0x020c, B:122:0x0212, B:124:0x0217, B:127:0x0235, B:131:0x023a, B:132:0x024e, B:133:0x025e, B:134:0x026e, B:135:0x03d7, B:137:0x040e, B:138:0x0411, B:139:0x0434, B:141:0x043a, B:142:0x013c, B:143:0x0128, B:145:0x00e3, B:148:0x00f1, B:150:0x0100, B:152:0x010a, B:156:0x0112), top: B:30:0x00c1, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x03ae A[Catch: all -> 0x0467, TryCatch #2 {all -> 0x0467, blocks: (B:31:0x00c1, B:33:0x00d3, B:37:0x0115, B:39:0x0122, B:40:0x012b, B:42:0x0130, B:44:0x0149, B:47:0x015e, B:49:0x0183, B:52:0x018b, B:54:0x019a, B:55:0x027f, B:57:0x02ab, B:58:0x02ae, B:60:0x02d6, B:64:0x03ae, B:65:0x03b1, B:66:0x0458, B:71:0x02eb, B:73:0x030e, B:75:0x0316, B:77:0x0320, B:81:0x0333, B:82:0x034a, B:85:0x0356, B:87:0x036a, B:89:0x038f, B:91:0x0397, B:92:0x039f, B:94:0x03a5, B:98:0x037b, B:101:0x0340, B:106:0x02fa, B:107:0x01ab, B:109:0x01d6, B:110:0x01e5, B:112:0x01ec, B:114:0x01f2, B:116:0x01fc, B:118:0x0206, B:120:0x020c, B:122:0x0212, B:124:0x0217, B:127:0x0235, B:131:0x023a, B:132:0x024e, B:133:0x025e, B:134:0x026e, B:135:0x03d7, B:137:0x040e, B:138:0x0411, B:139:0x0434, B:141:0x043a, B:142:0x013c, B:143:0x0128, B:145:0x00e3, B:148:0x00f1, B:150:0x0100, B:152:0x010a, B:156:0x0112), top: B:30:0x00c1, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void zzai(com.google.android.gms.measurement.internal.zzr r35) {
        /*
            Method dump skipped, instructions count: 1136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzpg.zzai(com.google.android.gms.measurement.internal.zzr):void");
    }

    final void zzaj(zzr zzrVar) {
        zzaX().zzg();
        zzu();
        Preconditions.checkNotNull(zzrVar);
        String str = zzrVar.zza;
        Preconditions.checkNotEmpty(str);
        int i = 0;
        if (zzd().zzp(null, zzfy.zzay)) {
            long currentTimeMillis = zzba().currentTimeMillis();
            int zzm = zzd().zzm(null, zzfy.zzah);
            zzd();
            long zzF = currentTimeMillis - zzal.zzF();
            while (i < zzm && zzaH(null, zzF)) {
                i++;
            }
        } else {
            zzd();
            long zzH = zzal.zzH();
            while (i < zzH && zzaH(str, 0L)) {
                i++;
            }
        }
        if (zzd().zzp(null, zzfy.zzaz)) {
            zzaX().zzg();
            zzaw();
        }
        if (this.zzl.zzc(str, com.google.android.gms.internal.measurement.zzin.zzb(zzrVar.zzE))) {
            zzaW().zzk().zzb("[sgtm] Going background, trigger client side upload. appId", str);
            zzN(str, zzba().currentTimeMillis());
        }
    }

    final void zzak(zzah zzahVar) {
        zzr zzaP = zzaP((String) Preconditions.checkNotNull(zzahVar.zza));
        if (zzaP != null) {
            zzal(zzahVar, zzaP);
        }
    }

    final void zzal(zzah zzahVar, zzr zzrVar) {
        Preconditions.checkNotNull(zzahVar);
        Preconditions.checkNotEmpty(zzahVar.zza);
        Preconditions.checkNotNull(zzahVar.zzb);
        Preconditions.checkNotNull(zzahVar.zzc);
        Preconditions.checkNotEmpty(zzahVar.zzc.zzb);
        zzaX().zzg();
        zzu();
        if (zzaS(zzrVar)) {
            if (!zzrVar.zzh) {
                zzap(zzrVar);
                return;
            }
            zzah zzahVar2 = new zzah(zzahVar);
            boolean z = false;
            zzahVar2.zze = false;
            zzj().zzb();
            try {
                zzah zzq = zzj().zzq((String) Preconditions.checkNotNull(zzahVar2.zza), zzahVar2.zzc.zzb);
                if (zzq != null && !zzq.zzb.equals(zzahVar2.zzb)) {
                    zzaW().zze().zzd("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.zzn.zzl().zzc(zzahVar2.zzc.zzb), zzahVar2.zzb, zzq.zzb);
                }
                if (zzq != null && zzq.zze) {
                    zzahVar2.zzb = zzq.zzb;
                    zzahVar2.zzd = zzq.zzd;
                    zzahVar2.zzh = zzq.zzh;
                    zzahVar2.zzf = zzq.zzf;
                    zzahVar2.zzi = zzq.zzi;
                    zzahVar2.zze = true;
                    zzpl zzplVar = zzahVar2.zzc;
                    zzahVar2.zzc = new zzpl(zzplVar.zzb, zzq.zzc.zzc, zzplVar.zza(), zzq.zzc.zzf);
                } else if (TextUtils.isEmpty(zzahVar2.zzf)) {
                    zzpl zzplVar2 = zzahVar2.zzc;
                    zzahVar2.zzc = new zzpl(zzplVar2.zzb, zzahVar2.zzd, zzplVar2.zza(), zzahVar2.zzc.zzf);
                    zzahVar2.zze = true;
                    z = true;
                }
                if (zzahVar2.zze) {
                    zzpl zzplVar3 = zzahVar2.zzc;
                    zzpn zzpnVar = new zzpn((String) Preconditions.checkNotNull(zzahVar2.zza), zzahVar2.zzb, zzplVar3.zzb, zzplVar3.zzc, Preconditions.checkNotNull(zzplVar3.zza()));
                    if (zzj().zzl(zzpnVar)) {
                        zzaW().zzj().zzd("User property updated immediately", zzahVar2.zza, this.zzn.zzl().zzc(zzpnVar.zzc), zzpnVar.zze);
                    } else {
                        zzaW().zzb().zzd("(2)Too many active user properties, ignoring", zzgu.zzl(zzahVar2.zza), this.zzn.zzl().zzc(zzpnVar.zzc), zzpnVar.zze);
                    }
                    if (z && zzahVar2.zzi != null) {
                        zzH(new zzbh(zzahVar2.zzi, zzahVar2.zzd, 0L), zzrVar);
                    }
                }
                if (zzj().zzp(zzahVar2)) {
                    zzaW().zzj().zzd("Conditional property added", zzahVar2.zza, this.zzn.zzl().zzc(zzahVar2.zzc.zzb), zzahVar2.zzc.zza());
                } else {
                    zzaW().zzb().zzd("Too many conditional properties, ignoring", zzgu.zzl(zzahVar2.zza), this.zzn.zzl().zzc(zzahVar2.zzc.zzb), zzahVar2.zzc.zza());
                }
                zzj().zzc();
            } finally {
                zzj().zzd();
            }
        }
    }

    final void zzam(zzah zzahVar) {
        zzr zzaP = zzaP((String) Preconditions.checkNotNull(zzahVar.zza));
        if (zzaP != null) {
            zzan(zzahVar, zzaP);
        }
    }

    final void zzan(zzah zzahVar, zzr zzrVar) {
        Preconditions.checkNotNull(zzahVar);
        Preconditions.checkNotEmpty(zzahVar.zza);
        Preconditions.checkNotNull(zzahVar.zzc);
        Preconditions.checkNotEmpty(zzahVar.zzc.zzb);
        zzaX().zzg();
        zzu();
        if (zzaS(zzrVar)) {
            if (!zzrVar.zzh) {
                zzap(zzrVar);
                return;
            }
            zzj().zzb();
            try {
                zzap(zzrVar);
                String str = (String) Preconditions.checkNotNull(zzahVar.zza);
                zzah zzq = zzj().zzq(str, zzahVar.zzc.zzb);
                if (zzq != null) {
                    zzaW().zzj().zzc("Removing conditional user property", zzahVar.zza, this.zzn.zzl().zzc(zzahVar.zzc.zzb));
                    zzj().zzr(str, zzahVar.zzc.zzb);
                    if (zzq.zze) {
                        zzj().zzk(str, zzahVar.zzc.zzb);
                    }
                    zzbh zzbhVar = zzahVar.zzk;
                    if (zzbhVar != null) {
                        zzbf zzbfVar = zzbhVar.zzb;
                        zzH((zzbh) Preconditions.checkNotNull(zzt().zzaf(str, ((zzbh) Preconditions.checkNotNull(zzbhVar)).zza, zzbfVar != null ? zzbfVar.zzf() : null, zzq.zzb, zzbhVar.zzd, zzbhVar.zze, true, true)), zzrVar);
                    }
                } else {
                    zzaW().zze().zzc("Conditional user property doesn't exist", zzgu.zzl(zzahVar.zza), this.zzn.zzl().zzc(zzahVar.zzc.zzb));
                }
                zzj().zzc();
            } finally {
                zzj().zzd();
            }
        }
    }

    final void zzao(zzr zzrVar, long j) {
        zzh zzu = zzj().zzu((String) Preconditions.checkNotNull(zzrVar.zza));
        if (zzu != null && zzt().zzD(zzrVar.zzb, zzu.zzf())) {
            zzaW().zze().zzb("New GMP App Id passed in. Removing cached database data. appId", zzgu.zzl(zzu.zzc()));
            zzaw zzj = zzj();
            String zzc = zzu.zzc();
            zzj.zzay();
            zzj.zzg();
            Preconditions.checkNotEmpty(zzc);
            try {
                SQLiteDatabase zze = zzj.zze();
                String[] strArr = {zzc};
                int delete = zze.delete("events", "app_id=?", strArr) + zze.delete("user_attributes", "app_id=?", strArr) + zze.delete("conditional_properties", "app_id=?", strArr) + zze.delete("apps", "app_id=?", strArr) + zze.delete("raw_events", "app_id=?", strArr) + zze.delete("raw_events_metadata", "app_id=?", strArr) + zze.delete("event_filters", "app_id=?", strArr) + zze.delete("property_filters", "app_id=?", strArr) + zze.delete("audience_filter_values", "app_id=?", strArr) + zze.delete("consent_settings", "app_id=?", strArr) + zze.delete("default_event_params", "app_id=?", strArr) + zze.delete("trigger_uris", "app_id=?", strArr) + zze.delete("diagnostic_signals", "app_id=?", strArr);
                zzahh.zza();
                zzic zzicVar = zzj.zzu;
                if (zzicVar.zzc().zzp(null, zzfy.zzbc)) {
                    delete += zze.delete("no_data_mode_events", "app_id=?", strArr);
                }
                if (delete > 0) {
                    zzicVar.zzaW().zzk().zzc("Deleted application data. app, records", zzc, Integer.valueOf(delete));
                }
            } catch (SQLiteException e) {
                zzj.zzu.zzaW().zzb().zzc("Error deleting application data. appId, error", zzgu.zzl(zzc), e);
            }
            zzu = null;
        }
        if (zzu != null) {
            boolean z = (zzu.zzt() == -2147483648L || zzu.zzt() == zzrVar.zzj) ? false : true;
            String zzr = zzu.zzr();
            if (z || ((zzu.zzt() != -2147483648L || zzr == null || zzr.equals(zzrVar.zzc)) ? false : true)) {
                Bundle bundle = new Bundle();
                bundle.putString("_pv", zzr);
                zzbh zzbhVar = new zzbh("_au", new zzbf(bundle), "auto", j, 0L);
                if (zzd().zzp(null, zzfy.zzaX)) {
                    zzE(zzbhVar, zzrVar);
                } else {
                    zzF(zzbhVar, zzrVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final com.google.android.gms.measurement.internal.zzh zzap(com.google.android.gms.measurement.internal.zzr r13) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzpg.zzap(com.google.android.gms.measurement.internal.zzr):com.google.android.gms.measurement.internal.zzh");
    }

    final String zzaq(zzr zzrVar) {
        try {
            return (String) zzaX().zzh(new zzoz(this, zzrVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            zzaW().zzb().zzc("Failed to get app instance id. appId", zzgu.zzl(zzrVar.zza), e);
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:4|(2:6|(1:(7:36|37|38|39|(2:41|(4:42|(1:44)|45|(1:48)(1:47)))(0)|(1:51)|52)(3:11|(13:14|15|16|17|18|19|20|21|22|23|25|26|12)|35)))|61|37|38|39|(0)(0)|(0)|52) */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x014d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x014e, code lost:
    
        r3.zzu.zzaW().zzb().zzc("Error querying trigger uris. appId", com.google.android.gms.measurement.internal.zzgu.zzl(r1), r0);
        r0 = java.util.Collections.emptyList();
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0167  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.util.List zzar(com.google.android.gms.measurement.internal.zzr r21, android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzpg.zzar(com.google.android.gms.measurement.internal.zzr, android.os.Bundle):java.util.List");
    }

    final void zzas(String str, zzaf zzafVar) {
        zzaX().zzg();
        zzu();
        zzaw zzj = zzj();
        long j = zzafVar.zza;
        zzpj zzB = zzj.zzB(j);
        if (zzB == null) {
            zzaW().zze().zzc("[sgtm] Queued batch doesn't exist. appId, rowId", str, Long.valueOf(j));
            return;
        }
        String zze = zzB.zze();
        if (zzafVar.zzb != zzlr.SUCCESS.zza()) {
            if (zzafVar.zzb == zzlr.BACKOFF.zza()) {
                Map map = this.zzF;
                zzpe zzpeVar = (zzpe) map.get(zze);
                if (zzpeVar == null) {
                    zzpeVar = new zzpe(this);
                    map.put(zze, zzpeVar);
                } else {
                    zzpeVar.zza();
                }
                zzaW().zzk().zzd("[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds", str, zze, Long.valueOf((zzpeVar.zzc() - zzba().currentTimeMillis()) / 1000));
            }
            zzaw zzj2 = zzj();
            Long valueOf = Long.valueOf(zzafVar.zza);
            zzj2.zzK(valueOf);
            zzaW().zzk().zzc("[sgtm] increased batch retry count after failed client upload. appId, rowId", str, valueOf);
            return;
        }
        Map map2 = this.zzF;
        if (map2.containsKey(zze)) {
            map2.remove(zze);
        }
        zzaw zzj3 = zzj();
        Long valueOf2 = Long.valueOf(j);
        zzj3.zzE(valueOf2);
        zzaW().zzk().zzc("[sgtm] queued batch deleted after successful client upload. appId, rowId", str, valueOf2);
        long j2 = zzafVar.zzc;
        if (j2 > 0) {
            zzaw zzj4 = zzj();
            zzj4.zzg();
            zzj4.zzay();
            Long valueOf3 = Long.valueOf(j2);
            Preconditions.checkNotNull(valueOf3);
            ContentValues contentValues = new ContentValues();
            contentValues.put("upload_type", Integer.valueOf(zzls.GOOGLE_SIGNAL.zza()));
            zzic zzicVar = zzj4.zzu;
            contentValues.put(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, Long.valueOf(zzicVar.zzba().currentTimeMillis()));
            try {
                if (zzj4.zze().update("upload_queue", contentValues, "rowid=? AND app_id=? AND upload_type=?", new String[]{String.valueOf(j2), str, String.valueOf(zzls.GOOGLE_SIGNAL_PENDING.zza())}) != 1) {
                    zzicVar.zzaW().zze().zzc("Google Signal pending batch not updated. appId, rowId", str, valueOf3);
                }
                zzaW().zzk().zzc("[sgtm] queued Google Signal batch updated. appId, signalRowId", str, Long.valueOf(zzafVar.zzc));
                zzP(str);
            } catch (SQLiteException e) {
                zzj4.zzu.zzaW().zzb().zzd("Failed to update google Signal pending batch. appid, rowId", str, Long.valueOf(j2), e);
                throw e;
            }
        }
    }

    final void zzat(boolean z) {
        zzaM();
    }

    public final void zzau(String str, zzlu zzluVar) {
        zzaX().zzg();
        String str2 = this.zzH;
        if (str2 == null || str2.equals(str) || zzluVar != null) {
            this.zzH = str;
            this.zzG = zzluVar;
        }
    }

    final /* synthetic */ void zzav(zzph zzphVar) {
        zzaX().zzg();
        this.zzm = new zzhk(this);
        zzaw zzawVar = new zzaw(this);
        zzawVar.zzaz();
        this.zze = zzawVar;
        zzd().zza((zzak) Preconditions.checkNotNull(this.zzc));
        zznn zznnVar = new zznn(this);
        zznnVar.zzaz();
        this.zzk = zznnVar;
        zzad zzadVar = new zzad(this);
        zzadVar.zzaz();
        this.zzh = zzadVar;
        zzlp zzlpVar = new zzlp(this);
        zzlpVar.zzaz();
        this.zzj = zzlpVar;
        zzok zzokVar = new zzok(this);
        zzokVar.zzaz();
        this.zzg = zzokVar;
        this.zzf = new zzhb(this);
        if (this.zzs != this.zzt) {
            zzaW().zzb().zzc("Not all upload components initialized", Integer.valueOf(this.zzs), Integer.valueOf(this.zzt));
        }
        this.zzo.set(true);
        zzaW().zzk().zza("UploadController is now fully initialized");
    }

    final /* synthetic */ zzic zzay() {
        return this.zzn;
    }

    final /* synthetic */ Deque zzaz() {
        return this.zzr;
    }

    @Override // com.google.android.gms.measurement.internal.zzjg
    public final Clock zzba() {
        return ((zzic) Preconditions.checkNotNull(this.zzn)).zzba();
    }

    protected final void zzc() {
        zzaX().zzg();
        zzj().zzI();
        zzaw zzj = zzj();
        zzj.zzg();
        zzj.zzay();
        if (zzj.zzai()) {
            zzfx zzfxVar = zzfy.zzau;
            if (((Long) zzfxVar.zzb(null)).longValue() != 0) {
                SQLiteDatabase zze = zzj.zze();
                zzic zzicVar = zzj.zzu;
                int delete = zze.delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", new String[]{String.valueOf(zzicVar.zzba().currentTimeMillis()), String.valueOf(zzfxVar.zzb(null))});
                if (delete > 0) {
                    zzicVar.zzaW().zzk().zzb("Deleted stale trigger uris. rowsDeleted", Integer.valueOf(delete));
                }
            }
        }
        if (this.zzk.zzd.zza() == 0) {
            this.zzk.zzd.zzb(zzba().currentTimeMillis());
        }
        zzaM();
    }

    public final zzal zzd() {
        return ((zzic) Preconditions.checkNotNull(this.zzn)).zzc();
    }

    public final zzou zzf() {
        return this.zzl;
    }

    public final zzht zzh() {
        zzht zzhtVar = this.zzc;
        zzaT(zzhtVar);
        return zzhtVar;
    }

    public final zzgz zzi() {
        zzgz zzgzVar = this.zzd;
        zzaT(zzgzVar);
        return zzgzVar;
    }

    public final zzaw zzj() {
        zzaw zzawVar = this.zze;
        zzaT(zzawVar);
        return zzawVar;
    }

    public final zzhb zzk() {
        zzhb zzhbVar = this.zzf;
        if (zzhbVar != null) {
            return zzhbVar;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    public final zzok zzl() {
        zzok zzokVar = this.zzg;
        zzaT(zzokVar);
        return zzokVar;
    }

    public final zzad zzm() {
        zzad zzadVar = this.zzh;
        zzaT(zzadVar);
        return zzadVar;
    }

    public final zzlp zzn() {
        zzlp zzlpVar = this.zzj;
        zzaT(zzlpVar);
        return zzlpVar;
    }

    public final zzpk zzp() {
        zzpk zzpkVar = this.zzi;
        zzaT(zzpkVar);
        return zzpkVar;
    }

    public final zznn zzq() {
        return this.zzk;
    }

    public final zzgn zzs() {
        return this.zzn.zzl();
    }

    public final zzpp zzt() {
        return ((zzic) Preconditions.checkNotNull(this.zzn)).zzk();
    }

    final void zzu() {
        if (!this.zzo.get()) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    final void zzv(zzr zzrVar) {
        zzaX().zzg();
        zzu();
        String str = zzrVar.zza;
        Preconditions.checkNotEmpty(str);
        zzjl zzf = zzjl.zzf(zzrVar.zzs, zzrVar.zzx);
        zzB(str);
        zzaW().zzk().zzc("Setting storage consent for package", str, zzf);
        zzA(str, zzf);
    }

    final void zzw(zzr zzrVar) {
        zzaX().zzg();
        zzu();
        String str = zzrVar.zza;
        Preconditions.checkNotEmpty(str);
        zzba zzg = zzba.zzg(zzrVar.zzy);
        zzaW().zzk().zzc("Setting DMA consent for package", str, zzg);
        zzaX().zzg();
        zzu();
        zzji zzc = zzba.zzh(zzy(str), 100).zzc();
        this.zzD.put(str, zzg);
        zzj().zzad(str, zzg);
        zzji zzc2 = zzba.zzh(zzy(str), 100).zzc();
        zzaX().zzg();
        zzu();
        zzji zzjiVar = zzji.DENIED;
        boolean z = zzc == zzjiVar && zzc2 == zzji.GRANTED;
        boolean z2 = zzc == zzji.GRANTED && zzc2 == zzjiVar;
        if (z || z2) {
            zzaW().zzk().zzb("Generated _dcu event for", str);
            Bundle bundle = new Bundle();
            if (zzj().zzw(zzC(), str, false, false, false, false, false, false, false).zzf < zzd().zzm(str, zzfy.zzal)) {
                bundle.putLong("_r", 1L);
                zzaW().zzk().zzc("_dcu realtime event count", str, Long.valueOf(zzj().zzw(zzC(), str, false, false, false, false, false, true, false).zzf));
            }
            this.zzK.zza(str, "_dcu", bundle);
        }
    }

    final zzba zzx(String str) {
        zzaX().zzg();
        zzu();
        Map map = this.zzD;
        zzba zzbaVar = (zzba) map.get(str);
        if (zzbaVar != null) {
            return zzbaVar;
        }
        zzba zzab = zzj().zzab(str);
        map.put(str, zzab);
        return zzab;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final Bundle zzy(String str) {
        zzaX().zzg();
        zzu();
        if (zzh().zzy(str) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        zzjl zzB = zzB(str);
        bundle.putAll(zzB.zzn());
        bundle.putAll(zzz(str, zzx(str), zzB, new zzan()).zzf());
        zzpn zzm = zzj().zzm(str, "_npa");
        bundle.putString("ad_personalization", 1 != (zzm != null ? zzm.zze.equals(1L) : zzaD(str, new zzan())) ? PermissionsResponse.GRANTED_KEY : "denied");
        return bundle;
    }

    final zzba zzz(String str, zzba zzbaVar, zzjl zzjlVar, zzan zzanVar) {
        zzji zzjiVar;
        int i = 90;
        if (zzh().zzy(str) == null) {
            if (zzbaVar.zzc() == zzji.DENIED) {
                i = zzbaVar.zzb();
                zzanVar.zzb(zzjk.AD_USER_DATA, i);
            } else {
                zzanVar.zzc(zzjk.AD_USER_DATA, zzam.FAILSAFE);
            }
            return new zzba((Boolean) false, i, (Boolean) true, "-");
        }
        zzji zzc = zzbaVar.zzc();
        zzji zzjiVar2 = zzji.GRANTED;
        if (zzc == zzjiVar2 || zzc == (zzjiVar = zzji.DENIED)) {
            i = zzbaVar.zzb();
            zzanVar.zzb(zzjk.AD_USER_DATA, i);
        } else {
            if (zzc == zzji.POLICY) {
                zzht zzhtVar = this.zzc;
                zzjk zzjkVar = zzjk.AD_USER_DATA;
                zzji zzB = zzhtVar.zzB(str, zzjkVar);
                if (zzB != zzji.UNINITIALIZED) {
                    zzanVar.zzc(zzjkVar, zzam.REMOTE_ENFORCED_DEFAULT);
                    zzc = zzB;
                }
            }
            zzht zzhtVar2 = this.zzc;
            zzjk zzjkVar2 = zzjk.AD_USER_DATA;
            zzjk zzx = zzhtVar2.zzx(str, zzjkVar2);
            zzji zzp = zzjlVar.zzp();
            boolean z = zzp == zzjiVar2 || zzp == zzjiVar;
            if (zzx == zzjk.AD_STORAGE && z) {
                zzanVar.zzc(zzjkVar2, zzam.REMOTE_DELEGATION);
                zzc = zzp;
            } else {
                zzanVar.zzc(zzjkVar2, zzam.REMOTE_DEFAULT);
                zzc = true != zzhtVar2.zzw(str, zzjkVar2) ? zzjiVar : zzjiVar2;
            }
        }
        boolean zzz = this.zzc.zzz(str);
        SortedSet zzA = zzh().zzA(str);
        if (zzc == zzji.DENIED || zzA.isEmpty()) {
            return new zzba((Boolean) false, i, Boolean.valueOf(zzz), "-");
        }
        return new zzba((Boolean) true, i, Boolean.valueOf(zzz), zzz ? TextUtils.join("", zzA) : "");
    }
}
