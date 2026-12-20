package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzmg;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.api.client.http.HttpStatusCodes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.maps.android.BuildConfig;
import java.io.ByteArrayInputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* loaded from: classes2.dex */
public final class zzkp extends zzgj {
    public static final /* synthetic */ int zza = 0;
    private static final String[] zzb = {"firebase_", "google_", "ga_"};
    private static final String[] zzc = {"_err"};
    private SecureRandom zzd;
    private final AtomicLong zze;
    private int zzf;
    private Integer zzg;

    zzkp(zzfp zzfpVar) {
        super(zzfpVar);
        this.zzg = null;
        this.zze = new AtomicLong(0L);
    }

    static MessageDigest zzN() {
        MessageDigest messageDigest;
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }

    @VisibleForTesting
    static long zzO(byte[] bArr) {
        Preconditions.checkNotNull(bArr);
        int length = bArr.length;
        int i10 = 0;
        Preconditions.checkState(length > 0);
        long j10 = 0;
        for (int i11 = length - 1; i11 >= 0 && i11 >= bArr.length - 8; i11--) {
            j10 += (bArr[i11] & 255) << i10;
            i10 += 8;
        }
        return j10;
    }

    static boolean zzP(Context context, boolean z10) {
        Preconditions.checkNotNull(context);
        return zzar(context, Build.VERSION.SDK_INT >= 24 ? "com.google.android.gms.measurement.AppMeasurementJobService" : "com.google.android.gms.measurement.AppMeasurementService");
    }

