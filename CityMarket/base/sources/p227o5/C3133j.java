package p227o5;

import A5.c;
import B8.h;
import H5.e;
import H5.f;
import H5.i;
import H5.j;
import H5.k;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_common.z8;
import java.util.Arrays;
import p275r5.C3247p;

/* JADX INFO: renamed from: o5.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3133j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C3133j f33910c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f33911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile String f33912b;

    public C3133j(@NonNull Context context) {
        this.f33911a = context.getApplicationContext();
    }

    @NonNull
    public static C3133j a(@NonNull Context context) {
        C3247p.h(context);
        synchronized (C3133j.class) {
            if (f33910c == null) {
                s sVar = z.f33928a;
                synchronized (z.class) {
                    if (z.f33932e == null) {
                        z.f33932e = context.getApplicationContext();
                    } else {
                        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                }
                f33910c = new C3133j(context);
            }
        }
        return f33910c;
    }

    @Deprecated
    public static final boolean c(PackageInfo packageInfo, boolean z10) {
        k kVar;
        if (packageInfo == null) {
            return false;
        }
        if (z10 && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            z10 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
        }
        try {
            k kVar2 = z10 ? y.f33927c : y.f33926b;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 28) {
                Signature[] signatureArr = packageInfo.signatures;
                byte[] byteArray = null;
                if (signatureArr != null && signatureArr.length == 1) {
                    byteArray = signatureArr[0].toByteArray();
                }
                if (byteArray != null) {
                    f fVar = i.f2818b;
                    Object[] objArr = {byteArray};
                    j.a(1, objArr);
                    kVar = new k(objArr, 1);
                } else {
                    f fVar2 = i.f2818b;
                    kVar = k.f2819e;
                }
            } else {
                if (i10 < 28) {
                    throw new IllegalStateException();
                }
                SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                    f fVar3 = i.f2818b;
                    kVar = k.f2819e;
                } else {
                    f fVar4 = i.f2818b;
                    e eVar = new e();
                    for (Signature signature : signingInfo.getSigningCertificateHistory()) {
                        eVar.a(signature.toByteArray());
                    }
                    eVar.f2811c = true;
                    Object[] objArr2 = eVar.f2809a;
                    int i11 = eVar.f2810b;
                    kVar = i11 == 0 ? k.f2819e : new k(objArr2, i11);
                }
            }
            if (kVar.isEmpty()) {
                throw new IllegalArgumentException("Unable to obtain package certificate history.");
            }
            i iVarG = kVar.g();
            int size = iVarG.size();
            int i12 = 0;
            while (i12 < size) {
                byte[] bArr = (byte[]) iVarG.get(i12);
                f fVarListIterator = kVar2.listIterator(0);
                do {
                    int i13 = i12 + 1;
                    if (!fVarListIterator.hasNext()) {
                        i12 = i13;
                    }
                } while (!Arrays.equals(bArr, (byte[]) fVarListIterator.next()));
                return true;
            }
            return false;
        } catch (IllegalArgumentException unused) {
            Log.i("GoogleSignatureVerifier", "package info is not set correctly");
            return (z10 ? d(packageInfo, y.f33925a) : d(packageInfo, y.f33925a[0])) != null;
        }
    }

    public static u d(PackageInfo packageInfo, u... uVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            v vVar = new v(packageInfo.signatures[0].toByteArray());
            for (int i10 = 0; i10 < uVarArr.length; i10++) {
                if (uVarArr[i10].equals(vVar)) {
                    return uVarArr[i10];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0184  */
    public final boolean b(int i10) {
        J jB;
        int length;
        ApplicationInfo applicationInfo;
        String[] packagesForUid = this.f33911a.getPackageManager().getPackagesForUid(i10);
        if (packagesForUid == null || (length = packagesForUid.length) == 0) {
            jB = J.b("no pkgs");
        } else {
            byte[] bArr = null;
            jB = null;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    C3247p.h(jB);
                    break;
                }
                String str = packagesForUid[i11];
                if (str == null) {
                    jB = J.b("null pkg");
                } else if (str.equals(this.f33912b)) {
                    jB = J.f33880d;
                } else {
                    s sVar = z.f33928a;
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            z.a();
                            boolean zH = z.f33930c.h();
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            if (zH) {
                                G g10 = new G(bArr);
                                g10.f33875a = str;
                                H h10 = new H(g10.f33875a, C3132i.a(this.f33911a), false, false, true, false, null);
                                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                                try {
                                    C3247p.h(z.f33932e);
                                    try {
                                        z.a();
                                        C3247p.h(z.f33932e);
                                        A a10 = new A(h10.f33876a, h10.f33877b, false, c.U3(z.f33932e), false, true, false);
                                        try {
                                            C cA1 = h10.f33878c ? z.f33930c.A1(a10) : z.f33930c.D2(a10);
                                            if (cA1.f33866a) {
                                                jB = J.d(z8.i(cA1.f33869d), cA1.f33870e);
                                            } else {
                                                String str2 = cA1.f33867b;
                                                PackageManager.NameNotFoundException nameNotFoundException = h.D(cA1.f33868c) == 4 ? new PackageManager.NameNotFoundException() : null;
                                                if (str2 == null) {
                                                    str2 = "error checking package certificate";
                                                }
                                                jB = J.e(z8.i(cA1.f33869d), h.D(cA1.f33868c), str2, nameNotFoundException);
                                            }
                                        } catch (RemoteException e10) {
                                            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
                                            jB = J.c("module call", e10);
                                        }
                                    } catch (DynamiteModule.a e11) {
                                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
                                        jB = J.c("module init: ".concat(String.valueOf(e11.getMessage())), e11);
                                    }
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                } catch (Throwable th) {
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                    throw th;
                                }
                            } else {
                                try {
                                    PackageInfo packageInfo = this.f33911a.getPackageManager().getPackageInfo(str, Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
                                    boolean zA = C3132i.a(this.f33911a);
                                    if (packageInfo == null) {
                                        jB = J.b("null pkg");
                                    } else {
                                        Signature[] signatureArr = packageInfo.signatures;
                                        if (signatureArr == null || signatureArr.length != 1) {
                                            jB = J.b("single cert required");
                                        } else {
                                            v vVar = new v(packageInfo.signatures[0].toByteArray());
                                            String str3 = packageInfo.packageName;
                                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads3 = StrictMode.allowThreadDiskReads();
                                            try {
                                                J jB2 = z.b(str3, vVar, zA, false);
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                                if (!jB2.f33881a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0) {
                                                    jB = jB2;
                                                } else {
                                                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads4 = StrictMode.allowThreadDiskReads();
                                                    try {
                                                        J jB3 = z.b(str3, vVar, false, true);
                                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                        if (jB3.f33881a) {
                                                            jB = J.b("debuggable release cert app rejected");
                                                        } else {
                                                            jB = jB2;
                                                        }
                                                    } catch (Throwable th2) {
                                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                        throw th2;
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                                throw th3;
                                            }
                                        }
                                    }
                                } catch (PackageManager.NameNotFoundException e12) {
                                    jB = J.c("no pkg ".concat(str), e12);
                                }
                            }
                        } catch (Throwable th4) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th4;
                        }
                    } catch (RemoteException | DynamiteModule.a e13) {
                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e13);
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    }
                    if (jB.f33881a) {
                        this.f33912b = str;
                    }
                }
                if (jB.f33881a) {
                    break;
                }
                i11++;
                bArr = null;
            }
        }
        if (!jB.f33881a && Log.isLoggable("GoogleCertificatesRslt", 3)) {
            Throwable th5 = jB.f33883c;
            if (th5 != null) {
                Log.d("GoogleCertificatesRslt", jB.a(), th5);
            } else {
                Log.d("GoogleCertificatesRslt", jB.a());
            }
        }
        return jB.f33881a;
    }
}
