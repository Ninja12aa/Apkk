package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.internal.common.zzaf;
import com.google.android.gms.internal.common.zzaj;
import com.google.android.gms.internal.common.zzan;
import java.util.Arrays;

/* loaded from: classes.dex */
public class GoogleSignatureVerifier {
    private static GoogleSignatureVerifier zza;
    private final Context zzb;
    private volatile String zzc;

    public GoogleSignatureVerifier(Context context) {
        this.zzb = context.getApplicationContext();
    }

    public static GoogleSignatureVerifier getInstance(Context context) {
        Preconditions.checkNotNull(context);
        synchronized (GoogleSignatureVerifier.class) {
            try {
                if (zza == null) {
                    zzo.zza(context);
                    zza = new GoogleSignatureVerifier(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c4, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean zza(PackageInfo packageInfo, boolean z) {
        zzaj zzajVar;
        SigningInfo signingInfo;
        zzaj zzj;
        boolean hasMultipleSigners;
        Signature[] signingCertificateHistory;
        Signature[] signingCertificateHistory2;
        if (z && packageInfo != null && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
        }
        if (packageInfo == null) {
            return false;
        }
        try {
            if (z) {
                zzajVar = zzn.zzc;
            } else {
                zzajVar = zzn.zzb;
            }
            int i = AndroidUtilsLight.$r8$clinit;
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 28) {
                com.google.android.gms.internal.common.zzt.zza(i2 >= 28);
                signingInfo = packageInfo.signingInfo;
                if (signingInfo != null) {
                    hasMultipleSigners = signingInfo.hasMultipleSigners();
                    if (!hasMultipleSigners) {
                        signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                        if (signingCertificateHistory != null) {
                            int i3 = zzaj.$r8$clinit;
                            zzaf zzafVar = new zzaf();
                            signingCertificateHistory2 = signingInfo.getSigningCertificateHistory();
                            for (Signature signature : signingCertificateHistory2) {
                                zzafVar.zzb(signature.toByteArray());
                            }
                            zzj = zzafVar.zzd();
                        }
                    }
                }
                zzj = zzaj.zzj();
            } else {
                Signature[] signatureArr = packageInfo.signatures;
                byte[] bArr = null;
                if (signatureArr != null && signatureArr.length == 1) {
                    bArr = signatureArr[0].toByteArray();
                }
                zzj = bArr != null ? zzaj.zzk(bArr) : zzaj.zzj();
            }
            if (!zzj.isEmpty()) {
                zzaj zzh = zzj.zzh();
                int size = zzh.size();
                int i4 = 0;
                while (i4 < size) {
                    byte[] bArr2 = (byte[]) zzh.get(i4);
                    zzan listIterator = zzajVar.listIterator(0);
                    do {
                        int i5 = i4 + 1;
                        if (listIterator.hasNext()) {
                        }
                    } while (!Arrays.equals(bArr2, (byte[]) listIterator.next()));
                    return true;
                }
                return false;
            }
            throw new IllegalArgumentException("Unable to obtain package certificate history.");
        } catch (IllegalArgumentException unused) {
            Log.i("GoogleSignatureVerifier", "package info is not set correctly");
            return (z ? zzc(packageInfo, zzn.zza) : zzc(packageInfo, zzn.zza[0])) != null;
        }
    }

    private final zzaa zzb(String str, boolean z, boolean z2) {
        zzaa zzc;
        ApplicationInfo applicationInfo;
        if (str == null) {
            return zzaa.zzc("null pkg");
        }
        if (str.equals(this.zzc)) {
            return zzaa.zzb();
        }
        if (zzo.zzd()) {
            zzx zzxVar = new zzx(null);
            zzxVar.zza(str);
            zzxVar.zzb(GooglePlayServicesUtilLight.honorsDebugCertificates(this.zzb));
            zzxVar.zzc(true);
            zzc = zzo.zzb(zzxVar.zzd());
        } else {
            try {
                PackageInfo packageInfo = this.zzb.getPackageManager().getPackageInfo(str, Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
                boolean honorsDebugCertificates = GooglePlayServicesUtilLight.honorsDebugCertificates(this.zzb);
                if (packageInfo == null) {
                    zzc = zzaa.zzc("null pkg");
                } else {
                    Signature[] signatureArr = packageInfo.signatures;
                    if (signatureArr == null || signatureArr.length != 1) {
                        zzc = zzaa.zzc("single cert required");
                    } else {
                        zzl zzlVar = new zzl(packageInfo.signatures[0].toByteArray());
                        String str2 = packageInfo.packageName;
                        zzaa zzc2 = zzo.zzc(str2, zzlVar, honorsDebugCertificates, false);
                        zzc = (!zzc2.zza || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !zzo.zzc(str2, zzlVar, false, true).zza) ? zzc2 : zzaa.zzc("debuggable release cert app rejected");
                    }
                }
            } catch (PackageManager.NameNotFoundException e) {
                return zzaa.zzd("no pkg ".concat(str), e);
            }
        }
        if (zzc.zza) {
            this.zzc = str;
        }
        return zzc;
    }

    private static zzk zzc(PackageInfo packageInfo, zzk... zzkVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            zzl zzlVar = new zzl(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < zzkVarArr.length; i++) {
                if (zzkVarArr[i].equals(zzlVar)) {
                    return zzkVarArr[i];
                }
            }
        }
        return null;
    }

    public boolean isGooglePublicSignedPackage(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (zza(packageInfo, false)) {
            return true;
        }
        if (zza(packageInfo, true)) {
            if (GooglePlayServicesUtilLight.honorsDebugCertificates(this.zzb)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    public boolean isUidGoogleSigned(int i) {
        zzaa zzc;
        int length;
        String[] packagesForUid = this.zzb.getPackageManager().getPackagesForUid(i);
        if (packagesForUid != null && (length = packagesForUid.length) != 0) {
            zzc = null;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    zzc = zzb(packagesForUid[i2], false, false);
                    if (zzc.zza) {
                        break;
                    }
                    i2++;
                } else {
                    Preconditions.checkNotNull(zzc);
                    break;
                }
            }
        } else {
            zzc = zzaa.zzc("no pkgs");
        }
        zzc.zze();
        return zzc.zza;
    }
}
