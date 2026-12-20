package p211n5;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;
import p402z5.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f33610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33612c = 0;

    public H(Context context) {
        this.f33610a = context;
    }

    public final synchronized int a() {
        int i10 = this.f33612c;
        if (i10 != 0) {
            return i10;
        }
        Context context = this.f33610a;
        PackageManager packageManager = context.getPackageManager();
        if (d.a(context).f38254a.getPackageManager().checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("Metadata", "Google Play services missing or without correct permission.");
            return 0;
        }
        Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
        intent.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers != null && !listQueryBroadcastReceivers.isEmpty()) {
            this.f33612c = 2;
            return 2;
        }
        Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
        this.f33612c = 2;
        return 2;
    }

    public final synchronized int b() {
        PackageInfo packageInfoB;
        if (this.f33611b == 0) {
            try {
                packageInfoB = d.a(this.f33610a).b(0, "com.google.android.gms");
            } catch (PackageManager.NameNotFoundException e10) {
                Log.w("Metadata", "Failed to find package ".concat(e10.toString()));
                packageInfoB = null;
            }
            if (packageInfoB != null) {
                this.f33611b = packageInfoB.versionCode;
            }
        }
        return this.f33611b;
    }
}
