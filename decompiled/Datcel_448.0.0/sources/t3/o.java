package t3;

import B2.v;
import G0.u;
import N1.g0;
import O0.A;
import O0.z;
import android.content.Context;
import android.net.Uri;
import android.os.HandlerThread;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.internal.cloudmessaging.zze;
import com.google.android.gms.tasks.Task;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.tika.metadata.TikaCoreProperties;
import v0.C1342E;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class o implements M4.a {

    /* renamed from: f, reason: collision with root package name */
    public static o f16296f;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16297a;

    /* renamed from: b, reason: collision with root package name */
    public int f16298b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f16299c;

    /* renamed from: d, reason: collision with root package name */
    public Object f16300d;

    /* renamed from: e, reason: collision with root package name */
    public Object f16301e;

    public o(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f16297a = 0;
        this.f16301e = new m(this);
        this.f16298b = 1;
        this.f16300d = scheduledExecutorService;
        this.f16299c = context.getApplicationContext();
    }

    public static synchronized o e(Context context) {
        o oVar;
        synchronized (o.class) {
            try {
                if (f16296f == null) {
                    zze.zza();
                    f16296f = new o(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new C3.a("MessengerIpcClient"))));
                }
                oVar = f16296f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oVar;
    }

    public void a(l5.g gVar) {
        if (gVar != null) {
            m6.d dVar = (m6.d) gVar;
            g0[] g0VarArr = (g0[]) dVar.f14179c;
            for (g0 g0Var : g0VarArr) {
                if (g0Var != null) {
                    g0Var.c();
                }
            }
            g0 g0Var2 = (g0) this.f16299c;
            dVar.B(g0VarArr, g0Var2);
            m6.b bVar = (m6.b) dVar.f14178b;
            boolean z8 = dVar.f14268d;
            V5.o oVar = z8 ? bVar.f14257b : bVar.f14259d;
            V5.o oVar2 = z8 ? bVar.f14258c : bVar.f14260e;
            int n2 = dVar.n((int) oVar.f7105b);
            int n5 = dVar.n((int) oVar2.f7105b);
            int i9 = -1;
            int i10 = 0;
            int i11 = 1;
            while (n2 < n5) {
                g0 g0Var3 = g0VarArr[n2];
                if (g0Var3 != null) {
                    int i12 = g0Var3.f4580f;
                    int i13 = i12 - i9;
                    if (i13 == 0) {
                        i10++;
                    } else {
                        if (i13 == 1) {
                            i11 = Math.max(i11, i10);
                            i9 = g0Var3.f4580f;
                        } else if (i13 < 0 || i12 >= g0Var2.f4580f || i13 > n2) {
                            g0VarArr[n2] = null;
                        } else {
                            if (i11 > 2) {
                                i13 *= i11 - 2;
                            }
                            boolean z9 = i13 >= n2;
                            for (int i14 = 1; i14 <= i13 && !z9; i14++) {
                                z9 = g0VarArr[n2 - i14] != null;
                            }
                            if (z9) {
                                g0VarArr[n2] = null;
                            } else {
                                i9 = g0Var3.f4580f;
                            }
                        }
                        i10 = 1;
                    }
                }
                n2++;
            }
        }
    }

    public String b(u uVar, Uri uri, int i9) {
        int i10 = this.f16298b;
        if (i10 == 1) {
            String encodeToString = Base64.encodeToString((uVar.f2378b + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + uVar.f2379c).getBytes(z.f4966t), 0);
            String str = AbstractC1527v.f17731a;
            Locale locale = Locale.US;
            return U4.e.h("Basic ", encodeToString);
        }
        if (i10 != 2) {
            throw new C1342E(null, new UnsupportedOperationException(), false, 4);
        }
        String str2 = (String) this.f16300d;
        String str3 = (String) this.f16299c;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            String g2 = A.g(i9);
            String str4 = uVar.f2378b + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + str3 + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + uVar.f2379c;
            Charset charset = z.f4966t;
            String X6 = AbstractC1527v.X(messageDigest.digest((AbstractC1527v.X(messageDigest.digest(str4.getBytes(charset))) + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + str2 + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + AbstractC1527v.X(messageDigest.digest((g2 + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + uri).getBytes(charset)))).getBytes(charset)));
            String str5 = (String) this.f16301e;
            if (str5.isEmpty()) {
                return String.format(Locale.US, "Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\"", uVar.f2378b, str3, str2, uri, X6);
            }
            return String.format(Locale.US, "Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\", opaque=\"%s\"", uVar.f2378b, str3, str2, uri, X6, str5);
        } catch (NoSuchAlgorithmException e9) {
            throw new C1342E(null, e9, false, 4);
        }
    }

    public int c() {
        int i9 = this.f16298b;
        if (i9 != 2) {
            return i9 != 3 ? 0 : 512;
        }
        return 2048;
    }

    public void d() {
        HandlerThread handlerThread;
        synchronized (this.f16299c) {
            try {
                AbstractC1506a.i(this.f16298b > 0);
                int i9 = this.f16298b - 1;
                this.f16298b = i9;
                if (i9 == 0 && (handlerThread = (HandlerThread) this.f16301e) != null) {
                    handlerThread.quit();
                    this.f16301e = null;
                    this.f16300d = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized Task f(n nVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(nVar.toString()));
            }
            if (!((m) this.f16301e).d(nVar)) {
                m mVar = new m(this);
                this.f16301e = mVar;
                mVar.d(nVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return nVar.f16292b.getTask();
    }

    @Override // M4.a
    public byte[] j(byte[] bArr, int i9) {
        if (i9 > this.f16298b) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        O4.l lVar = (O4.l) this.f16299c;
        ((Mac) lVar.get()).update(bArr);
        return Arrays.copyOf(((Mac) lVar.get()).doFinal(), i9);
    }

    public String toString() {
        switch (this.f16297a) {
            case 5:
                l5.g[] gVarArr = (l5.g[]) this.f16300d;
                l5.g gVar = gVarArr[0];
                int i9 = this.f16298b;
                if (gVar == null) {
                    gVar = gVarArr[i9 + 1];
                }
                Formatter formatter = new Formatter();
                for (int i10 = 0; i10 < ((g0[]) gVar.f14179c).length; i10++) {
                    try {
                        formatter.format("CW %3d:", Integer.valueOf(i10));
                        for (int i11 = 0; i11 < i9 + 2; i11++) {
                            l5.g gVar2 = gVarArr[i11];
                            if (gVar2 == null) {
                                formatter.format("    |   ", new Object[0]);
                            } else {
                                g0 g0Var = ((g0[]) gVar2.f14179c)[i10];
                                if (g0Var == null) {
                                    formatter.format("    |   ", new Object[0]);
                                } else {
                                    formatter.format(" %3d|%3d", Integer.valueOf(g0Var.f4580f), Integer.valueOf(g0Var.f4579e));
                                }
                            }
                        }
                        formatter.format("%n", new Object[0]);
                    } finally {
                    }
                }
                String formatter2 = formatter.toString();
                formatter.close();
                return formatter2;
            default:
                return super.toString();
        }
    }

    public o(g0 g0Var, m6.b bVar) {
        this.f16297a = 5;
        this.f16299c = g0Var;
        int i9 = g0Var.f4576b;
        this.f16298b = i9;
        this.f16301e = bVar;
        this.f16300d = new l5.g[i9 + 2];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        if (r6.equals("HMACSHA256") == false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o(String str, SecretKeySpec secretKeySpec) {
        char c3 = 2;
        this.f16297a = 4;
        O4.l lVar = new O4.l(this);
        this.f16299c = lVar;
        if (v.b(2)) {
            this.f16300d = str;
            this.f16301e = secretKeySpec;
            if (secretKeySpec.getEncoded().length >= 16) {
                switch (str.hashCode()) {
                    case -1823053428:
                        if (str.equals("HMACSHA1")) {
                            c3 = 0;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 392315023:
                        if (str.equals("HMACSHA224")) {
                            c3 = 1;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 392315118:
                        break;
                    case 392316170:
                        if (str.equals("HMACSHA384")) {
                            c3 = 3;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 392317873:
                        if (str.equals("HMACSHA512")) {
                            c3 = 4;
                            break;
                        }
                        c3 = 65535;
                        break;
                    default:
                        c3 = 65535;
                        break;
                }
                switch (c3) {
                    case 0:
                        this.f16298b = 20;
                        break;
                    case 1:
                        this.f16298b = 28;
                        break;
                    case 2:
                        this.f16298b = 32;
                        break;
                    case 3:
                        this.f16298b = 48;
                        break;
                    case 4:
                        this.f16298b = 64;
                        break;
                    default:
                        throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
                }
                lVar.get();
                return;
            }
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }

    public o() {
        this.f16297a = 1;
        this.f16299c = new Object();
        this.f16300d = null;
        this.f16301e = null;
        this.f16298b = 0;
    }

    public o(int i9, String str, String str2, String str3) {
        this.f16297a = 3;
        this.f16298b = i9;
        this.f16299c = str;
        this.f16300d = str2;
        this.f16301e = str3;
    }

    public o(int i9, String str, int i10, ArrayList arrayList, byte[] bArr) {
        List unmodifiableList;
        this.f16297a = 2;
        this.f16299c = str;
        this.f16298b = i10;
        if (arrayList == null) {
            unmodifiableList = Collections.EMPTY_LIST;
        } else {
            unmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.f16300d = unmodifiableList;
        this.f16301e = bArr;
    }
}
