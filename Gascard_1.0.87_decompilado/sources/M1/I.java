package M1;

import android.util.Log;
import java.util.TreeSet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class I {

    /* renamed from: a, reason: collision with root package name */
    public TreeSet f2004a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2005b;

    public /* synthetic */ I(int i6) {
        this.f2005b = i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d A[Catch: all -> 0x000f, TryCatch #1 {all -> 0x000f, all -> 0x0022, blocks: (B:35:0x0004, B:37:0x0008, B:8:0x0029, B:10:0x002d, B:15:0x0033, B:16:0x0035, B:18:0x0039, B:20:0x0047, B:25:0x0054, B:23:0x0057, B:4:0x0011, B:7:0x0027, B:33:0x0023, B:30:0x001d), top: B:34:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0039 A[Catch: all -> 0x000f, TryCatch #1 {all -> 0x000f, all -> 0x0022, blocks: (B:35:0x0004, B:37:0x0008, B:8:0x0029, B:10:0x002d, B:15:0x0033, B:16:0x0035, B:18:0x0039, B:20:0x0047, B:25:0x0054, B:23:0x0057, B:4:0x0011, B:7:0x0027, B:33:0x0023, B:30:0x001d), top: B:34:0x0004 }] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void a(boolean z3) {
        TreeSet treeSet;
        TreeSet treeSet2;
        TreeSet f2;
        String str = null;
        if (!z3) {
            try {
                treeSet = this.f2004a;
            } catch (Throwable th) {
                R1.a.a(th, J.class);
            } finally {
            }
            if (treeSet != null && !treeSet.isEmpty()) {
                treeSet2 = this.f2004a;
                if (treeSet2 != null || treeSet2.isEmpty()) {
                    switch (this.f2005b) {
                        case 2:
                            if (t1.s.a().getApplicationInfo().targetSdkVersion >= 30) {
                                if (!R1.a.b(J.class)) {
                                    str = "M1.J";
                                }
                                Log.w(str, "Apps that target Android API 30+ (Android 11+) cannot call Facebook native apps unless the package visibility needs are declared. Please follow https://developers.facebook.com/docs/android/troubleshooting/#faq_267321845055988 to make the declaration.");
                                break;
                            }
                            break;
                    }
                }
            }
        }
        J j = J.f2006a;
        if (!R1.a.b(J.class)) {
            f2 = j.f(this);
            this.f2004a = f2;
            treeSet2 = this.f2004a;
            if (treeSet2 != null) {
            }
            switch (this.f2005b) {
            }
        }
        f2 = null;
        this.f2004a = f2;
        treeSet2 = this.f2004a;
        if (treeSet2 != null) {
        }
        switch (this.f2005b) {
        }
    }

    public final String b() {
        switch (this.f2005b) {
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
