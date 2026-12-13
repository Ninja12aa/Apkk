package J2;

import android.util.Log;
import java.util.TreeSet;

/* loaded from: classes.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public TreeSet f3476a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3477b;

    public /* synthetic */ C(int i9) {
        this.f3477b = i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d A[Catch: all -> 0x000f, TryCatch #1 {all -> 0x000f, all -> 0x0022, blocks: (B:35:0x0004, B:37:0x0008, B:8:0x0029, B:10:0x002d, B:15:0x0033, B:16:0x0035, B:18:0x0039, B:20:0x0047, B:23:0x0057, B:26:0x0054, B:4:0x0011, B:7:0x0027, B:33:0x0023, B:30:0x001d), top: B:34:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0039 A[Catch: all -> 0x000f, TryCatch #1 {all -> 0x000f, all -> 0x0022, blocks: (B:35:0x0004, B:37:0x0008, B:8:0x0029, B:10:0x002d, B:15:0x0033, B:16:0x0035, B:18:0x0039, B:20:0x0047, B:23:0x0057, B:26:0x0054, B:4:0x0011, B:7:0x0027, B:33:0x0023, B:30:0x001d), top: B:34:0x0004 }] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void a(boolean z8) {
        TreeSet treeSet;
        TreeSet treeSet2;
        TreeSet f9;
        synchronized (this) {
            if (!z8) {
                try {
                    treeSet = this.f3476a;
                } catch (Throwable th) {
                    O2.a.a(th, E.class);
                } finally {
                }
                if (treeSet != null && !treeSet.isEmpty()) {
                    treeSet2 = this.f3476a;
                    if (treeSet2 != null || treeSet2.isEmpty()) {
                        switch (this.f3477b) {
                            case 2:
                                if (q2.s.a().getApplicationInfo().targetSdkVersion >= 30) {
                                    Log.w(O2.a.b(E.class) ? null : "J2.E", "Apps that target Android API 30+ (Android 11+) cannot call Facebook native apps unless the package visibility needs are declared. Please follow https://developers.facebook.com/docs/android/troubleshooting/#faq_267321845055988 to make the declaration.");
                                    break;
                                }
                                break;
                        }
                    }
                }
            }
            E e9 = E.f3479a;
            if (!O2.a.b(E.class)) {
                f9 = e9.f(this);
                this.f3476a = f9;
                treeSet2 = this.f3476a;
                if (treeSet2 != null) {
                }
                switch (this.f3477b) {
                }
            }
            f9 = null;
            this.f3476a = f9;
            treeSet2 = this.f3476a;
            if (treeSet2 != null) {
            }
            switch (this.f3477b) {
            }
        }
    }

    public final String b() {
        switch (this.f3477b) {
            case 0:
                return "com.facebook.arstudio.player";
            case 1:
                return "com.instagram.android";
            case 2:
                return "com.facebook.katana";
            case 3:
                return "com.facebook.orca";
            default:
                return "com.facebook.wakizashi";
        }
    }

    public final void c() {
    }
}
