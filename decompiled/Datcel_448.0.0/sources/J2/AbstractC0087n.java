package J2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import java.util.HashSet;

/* renamed from: J2.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0087n {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f3569a = t2.c.q("8a3c4b262d721acd49a4bf97d5213199c86fa2b9", "cc2751449a350f668590264ed76692694a80308a", "a4b7452e2ed8f5f191058ca7bbfd26b0d3214bfc", "df6b721c8b4d3b6eb44c861d4415007e5a35fc95", "9b8f518b086098de3d77736f9458a3d2f6f95a37", "2438bce1ddb7bd026d5ff89f598b3b5e5bb824b3", "c56fb7d591ba6704df047fd98f535372fea00211");

    public static final boolean a(Context context, String str) {
        kotlin.jvm.internal.k.f(context, "context");
        String brand = Build.BRAND;
        int i9 = context.getApplicationInfo().flags;
        kotlin.jvm.internal.k.e(brand, "brand");
        if (P7.p.D(brand, "generic") && (i9 & 2) != 0) {
            return true;
        }
        try {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(str, 64).signatures;
            if (signatureArr != null && signatureArr.length != 0) {
                kotlin.jvm.internal.k.e(signatureArr, "packageInfo.signatures");
                for (Signature signature : signatureArr) {
                    HashSet hashSet = f3569a;
                    byte[] byteArray = signature.toByteArray();
                    kotlin.jvm.internal.k.e(byteArray, "it.toByteArray()");
                    if (y7.g.N(hashSet, N.w("SHA-1", byteArray))) {
                    }
                }
                return true;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }
}
