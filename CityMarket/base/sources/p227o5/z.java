package p227o5;

import A5.c;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;
import p275r5.C3247p;
import p275r5.S;
import p275r5.T;
import p275r5.U;
import p370x5.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f33928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f33929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile U f33930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f33931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Context f33932e;

    static {
        new o(u.T3("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"));
        new p(u.T3("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"));
        new q(u.T3("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
        new r(u.T3("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
        f33928a = new s(u.T3("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
        f33929b = new t(u.T3("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
        f33931d = new Object();
    }

    public static void a() {
        U s10;
        if (f33930c != null) {
            return;
        }
        C3247p.h(f33932e);
        synchronized (f33931d) {
            try {
                if (f33930c == null) {
                    IBinder iBinderB = DynamiteModule.c(f33932e, DynamiteModule.f17141e, "com.google.android.gms.googlecertificates").b("com.google.android.gms.common.GoogleCertificatesImpl");
                    int i10 = T.f35503e;
                    if (iBinderB == null) {
                        s10 = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                        s10 = iInterfaceQueryLocalInterface instanceof U ? (U) iInterfaceQueryLocalInterface : new S(iBinderB);
                    }
                    f33930c = s10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Deprecated
    public static J b(final String str, final u uVar, final boolean z10, boolean z11) {
        try {
            a();
            C3247p.h(f33932e);
            try {
                return f33930c.z1(new E(str, uVar, z10, z11), c.U3(f33932e.getPackageManager())) ? J.f33880d : new I(new Callable() { // from class: o5.w
                    /* JADX WARN: Code duplicated, block: B:19:0x003b A[LOOP:1: B:17:0x0038->B:19:0x003b, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:23:0x001f A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:25:0x0027 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:26:0x0028 A[EDGE_INSN: B:26:0x0028->B:16:0x0028 BREAK  A[LOOP:0: B:10:0x001c->B:14:0x0025], SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:27:0x0025 A[SYNTHETIC] */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        int i10;
                        MessageDigest messageDigest;
                        byte[] bArrDigest;
                        char[] cArr;
                        int i11;
                        boolean z12 = z10;
                        String str2 = str;
                        u uVar2 = uVar;
                        if (!z12) {
                            String str3 = z.b(str2, uVar2, true, false).f33881a ? "debug cert rejected" : "not allowed";
                            i10 = 0;
                            while (true) {
                                if (i10 < 2) {
                                    messageDigest = null;
                                    break;
                                }
                                try {
                                    messageDigest = MessageDigest.getInstance("SHA-256");
                                    if (messageDigest == null) {
                                        break;
                                    }
                                    i10++;
                                } catch (NoSuchAlgorithmException unused) {
                                }
                            }
                            C3247p.h(messageDigest);
                            bArrDigest = messageDigest.digest(uVar2.M3());
                            int length = bArrDigest.length;
                            cArr = new char[length + length];
                            i11 = 0;
                            for (byte b10 : bArrDigest) {
                                char[] cArr2 = d.f37347b;
                                cArr[i11] = cArr2[(b10 & 255) >>> 4];
                                cArr[i11 + 1] = cArr2[b10 & 15];
                                i11 += 2;
                            }
                            return str3 + ": pkg=" + str2 + ", sha256=" + new String(cArr) + ", atk=" + z12 + ", ver=12451000.false";
                        }
                        s sVar = z.f33928a;
                        i10 = 0;
                        while (true) {
                            if (i10 < 2) {
                                messageDigest = null;
                                break;
                            }
                            messageDigest = MessageDigest.getInstance("SHA-256");
                            if (messageDigest == null) {
                                break;
                                break;
                            }
                            i10++;
                        }
                        C3247p.h(messageDigest);
                        bArrDigest = messageDigest.digest(uVar2.M3());
                        int length2 = bArrDigest.length;
                        cArr = new char[length2 + length2];
                        i11 = 0;
                        while (i < bArrDigest.length) {
                            char[] cArr3 = d.f37347b;
                            cArr[i11] = cArr3[(b10 & 255) >>> 4];
                            cArr[i11 + 1] = cArr3[b10 & 15];
                            i11 += 2;
                        }
                        return str3 + ": pkg=" + str2 + ", sha256=" + new String(cArr) + ", atk=" + z12 + ", ver=12451000.false";
                    }
                }, null);
            } catch (RemoteException e10) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
                return J.c("module call", e10);
            }
        } catch (DynamiteModule.a e11) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
            return J.c("module init: ".concat(String.valueOf(e11.getMessage())), e11);
        }
    }
}
