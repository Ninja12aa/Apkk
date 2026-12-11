package B2;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.lang.reflect.Array;
import java.util.List;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f377a;

    /* renamed from: b, reason: collision with root package name */
    public int f378b;

    /* renamed from: c, reason: collision with root package name */
    public int f379c;

    /* renamed from: d, reason: collision with root package name */
    public Object f380d;

    public byte a(int i5, int i6) {
        return ((byte[][]) this.f380d)[i6][i5];
    }

    public void b(int i5, int i6, int i7) {
        ((byte[][]) this.f380d)[i6][i5] = (byte) i7;
    }

    public void c(int i5, boolean z2, int i6) {
        ((byte[][]) this.f380d)[i6][i5] = z2 ? (byte) 1 : (byte) 0;
    }

    public synchronized int d() {
        PackageInfo packageInfo;
        if (this.f378b == 0) {
            try {
                packageInfo = N2.b.a((Context) this.f380d).d(0, "com.google.android.gms");
            } catch (PackageManager.NameNotFoundException e6) {
                Log.w("Metadata", "Failed to find package ".concat(e6.toString()));
                packageInfo = null;
            }
            if (packageInfo != null) {
                this.f378b = packageInfo.versionCode;
            }
        }
        return this.f378b;
    }

    public synchronized int e() {
        int i5 = this.f379c;
        if (i5 != 0) {
            return i5;
        }
        Context context = (Context) this.f380d;
        PackageManager packageManager = context.getPackageManager();
        if (N2.b.a(context).f1789a.getPackageManager().checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("Metadata", "Google Play services missing or without correct permission.");
            return 0;
        }
        int i6 = 1;
        if (!L2.d.d()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                this.f379c = i6;
                return i6;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (queryBroadcastReceivers != null && !queryBroadcastReceivers.isEmpty()) {
            i6 = 2;
            this.f379c = i6;
            return i6;
        }
        Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
        if (true == L2.d.d()) {
            i6 = 2;
        }
        this.f379c = i6;
        return i6;
    }

    public String toString() {
        switch (this.f377a) {
            case 2:
                int i5 = this.f378b;
                int i6 = this.f379c;
                StringBuilder sb = new StringBuilder((i5 * 2 * i6) + 2);
                for (int i7 = 0; i7 < i6; i7++) {
                    byte[] bArr = ((byte[][]) this.f380d)[i7];
                    for (int i8 = 0; i8 < i5; i8++) {
                        byte b2 = bArr[i8];
                        if (b2 == 0) {
                            sb.append(" 0");
                        } else if (b2 != 1) {
                            sb.append("  ");
                        } else {
                            sb.append(" 1");
                        }
                    }
                    sb.append('\n');
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public r(Context context) {
        this.f377a = 0;
        this.f379c = 0;
        this.f380d = context;
    }

    public r(int i5, int i6) {
        this.f377a = 2;
        this.f380d = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i6, i5);
        this.f378b = i5;
        this.f379c = i6;
    }
}
