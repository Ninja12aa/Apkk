package g0;

import android.content.pm.PackageManager;
import android.content.pm.Signature;

/* renamed from: g0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0730c extends Y7.b {
    @Override // Y7.b
    public final Signature[] n(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
