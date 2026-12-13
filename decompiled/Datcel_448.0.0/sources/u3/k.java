package u3;

import J5.B;
import R2.C;
import a3.C0360a;
import a7.C0363a;
import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.CancellationSignal;
import android.util.Log;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.internal.common.zzaf;
import com.google.android.gms.internal.common.zzaj;
import com.google.android.gms.internal.common.zzan;
import com.google.android.gms.internal.common.zzt;
import g0.InterfaceC0735h;
import g0.ThreadFactoryC0728a;
import java.util.Arrays;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import o4.AbstractC1032b;
import q.f1;

/* loaded from: classes.dex */
public final class k implements InterfaceC0735h, v4.h {

    /* renamed from: b, reason: collision with root package name */
    public static k f16551b;

    /* renamed from: a, reason: collision with root package name */
    public Context f16552a;

    public /* synthetic */ k(Context context, byte b9) {
        this.f16552a = context;
    }

    public static FingerprintManager d(Context context) {
        if (context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
            return (FingerprintManager) context.getSystemService(FingerprintManager.class);
        }
        return null;
    }

    public static k e(Context context) {
        D.g(context);
        synchronized (k.class) {
            if (f16551b == null) {
                n nVar = r.f16566a;
                synchronized (r.class) {
                    if (r.f16568c == null) {
                        r.f16568c = context.getApplicationContext();
                    } else {
                        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                }
                f16551b = new k(context, 0);
            }
        }
        return f16551b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00be, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean g(PackageInfo packageInfo, boolean z8) {
        zzaj zzajVar;
        SigningInfo signingInfo;
        zzaj zzj;
        boolean hasMultipleSigners;
        Signature[] signingCertificateHistory;
        Signature[] signingCertificateHistory2;
        if (packageInfo != null) {
            if (z8 && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z8 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            try {
                zzajVar = z8 ? q.f16565c : q.f16564b;
                int i9 = Build.VERSION.SDK_INT;
                if (i9 < 28) {
                    Signature[] signatureArr = packageInfo.signatures;
                    byte[] bArr = null;
                    if (signatureArr != null && signatureArr.length == 1) {
                        bArr = signatureArr[0].toByteArray();
                    }
                    zzj = bArr != null ? zzaj.zzk(bArr) : zzaj.zzj();
                } else {
                    zzt.zza(i9 >= 28);
                    signingInfo = packageInfo.signingInfo;
                    if (signingInfo != null) {
                        hasMultipleSigners = signingInfo.hasMultipleSigners();
                        if (!hasMultipleSigners) {
                            signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                            if (signingCertificateHistory != null) {
                                int i10 = zzaj.zzd;
                                zzaf zzafVar = new zzaf();
                                signingCertificateHistory2 = signingInfo.getSigningCertificateHistory();
                                for (Signature signature : signingCertificateHistory2) {
                                    zzafVar.zzb(signature.toByteArray());
                                }
                                zzj = zzafVar.zzd();
                            }
                        }
                    }
                    zzj = zzaj.zzj();
                }
            } catch (IllegalArgumentException unused) {
                Log.i("GoogleSignatureVerifier", "package info is not set correctly");
                if ((z8 ? h(packageInfo, q.f16563a) : h(packageInfo, q.f16563a[0])) != null) {
                }
            }
            if (zzj.isEmpty()) {
                throw new IllegalArgumentException("Unable to obtain package certificate history.");
            }
            zzaj zzh = zzj.zzh();
            int size = zzh.size();
            int i11 = 0;
            while (i11 < size) {
                byte[] bArr2 = (byte[]) zzh.get(i11);
                zzan listIterator = zzajVar.listIterator(0);
                do {
                    int i12 = i11 + 1;
                    if (listIterator.hasNext()) {
                    }
                } while (!Arrays.equals(bArr2, (byte[]) listIterator.next()));
                return true;
            }
        }
        return false;
    }

    public static o h(PackageInfo packageInfo, o... oVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            p pVar = new p(packageInfo.signatures[0].toByteArray());
            for (int i9 = 0; i9 < oVarArr.length; i9++) {
                if (oVarArr[i9].equals(pVar)) {
                    return oVarArr[i9];
                }
            }
        }
        return null;
    }

    @Override // v4.i
    public Object a() {
        return this.f16552a;
    }

    public void b(p2.b bVar, D2.p pVar, C0363a c0363a) {
        CancellationSignal cancellationSignal;
        CancellationSignal cancellationSignal2;
        FingerprintManager.CryptoObject cryptoObject = null;
        if (pVar != null) {
            synchronized (pVar) {
                try {
                    if (((CancellationSignal) pVar.f1425c) == null) {
                        CancellationSignal cancellationSignal3 = new CancellationSignal();
                        pVar.f1425c = cancellationSignal3;
                        if (pVar.f1424b) {
                            cancellationSignal3.cancel();
                        }
                    }
                    cancellationSignal2 = (CancellationSignal) pVar.f1425c;
                } finally {
                }
            }
            cancellationSignal = cancellationSignal2;
        } else {
            cancellationSignal = null;
        }
        FingerprintManager d4 = d(this.f16552a);
        if (d4 != null) {
            if (bVar != null) {
                Cipher cipher = (Cipher) bVar.f14913c;
                if (cipher != null) {
                    cryptoObject = new FingerprintManager.CryptoObject(cipher);
                } else {
                    java.security.Signature signature = (java.security.Signature) bVar.f14912b;
                    if (signature != null) {
                        cryptoObject = new FingerprintManager.CryptoObject(signature);
                    } else {
                        Mac mac = (Mac) bVar.f14914d;
                        if (mac != null) {
                            cryptoObject = new FingerprintManager.CryptoObject(mac);
                        }
                    }
                }
            }
            d4.authenticate(cryptoObject, cancellationSignal, 0, new N.a(c0363a), null);
        }
    }

    public Y2.j c() {
        Context context = this.f16552a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        Y2.j jVar = new Y2.j();
        jVar.f7867a = C0360a.a(Y2.l.f7875a);
        H0.c cVar = new H0.c(context);
        jVar.f7868b = cVar;
        jVar.f7869c = C0360a.a(new C(23, cVar, new Z2.e(cVar, 0)));
        H0.c cVar2 = jVar.f7868b;
        jVar.f7870d = new Z2.e(cVar2, 1);
        w7.a a2 = C0360a.a(new b5.m(13, jVar.f7870d, C0360a.a(new Y6.f(cVar2, 12))));
        jVar.f7871e = a2;
        Y7.b bVar = new Y7.b(13);
        H0.c cVar3 = jVar.f7868b;
        p2.b bVar2 = new p2.b(cVar3, a2, bVar, 24);
        w7.a aVar = jVar.f7867a;
        w7.a aVar2 = jVar.f7869c;
        C4.k kVar = new C4.k(aVar, aVar2, bVar2, a2, a2);
        f1 f1Var = new f1();
        f1Var.f15288a = cVar3;
        f1Var.f15289b = aVar2;
        f1Var.f15290c = a2;
        f1Var.f15291d = bVar2;
        f1Var.f15292e = aVar;
        f1Var.f15293f = a2;
        f1Var.f15294t = a2;
        jVar.f7872f = C0360a.a(new p2.b(kVar, f1Var, new B(aVar, a2, bVar2, a2, 23), 21));
        return jVar;
    }

    public PackageInfo f(int i9, String str) {
        return this.f16552a.getPackageManager().getPackageInfo(str, i9);
    }

    public k(Context context, int i9) {
        switch (i9) {
            case 4:
                this.f16552a = context.getApplicationContext();
                break;
            default:
                this.f16552a = context.getApplicationContext();
                break;
        }
    }

    @Override // g0.InterfaceC0735h
    public void a(AbstractC1032b abstractC1032b) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0728a("EmojiCompatInitializer", 0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new B2.j(this, abstractC1032b, threadPoolExecutor, 10));
    }

    public k(Activity activity) {
        this.f16552a = activity.getApplicationContext();
    }
}
