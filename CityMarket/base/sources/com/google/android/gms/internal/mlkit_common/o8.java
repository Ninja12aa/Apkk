package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.CommonUtils;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Callable;
import p275r5.C3244m;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class o8 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static C2105m f18881i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final r f18882j = r.d(1, new Object[]{"optional-module-barcode", OptionalModuleUtils.BARCODE_MODULE_ID}, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC2058g8 f18885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPrefManager f18886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Task f18887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Task f18888f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f18889g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f18890h;

    public o8(Context context, final SharedPrefManager sharedPrefManager, InterfaceC2058g8 interfaceC2058g8, String str) {
        new HashMap();
        new HashMap();
        this.f18883a = context.getPackageName();
        this.f18884b = CommonUtils.getAppVersion(context);
        this.f18886d = sharedPrefManager;
        this.f18885c = interfaceC2058g8;
        C8.a();
        this.f18889g = str;
        this.f18887e = MLTaskExecutor.getInstance().scheduleCallable(new Callable() { // from class: com.google.android.gms.internal.mlkit_common.l8
            @Override // java.util.concurrent.Callable
            public final Object call() {
                o8 o8Var = this.f18853a;
                o8Var.getClass();
                return C3244m.f35614c.a(o8Var.f18889g);
            }
        });
        MLTaskExecutor mLTaskExecutor = MLTaskExecutor.getInstance();
        Objects.requireNonNull(sharedPrefManager);
        this.f18888f = mLTaskExecutor.scheduleCallable(new Callable() { // from class: com.google.android.gms.internal.mlkit_common.m8
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return sharedPrefManager.getMlSdkInstanceId();
            }
        });
        r rVar = f18882j;
        this.f18890h = rVar.containsKey(str) ? DynamiteModule.d(context, (String) rVar.get(str), false) : -1;
    }

    public final void a(r8 r8Var, RemoteModel remoteModel, int i10) {
        C2018c8 c2018c8H = q8.h();
        c2018c8H.f18778c = false;
        c2018c8H.f18783h = (byte) (c2018c8H.f18783h | 1);
        ModelType modelType = remoteModel.getModelType();
        if (modelType == null) {
            throw new NullPointerException("Null modelType");
        }
        c2018c8H.f18780e = modelType;
        zzna zznaVar = zzna.FAILED;
        if (zznaVar == null) {
            throw new NullPointerException("Null downloadStatus");
        }
        c2018c8H.f18781f = zznaVar;
        zzmu zzmuVar = zzmu.DOWNLOAD_FAILED;
        if (zzmuVar == null) {
            throw new NullPointerException("Null errorCode");
        }
        c2018c8H.f18776a = zzmuVar;
        c2018c8H.f18782g = i10;
        c2018c8H.f18783h = (byte) (c2018c8H.f18783h | 4);
        MLTaskExecutor.workerThreadExecutor().execute(new n8(this, r8Var, c2018c8H.a(), remoteModel));
    }

    public final void b(r8 r8Var, RemoteModel remoteModel, zzmu zzmuVar, boolean z10, ModelType modelType, zzna zznaVar) {
        C2018c8 c2018c8H = q8.h();
        c2018c8H.f18778c = z10;
        c2018c8H.f18783h = (byte) (c2018c8H.f18783h | 1);
        if (modelType == null) {
            throw new NullPointerException("Null modelType");
        }
        c2018c8H.f18780e = modelType;
        if (zzmuVar == null) {
            throw new NullPointerException("Null errorCode");
        }
        c2018c8H.f18776a = zzmuVar;
        if (zznaVar == null) {
            throw new NullPointerException("Null downloadStatus");
        }
        c2018c8H.f18781f = zznaVar;
        MLTaskExecutor.workerThreadExecutor().execute(new n8(this, r8Var, c2018c8H.a(), remoteModel));
    }

    public final B7 c(String str, String str2) {
        C2105m c2105m;
        B7 b10 = new B7();
        b10.f18566a = this.f18883a;
        b10.f18567b = this.f18884b;
        synchronized (o8.class) {
            try {
                c2105m = f18881i;
                if (c2105m == null) {
                    A0.h hVarB = A0.h.b(A0.e.a(Resources.getSystem().getConfiguration()));
                    C2019d c2019d = new C2019d();
                    for (int i10 = 0; i10 < hVarB.f74a.size(); i10++) {
                        c2019d.b(CommonUtils.languageTagFromLocale(hVarB.f74a.get(i10)));
                    }
                    c2019d.f18659c = true;
                    Object[] objArr = c2019d.f18657a;
                    int i11 = c2019d.f18658b;
                    C2029e c2029e = AbstractC2049g.f18809b;
                    c2105m = i11 == 0 ? C2105m.f18854e : new C2105m(objArr, i11);
                    f18881i = c2105m;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        b10.f18570e = c2105m;
        b10.f18573h = Boolean.TRUE;
        b10.f18569d = str;
        b10.f18568c = str2;
        b10.f18571f = this.f18888f.isSuccessful() ? (String) this.f18888f.getResult() : this.f18886d.getMlSdkInstanceId();
        b10.f18575j = 10;
        b10.f18576k = Integer.valueOf(this.f18890h);
        return b10;
    }
}
