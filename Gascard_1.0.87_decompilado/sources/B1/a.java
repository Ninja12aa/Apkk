package B1;

import B.H0;
import B.s0;
import G5.i;
import H.C0097r0;
import M1.AbstractC0138j;
import M1.C0150w;
import M1.EnumC0147t;
import M1.InterfaceC0145q;
import M1.Q;
import M1.T;
import O2.AbstractC0196e1;
import O2.AbstractC0206f1;
import O2.AbstractC0216g1;
import O2.O0;
import O3.t;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.util.Log;
import android.view.Surface;
import android.view.autofill.AutofillManager;
import b3.InterfaceC0734a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import com.google.crypto.tink.shaded.protobuf.C0888p;
import com.google.crypto.tink.shaded.protobuf.G;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.it_nomads.fluttersecurestorage.ciphers.f;
import e3.AbstractC0924c;
import f3.C0958j;
import f3.k;
import f3.m;
import io.sentry.C1174q;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import l3.q;
import o4.C1501b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q.InterfaceC1555a;
import q2.C1567k;
import q3.C1593l;
import q3.X0;
import s3.C1668a;
import t1.AsyncTaskC1694B;
import t1.C;
import t1.C1693A;
import t1.J;
import t1.s;
import t5.AbstractC1734m;
import w3.r;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements InterfaceC0145q, InterfaceC1555a, w3.c, s0, InterfaceC0734a, Y1.e, com.it_nomads.fluttersecurestorage.ciphers.b, f, l3.b {

    /* renamed from: H */
    public final /* synthetic */ int f648H;

    public /* synthetic */ a(int i6) {
        this.f648H = i6;
    }

    public static /* bridge */ /* synthetic */ AutofillManager f(Object obj) {
        return (AutofillManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class g() {
        return AutofillManager.class;
    }

    @Override // B.s0
    public void a(H0 h0) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(h0.f127b.getWidth(), h0.f127b.getHeight());
        surfaceTexture.detachFromGLContext();
        Surface surface = new Surface(surfaceTexture);
        h0.a(surface, O0.a(), new L.d(surface, 0, surfaceTexture));
    }

    @Override // q.InterfaceC1555a
    public Object apply(Object obj) {
        switch (this.f648H) {
            case 3:
                return obj;
            case 15:
                P3.e eVar = (P3.e) obj;
                eVar.getClass();
                C1567k c1567k = t.f3262a;
                c1567k.getClass();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    c1567k.j(eVar, byteArrayOutputStream);
                } catch (IOException unused) {
                }
                return byteArrayOutputStream.toByteArray();
            default:
                return V.f.f4553b;
        }
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.b
    public V0.a b(Context context) {
        switch (this.f648H) {
            case 25:
                return new V0.a(context, 8);
            default:
                return new V0.a(context, 8);
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [H.i, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.Object, O3.y] */
    @Override // l3.b
    public AbstractC0924c c(q qVar) {
        if (((String) qVar.f11524H).equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            try {
                C1593l D4 = C1593l.D((AbstractC0880h) qVar.f11526M, C0888p.a());
                if (D4.B() == 0) {
                    ?? obj = new Object();
                    obj.f1328M = null;
                    obj.f1329Q = null;
                    obj.f1326H = null;
                    obj.f1327L = null;
                    obj.f1330X = C0958j.j;
                    int size = D4.z().A().size();
                    if (size != 16 && size != 24 && size != 32) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(size)));
                    }
                    obj.f1328M = Integer.valueOf(size);
                    int size2 = D4.A().A().size();
                    if (size2 >= 16) {
                        obj.f1329Q = Integer.valueOf(size2);
                        int A6 = D4.A().B().A();
                        if (A6 >= 10) {
                            obj.f1326H = Integer.valueOf(A6);
                            obj.f1327L = m.a(D4.A().B().z());
                            obj.f1330X = m.b((X0) qVar.f11528X);
                            k c6 = obj.c();
                            ?? obj2 = new Object();
                            obj2.f3285L = null;
                            obj2.f3286M = null;
                            obj2.f3287Q = null;
                            obj2.f3284H = c6;
                            obj2.f3285L = new C1174q(C1668a.a(D4.z().A().h()));
                            obj2.f3286M = new C1174q(C1668a.a(D4.A().A().h()));
                            obj2.f3287Q = (Integer) qVar.f11529Y;
                            return obj2.m();
                        }
                        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(A6)));
                    }
                    throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(size2)));
                }
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            } catch (G unused) {
                throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
    }

    /* JADX WARN: Type inference failed for: r8v4, types: [S1.a, java.lang.Object] */
    @Override // M1.InterfaceC0145q
    public void d(boolean z3) {
        File[] listFiles;
        File[] listFiles2;
        switch (this.f648H) {
            case 2:
                if (z3) {
                    x1.d dVar = x1.d.f14010a;
                    if (!R1.a.b(x1.d.class)) {
                        try {
                            x1.d.f14015f.set(true);
                            return;
                        } catch (Throwable th) {
                            R1.a.a(th, x1.d.class);
                            return;
                        }
                    }
                    return;
                }
                x1.d dVar2 = x1.d.f14010a;
                if (!R1.a.b(x1.d.class)) {
                    try {
                        x1.d.f14015f.set(false);
                        return;
                    } catch (Throwable th2) {
                        R1.a.a(th2, x1.d.class);
                        return;
                    }
                }
                return;
            case 8:
                if (z3) {
                    synchronized (Q1.a.f3851L) {
                        try {
                            s sVar = s.f12996a;
                            if (J.c()) {
                                F3.f.h();
                            }
                            if (Q1.a.f3852M != null) {
                                Log.w("Q1.a", "Already enabled!");
                            } else {
                                Q1.a aVar = new Q1.a(Thread.getDefaultUncaughtExceptionHandler());
                                Q1.a.f3852M = aVar;
                                Thread.setDefaultUncaughtExceptionHandler(aVar);
                            }
                        } finally {
                        }
                    }
                    if (C0150w.b(EnumC0147t.CrashShield)) {
                        AbstractC0196e1.f2793a = true;
                        if (J.c() && !T.w()) {
                            File b6 = AbstractC0216g1.b();
                            if (b6 == null) {
                                listFiles = new File[0];
                            } else {
                                listFiles = b6.listFiles(new Q(3));
                                if (listFiles == null) {
                                    listFiles = new File[0];
                                }
                            }
                            ArrayList arrayList = new ArrayList();
                            for (File file : listFiles) {
                                O1.e c6 = AbstractC0206f1.c(file);
                                if (c6.a()) {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("crash_shield", c6.toString());
                                        String str = C1693A.j;
                                        arrayList.add(C1501b.w(null, String.format("%s/instruments", Arrays.copyOf(new Object[]{s.b()}, 1)), jSONObject, new O1.a(0, c6)));
                                    } catch (JSONException unused) {
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                C c7 = new C(arrayList);
                                String str2 = C1693A.j;
                                AbstractC0138j.k(c7);
                                new AsyncTaskC1694B(c7).executeOnExecutor(s.c(), new Void[0]);
                            }
                        }
                        R1.a.f3921b = true;
                    }
                    C0150w.b(EnumC0147t.ThreadCheck);
                    return;
                }
                return;
            case 9:
                if (z3) {
                    s sVar2 = s.f12996a;
                    if (J.c() && !T.w()) {
                        File b7 = AbstractC0216g1.b();
                        if (b7 == null) {
                            listFiles2 = new File[0];
                        } else {
                            listFiles2 = b7.listFiles(new Q(4));
                            i.e("reportDir.listFiles { di…OR_REPORT_PREFIX)))\n    }", listFiles2);
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (File file2 : listFiles2) {
                            i.f("file", file2);
                            ?? obj = new Object();
                            String name = file2.getName();
                            i.e("file.name", name);
                            obj.f4052a = name;
                            JSONObject e5 = AbstractC0216g1.e(name);
                            if (e5 != null) {
                                obj.f4054c = Long.valueOf(e5.optLong("timestamp", 0L));
                                obj.f4053b = e5.optString("error_message", null);
                            }
                            if (obj.f4053b != null && obj.f4054c != null) {
                                arrayList2.add(obj);
                            }
                        }
                        AbstractC1734m.g(arrayList2, new C0097r0(3));
                        JSONArray jSONArray = new JSONArray();
                        for (int i6 = 0; i6 < arrayList2.size() && i6 < 1000; i6++) {
                            jSONArray.put(arrayList2.get(i6));
                        }
                        AbstractC0216g1.f("error_reports", jSONArray, new O1.a(1, arrayList2));
                        return;
                    }
                    return;
                }
                return;
            default:
                if (z3) {
                    AtomicBoolean atomicBoolean = P1.c.f3401a;
                    synchronized (P1.c.class) {
                        if (!R1.a.b(P1.c.class)) {
                            try {
                            } catch (Throwable th3) {
                                R1.a.a(th3, P1.c.class);
                            }
                            if (!P1.c.f3401a.getAndSet(true)) {
                                s sVar3 = s.f12996a;
                                if (J.c()) {
                                    P1.c.a();
                                }
                                int i7 = P1.a.f3395a;
                                if (!R1.a.b(P1.a.class)) {
                                    try {
                                        P1.a.f3396b.scheduleWithFixedDelay(P1.a.f3398d, 0L, 500L, TimeUnit.MILLISECONDS);
                                    } catch (Throwable th4) {
                                        R1.a.a(th4, P1.a.class);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
        }
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.f
    public C1567k e(V0.a aVar, Context context) {
        switch (this.f648H) {
            case 27:
                return new C1567k(aVar, context);
            default:
                return new C1567k(aVar, context);
        }
    }

    @Override // b3.InterfaceC0734a
    public Object i(b3.i iVar) {
        int i6;
        switch (this.f648H) {
            case 12:
                i6 = 403;
                break;
            case 13:
                i6 = -1;
                break;
            default:
                Bundle bundle = (Bundle) iVar.e(IOException.class);
                if (bundle != null) {
                    String string = bundle.getString("registration_id");
                    if (string != null || (string = bundle.getString("unregistered")) != null) {
                        return string;
                    }
                    String string2 = bundle.getString("error");
                    if (!"RST".equals(string2)) {
                        if (string2 != null) {
                            throw new IOException(string2);
                        }
                        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                        throw new IOException("SERVICE_NOT_AVAILABLE");
                    }
                    throw new IOException("INSTANCE_ID_RESET");
                }
                throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        return Integer.valueOf(i6);
    }

    @Override // w3.c
    public Object j(q qVar) {
        I3.f lambda$getComponents$0;
        switch (this.f648H) {
            case 4:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(qVar);
                return lambda$getComponents$0;
            default:
                Set e5 = qVar.e(r.a(Q3.a.class));
                Q3.c cVar = Q3.c.f3865M;
                if (cVar == null) {
                    synchronized (Q3.c.class) {
                        try {
                            cVar = Q3.c.f3865M;
                            if (cVar == null) {
                                cVar = new Q3.c(0);
                                Q3.c.f3865M = cVar;
                            }
                        } finally {
                        }
                    }
                }
                return new Q3.b(e5, cVar);
        }
    }

    public /* synthetic */ a(int i6, Object obj) {
        this.f648H = i6;
    }
}
