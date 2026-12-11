package L3;

import B.C0015f0;
import C0.C0042c;
import C0.InterfaceC0044d;
import H1.K;
import H1.w;
import N1.A;
import N1.C0170k;
import N1.C0178t;
import O3.e;
import P2.c;
import P2.f;
import V1.r;
import W3.b;
import X2.E3;
import Y0.d;
import Y2.Q7;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.measurement.C0824f1;
import com.google.android.gms.internal.measurement.C0844h1;
import com.google.android.gms.internal.measurement.C0913o1;
import com.google.android.gms.internal.measurement.C0966u1;
import com.google.android.gms.internal.measurement.R1;
import com.google.android.gms.internal.measurement.T1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1047d4;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.InterfaceC1094j3;
import com.google.firebase.perf.util.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import g3.G;
import g3.InterfaceC1412w;
import io.flutter.Build;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import k3.AbstractC1497j;
import k3.InterfaceC1489b;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public class a implements InterfaceC0044d, c, Q7, InterfaceC1094j3, InterfaceC1489b, d, Z3.c, T3.d, InterfaceC1412w {

    /* renamed from: T, reason: collision with root package name */
    public static a f2350T;

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ a f2351U = new a(11);

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ a f2352V = new a(18);

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ a f2353W = new a(19);

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ a f2354X = new a(20);

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ a f2355Y = new a(21);

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ a f2356Z = new a(22);

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ a f2357a0 = new a(23);

    /* renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ a f2358b0 = new a(24);

    /* renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ a f2359c0 = new a(25);

    /* renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ a f2360d0 = new a(26);

    /* renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ a f2361e0 = new a(27);

    /* renamed from: f0, reason: collision with root package name */
    public static final /* synthetic */ a f2362f0 = new a(28);

    /* renamed from: g0, reason: collision with root package name */
    public static final /* synthetic */ a f2363g0 = new a(29);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f2364S;

    public /* synthetic */ a(int i5) {
        this.f2364S = i5;
    }

    public static final Bundle i(String str) {
        ScheduledExecutorService scheduledExecutorService = r.f3511c;
        Bundle bundle = new Bundle();
        bundle.putLong("1_timestamp_ms", System.currentTimeMillis());
        bundle.putString("0_auth_logger_id", str);
        bundle.putString("3_method", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        bundle.putString("2_result", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        bundle.putString("5_error_message", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        bundle.putString("4_error_code", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        bundle.putString("6_extras", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        return bundle;
    }

    public static b j(byte[][] bArr, int i5) {
        int i6 = i5 * 2;
        int length = bArr[0].length + i6;
        int length2 = bArr.length + i6;
        b bVar = new b(length, length2);
        int[] iArr = bVar.f3630V;
        int length3 = iArr.length;
        for (int i7 = 0; i7 < length3; i7++) {
            iArr[i7] = 0;
        }
        int i8 = (length2 - i5) - 1;
        int i9 = 0;
        while (i9 < bArr.length) {
            byte[] bArr2 = bArr[i9];
            for (int i10 = 0; i10 < bArr[0].length; i10++) {
                if (bArr2[i10] == 1) {
                    bVar.e(i10 + i5, i8);
                }
            }
            i9++;
            i8--;
        }
        return bVar;
    }

    public static Uri k(File file, File file2) {
        if (file2.exists()) {
            file2.delete();
        }
        if (file.renameTo(file2)) {
            return Uri.fromFile(file2);
        }
        throw new C0015f0("Failed to overwrite the file: " + file2.getAbsolutePath(), null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:136:0x01c9, code lost:
    
        r4 = (r4 - r10) - r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x044a A[LOOP:12: B:215:0x0448->B:216:0x044a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0503  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final W3.b l(java.lang.String r30, int r31, java.util.EnumMap r32) {
        /*
            Method dump skipped, instructions count: 1312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L3.a.l(java.lang.String, int, java.util.EnumMap):W3.b");
    }

    public static void q(K k6, String tag, String string) {
        l.f(tag, "tag");
        l.f(string, "string");
        s(k6, tag, string);
    }

    public static void r(K k6, String tag, String str, Object... objArr) {
        l.f(tag, "tag");
        synchronized (w.f1988b) {
        }
    }

    public static void s(K k6, String tag, String string) {
        l.f(tag, "tag");
        l.f(string, "string");
        synchronized (w.f1988b) {
        }
    }

    public static byte[][] u(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i5 = 0; i5 < bArr.length; i5++) {
            int length = (bArr.length - i5) - 1;
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                bArr2[i6][length] = bArr[i5][i6];
            }
        }
        return bArr2;
    }

    @Override // P2.c
    public int a(Context context, String str, boolean z2) {
        return f.d(context, str, z2);
    }

    @Override // P2.c
    public int b(Context context, String str) {
        return f.a(context, str);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.InterfaceC1094j3
    public String c(Object obj) {
        return ((C1047d4) obj).f7849S;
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
    }

    @Override // Z3.c
    public void e(Z3.d dVar) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) 0);
        while (true) {
            if (!dVar.b()) {
                break;
            }
            sb.append(dVar.a());
            int i5 = dVar.f5079d + 1;
            dVar.f5079d = i5;
            if (E3.f(dVar.f5076a, i5, 5) != 5) {
                dVar.f5080e = 0;
                break;
            }
        }
        int length = sb.length() - 1;
        StringBuilder sb2 = dVar.f5078c;
        int length2 = sb2.length() + length + 1;
        dVar.c(length2);
        boolean z2 = dVar.f5081f.f5089b - length2 > 0;
        if (dVar.b() || z2) {
            if (length <= 249) {
                sb.setCharAt(0, (char) length);
            } else {
                if (length > 1555) {
                    throw new IllegalStateException("Message length not in valid ranges: ".concat(String.valueOf(length)));
                }
                sb.setCharAt(0, (char) ((length / 250) + 249));
                sb.insert(1, (char) (length % 250));
            }
        }
        int length3 = sb.length();
        for (int i6 = 0; i6 < length3; i6++) {
            int length4 = (((sb2.length() + 1) * 149) % Constants.MAX_HOST_LENGTH) + 1 + sb.charAt(i6);
            if (length4 > 255) {
                length4 -= 256;
            }
            dVar.d((char) length4);
        }
    }

    @Override // Y2.Q7
    public Object f(Object obj) {
        return ((e) obj).a();
    }

    @Override // k3.InterfaceC1489b
    public /* synthetic */ Object g(AbstractC1497j abstractC1497j) {
        return null;
    }

    @Override // Y0.d
    public void m() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    /* JADX WARN: Code restructure failed: missing block: B:295:0x068b, code lost:
    
        if (r8 != false) goto L371;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ed, code lost:
    
        r5 = r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03a2 A[LOOP:3: B:103:0x03a0->B:104:0x03a2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x07fc  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0102 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:489:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:510:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x018e A[LOOP:1: B:67:0x0161->B:75:0x018e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x019d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0287  */
    @Override // T3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public W3.b n(java.lang.String r29, int r30, java.util.EnumMap r31) {
        /*
            Method dump skipped, instructions count: 2172
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L3.a.n(java.lang.String, int, java.util.EnumMap):W3.b");
    }

    public synchronized C0170k o() {
        C0178t b2 = N1.w.b(w.b());
        if (b2 == null) {
            return C0170k.f2649d.s();
        }
        return b2.f2715e;
    }

    public boolean p(CharSequence charSequence) {
        return false;
    }

    public synchronized void t(String accessToken) {
        l.f(accessToken, "accessToken");
        synchronized (w.f1988b) {
        }
        synchronized (this) {
            A.f2571d.put(accessToken, "ACCESS_TOKEN_REMOVED");
        }
    }

    @Override // g3.InterfaceC1412w
    public Object zza() {
        switch (this.f2364S) {
            case IWLAN_VALUE:
                return new Boolean(((Boolean) C0913o1.f7470a.get()).booleanValue());
            case LTE_CA_VALUE:
                List list = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(3600000L, "measurement.app_uninstalled_additional_ad_id_cache_time", 1).get();
            case 20:
                List list2 = G.f9110a;
                return (String) C0966u1.f7590c.get();
            case Build.API_LEVELS.API_21 /* 21 */:
                List list3 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(100000L, "measurement.store.max_stored_events_per_app", 20).get()).longValue());
            case Build.API_LEVELS.API_22 /* 22 */:
                List list4 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(600000L, "measurement.sgtm.upload.retry_interval", 51).get();
            case Build.API_LEVELS.API_23 /* 23 */:
                List list5 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(10L, "measurement.sgtm.batch.retry_max_count", 42).get()).longValue());
            case 24:
                List list6 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(600000L, "measurement.sgtm.upload.min_delay_after_background", 48).get();
            case 25:
                List list7 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(3600000L, "measurement.upload.interval", 65).get();
            case Build.API_LEVELS.API_26 /* 26 */:
                List list8 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(86400000L, "measurement.upload.stale_data_deletion_interval", 53).get();
            case Build.API_LEVELS.API_27 /* 27 */:
                List list9 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(6L, "measurement.upload.retry_count", 76).get()).longValue());
            case Build.API_LEVELS.API_28 /* 28 */:
                List list10 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(5000L, "measurement.service_client.idle_disconnect_millis", 36).get();
            default:
                List list11 = G.f9110a;
                R1.f7106T.get();
                return (Long) T1.f7127a.f(-1L, "measurement.test.long_flag", 4).get();
        }
    }

    public a(RecyclerView recyclerView) {
        this.f2364S = 15;
    }

    @Override // C0.InterfaceC0044d
    public Object h(C0042c c0042c) {
        throw c0042c;
    }
}
