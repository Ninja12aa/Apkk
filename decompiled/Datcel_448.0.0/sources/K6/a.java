package K6;

import V6.b;
import Y6.i;
import Z6.o;
import Z6.p;
import Z6.q;
import Z6.r;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import kotlin.jvm.internal.k;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.utils.StringUtils;
import y7.f;

/* loaded from: classes.dex */
public final class a implements p, b {

    /* renamed from: a, reason: collision with root package name */
    public Context f4112a;

    /* renamed from: b, reason: collision with root package name */
    public r f4113b;

    public static String b(byte[] bArr) {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bArr);
        byte[] digest = messageDigest.digest();
        k.c(digest);
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[digest.length * 2];
        int length = digest.length;
        for (int i9 = 0; i9 < length; i9++) {
            byte b9 = digest[i9];
            int i10 = i9 * 2;
            cArr2[i10] = cArr[(b9 & ForkServer.ERROR) >>> 4];
            cArr2[i10 + 1] = cArr[b9 & 15];
        }
        return new String(cArr2);
    }

    public final String a(PackageManager packageManager) {
        SigningInfo signingInfo;
        boolean hasMultipleSigners;
        Signature[] signingCertificateHistory;
        Signature[] apkContentsSigners;
        try {
            if (Build.VERSION.SDK_INT < 28) {
                Context context = this.f4112a;
                k.c(context);
                Signature[] signatureArr = packageManager.getPackageInfo(context.getPackageName(), 64).signatures;
                if (signatureArr != null && signatureArr.length != 0 && f.E(signatureArr) != null) {
                    byte[] byteArray = ((Signature) f.E(signatureArr)).toByteArray();
                    k.e(byteArray, "toByteArray(...)");
                    return b(byteArray);
                }
                return null;
            }
            Context context2 = this.f4112a;
            k.c(context2);
            signingInfo = packageManager.getPackageInfo(context2.getPackageName(), 134217728).signingInfo;
            if (signingInfo == null) {
                return null;
            }
            hasMultipleSigners = signingInfo.hasMultipleSigners();
            if (hasMultipleSigners) {
                apkContentsSigners = signingInfo.getApkContentsSigners();
                k.e(apkContentsSigners, "getApkContentsSigners(...)");
                byte[] byteArray2 = ((Signature) f.E(apkContentsSigners)).toByteArray();
                k.e(byteArray2, "toByteArray(...)");
                return b(byteArray2);
            }
            signingCertificateHistory = signingInfo.getSigningCertificateHistory();
            k.e(signingCertificateHistory, "getSigningCertificateHistory(...)");
            byte[] byteArray3 = ((Signature) f.E(signingCertificateHistory)).toByteArray();
            k.e(byteArray3, "toByteArray(...)");
            return b(byteArray3);
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a binding) {
        k.f(binding, "binding");
        this.f4112a = binding.f7106a;
        r rVar = new r(binding.f7108c, "dev.fluttercommunity.plus/package_info");
        this.f4113b = rVar;
        rVar.b(this);
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a binding) {
        k.f(binding, "binding");
        this.f4112a = null;
        r rVar = this.f4113b;
        k.c(rVar);
        rVar.b(null);
        this.f4113b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0092 A[Catch: NameNotFoundException -> 0x006d, TryCatch #0 {NameNotFoundException -> 0x006d, blocks: (B:3:0x0005, B:5:0x000f, B:7:0x0042, B:8:0x004f, B:11:0x0060, B:13:0x0066, B:16:0x0070, B:19:0x0089, B:21:0x0092, B:22:0x009a, B:24:0x00a3, B:26:0x00aa, B:27:0x00af, B:30:0x0097, B:33:0x004b, B:34:0x00c8), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a3 A[Catch: NameNotFoundException -> 0x006d, TryCatch #0 {NameNotFoundException -> 0x006d, blocks: (B:3:0x0005, B:5:0x000f, B:7:0x0042, B:8:0x004f, B:11:0x0060, B:13:0x0066, B:16:0x0070, B:19:0x0089, B:21:0x0092, B:22:0x009a, B:24:0x00a3, B:26:0x00aa, B:27:0x00af, B:30:0x0097, B:33:0x004b, B:34:0x00c8), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa A[Catch: NameNotFoundException -> 0x006d, TryCatch #0 {NameNotFoundException -> 0x006d, blocks: (B:3:0x0005, B:5:0x000f, B:7:0x0042, B:8:0x004f, B:11:0x0060, B:13:0x0066, B:16:0x0070, B:19:0x0089, B:21:0x0092, B:22:0x009a, B:24:0x00a3, B:26:0x00aa, B:27:0x00af, B:30:0x0097, B:33:0x004b, B:34:0x00c8), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0097 A[Catch: NameNotFoundException -> 0x006d, TryCatch #0 {NameNotFoundException -> 0x006d, blocks: (B:3:0x0005, B:5:0x000f, B:7:0x0042, B:8:0x004f, B:11:0x0060, B:13:0x0066, B:16:0x0070, B:19:0x0089, B:21:0x0092, B:22:0x009a, B:24:0x00a3, B:26:0x00aa, B:27:0x00af, B:30:0x0097, B:33:0x004b, B:34:0x00c8), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    @Override // Z6.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMethodCall(o call, q qVar) {
        String installerPackageName;
        String str;
        String str2;
        InstallSourceInfo installSourceInfo;
        k.f(call, "call");
        try {
            if (!k.a(call.f8214a, "getAll")) {
                ((i) qVar).b();
                return;
            }
            Context context = this.f4112a;
            k.c(context);
            PackageManager packageManager = context.getPackageManager();
            Context context2 = this.f4112a;
            k.c(context2);
            PackageInfo packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
            String a2 = a(packageManager);
            Context context3 = this.f4112a;
            k.c(context3);
            PackageManager packageManager2 = context3.getPackageManager();
            Context context4 = this.f4112a;
            k.c(context4);
            String packageName = context4.getPackageName();
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 30) {
                installSourceInfo = packageManager2.getInstallSourceInfo(packageName);
                installerPackageName = installSourceInfo.getInitiatingPackageName();
            } else {
                installerPackageName = packageManager2.getInstallerPackageName(packageName);
            }
            long j9 = packageInfo.firstInstallTime;
            long j10 = packageInfo.lastUpdateTime;
            HashMap hashMap = new HashMap();
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            String str3 = StringUtils.EMPTY;
            if (applicationInfo != null) {
                CharSequence loadLabel = applicationInfo.loadLabel(packageManager);
                if (loadLabel != null) {
                    str = loadLabel.toString();
                    if (str == null) {
                    }
                    hashMap.put("appName", str);
                    Context context5 = this.f4112a;
                    k.c(context5);
                    hashMap.put("packageName", context5.getPackageName());
                    str2 = packageInfo.versionName;
                    if (str2 == null) {
                        str3 = str2;
                    }
                    hashMap.put("version", str3);
                    hashMap.put("buildNumber", String.valueOf(i9 < 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode));
                    if (a2 != null) {
                        hashMap.put("buildSignature", a2);
                    }
                    if (installerPackageName != null) {
                        hashMap.put("installerStore", installerPackageName);
                    }
                    hashMap.put("installTime", String.valueOf(j9));
                    hashMap.put("updateTime", String.valueOf(j10));
                    ((i) qVar).c(hashMap);
                }
            }
            str = StringUtils.EMPTY;
            hashMap.put("appName", str);
            Context context52 = this.f4112a;
            k.c(context52);
            hashMap.put("packageName", context52.getPackageName());
            str2 = packageInfo.versionName;
            if (str2 == null) {
            }
            hashMap.put("version", str3);
            hashMap.put("buildNumber", String.valueOf(i9 < 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode));
            if (a2 != null) {
            }
            if (installerPackageName != null) {
            }
            hashMap.put("installTime", String.valueOf(j9));
            hashMap.put("updateTime", String.valueOf(j10));
            ((i) qVar).c(hashMap);
        } catch (PackageManager.NameNotFoundException e9) {
            ((i) qVar).a(null, "Name not found", e9.getMessage());
        }
    }
}
