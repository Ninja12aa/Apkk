package P4;

import G5.i;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import c5.InterfaceC0783a;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import t5.AbstractC1728g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements d, InterfaceC0783a {

    /* renamed from: H, reason: collision with root package name */
    public Context f3746H;

    /* renamed from: L, reason: collision with root package name */
    public MethodChannel f3747L;

    public static String b(byte[] bArr) {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bArr);
        byte[] digest = messageDigest.digest();
        i.c(digest);
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[digest.length * 2];
        int length = digest.length;
        for (int i6 = 0; i6 < length; i6++) {
            byte b6 = digest[i6];
            int i7 = i6 * 2;
            cArr2[i7] = cArr[(b6 & 255) >>> 4];
            cArr2[i7 + 1] = cArr[b6 & 15];
        }
        return new String(cArr2);
    }

    public final String a(PackageManager packageManager) {
        SigningInfo signingInfo;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                Context context = this.f3746H;
                i.c(context);
                signingInfo = packageManager.getPackageInfo(context.getPackageName(), 134217728).signingInfo;
                if (signingInfo != null) {
                    if (signingInfo.hasMultipleSigners()) {
                        Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                        i.e("getApkContentsSigners(...)", apkContentsSigners);
                        byte[] byteArray = ((Signature) AbstractC1728g.g(apkContentsSigners)).toByteArray();
                        i.e("toByteArray(...)", byteArray);
                        return b(byteArray);
                    }
                    Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                    i.e("getSigningCertificateHistory(...)", signingCertificateHistory);
                    byte[] byteArray2 = ((Signature) AbstractC1728g.g(signingCertificateHistory)).toByteArray();
                    i.e("toByteArray(...)", byteArray2);
                    return b(byteArray2);
                }
                return null;
            }
            Context context2 = this.f3746H;
            i.c(context2);
            Signature[] signatureArr = packageManager.getPackageInfo(context2.getPackageName(), 64).signatures;
            if (signatureArr != null && signatureArr.length != 0 && AbstractC1728g.g(signatureArr) != null) {
                byte[] byteArray3 = ((Signature) AbstractC1728g.g(signatureArr)).toByteArray();
                i.e("toByteArray(...)", byteArray3);
                return b(byteArray3);
            }
            return null;
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        i.f("binding", flutterPlugin$FlutterPluginBinding);
        this.f3746H = flutterPlugin$FlutterPluginBinding.f7745a;
        MethodChannel methodChannel = new MethodChannel(flutterPlugin$FlutterPluginBinding.f7746b, "dev.fluttercommunity.plus/package_info");
        this.f3747L = methodChannel;
        methodChannel.b(this);
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        i.f("binding", flutterPlugin$FlutterPluginBinding);
        this.f3746H = null;
        MethodChannel methodChannel = this.f3747L;
        i.c(methodChannel);
        methodChannel.b(null);
        this.f3747L = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0092 A[Catch: NameNotFoundException -> 0x006d, TryCatch #0 {NameNotFoundException -> 0x006d, blocks: (B:3:0x0005, B:5:0x000f, B:7:0x0042, B:8:0x004f, B:11:0x0060, B:13:0x0066, B:16:0x0070, B:19:0x0089, B:21:0x0092, B:22:0x009a, B:24:0x00a3, B:26:0x00aa, B:27:0x00af, B:30:0x0097, B:33:0x004b, B:34:0x00c8), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a3 A[Catch: NameNotFoundException -> 0x006d, TryCatch #0 {NameNotFoundException -> 0x006d, blocks: (B:3:0x0005, B:5:0x000f, B:7:0x0042, B:8:0x004f, B:11:0x0060, B:13:0x0066, B:16:0x0070, B:19:0x0089, B:21:0x0092, B:22:0x009a, B:24:0x00a3, B:26:0x00aa, B:27:0x00af, B:30:0x0097, B:33:0x004b, B:34:0x00c8), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa A[Catch: NameNotFoundException -> 0x006d, TryCatch #0 {NameNotFoundException -> 0x006d, blocks: (B:3:0x0005, B:5:0x000f, B:7:0x0042, B:8:0x004f, B:11:0x0060, B:13:0x0066, B:16:0x0070, B:19:0x0089, B:21:0x0092, B:22:0x009a, B:24:0x00a3, B:26:0x00aa, B:27:0x00af, B:30:0x0097, B:33:0x004b, B:34:0x00c8), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0097 A[Catch: NameNotFoundException -> 0x006d, TryCatch #0 {NameNotFoundException -> 0x006d, blocks: (B:3:0x0005, B:5:0x000f, B:7:0x0042, B:8:0x004f, B:11:0x0060, B:13:0x0066, B:16:0x0070, B:19:0x0089, B:21:0x0092, B:22:0x009a, B:24:0x00a3, B:26:0x00aa, B:27:0x00af, B:30:0x0097, B:33:0x004b, B:34:0x00c8), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    @Override // io.flutter.plugin.common.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String installerPackageName;
        String str;
        String str2;
        long j;
        i.f("call", methodCall);
        try {
            if (methodCall.f7810a.equals("getAll")) {
                Context context = this.f3746H;
                i.c(context);
                PackageManager packageManager = context.getPackageManager();
                Context context2 = this.f3746H;
                i.c(context2);
                PackageInfo packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
                String a6 = a(packageManager);
                Context context3 = this.f3746H;
                i.c(context3);
                PackageManager packageManager2 = context3.getPackageManager();
                Context context4 = this.f3746H;
                i.c(context4);
                String packageName = context4.getPackageName();
                int i6 = Build.VERSION.SDK_INT;
                if (i6 >= 30) {
                    installerPackageName = packageManager2.getInstallSourceInfo(packageName).getInitiatingPackageName();
                } else {
                    installerPackageName = packageManager2.getInstallerPackageName(packageName);
                }
                long j6 = packageInfo.firstInstallTime;
                long j7 = packageInfo.lastUpdateTime;
                HashMap hashMap = new HashMap();
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                String str3 = "";
                if (applicationInfo != null) {
                    CharSequence loadLabel = applicationInfo.loadLabel(packageManager);
                    if (loadLabel != null) {
                        str = loadLabel.toString();
                        if (str == null) {
                        }
                        hashMap.put("appName", str);
                        Context context5 = this.f3746H;
                        i.c(context5);
                        hashMap.put("packageName", context5.getPackageName());
                        str2 = packageInfo.versionName;
                        if (str2 == null) {
                            str3 = str2;
                        }
                        hashMap.put("version", str3);
                        if (i6 < 28) {
                            j = packageInfo.getLongVersionCode();
                        } else {
                            j = packageInfo.versionCode;
                        }
                        hashMap.put("buildNumber", String.valueOf(j));
                        if (a6 != null) {
                            hashMap.put("buildSignature", a6);
                        }
                        if (installerPackageName != null) {
                            hashMap.put("installerStore", installerPackageName);
                        }
                        hashMap.put("installTime", String.valueOf(j6));
                        hashMap.put("updateTime", String.valueOf(j7));
                        ((io.flutter.plugin.common.a) result).a(hashMap);
                        return;
                    }
                }
                str = "";
                hashMap.put("appName", str);
                Context context52 = this.f3746H;
                i.c(context52);
                hashMap.put("packageName", context52.getPackageName());
                str2 = packageInfo.versionName;
                if (str2 == null) {
                }
                hashMap.put("version", str3);
                if (i6 < 28) {
                }
                hashMap.put("buildNumber", String.valueOf(j));
                if (a6 != null) {
                }
                if (installerPackageName != null) {
                }
                hashMap.put("installTime", String.valueOf(j6));
                hashMap.put("updateTime", String.valueOf(j7));
                ((io.flutter.plugin.common.a) result).a(hashMap);
                return;
            }
            ((io.flutter.plugin.common.a) result).b();
        } catch (PackageManager.NameNotFoundException e5) {
            ((io.flutter.plugin.common.a) result).c("Name not found", e5.getMessage(), null);
        }
    }
}
