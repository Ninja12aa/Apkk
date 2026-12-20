package K6;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P6.u f4213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f4215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final P6.f f4216d;

    public k(Context context, P6.u uVar, r rVar, u uVar2) {
        String strEncodeToString;
        this.f4214b = context.getPackageName();
        this.f4213a = uVar;
        this.f4215c = uVar2;
        P6.u uVar3 = P6.h.f5940a;
        try {
            if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures;
                if (signatureArr != null && (signatureArr.length) != 0) {
                    for (Signature signature : signatureArr) {
                        byte[] byteArray = signature.toByteArray();
                        try {
                            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                            messageDigest.update(byteArray);
                            strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
                        } catch (NoSuchAlgorithmException unused) {
                            strEncodeToString = "";
                        }
                        if (!"8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(strEncodeToString)) {
                            String str = Build.TAGS;
                            if ((!str.contains("dev-keys") && !str.contains("test-keys")) || !"GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(strEncodeToString)) {
                            }
                        }
                        this.f4216d = new P6.f(context, uVar, "IntegrityService", l.f4217a, g.f4204a, null);
                        return;
                    }
                }
                Object[] objArr = new Object[0];
                P6.u uVar4 = P6.h.f5940a;
                uVar4.getClass();
                if (Log.isLoggable("PlayCore", 5)) {
                    Log.w("PlayCore", P6.u.b(uVar4.f5949a, "Phonesky package is not signed -- possibly self-built package. Could not verify.", objArr));
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        Object[] objArr2 = new Object[0];
        uVar.getClass();
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", P6.u.b(uVar.f5949a, "Phonesky is not installed.", objArr2));
        }
        this.f4216d = null;
    }

    public static Bundle a(k kVar, byte[] bArr, Long l9) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", kVar.f4214b);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 3);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l9 != null) {
            bundle.putLong("cloud.prj", l9.longValue());
        }
        ArrayList<P6.p> arrayList = new ArrayList();
        arrayList.add(new P6.o(3, System.currentTimeMillis()));
        ArrayList arrayList2 = new ArrayList();
        for (P6.p pVar : arrayList) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("event_type", pVar.a());
            bundle2.putLong("event_timestamp", pVar.b());
            arrayList2.add(bundle2);
        }
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(arrayList2));
        return bundle;
    }
}
