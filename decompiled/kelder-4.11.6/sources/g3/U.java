package g3;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import e0.C1280c;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class U implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9336S = 0;

    /* renamed from: T, reason: collision with root package name */
    public final int f9337T;

    /* renamed from: U, reason: collision with root package name */
    public final String f9338U;

    /* renamed from: V, reason: collision with root package name */
    public final Object f9339V;

    /* renamed from: W, reason: collision with root package name */
    public final Object f9340W;

    /* renamed from: X, reason: collision with root package name */
    public final Object f9341X;

    /* renamed from: Y, reason: collision with root package name */
    public final Object f9342Y;

    public U(X x6, int i5, String str, Object obj, Object obj2, Object obj3) {
        this.f9337T = i5;
        this.f9338U = str;
        this.f9339V = obj;
        this.f9340W = obj2;
        this.f9341X = obj3;
        Objects.requireNonNull(x6);
        this.f9342Y = x6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9336S) {
            case 0:
                X x6 = (X) this.f9342Y;
                C1366g0 c1366g0 = ((C1396q0) x6.f2277S).f9712W;
                C1396q0.g(c1366g0);
                if (!c1366g0.f9805T) {
                    Log.println(6, x6.M(), "Persisted config not initialized. Not logging error/warn");
                    return;
                }
                if (x6.f9392U == 0) {
                    C1365g c1365g = ((C1396q0) x6.f2277S).f9711V;
                    if (c1365g.f9556W == null) {
                        synchronized (c1365g) {
                            try {
                                if (c1365g.f9556W == null) {
                                    C1396q0 c1396q0 = (C1396q0) c1365g.f2277S;
                                    ApplicationInfo applicationInfo = c1396q0.f9708S.getApplicationInfo();
                                    String b2 = L2.d.b();
                                    if (applicationInfo != null) {
                                        String str = applicationInfo.processName;
                                        c1365g.f9556W = Boolean.valueOf(str != null && str.equals(b2));
                                    }
                                    if (c1365g.f9556W == null) {
                                        c1365g.f9556W = Boolean.TRUE;
                                        X x7 = c1396q0.f9713X;
                                        C1396q0.i(x7);
                                        x7.f9395X.a("My process not in the list of running processes");
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                    if (c1365g.f9556W.booleanValue()) {
                        x6.f9392U = 'C';
                    } else {
                        x6.f9392U = 'c';
                    }
                }
                if (x6.f9393V < 0) {
                    ((C1396q0) x6.f2277S).f9711V.I();
                    x6.f9393V = 161000L;
                }
                int i5 = this.f9337T;
                char c6 = x6.f9392U;
                long j = x6.f9393V;
                String str2 = this.f9338U;
                Object obj = this.f9339V;
                Object obj2 = this.f9340W;
                Object obj3 = this.f9341X;
                char charAt = "01VDIWEA?".charAt(i5);
                String N5 = X.N(true, str2, obj, obj2, obj3);
                StringBuilder sb = new StringBuilder(String.valueOf(charAt).length() + 1 + String.valueOf(c6).length() + String.valueOf(j).length() + 1 + N5.length());
                sb.append("2");
                sb.append(charAt);
                sb.append(c6);
                sb.append(j);
                sb.append(":");
                sb.append(N5);
                String sb2 = sb.toString();
                if (sb2.length() > 1024) {
                    sb2 = str2.substring(0, UserMetadata.MAX_ATTRIBUTE_SIZE);
                }
                C1280c c1280c = c1366g0.f9560W;
                if (c1280c != null) {
                    C1366g0 c1366g02 = (C1366g0) c1280c.f8522e;
                    c1366g02.C();
                    if (((C1366g0) c1280c.f8522e).G().getLong((String) c1280c.f8519b, 0L) == 0) {
                        c1280c.b();
                    }
                    if (sb2 == null) {
                        sb2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                    }
                    SharedPreferences G5 = c1366g02.G();
                    String str3 = (String) c1280c.f8520c;
                    long j6 = G5.getLong(str3, 0L);
                    String str4 = (String) c1280c.f8521d;
                    if (j6 <= 0) {
                        SharedPreferences.Editor edit = c1366g02.G().edit();
                        edit.putString(str4, sb2);
                        edit.putLong(str3, 1L);
                        edit.apply();
                        return;
                    }
                    T1 t12 = ((C1396q0) c1366g02.f2277S).f9716a0;
                    C1396q0.g(t12);
                    long nextLong = t12.B0().nextLong() & Long.MAX_VALUE;
                    long j7 = j6 + 1;
                    long j8 = Long.MAX_VALUE / j7;
                    SharedPreferences.Editor edit2 = c1366g02.G().edit();
                    if (nextLong < j8) {
                        edit2.putString(str4, sb2);
                    }
                    edit2.putLong(str3, j7);
                    edit2.apply();
                    return;
                }
                return;
            default:
                ((Z) this.f9339V).a(this.f9338U, this.f9337T, (IOException) this.f9340W, (byte[]) this.f9341X, (Map) this.f9342Y);
                return;
        }
    }

    public /* synthetic */ U(String str, Z z2, int i5, IOException iOException, byte[] bArr, Map map) {
        F2.C.h(z2);
        this.f9339V = z2;
        this.f9337T = i5;
        this.f9340W = iOException;
        this.f9341X = bArr;
        this.f9338U = str;
        this.f9342Y = map;
    }
}