    static boolean zzR(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    static boolean zzS(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        return str.equals(str2);
    }

    public static boolean zzY(String str) {
        return !zzc[0].equals(str);
    }

    public static ArrayList<Bundle> zzak(List<zzaa> list) {
        if (list == null) {
            return new ArrayList<>(0);
        }
        ArrayList<Bundle> arrayList = new ArrayList<>(list.size());
        for (zzaa zzaaVar : list) {
            Bundle bundle = new Bundle();
            bundle.putString("app_id", zzaaVar.zza);
            bundle.putString("origin", zzaaVar.zzb);
            bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, zzaaVar.zzd);
            bundle.putString(AppMeasurementSdk.ConditionalUserProperty.NAME, zzaaVar.zzc.zzb);
            zzgl.zza(bundle, zzaaVar.zzc.zza());
            bundle.putBoolean(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, zzaaVar.zze);
            String str = zzaaVar.zzf;
            if (str != null) {
                bundle.putString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, str);
            }
            zzas zzasVar = zzaaVar.zzg;
            if (zzasVar != null) {
                bundle.putString(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, zzasVar.zza);
                zzaq zzaqVar = zzaaVar.zzg.zzb;
                if (zzaqVar != null) {
                    bundle.putBundle(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, zzaqVar.zzf());
                }
            }
            bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, zzaaVar.zzh);
            zzas zzasVar2 = zzaaVar.zzi;
            if (zzasVar2 != null) {
                bundle.putString(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, zzasVar2.zza);
                zzaq zzaqVar2 = zzaaVar.zzi.zzb;
                if (zzaqVar2 != null) {
                    bundle.putBundle(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, zzaqVar2.zzf());
                }
            }
            bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, zzaaVar.zzc.zzc);
            bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, zzaaVar.zzj);
            zzas zzasVar3 = zzaaVar.zzk;
            if (zzasVar3 != null) {
                bundle.putString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, zzasVar3.zza);
                zzaq zzaqVar3 = zzaaVar.zzk.zzb;
                if (zzaqVar3 != null) {
                    bundle.putBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, zzaqVar3.zzf());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    static boolean zzam(Context context) {
        ActivityInfo receiverInfo;
        Preconditions.checkNotNull(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) != null) {
                if (receiverInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    static final boolean zzan(Bundle bundle, int i10) {
        if (bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i10);
        return true;
    }

    @VisibleForTesting
    static final boolean zzao(String str) {
        Preconditions.checkNotNull(str);
        return str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$");
    }

    private final Object zzap(int i10, Object obj, boolean z10, boolean z11) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return zzC(String.valueOf(obj), i10, z10);
        }
        if (!z11 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle zzU = zzU((Bundle) parcelable);
                if (!zzU.isEmpty()) {
                    arrayList.add(zzU);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    private final int zzaq(String str) {
        if ("_ldl".equals(str)) {
            this.zzs.zzc();
            return 2048;
        }
        if ("_id".equals(str)) {
            this.zzs.zzc();
            return 256;
        }
        if (this.zzs.zzc().zzn(null, zzea.zzae) && "_lgclid".equals(str)) {
            this.zzs.zzc();
            return 100;
        }
        this.zzs.zzc();
        return 36;
    }

    private static boolean zzar(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) != null) {
                if (serviceInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    private static boolean zzas(String str, String[] strArr) {
        Preconditions.checkNotNull(strArr);
        for (String str2 : strArr) {
            if (zzS(str, str2)) {
                return true;
            }
        }
        return false;
    }

    static boolean zzh(String str) {
        Preconditions.checkNotEmpty(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    final boolean zzA(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str)) {
            if (zzao(str)) {
                return true;
            }
            if (this.zzs.zzq()) {
                this.zzs.zzau().zzd().zzb("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", zzem.zzl(str));
            }
            return false;
        }
        zzmg.zzb();
        if (this.zzs.zzc().zzn(null, zzea.zzag) && !TextUtils.isEmpty(str3)) {
            return true;
        }
        if (TextUtils.isEmpty(str2)) {
            if (this.zzs.zzq()) {
                this.zzs.zzau().zzd().zza("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
            return false;
        }
        if (zzao(str2)) {
            return true;
        }
        this.zzs.zzau().zzd().zzb("Invalid admob_app_id. Analytics disabled.", zzem.zzl(str2));
        return false;
    }

    final boolean zzB(String str, String str2, String str3, String str4) {
        boolean isEmpty = TextUtils.isEmpty(str);
        boolean isEmpty2 = TextUtils.isEmpty(str2);
        if (!isEmpty && !isEmpty2) {
            Preconditions.checkNotNull(str);
            return !str.equals(str2);
        }
        if (isEmpty && isEmpty2) {
            return (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) ? !TextUtils.isEmpty(str4) : !str3.equals(str4);
        }
        if (isEmpty) {
            return TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
        if (TextUtils.isEmpty(str4)) {
            return false;
        }
        return TextUtils.isEmpty(str3) || !str3.equals(str4);
    }

    public final String zzC(String str, int i10, boolean z10) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i10) {
            return str;
        }
        if (z10) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i10))).concat("...");
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00df A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final int zzD(String str, String str2, String str3, Object obj, Bundle bundle, List<String> list, boolean z10, boolean z11) {
        int i10;
        int i11;
        zzek zzh;
        Object obj2;
        String str4;
        int size;
        zzg();
        if (zzs(obj)) {
            if (!z11) {
                return 21;
            }
            if (!zzas(str3, zzgn.zzc)) {
                return 20;
            }
            zzjf zzy = this.zzs.zzy();
            zzy.zzg();
            zzy.zzb();
            if (zzy.zzD() && zzy.zzs.zzl().zzZ() < 200900) {
                return 25;
            }
            this.zzs.zzc();
            boolean z12 = obj instanceof Parcelable[];
            if (z12) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            }
            if (size > 200) {
                this.zzs.zzau().zzh().zzd("Parameter array is too long; discarded. Value kind, name, array length", "param", str3, Integer.valueOf(size));
                this.zzs.zzc();
                if (z12) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str3, (Parcelable[]) Arrays.copyOf(parcelableArr, HttpStatusCodes.STATUS_CODE_OK));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str3, new ArrayList<>(arrayList.subList(0, HttpStatusCodes.STATUS_CODE_OK)));
                    }
                }
                i10 = 17;
                if ((this.zzs.zzc().zzn(str, zzea.zzR) || !zzR(str2)) && !zzR(str3)) {
                    this.zzs.zzc();
                    i11 = 100;
                } else {
                    this.zzs.zzc();
                    i11 = 256;
                }
                if (!zzt("param", str3, i11, obj)) {
                    return i10;
                }
                if (!z11) {
                    return 4;
                }
                if (obj instanceof Bundle) {
                    zzz(str, str2, str3, (Bundle) obj, list, z10);
                } else if (obj instanceof Parcelable[]) {
                    for (Parcelable parcelable : (Parcelable[]) obj) {
                        if (!(parcelable instanceof Bundle)) {
                            zzh = this.zzs.zzau().zzh();
                            obj2 = parcelable.getClass();
                            str4 = "All Parcelable[] elements must be of type Bundle. Value type, name";
                            zzh.zzc(str4, obj2, str3);
                            return 4;
                        }
                        zzz(str, str2, str3, (Bundle) parcelable, list, z10);
                    }
                } else {
                    if (!(obj instanceof ArrayList)) {
                        return 4;
                    }
                    ArrayList arrayList2 = (ArrayList) obj;
                    int size2 = arrayList2.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        Object obj3 = arrayList2.get(i12);
                        if (!(obj3 instanceof Bundle)) {
                            zzh = this.zzs.zzau().zzh();
                            obj2 = obj3 != null ? obj3.getClass() : BuildConfig.TRAVIS;
                            str4 = "All ArrayList elements must be of type Bundle. Value type, name";
                            zzh.zzc(str4, obj2, str3);
                            return 4;
                        }
                        zzz(str, str2, str3, (Bundle) obj3, list, z10);
                    }
                }
                return i10;
            }
        }
        i10 = 0;
        if (this.zzs.zzc().zzn(str, zzea.zzR)) {
        }
        this.zzs.zzc();
        i11 = 100;
        if (!zzt("param", str3, i11, obj)) {
        }
    }

    final Object zzE(String str, Object obj) {
        int i10 = 256;
        if ("_ev".equals(str)) {
            this.zzs.zzc();
            return zzap(256, obj, true, true);
        }
        if (zzR(str)) {
            this.zzs.zzc();
        } else {
            this.zzs.zzc();
            i10 = 100;
        }
        return zzap(i10, obj, false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final Bundle zzF(String str, String str2, Bundle bundle, List<String> list, boolean z10) {
        int i10;
        String str3;
        boolean zzas = zzas(str2, zzgm.zzd);
        Bundle bundle2 = new Bundle(bundle);
        int zzc2 = this.zzs.zzc().zzc();
        int i11 = 0;
        for (String str4 : this.zzs.zzc().zzn(str, zzea.zzW) ? new TreeSet<>(bundle.keySet()) : bundle.keySet()) {
            if (list == null || !list.contains(str4)) {
                int zzq = z10 ? zzq(str4) : 0;
                if (zzq == 0) {
                    zzq = zzr(str4);
                }
                i10 = zzq;
            } else {
                i10 = 0;
            }
            if (i10 != 0) {
                zzI(bundle2, i10, str4, str4, i10 == 3 ? str4 : null);
                bundle2.remove(str4);
            } else {
                int zzD = zzD(str, str2, str4, bundle.get(str4), bundle2, list, z10, zzas);
                if (zzD == 17) {
                    zzI(bundle2, 17, str4, str4, Boolean.FALSE);
                } else if (zzD != 0) {
                    str3 = str4;
                    if (!"_ev".equals(str3)) {
                        zzI(bundle2, zzD, zzD == 21 ? str2 : str3, str3, bundle.get(str3));
                        bundle2.remove(str3);
                    }
                    if (!zzh(str3)) {
                        int i12 = i11 + 1;
                        if (i12 > zzc2) {
                            StringBuilder sb2 = new StringBuilder(48);
                            sb2.append("Event can't contain more than ");
                            sb2.append(zzc2);
                            sb2.append(" params");
                            this.zzs.zzau().zzd().zzc(sb2.toString(), this.zzs.zzm().zzc(str2), this.zzs.zzm().zzf(bundle));
                            zzan(bundle2, 5);
                            bundle2.remove(str3);
                        }
                        i11 = i12;
                    }
                }
                str3 = str4;
                if (!zzh(str3)) {
                }
            }
        }
        return bundle2;
    }

    final void zzG(zzen zzenVar, int i10) {
        int i11 = 0;
        for (String str : new TreeSet(zzenVar.zzd.keySet())) {
            if (zzh(str) && (i11 = i11 + 1) > i10) {
                StringBuilder sb2 = new StringBuilder(48);
                sb2.append("Event can't contain more than ");
                sb2.append(i10);
                sb2.append(" params");
                this.zzs.zzau().zzd().zzc(sb2.toString(), this.zzs.zzm().zzc(zzenVar.zza), this.zzs.zzm().zzf(zzenVar.zzd));
                zzan(zzenVar.zzd, 5);
                zzenVar.zzd.remove(str);
            }
        }
    }

    final void zzH(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                this.zzs.zzl().zzL(bundle, str, bundle2.get(str));
            }
        }
    }

    final void zzI(Bundle bundle, int i10, String str, String str2, Object obj) {
        if (zzan(bundle, i10)) {
            this.zzs.zzc();
            bundle.putString("_ev", zzC(str, 40, true));
            if (obj != null) {
                Preconditions.checkNotNull(bundle);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", String.valueOf(obj).length());
                }
            }
        }
    }

    final int zzJ(String str, Object obj) {
        return zzt("_ldl".equals(str) ? "user property referrer" : "user property", str, zzaq(str), obj) ? 0 : 7;
    }

    final Object zzK(String str, Object obj) {
        boolean equals = "_ldl".equals(str);
        int zzaq = zzaq(str);
        return equals ? zzap(zzaq, obj, true, false) : zzap(zzaq, obj, false, false);
    }

    final void zzL(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
        } else if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            this.zzs.zzau().zzh().zzc("Not putting event parameter. Invalid value type. name, type", this.zzs.zzm().zzd(str), obj != null ? obj.getClass().getSimpleName() : null);
        }
    }

    final void zzM(zzko zzkoVar, String str, int i10, String str2, String str3, int i11, boolean z10) {
        Bundle bundle = new Bundle();
        zzan(bundle, i10);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i10 == 6 || i10 == 7 || i10 == 2) {
            bundle.putLong("_el", i11);
        }
        if (z10) {
            zzkoVar.zza(str, "_err", bundle);
        } else {
            this.zzs.zzat();
            this.zzs.zzk().zzs("auto", "_err", bundle);
        }
    }

    final boolean zzQ(String str) {
        zzg();
        if (Wrappers.packageManager(this.zzs.zzax()).checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        this.zzs.zzau().zzj().zzb("Permission not granted", str);
        return false;
    }

    final boolean zzT(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String zzu = this.zzs.zzc().zzu();
        this.zzs.zzat();
        return zzu.equals(str);
    }

    final Bundle zzU(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object zzE = zzE(str, bundle.get(str));
                if (zzE == null) {
                    this.zzs.zzau().zzh().zzb("Param value can't be null", this.zzs.zzm().zzd(str));
                } else {
                    zzL(bundle2, str, zzE);
                }
            }
        }
        return bundle2;
    }

    final zzas zzV(String str, String str2, Bundle bundle, String str3, long j10, boolean z10, boolean z11) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (zzn(str2) != 0) {
            this.zzs.zzau().zzb().zzb("Invalid conditional property event name", this.zzs.zzm().zze(str2));
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str3);
        Bundle zzF = zzF(str, str2, bundle2, CollectionUtils.listOf("_o"), false);
        if (z10) {
            zzF = zzU(zzF);
        }
        Preconditions.checkNotNull(zzF);
        return new zzas(str2, new zzaq(zzF), str3, j10);
    }

    @VisibleForTesting
    final boolean zzW(Context context, String str) {
        zzek zzb2;
        String str2;
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfo = Wrappers.packageManager(context).getPackageInfo(str, 64);
            if (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e10) {
            e = e10;
            zzb2 = this.zzs.zzau().zzb();
            str2 = "Package name not found";
            zzb2.zzb(str2, e);
            return true;
        } catch (CertificateException e11) {
            e = e11;
            zzb2 = this.zzs.zzau().zzb();
            str2 = "Error obtaining certificate";
            zzb2.zzb(str2, e);
            return true;
        }
    }

    final byte[] zzX(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(obtain, 0);
            return obtain.marshall();
        } finally {
            obtain.recycle();
        }
    }

    @EnsuresNonNull({"this.apkVersion"})
    public final int zzZ() {
        if (this.zzg == null) {
            this.zzg = Integer.valueOf(GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zzs.zzax()) / 1000);
        }
        return this.zzg.intValue();
    }

    @Override // com.google.android.gms.measurement.internal.zzgj
    protected final boolean zza() {
        return true;
    }

    public final int zzaa(int i10) {
        return GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(this.zzs.zzax(), GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE);
    }

    public final long zzab(long j10, long j11) {
        return (j10 + (j11 * 60000)) / 86400000;
    }

    final void zzac(Bundle bundle, long j10) {
        long j11 = bundle.getLong("_et");
        if (j11 != 0) {
            this.zzs.zzau().zze().zzb("Params already contained engagement", Long.valueOf(j11));
        }
        bundle.putLong("_et", j10 + j11);
    }

    public final void zzad(com.google.android.gms.internal.measurement.zzt zztVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            zztVar.zzb(bundle);
        } catch (RemoteException e10) {
            this.zzs.zzau().zze().zzb("Error returning string value to wrapper", e10);
        }
    }

    public final void zzae(com.google.android.gms.internal.measurement.zzt zztVar, long j10) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j10);
        try {
            zztVar.zzb(bundle);
        } catch (RemoteException e10) {
            this.zzs.zzau().zze().zzb("Error returning long value to wrapper", e10);
        }
    }

    public final void zzaf(com.google.android.gms.internal.measurement.zzt zztVar, int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i10);
        try {
            zztVar.zzb(bundle);
        } catch (RemoteException e10) {
            this.zzs.zzau().zze().zzb("Error returning int value to wrapper", e10);
        }
    }

    public final void zzag(com.google.android.gms.internal.measurement.zzt zztVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            zztVar.zzb(bundle);
        } catch (RemoteException e10) {
            this.zzs.zzau().zze().zzb("Error returning byte array to wrapper", e10);
        }
    }

    public final void zzah(com.google.android.gms.internal.measurement.zzt zztVar, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z10);
        try {
            zztVar.zzb(bundle);
        } catch (RemoteException e10) {
            this.zzs.zzau().zze().zzb("Error returning boolean value to wrapper", e10);
        }
    }

    public final void zzai(com.google.android.gms.internal.measurement.zzt zztVar, Bundle bundle) {
        try {
            zztVar.zzb(bundle);
        } catch (RemoteException e10) {
            this.zzs.zzau().zze().zzb("Error returning bundle value to wrapper", e10);
        }
    }

    public final void zzaj(com.google.android.gms.internal.measurement.zzt zztVar, ArrayList<Bundle> arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            zztVar.zzb(bundle);
        } catch (RemoteException e10) {
            this.zzs.zzau().zze().zzb("Error returning bundle list to wrapper", e10);
        }
    }

    public final URL zzal(long j10, String str, String str2, long j11) {
        try {
            Preconditions.checkNotEmpty(str2);
            Preconditions.checkNotEmpty(str);
            String format = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", 39065L, Integer.valueOf(zzZ())), str2, str, Long.valueOf(j11));
            if (str.equals(this.zzs.zzc().zzv())) {
                format = format.concat("&ddl_test=1");
            }
            return new URL(format);
        } catch (IllegalArgumentException e10) {
            e = e10;
            this.zzs.zzau().zzb().zzb("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        } catch (MalformedURLException e11) {
            e = e11;
            this.zzs.zzau().zzb().zzb("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgj
    protected final void zzaz() {
        zzg();
        SecureRandom secureRandom = new SecureRandom();
        long nextLong = secureRandom.nextLong();
        if (nextLong == 0) {
            nextLong = secureRandom.nextLong();
            if (nextLong == 0) {
                this.zzs.zzau().zze().zza("Utils falling back to Random for random id");
            }
        }
        this.zze.set(nextLong);
    }

    public final long zzd() {
        long j10 = this.zze.get();
        synchronized (this.zze) {
            if (j10 != 0) {
                this.zze.compareAndSet(-1L, 1L);
                return this.zze.getAndIncrement();
            }
            long nextLong = new Random(System.nanoTime() ^ this.zzs.zzay().currentTimeMillis()).nextLong();
            int i10 = this.zzf + 1;
            this.zzf = i10;
            return nextLong + i10;
        }
    }

    @EnsuresNonNull({"this.secureRandom"})
    final SecureRandom zzf() {
        zzg();
        if (this.zzd == null) {
            this.zzd = new SecureRandom();
        }
        return this.zzd;
    }

    final Bundle zzi(Uri uri) {
        String str;
        String str2;
        String str3;
        String str4;
        if (uri != null) {
            try {
                if (uri.isHierarchical()) {
                    str = uri.getQueryParameter("utm_campaign");
                    str2 = uri.getQueryParameter("utm_source");
                    str3 = uri.getQueryParameter("utm_medium");
                    str4 = uri.getQueryParameter("gclid");
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                }
                if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && TextUtils.isEmpty(str4)) {
                    return null;
                }
                Bundle bundle = new Bundle();
                if (!TextUtils.isEmpty(str)) {
                    bundle.putString("campaign", str);
                }
                if (!TextUtils.isEmpty(str2)) {
                    bundle.putString("source", str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    bundle.putString("medium", str3);
                }
                if (!TextUtils.isEmpty(str4)) {
                    bundle.putString("gclid", str4);
                }
                String queryParameter = uri.getQueryParameter("utm_term");
                if (!TextUtils.isEmpty(queryParameter)) {
                    bundle.putString(FirebaseAnalytics.Param.TERM, queryParameter);
                }
                String queryParameter2 = uri.getQueryParameter("utm_content");
                if (!TextUtils.isEmpty(queryParameter2)) {
                    bundle.putString(FirebaseAnalytics.Param.CONTENT, queryParameter2);
                }
                String queryParameter3 = uri.getQueryParameter(FirebaseAnalytics.Param.ACLID);
                if (!TextUtils.isEmpty(queryParameter3)) {
                    bundle.putString(FirebaseAnalytics.Param.ACLID, queryParameter3);
                }
                String queryParameter4 = uri.getQueryParameter(FirebaseAnalytics.Param.CP1);
                if (!TextUtils.isEmpty(queryParameter4)) {
                    bundle.putString(FirebaseAnalytics.Param.CP1, queryParameter4);
                }
                String queryParameter5 = uri.getQueryParameter("anid");
                if (!TextUtils.isEmpty(queryParameter5)) {
                    bundle.putString("anid", queryParameter5);
                }
                return bundle;
            } catch (UnsupportedOperationException e10) {
                this.zzs.zzau().zze().zzb("Install referrer url isn't a hierarchical URI", e10);
            }
        }
        return null;
    }

    final boolean zzj(String str, String str2) {
        if (str2 == null) {
            this.zzs.zzau().zzd().zzb("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.zzs.zzau().zzd().zzb("Name is required and can't be empty. Type", str);
            return false;
        }
        int codePointAt = str2.codePointAt(0);
        if (!Character.isLetter(codePointAt)) {
            this.zzs.zzau().zzd().zzc("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int charCount = Character.charCount(codePointAt);
        while (charCount < length) {
            int codePointAt2 = str2.codePointAt(charCount);
            if (codePointAt2 != 95 && !Character.isLetterOrDigit(codePointAt2)) {
                this.zzs.zzau().zzd().zzc("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            charCount += Character.charCount(codePointAt2);
        }
        return true;
    }

    final boolean zzk(String str, String str2) {
        if (str2 == null) {
            this.zzs.zzau().zzd().zzb("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.zzs.zzau().zzd().zzb("Name is required and can't be empty. Type", str);
            return false;
        }
        int codePointAt = str2.codePointAt(0);
        if (!Character.isLetter(codePointAt)) {
            if (codePointAt != 95) {
                this.zzs.zzau().zzd().zzc("Name must start with a letter or _ (underscore). Type, name", str, str2);
                return false;
            }
            codePointAt = 95;
        }
        int length = str2.length();
        int charCount = Character.charCount(codePointAt);
        while (charCount < length) {
            int codePointAt2 = str2.codePointAt(charCount);
            if (codePointAt2 != 95 && !Character.isLetterOrDigit(codePointAt2)) {
                this.zzs.zzau().zzd().zzc("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            charCount += Character.charCount(codePointAt2);
        }
        return true;
    }

    final boolean zzl(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            this.zzs.zzau().zzd().zzb("Name is required and can't be null. Type", str);
            return false;
        }
        Preconditions.checkNotNull(str2);
        String[] strArr3 = zzb;
        for (int i10 = 0; i10 < 3; i10++) {
            if (str2.startsWith(strArr3[i10])) {
                this.zzs.zzau().zzd().zzc("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !zzas(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && zzas(str2, strArr2)) {
            return true;
        }
        this.zzs.zzau().zzd().zzc("Name is reserved. Type, name", str, str2);
        return false;
    }

    final boolean zzm(String str, int i10, String str2) {
        if (str2 == null) {
            this.zzs.zzau().zzd().zzb("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i10) {
            return true;
        }
        this.zzs.zzau().zzd().zzd("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i10), str2);
        return false;
    }

    final int zzn(String str) {
        if (!zzk(Constants.FirelogAnalytics.PARAM_EVENT, str)) {
            return 2;
        }
        if (!zzl(Constants.FirelogAnalytics.PARAM_EVENT, zzgm.zza, zzgm.zzb, str)) {
            return 13;
        }
        this.zzs.zzc();
        return !zzm(Constants.FirelogAnalytics.PARAM_EVENT, 40, str) ? 2 : 0;
    }

    final int zzo(String str) {
        if (!zzk("user property", str)) {
            return 6;
        }
        if (!zzl("user property", zzgo.zza, null, str)) {
            return 15;
        }
        this.zzs.zzc();
        return !zzm("user property", 24, str) ? 6 : 0;
    }

    final int zzq(String str) {
        if (!zzj("event param", str)) {
            return 3;
        }
        if (!zzl("event param", null, null, str)) {
            return 14;
        }
        this.zzs.zzc();
        return !zzm("event param", 40, str) ? 3 : 0;
    }

    final int zzr(String str) {
        if (!zzk("event param", str)) {
            return 3;
        }
        if (!zzl("event param", null, null, str)) {
            return 14;
        }
        this.zzs.zzc();
        return !zzm("event param", 40, str) ? 3 : 0;
    }

    final boolean zzs(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    final boolean zzt(String str, String str2, int i10, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String valueOf = String.valueOf(obj);
            if (valueOf.codePointCount(0, valueOf.length()) > i10) {
                this.zzs.zzau().zzh().zzd("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(valueOf.length()));
                return false;
            }
        }
        return true;
    }

    final void zzz(String str, String str2, String str3, Bundle bundle, List<String> list, boolean z10) {
        int i10;
        String str4;
        int zzD;
        if (bundle == null) {
            return;
        }
        this.zzs.zzc();
        int i11 = 0;
        for (String str5 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str5)) {
                int zzq = z10 ? zzq(str5) : 0;
                if (zzq == 0) {
                    zzq = zzr(str5);
                }
                i10 = zzq;
            } else {
                i10 = 0;
            }
            if (i10 != 0) {
                zzI(bundle, i10, str5, str5, i10 == 3 ? str5 : null);
                bundle.remove(str5);
            } else {
                if (zzs(bundle.get(str5))) {
                    this.zzs.zzau().zzh().zzd("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str5);
                    str4 = str5;
                    zzD = 22;
                } else {
                    str4 = str5;
                    zzD = zzD(str, str2, str5, bundle.get(str5), bundle, list, z10, false);
                }
                if (zzD != 0 && !"_ev".equals(str4)) {
                    zzI(bundle, zzD, str4, str4, bundle.get(str4));
                } else if (zzh(str4) && !zzas(str4, zzgn.zzd) && (i11 = i11 + 1) > 0) {
                    this.zzs.zzau().zzd().zzc("Item cannot contain custom parameters", this.zzs.zzm().zzc(str2), this.zzs.zzm().zzf(bundle));
                    zzan(bundle, 23);
                }
                bundle.remove(str4);
            }
        }
    }
}
