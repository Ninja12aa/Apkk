package J5;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_common.zzii;
import com.google.android.gms.internal.mlkit_vision_common.zzio;
import com.google.android.gms.internal.mlkit_vision_common.zziv;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.sdkinternal.CommonUtils;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import p275r5.C3244m;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class n5 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static F5 f3611j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final K5 f3612k = K5.d(new Object[]{"optional-module-barcode", OptionalModuleUtils.BARCODE_MODULE_ID});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0731g5 f3615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPrefManager f3616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Task f3617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Task f3618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f3621i = new HashMap();

    public n5(Context context, final SharedPrefManager sharedPrefManager, InterfaceC0731g5 interfaceC0731g5, String str) {
        new HashMap();
        this.f3613a = context.getPackageName();
        this.f3614b = CommonUtils.getAppVersion(context);
        this.f3616d = sharedPrefManager;
        this.f3615c = interfaceC0731g5;
        z5.a();
        this.f3619g = str;
        this.f3617e = MLTaskExecutor.getInstance().scheduleCallable(new Callable() { // from class: J5.k5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                n5 n5Var = this.f3582a;
                n5Var.getClass();
                return C3244m.f35614c.a(n5Var.f3619g);
            }
        });
        MLTaskExecutor mLTaskExecutor = MLTaskExecutor.getInstance();
        sharedPrefManager.getClass();
        this.f3618f = mLTaskExecutor.scheduleCallable(new Callable() { // from class: J5.l5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return sharedPrefManager.getMlSdkInstanceId();
            }
        });
        K5 k10 = f3612k;
        this.f3620h = k10.containsKey(str) ? DynamiteModule.d(context, (String) k10.get(str), false) : -1;
    }

    public final void a(x5 x5Var, final zziv zzivVar) {
        zzii zziiVar;
        zzio zzioVar;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = this.f3621i;
        if (map.get(zzivVar) != null && jElapsedRealtime - ((Long) map.get(zzivVar)).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
            return;
        }
        map.put(zzivVar, Long.valueOf(jElapsedRealtime));
        C0788p3 c0788p3 = new C0788p3();
        int i10 = x5Var.f3783a;
        if (i10 == -1) {
            zziiVar = zzii.BITMAP;
        } else if (i10 == 35) {
            zziiVar = zzii.YUV_420_888;
        } else if (i10 == 842094169) {
            zziiVar = zzii.YV12;
        } else if (i10 != 16) {
            zziiVar = i10 != 17 ? zzii.UNKNOWN_FORMAT : zzii.NV21;
        } else {
            zziiVar = zzii.NV16;
        }
        c0788p3.f3632c = zziiVar;
        int i11 = x5Var.f3784b;
        if (i11 == 1) {
            zzioVar = zzio.BITMAP;
        } else if (i11 == 2) {
            zzioVar = zzio.BYTEARRAY;
        } else if (i11 != 3) {
            zzioVar = i11 != 4 ? zzio.ANDROID_MEDIA_IMAGE : zzio.FILEPATH;
        } else {
            zzioVar = zzio.BYTEBUFFER;
        }
        c0788p3.f3631b = zzioVar;
        c0788p3.f3633d = Integer.valueOf(x5Var.f3785c & Integer.MAX_VALUE);
        c0788p3.f3635f = Integer.valueOf(x5Var.f3786d & Integer.MAX_VALUE);
        c0788p3.f3634e = Integer.valueOf(x5Var.f3787e & Integer.MAX_VALUE);
        c0788p3.f3630a = Long.valueOf(Long.MAX_VALUE & x5Var.f3788f);
        c0788p3.f3636g = Integer.valueOf(x5Var.f3789g & Integer.MAX_VALUE);
        C0799r3 c0799r3 = new C0799r3(c0788p3, null);
        C0829w3 c0829w3 = new C0829w3();
        c0829w3.f3778c = c0799r3;
        final o5 o5VarA = o5.a(c0829w3);
        Task task = this.f3617e;
        final String strA = task.isSuccessful() ? (String) task.getResult() : C3244m.f35614c.a(this.f3619g);
        MLTaskExecutor.workerThreadExecutor().execute(new Runnable() { // from class: J5.m5
            /* JADX WARN: Code duplicated, block: B:8:0x0029  */
            @Override // java.lang.Runnable
            public final void run() {
                String str;
                F5 f10;
                n5 n5Var = this.f3604a;
                InterfaceC0724f5 interfaceC0724f5 = o5VarA;
                zziv zzivVar2 = zzivVar;
                String str2 = strA;
                n5Var.getClass();
                o5 o5Var = (o5) interfaceC0724f5;
                C0829w3 c0829w4 = o5Var.f3625a;
                c0829w4.f3777b = zzivVar2;
                D4 d10 = new C0841y3(c0829w4, null).f3793a;
                if (d10 != null) {
                    int i12 = C0692b1.f3525a;
                    str = d10.f3433d;
                    if (str == null || str.isEmpty()) {
                        str = "NA";
                    }
                } else {
                    str = "NA";
                }
                A4 a10 = new A4();
                a10.f3403a = n5Var.f3613a;
                a10.f3404b = n5Var.f3614b;
                synchronized (n5.class) {
                    try {
                        f10 = n5.f3611j;
                        if (f10 == null) {
                            A0.h hVarB = A0.h.b(A0.e.a(Resources.getSystem().getConfiguration()));
                            C0710d5 c0710d5 = new C0710d5();
                            for (int i13 = 0; i13 < hVarB.f74a.size(); i13++) {
                                c0710d5.a(CommonUtils.languageTagFromLocale(hVarB.f74a.get(i13)));
                            }
                            c0710d5.f3402c = true;
                            Object[] objArr = c0710d5.f3400a;
                            int i14 = c0710d5.f3401b;
                            A5 a11 = C5.f3426b;
                            f10 = i14 == 0 ? F5.f3451e : new F5(objArr, i14);
                            n5.f3611j = f10;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                a10.f3407e = f10;
                a10.f3410h = Boolean.TRUE;
                a10.f3406d = str;
                a10.f3405c = str2;
                a10.f3408f = n5Var.f3618f.isSuccessful() ? (String) n5Var.f3618f.getResult() : n5Var.f3616d.getMlSdkInstanceId();
                a10.f3412j = 10;
                a10.f3413k = Integer.valueOf(n5Var.f3620h);
                o5Var.f3626b = a10;
                n5Var.f3615c.a(interfaceC0724f5);
            }
        });
    }
}
