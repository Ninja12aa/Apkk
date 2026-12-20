package androidx.datastore.preferences.protobuf;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.mlkit_common.C2203x;
import com.google.android.gms.internal.mlkit_vision_barcode.zzfa;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.shaded.protobuf.C2424q;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import io.flutter.plugins.webviewflutter.AndroidWebKitError;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Map;
import kotlin.Result;
import okio.Path;
import p055d7.AbstractC2685g;
import p055d7.C2681c;
import p107gc.C2713c0;
import p134i7.C2856b;
import p174kotlin.Pair;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1443e implements d7.z.a, AbstractC2685g.a, p301t.a, p163k4.f, p261q7.d, U4.h, ObjectConstructor, com.it_nomads.fluttersecurestorage.ciphers.b, com.it_nomads.fluttersecurestorage.ciphers.h, d7.C.a, d7.x.a, W7.f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14704a;

    public /* synthetic */ C1443e(int i10) {
        this.f14704a = i10;
    }

    public /* synthetic */ C1443e(Je.z zVar) {
        this.f14704a = 3;
    }

    public static int i(int i10, int i11, int i12, int i13) {
        return ((i10 * i11) / i12) + i13;
    }

    public static int j(int i10, int i11, int i12, int i13, int i14) {
        return C2713c0.k(i10 + i11 + i12, i13) + i14;
    }

    public static G7.c.b k(int i10, G7.c.b bVar, String str) {
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(i10);
        bVar.b(zzfaVar.zzb());
        bVar.a();
        return new G7.c.b(str);
    }

    public static G7.c.b l(C2203x c2203x, G7.c.b bVar, String str) {
        bVar.b(c2203x.b());
        bVar.a();
        return new G7.c.b(str);
    }

    public static String m(int i10, String str, String str2, Object[] objArr) {
        String str3 = String.format(str, Arrays.copyOf(objArr, i10));
        Intrinsics.checkNotNullExpressionValue(str3, str2);
        return str3;
    }

    public static String n(RecyclerView recyclerView, StringBuilder sb2) {
        sb2.append(recyclerView.y());
        return sb2.toString();
    }

    public static String o(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        return sb2.toString();
    }

    public static String p(Path path, String str) {
        return str + path;
    }

    public static StringBuilder q(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2;
    }

    public static Map r(String str, String str2) {
        return p174kotlin.collections.H.d(new Pair(str, str2));
    }

    public static /* synthetic */ void s() {
    }

    public static void t(AndroidWebKitError androidWebKitError, Function1 function1) {
        function1.invoke(Result.a(kotlin.q.a(androidWebKitError)));
    }

    public static void u(String str, String str2, String str3, Function1 function1) {
        function1.invoke(Result.a(kotlin.q.a(new AndroidWebKitError(str, str2, str3))));
    }

    @Override // p055d7.AbstractC2685g.a
    public V6.e a(com.google.crypto.tink.c cVar, V6.p pVar) throws GeneralSecurityException {
        int i10 = 0;
        switch (this.f14704a) {
            case 2:
                p055d7.y yVar = p023b7.a.f16285a;
                if (!cVar.f21118a.equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesSivParameters.parseParameters");
                }
                try {
                    p134i7.p pVarM = p134i7.p.M(C2424q.a(), cVar.f21119b);
                    if (pVarM.K() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    a7.c.a aVar = new a7.c.a(0);
                    aVar.b(pVarM.J().size());
                    aVar.f10591b = p023b7.a.a(cVar.f21121d);
                    p007a7.c cVarA = aVar.a();
                    p007a7.a.C0146a c0146a = new p007a7.a.C0146a(i10);
                    c0146a.f10581a = cVarA;
                    byte[] bArrP = pVarM.J().p();
                    V6.p.a(pVar);
                    c0146a.f10582b = p166k7.b.a(bArrP, pVar);
                    c0146a.f10583c = cVar.f21122e;
                    return c0146a.a();
                } catch (com.google.crypto.tink.shaded.protobuf.A unused) {
                    throw new GeneralSecurityException("Parsing AesSivKey failed");
                }
            default:
                C2681c<HashType, e7.h.b> c2681c = p087f7.f.f27285a;
                if (!cVar.f21118a.equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
                }
                try {
                    p134i7.u uVarP = p134i7.u.P(C2424q.a(), cVar.f21119b);
                    if (uVarP.N() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    e7.h.a aVarB = p071e7.h.b();
                    aVarB.f26793a = Integer.valueOf(uVarP.L().size());
                    aVarB.f26794b = Integer.valueOf(uVarP.M().M());
                    C2681c<HashType, e7.h.b> c2681c2 = p087f7.f.f27285a;
                    HashType hashTypeL = uVarP.M().L();
                    e7.h.b bVar = c2681c2.f26520a.get(hashTypeL);
                    if (bVar == null) {
                        throw new GeneralSecurityException("Unable to convert proto enum: ".concat(String.valueOf(hashTypeL)));
                    }
                    aVarB.f26795c = bVar;
                    aVarB.f26796d = p087f7.f.c(cVar.f21121d);
                    p071e7.h hVarA = aVarB.a();
                    e7.f.a aVar2 = new e7.f.a(i10);
                    aVar2.f26780a = hVarA;
                    byte[] bArrP2 = uVarP.L().p();
                    V6.p.a(pVar);
                    aVar2.f26781b = p166k7.b.a(bArrP2, pVar);
                    aVar2.f26782c = cVar.f21122e;
                    return aVar2.a();
                } catch (com.google.crypto.tink.shaded.protobuf.A | IllegalArgumentException unused2) {
                    throw new GeneralSecurityException("Parsing HmacKey failed");
                }
        }
    }

    @Override // p301t.a
    public Object apply(Object obj) {
        switch (this.f14704a) {
            case 3:
                return p032c0.h.f16445c;
            default:
                U7.a aVar = (U7.a) obj;
                aVar.getClass();
                J7.e eVar = com.google.firebase.messaging.u.f22399a;
                eVar.getClass();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    eVar.a(byteArrayOutputStream, aVar);
                    break;
                } catch (IOException unused) {
                }
                return byteArrayOutputStream.toByteArray();
        }
    }

    @Override // p163k4.f
    public void b() {
        int i10 = p036c4.a.f16455C;
    }

    @Override // W7.f.a
    public String c(Context context) {
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
            return "tv";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return "watch";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return "auto";
        }
        return context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") ? "embedded" : "";
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        switch (this.f14704a) {
            case 12:
                return ConstructorConstructor.lambda$newMapConstructor$15();
            case 13:
                return ConstructorConstructor.lambda$newMapConstructor$18();
            default:
                return ConstructorConstructor.lambda$newCollectionConstructor$11();
        }
    }

    @Override // p261q7.d
    public Object create(p261q7.b bVar) {
        return ExecutorsRegistrar.f21416b.get();
    }

    @Override // d7.z.a
    public com.google.crypto.tink.d d(V6.m mVar) throws GeneralSecurityException {
        switch (this.f14704a) {
            case 1:
                p007a7.c cVar = (p007a7.c) mVar;
                p055d7.y yVar = p023b7.a.f16285a;
                a7.c.b bVar = cVar.f10589b;
                Map<a7.c.b, com.google.crypto.tink.c.b> map = p023b7.a.f16289e;
                if (!map.containsKey(bVar)) {
                    throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(bVar)));
                }
                com.google.crypto.tink.c.b bVar2 = map.get(bVar);
                i7.q.b bVarL = p134i7.q.L();
                bVarL.r();
                p134i7.q.H((p134i7.q) bVarL.f21196b, cVar.f10588a);
                return com.google.crypto.tink.d.a(bVarL.b().h(), "type.googleapis.com/google.crypto.tink.AesSivKey", bVar2);
            default:
                p071e7.h hVar = (p071e7.h) mVar;
                C2681c<HashType, e7.h.b> c2681c = p087f7.f.f27285a;
                com.google.crypto.tink.c.b bVarB = p087f7.f.b(hVar.f26791c);
                i7.v.b bVarO = p134i7.v.O();
                p134i7.w wVarA = p087f7.f.a(hVar);
                bVarO.r();
                p134i7.v.I((p134i7.v) bVarO.f21196b, wVarA);
                bVarO.r();
                p134i7.v.H((p134i7.v) bVarO.f21196b, hVar.f26789a);
                return com.google.crypto.tink.d.a(bVarO.b().h(), "type.googleapis.com/google.crypto.tink.HmacKey", bVarB);
        }
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.h
    public com.it_nomads.fluttersecurestorage.ciphers.f e(Context context, com.it_nomads.fluttersecurestorage.ciphers.a aVar) {
        return new com.it_nomads.fluttersecurestorage.ciphers.i(context, aVar);
    }

    @Override // d7.C.a
    public Object f(V6.e eVar) {
        switch (this.f14704a) {
            case 17:
                return new p087f7.e((p071e7.f) eVar);
            default:
                return p087f7.g.c((p055d7.k) eVar);
        }
    }

    @Override // d7.x.a
    public V6.m g(com.google.crypto.tink.d dVar) throws GeneralSecurityException {
        p055d7.y yVar = p087f7.a.f27278a;
        String str = dVar.f21139b;
        if (!str.equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: " + str);
        }
        try {
            C2856b c2856bN = C2856b.N(C2424q.a(), dVar.f21138a);
            e7.c.a aVarB = p071e7.c.b();
            aVarB.b(c2856bN.K());
            aVarB.c(c2856bN.L().K());
            aVarB.f26769c = p087f7.a.b(dVar.f21140c);
            return aVarB.a();
        } catch (com.google.crypto.tink.shaded.protobuf.A e10) {
            throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e10);
        }
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.b
    public com.it_nomads.fluttersecurestorage.ciphers.a h(Context context) {
        return new com.it_nomads.fluttersecurestorage.ciphers.c(context);
    }
}
