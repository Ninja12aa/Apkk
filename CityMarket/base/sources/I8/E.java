package I8;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2963a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2964b = 4;

    public static void a(int i10, String str, String str2) {
        String strL = Dc.a.l(str, "=> ", str2);
        if (i10 == 3) {
            Log.d("FormalHASDK", strL);
            return;
        }
        if (i10 == 5) {
            Log.w("FormalHASDK", strL);
        } else if (i10 != 6) {
            Log.i("FormalHASDK", strL);
        } else {
            Log.e("FormalHASDK", strL);
        }
    }

    public final boolean b(int i10) {
        return this.f2963a && i10 >= this.f2964b;
    }
}
