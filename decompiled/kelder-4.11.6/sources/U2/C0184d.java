package U2;

import B.AbstractC0020i;
import C0.C0058o;
import V.C0185a;
import V.E;
import X2.P3;
import android.app.ActivityManager;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Range;
import android.util.SparseIntArray;
import androidx.profileinstaller.ProfileInstallReceiver;
import c0.C0736y;
import c0.C0737z;
import com.facebook.appevents.AppEventsConstants;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import d3.C1275b;
import e3.F;
import g3.B0;
import g3.C0;
import g3.C1366g0;
import g3.C1378k0;
import g3.C1396q0;
import g3.C1414w1;
import g3.EnumC1368h;
import g3.EnumC1420z0;
import g3.G;
import g3.S1;
import g3.T0;
import g3.V;
import g3.X;
import io.flutter.Build;
import java.io.Serializable;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import k3.C1498k;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* renamed from: U2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public /* synthetic */ class C0184d implements E2.i, E2.h, H.c, Y0.d, T3.d, v0.d, S1, i1.m {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f3141S;

    /* renamed from: T, reason: collision with root package name */
    public Object f3142T;

    public /* synthetic */ C0184d(int i5, Object obj) {
        this.f3141S = i5;
        this.f3142T = obj;
    }

    public static int c(int i5, int i6) {
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < i5; i9++) {
            i7++;
            if (i7 == i6) {
                i8++;
                i7 = 0;
            } else if (i7 > i6) {
                i8++;
                i7 = 1;
            }
        }
        return i7 + 1 > i6 ? i8 + 1 : i8;
    }

    public static C0184d k(String str) {
        return new C0184d(21, (TextUtils.isEmpty(str) || str.length() > 1) ? EnumC1420z0.UNINITIALIZED : C0.e(str.charAt(0)));
    }

    @Override // i1.m
    public String[] a() {
        return ((WebViewProviderFactoryBoundaryInterface) this.f3142T).getSupportedFeatures();
    }

    @Override // E2.h
    public /* synthetic */ void b(Object obj) {
        switch (this.f3141S) {
            case 1:
                ((b3.c) obj).b((LocationResult) this.f3142T);
                break;
            case 2:
                ((b3.c) obj).a((LocationAvailability) this.f3142T);
                break;
            default:
                ((k) this.f3142T).f3153d.zzc();
                break;
        }
    }

    @Override // Y0.d
    public void d(int i5, Serializable serializable) {
        String str;
        switch (i5) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i5 == 6 || i5 == 7 || i5 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f3142T).setResultCode(i5);
    }

    public F e() {
        try {
            C1275b c1275b = (C1275b) this.f3142T;
            Parcel f6 = c1275b.f(c1275b.K(), 3);
            F f7 = (F) V2.r.a(f6, F.CREATOR);
            f6.recycle();
            return f7;
        } catch (RemoteException e6) {
            throw new e3.x(e6);
        }
    }

    public void f(boolean z2) {
        ((WebSettingsBoundaryInterface) this.f3142T).setPaymentRequestEnabled(z2);
    }

    public void g() {
        long j;
        C1414w1 c1414w1 = (C1414w1) this.f3142T;
        c1414w1.C();
        C1396q0 c1396q0 = (C1396q0) c1414w1.f2277S;
        C1366g0 c1366g0 = c1396q0.f9712W;
        C1396q0.g(c1366g0);
        L2.c cVar = c1396q0.f9718c0;
        cVar.getClass();
        if (c1366g0.L(System.currentTimeMillis())) {
            C1366g0 c1366g02 = c1396q0.f9712W;
            C1396q0.g(c1366g02);
            c1366g02.f9567d0.b(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                X x6 = c1396q0.f9713X;
                C1396q0.i(x6);
                x6.f9403f0.a("Detected application was in foreground");
                cVar.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (c1396q0.f9711V.N(null, G.f9124e1)) {
                    cVar.getClass();
                    j = SystemClock.elapsedRealtime();
                } else {
                    j = 0;
                }
                l(currentTimeMillis, j);
            }
        }
    }

    @Override // v0.d
    public Object get() {
        int d4;
        C0185a c0185a = (C0185a) this.f3142T;
        int a3 = P3.a(c0185a);
        int b2 = P3.b(c0185a);
        int i5 = c0185a.f3328e;
        if (i5 == -1) {
            B5.a.b("DefAudioResolver", "Using fallback AUDIO channel count: 1");
            i5 = 1;
        } else {
            B5.a.b("DefAudioResolver", "Using supplied AUDIO channel count: " + i5);
        }
        Range range = C0185a.f3323g;
        Range range2 = c0185a.f3327d;
        if (range.equals(range2)) {
            B5.a.b("DefAudioResolver", "Using fallback AUDIO sample rate: 44100Hz");
            d4 = 44100;
        } else {
            d4 = P3.d(range2, i5, b2, ((Integer) range2.getUpper()).intValue());
            B5.a.b("DefAudioResolver", "Using AUDIO sample rate resolved from AudioSpec: " + d4 + "Hz");
        }
        List list = Y.i.f4090e;
        C0058o c0058o = new C0058o();
        c0058o.f700S = -1;
        c0058o.f701T = -1;
        c0058o.f702U = -1;
        c0058o.f703V = -1;
        c0058o.f700S = Integer.valueOf(a3);
        c0058o.f703V = Integer.valueOf(b2);
        c0058o.f702U = Integer.valueOf(i5);
        c0058o.f701T = Integer.valueOf(d4);
        return c0058o.o();
    }

    @Override // i1.m
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) B5.a.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f3142T).getStatics());
    }

    @Override // i1.m
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) B5.a.a(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f3142T).getWebkitToCompatConverter());
    }

    public void h(int i5, String str, List list, boolean z2, boolean z6) {
        V v3;
        int i6 = i5 - 1;
        C1378k0 c1378k0 = (C1378k0) this.f3142T;
        if (i6 == 0) {
            X x6 = ((C1396q0) c1378k0.f2277S).f9713X;
            C1396q0.i(x6);
            v3 = x6.f9402e0;
        } else if (i6 != 1) {
            if (i6 == 3) {
                X x7 = ((C1396q0) c1378k0.f2277S).f9713X;
                C1396q0.i(x7);
                v3 = x7.f9403f0;
            } else if (i6 != 4) {
                X x8 = ((C1396q0) c1378k0.f2277S).f9713X;
                C1396q0.i(x8);
                v3 = x8.f9401d0;
            } else if (z2) {
                X x9 = ((C1396q0) c1378k0.f2277S).f9713X;
                C1396q0.i(x9);
                v3 = x9.f9399b0;
            } else if (z6) {
                X x10 = ((C1396q0) c1378k0.f2277S).f9713X;
                C1396q0.i(x10);
                v3 = x10.f9398a0;
            } else {
                X x11 = ((C1396q0) c1378k0.f2277S).f9713X;
                C1396q0.i(x11);
                v3 = x11.f9400c0;
            }
        } else if (z2) {
            X x12 = ((C1396q0) c1378k0.f2277S).f9713X;
            C1396q0.i(x12);
            v3 = x12.f9396Y;
        } else if (z6) {
            X x13 = ((C1396q0) c1378k0.f2277S).f9713X;
            C1396q0.i(x13);
            v3 = x13.f9395X;
        } else {
            X x14 = ((C1396q0) c1378k0.f2277S).f9713X;
            C1396q0.i(x14);
            v3 = x14.f9397Z;
        }
        int size = list.size();
        if (size == 1) {
            v3.b(list.get(0), str);
            return;
        }
        if (size == 2) {
            v3.c(list.get(0), str, list.get(1));
        } else if (size != 3) {
            v3.a(str);
        } else {
            v3.d(str, list.get(0), list.get(1), list.get(2));
        }
    }

    public void i(long j, long j6) {
        C1414w1 c1414w1 = (C1414w1) this.f3142T;
        c1414w1.C();
        c1414w1.G();
        C1396q0 c1396q0 = (C1396q0) c1414w1.f2277S;
        C1366g0 c1366g0 = c1396q0.f9712W;
        C1396q0.g(c1366g0);
        boolean L5 = c1366g0.L(j);
        C1366g0 c1366g02 = c1396q0.f9712W;
        if (L5) {
            C1396q0.g(c1366g02);
            c1366g02.f9567d0.b(true);
            c1396q0.q().H();
        }
        C1396q0.g(c1366g02);
        c1366g02.f9571h0.b(j);
        if (c1366g02.f9567d0.a()) {
            l(j, j6);
        }
    }

    public void j(B0 b02, int i5) {
        EnumC1368h enumC1368h = EnumC1368h.UNSET;
        if (i5 != -30) {
            if (i5 != -20) {
                if (i5 == -10) {
                    enumC1368h = EnumC1368h.MANIFEST;
                } else if (i5 != 0) {
                    if (i5 == 30) {
                        enumC1368h = EnumC1368h.INITIALIZATION;
                    }
                }
            }
            enumC1368h = EnumC1368h.API;
        } else {
            enumC1368h = EnumC1368h.TCF;
        }
        ((EnumMap) this.f3142T).put((EnumMap) b02, (B0) enumC1368h);
    }

    public void l(long j, long j6) {
        C1414w1 c1414w1 = (C1414w1) this.f3142T;
        c1414w1.C();
        C1396q0 c1396q0 = (C1396q0) c1414w1.f2277S;
        if (c1396q0.a()) {
            C1366g0 c1366g0 = c1396q0.f9712W;
            C1396q0.g(c1366g0);
            c1366g0.f9571h0.b(j);
            c1396q0.f9718c0.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9403f0.b(Long.valueOf(elapsedRealtime), "Session started, time");
            long j7 = j / 1000;
            Long valueOf = Long.valueOf(j7);
            T0 t02 = c1396q0.f9720e0;
            C1396q0.h(t02);
            t02.N(j, valueOf, "auto", "_sid");
            C1396q0.g(c1366g0);
            c1366g0.f9572i0.b(j7);
            c1366g0.f9567d0.b(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j7);
            C1396q0.h(t02);
            t02.K("auto", "_s", bundle, j, j6);
            String e6 = c1366g0.f9576n0.e();
            if (TextUtils.isEmpty(e6)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", e6);
            C1396q0.h(t02);
            t02.K("auto", "_ssr", bundle2, j, j6);
        }
    }

    @Override // Y0.d
    public void m() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // T3.d
    public W3.b n(String str, int i5, EnumMap enumMap) {
        if (i5 != 15) {
            throw new IllegalArgumentException("Can only encode UPC-A, but got ".concat(AbstractC0020i.t(i5)));
        }
        return ((a4.f) this.f3142T).n(AppEventsConstants.EVENT_PARAM_VALUE_NO.concat(String.valueOf(str)), 8, enumMap);
    }

    public void o(B0 b02, EnumC1368h enumC1368h) {
        ((EnumMap) this.f3142T).put((EnumMap) b02, (B0) enumC1368h);
    }

    @Override // H.c
    public void onSuccess(Object obj) {
        switch (this.f3141S) {
            case 4:
                B5.a.b("Recorder", "Encodings end successfully.");
                E e6 = (E) this.f3142T;
                e6.i(e6.f3237Q);
                return;
            case 5:
                return;
            case 14:
                return;
            default:
                C0737z c0737z = (C0737z) obj;
                C0736y c0736y = (C0736y) this.f3142T;
                c0736y.f6510q.getClass();
                long g2 = I3.a.g();
                if (c0737z.f6525f.get()) {
                    throw new IllegalStateException("The buffer is submitted or canceled.");
                }
                v0.e.a(g2 >= 0);
                c0737z.f6526g = g2;
                if (c0737z.f6525f.get()) {
                    throw new IllegalStateException("The buffer is submitted or canceled.");
                }
                c0737z.f6527h = true;
                c0737z.b();
                H.l.a(H.l.f(c0737z.f6523d), new C0184d(14, this), c0736y.f6502h);
                return;
        }
    }

    @Override // H.c
    public void q(Throwable th) {
        switch (this.f3141S) {
            case 4:
                E e6 = (E) this.f3142T;
                v0.e.g(e6.f3264o != null, "In-progress recording shouldn't be null");
                e6.f3264o.getClass();
                B5.a.b("Recorder", "Encodings end with error: " + th);
                e6.i(e6.f3221A == null ? 8 : 6);
                break;
            case 5:
                B5.a.i("VideoEncoderSession", "VideoEncoder configuration failed.", th);
                ((M.h) this.f3142T).l();
                break;
            case 14:
                boolean z2 = th instanceof MediaCodec.CodecException;
                C0184d c0184d = (C0184d) this.f3142T;
                if (!z2) {
                    ((C0736y) c0184d.f3142T).b(0, th.getMessage(), th);
                    break;
                } else {
                    C0736y c0736y = (C0736y) c0184d.f3142T;
                    MediaCodec.CodecException codecException = (MediaCodec.CodecException) th;
                    c0736y.getClass();
                    c0736y.b(1, codecException.getMessage(), codecException);
                    break;
                }
            default:
                ((C0736y) this.f3142T).b(0, "Unable to acquire InputBuffer.", th);
                break;
        }
    }

    public String toString() {
        switch (this.f3141S) {
            case 20:
                StringBuilder sb = new StringBuilder(AppEventsConstants.EVENT_PARAM_VALUE_YES);
                for (B0 b02 : B0.values()) {
                    EnumC1368h enumC1368h = (EnumC1368h) ((EnumMap) this.f3142T).get(b02);
                    if (enumC1368h == null) {
                        enumC1368h = EnumC1368h.UNSET;
                    }
                    sb.append(enumC1368h.f9589S);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // E2.i
    public void v(Object obj, Object obj2) {
        b3.f fVar = (b3.f) this.f3142T;
        D d4 = (D) ((l) obj).n();
        f fVar2 = new f(0, (C1498k) obj2);
        Parcel K5 = d4.K();
        AbstractC0183c.b(K5, fVar);
        K5.writeStrongBinder(fVar2);
        K5.writeString(null);
        d4.M(K5, 63);
    }

    @Override // g3.S1
    public void zza(String str, String str2, Bundle bundle) {
        boolean isEmpty = TextUtils.isEmpty(str);
        T0 t02 = (T0) this.f3142T;
        if (isEmpty) {
            t02.G("auto", "_err", bundle);
        } else {
            t02.getClass();
            throw new IllegalStateException("Unexpected call on client side");
        }
    }

    public /* synthetic */ C0184d(int i5, boolean z2) {
        this.f3141S = i5;
    }

    public C0184d(V2.c cVar) {
        this.f3141S = 19;
        F2.C.h(cVar);
        this.f3142T = cVar;
    }

    public C0184d(C1378k0 c1378k0) {
        this.f3141S = 23;
        Objects.requireNonNull(c1378k0);
        this.f3142T = c1378k0;
    }

    public C0184d(T0 t02) {
        this.f3141S = 24;
        Objects.requireNonNull(t02);
        this.f3142T = t02;
    }

    public C0184d(C1414w1 c1414w1) {
        this.f3141S = 26;
        Objects.requireNonNull(c1414w1);
        this.f3142T = c1414w1;
    }

    public C0184d(EnumMap enumMap) {
        this.f3141S = 20;
        EnumMap enumMap2 = new EnumMap(B0.class);
        this.f3142T = enumMap2;
        enumMap2.putAll(enumMap);
    }

    public C0184d(int i5) {
        this.f3141S = i5;
        switch (i5) {
            case 12:
                this.f3142T = new a4.f(0);
                break;
            case 20:
                this.f3142T = new EnumMap(B0.class);
                break;
            case Build.API_LEVELS.API_27 /* 27 */:
                this.f3142T = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.f3142T = new SparseIntArray();
                break;
        }
    }
}
