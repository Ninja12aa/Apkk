package S5;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class K2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ N2 f6951f;

    public K2(N2 n10, int i10, String str, Object obj, Object obj2, Object obj3) {
        this.f6946a = i10;
        this.f6947b = str;
        this.f6948c = obj;
        this.f6949d = obj2;
        this.f6950e = obj3;
        Objects.requireNonNull(n10);
        this.f6951f = n10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        N2 n10 = this.f6951f;
        C1042a3 c1042a3 = n10.f7124a.f7579e;
        C1178s3.k(c1042a3);
        if (!c1042a3.f7139b) {
            Log.println(6, n10.r(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        if (n10.f6992c == 0) {
            C1133m c1133m = n10.f7124a.f7578d;
            if (c1133m.f7440e == null) {
                synchronized (c1133m) {
                    try {
                        if (c1133m.f7440e == null) {
                            C1178s3 c1178s3 = c1133m.f7124a;
                            ApplicationInfo applicationInfo = c1178s3.f7575a.getApplicationInfo();
                            String strA = p370x5.e.a();
                            if (applicationInfo != null) {
                                String str = applicationInfo.processName;
                                c1133m.f7440e = Boolean.valueOf(str != null && str.equals(strA));
                            }
                            if (c1133m.f7440e == null) {
                                c1133m.f7440e = Boolean.TRUE;
                                N2 n11 = c1178s3.f7580f;
                                C1178s3.m(n11);
                                n11.f6995f.a("My process not in the list of running processes");
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (c1133m.f7440e.booleanValue()) {
                n10.f6992c = 'C';
            } else {
                n10.f6992c = 'c';
            }
        }
        if (n10.f6993d < 0) {
            n10.f7124a.f7578d.m();
            n10.f6993d = 192000L;
        }
        int i10 = this.f6946a;
        char c10 = n10.f6992c;
        long j10 = n10.f6993d;
        String str2 = this.f6947b;
        Object obj = this.f6948c;
        Object obj2 = this.f6949d;
        Object obj3 = this.f6950e;
        char cCharAt = "01VDIWEA?".charAt(i10);
        String strS = N2.s(true, str2, obj, obj2, obj3);
        StringBuilder sb2 = new StringBuilder(p246p8.a.e(String.valueOf(cCharAt).length() + 1, String.valueOf(c10).length(), String.valueOf(j10).length(), 1) + strS.length());
        sb2.append('2');
        sb2.append(cCharAt);
        sb2.append(c10);
        sb2.append(j10);
        sb2.append(':');
        sb2.append(strS);
        String string = sb2.toString();
        if (string.length() > 1024) {
            string = str2.substring(0, 1024);
        }
        Y2 y10 = c1042a3.f7190e;
        if (y10 != null) {
            C1042a3 c1042a4 = y10.f7157e;
            c1042a4.g();
            if (y10.f7157e.l().getLong(y10.f7153a, 0L) == 0) {
                y10.a();
            }
            if (string == null) {
                string = "";
            }
            SharedPreferences sharedPreferencesL = c1042a4.l();
            String str3 = y10.f7154b;
            long j11 = sharedPreferencesL.getLong(str3, 0L);
            String str4 = y10.f7155c;
            if (j11 <= 0) {
                SharedPreferences.Editor editorEdit = c1042a4.l().edit();
                editorEdit.putString(str4, string);
                editorEdit.putLong(str3, 1L);
                editorEdit.apply();
                return;
            }
            z6 z6Var = c1042a4.f7124a.f7583i;
            C1178s3.k(z6Var);
            long jNextLong = z6Var.k0().nextLong() & Long.MAX_VALUE;
            long j12 = j11 + 1;
            long j13 = Long.MAX_VALUE / j12;
            SharedPreferences.Editor editorEdit2 = c1042a4.l().edit();
            if (jNextLong < j13) {
                editorEdit2.putString(str4, string);
            }
            editorEdit2.putLong(str3, j12);
            editorEdit2.apply();
        }
    }
}
