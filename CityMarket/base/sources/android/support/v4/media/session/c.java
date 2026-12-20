package android.support.v4.media.session;

import V6.e;
import V6.m;
import V6.p;
import W5.InterfaceC1238c;
import W6.o;
import W7.f;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.util.Base64;
import androidx.fragment.app.ComponentCallbacksC1470g;
import com.google.android.gms.internal.measurement.C1828q7;
import com.google.android.gms.internal.measurement.zzbk;
import com.google.android.gms.internal.mlkit_common.C2203x;
import com.google.android.gms.internal.mlkit_vision_barcode.zzfa;
import com.google.android.gms.tasks.Task;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.shaded.protobuf.A;
import com.google.crypto.tink.shaded.protobuf.AbstractC2416i;
import com.google.crypto.tink.shaded.protobuf.C2424q;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.huawei.hms.api.ConnectionResult;
import com.medallia.digital.mobilesdk.X2;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import p055d7.AbstractC2687i;
import p055d7.C;
import p055d7.C2679a;
import p055d7.C2681c;
import p055d7.k;
import p055d7.x;
import p055d7.y;
import p069e5.n;
import p071e7.h;
import p107gc.C4;
import p134i7.C2855a;
import p134i7.C2857c;
import p134i7.q;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.K;
import p174kotlin.jvm.internal.v;
import p174kotlin.reflect.i;
import p174kotlin.reflect.l;
import p261q7.d;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements x.a, d, InterfaceC1238c, ObjectConstructor, com.it_nomads.fluttersecurestorage.ciphers.b, AbstractC2687i.a, n.b, C.a, f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10916a;

    public /* synthetic */ c(int i10) {
        this.f10916a = i10;
    }

    public static int a(int i10, int i11, int i12, int i13, int i14) {
        return Math.max(((i10 * i11) / i12) + i13, i14);
    }

    public static Object d(zzbk zzbkVar, int i10, ArrayList arrayList, int i11) {
        C1828q7.a(zzbkVar.name(), i10, arrayList);
        return arrayList.get(i11);
    }

    public static String e(int i10, int i11, String str, String str2) {
        return str + i10 + str2 + i11;
    }

    public static String i(Exception exc, StringBuilder sb2) {
        sb2.append(exc.getMessage());
        return sb2.toString();
    }

    public static String j(String str, ComponentCallbacksC1470g componentCallbacksC1470g, String str2) {
        return str + componentCallbacksC1470g + str2;
    }

    public static String k(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String l(StringBuilder sb2, long j10, String str) {
        sb2.append(j10);
        sb2.append(str);
        return sb2.toString();
    }

    public static StringBuilder m(long j10, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(j10);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder n(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        return sb2;
    }

    public static i o(Class cls, String str, String str2, int i10, K k10) {
        return k10.d(new v(cls, str, str2, i10));
    }

    public static l p(Class cls, String str, String str2, int i10, K k10) {
        return k10.f(new B(cls, str, str2, i10));
    }

    public static /* synthetic */ void q() {
    }

    public static void r(int i10, G7.c.b bVar) {
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(i10);
        bVar.b(zzfaVar.zzb());
        bVar.a();
    }

    public static void s(C2203x c2203x, G7.c.b bVar) {
        bVar.b(c2203x.b());
        bVar.a();
    }

    public static void t(C4 c10, String str, String str2, String str3, String str4) {
        c10.y(str);
        c10.y(str2);
        c10.y(str3);
        c10.y(str4);
    }

    @Override // e5.n.b
    public Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        switch (this.f10916a) {
            case 17:
                U4.c cVar = n.f26713f;
                ArrayList arrayList = new ArrayList();
                while (cursor.moveToNext()) {
                    X4.d.b bVarA = X4.n.a();
                    bVarA.b(cursor.getString(1));
                    bVarA.f9395c = p116h5.a.b(cursor.getInt(2));
                    String string = cursor.getString(3);
                    bVarA.f9394b = string == null ? null : Base64.decode(string, 0);
                    arrayList.add(bVarA.a());
                }
                return arrayList;
            default:
                U4.c cVar2 = n.f26713f;
                return Boolean.valueOf(cursor.getCount() > 0);
        }
    }

    @Override // p055d7.AbstractC2687i.a
    public com.google.crypto.tink.c b(e eVar, p pVar) throws GeneralSecurityException {
        switch (this.f10916a) {
            case 16:
                com.google.crypto.tink.c cVar = ((k) eVar).f26536a;
                k.d(cVar, pVar);
                return cVar;
            default:
                p071e7.a aVar = (p071e7.a) eVar;
                y yVar = p087f7.a.f27278a;
                C2855a.b bVarN = C2855a.N();
                p071e7.c cVar2 = aVar.f26753a;
                C2857c.b bVarL = C2857c.L();
                int i10 = cVar2.f26765b;
                bVarL.r();
                C2857c.H((C2857c) bVarL.f21196b, i10);
                C2857c c2857cO = bVarL.b();
                bVarN.r();
                C2855a.I((C2855a) bVarN.f21196b, c2857cO);
                p.a(pVar);
                byte[] bArrC = aVar.f26754b.c(pVar);
                AbstractC2416i.h hVarD = AbstractC2416i.d(0, bArrC.length, bArrC);
                bVarN.r();
                C2855a.H((C2855a) bVarN.f21196b, hVarD);
                return com.google.crypto.tink.c.a("type.googleapis.com/google.crypto.tink.AesCmacKey", bVarN.b().h(), com.google.crypto.tink.c.a.f21124c, p087f7.a.a(aVar.f26753a.f26766c), aVar.f26756d);
        }
    }

    @Override // W7.f.a
    public String c(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        switch (this.f10916a) {
            case 12:
                return ConstructorConstructor.lambda$newMapConstructor$16();
            default:
                return ConstructorConstructor.lambda$newCollectionConstructor$12();
        }
    }

    @Override // p261q7.d
    public Object create(p261q7.b bVar) {
        switch (this.f10916a) {
            case 9:
                return ExecutorsRegistrar.f21415a.get();
            default:
                p261q7.n<ScheduledExecutorService> nVar = ExecutorsRegistrar.f21415a;
                return UiExecutor.INSTANCE;
        }
    }

    @Override // d7.C.a
    public Object f(e eVar) throws GeneralSecurityException {
        switch (this.f10916a) {
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                p071e7.a aVar = (p071e7.a) eVar;
                o oVar = p071e7.b.f26760a;
                if (aVar.f26753a.f26764a != 32) {
                    throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
                }
                if (!p087f7.d.f27283a.isCompatible()) {
                    throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode.");
                }
                Provider providerA = C2679a.a();
                if (providerA != null) {
                    try {
                        return p087f7.c.a(aVar, providerA);
                    } catch (GeneralSecurityException unused) {
                    }
                }
                return new p087f7.d(aVar);
            default:
                return p150j7.o.d((p071e7.f) eVar);
        }
    }

    @Override // d7.x.a
    public m g(com.google.crypto.tink.d dVar) throws GeneralSecurityException {
        switch (this.f10916a) {
            case 4:
                y yVar = p023b7.a.f16285a;
                String str = dVar.f21139b;
                if (!str.equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesSivParameters.parseParameters: " + str);
                }
                try {
                    q qVarM = q.M(C2424q.a(), dVar.f21138a);
                    if (qVarM.K() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    a7.c.a aVar = new a7.c.a(0);
                    aVar.b(qVarM.J());
                    aVar.f10591b = p023b7.a.a(dVar.f21140c);
                    return aVar.a();
                } catch (A e10) {
                    throw new GeneralSecurityException("Parsing AesSivParameters failed: ", e10);
                }
            default:
                C2681c<HashType, h.b> c2681c = p087f7.f.f27285a;
                String str2 = dVar.f21139b;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    throw new IllegalArgumentException(B.l.k("Wrong type URL in call to HmacProtoSerialization.parseParameters: ", str2));
                }
                try {
                    p134i7.v vVarP = p134i7.v.P(C2424q.a(), dVar.f21138a);
                    if (vVarP.N() != 0) {
                        throw new GeneralSecurityException(Dc.a.k(vVarP.N(), "Parsing HmacParameters failed: unknown Version "));
                    }
                    h.a aVarB = h.b();
                    aVarB.f26793a = Integer.valueOf(vVarP.L());
                    aVarB.f26794b = Integer.valueOf(vVarP.M().M());
                    HashType hashTypeL = vVarP.M().L();
                    h.b bVar = p087f7.f.f27285a.f26520a.get(hashTypeL);
                    if (bVar == null) {
                        throw new GeneralSecurityException("Unable to convert proto enum: ".concat(String.valueOf(hashTypeL)));
                    }
                    aVarB.f26795c = bVar;
                    aVarB.f26796d = p087f7.f.c(dVar.f21140c);
                    return aVarB.a();
                } catch (A e11) {
                    throw new GeneralSecurityException("Parsing HmacParameters failed: ", e11);
                }
        }
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.b
    public com.it_nomads.fluttersecurestorage.ciphers.a h(Context context) {
        return new com.it_nomads.fluttersecurestorage.ciphers.d(context);
    }

    @Override // W5.InterfaceC1238c
    public Object then(Task task) {
        return Integer.valueOf(X2.f24466h);
    }
}
