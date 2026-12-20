package androidx.camera.camera2.pipe.internal;

import W5.InterfaceC1238c;
import android.content.Context;
import androidx.camera.core.U;
import com.google.android.gms.internal.measurement.Y1;
import com.google.android.gms.internal.mlkit_common.C2203x;
import com.google.android.gms.internal.mlkit_vision_barcode.zzfa;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0;
import com.google.android.gms.tasks.Task;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.shaded.protobuf.A;
import com.google.crypto.tink.shaded.protobuf.AbstractC2416i;
import com.google.crypto.tink.shaded.protobuf.C2424q;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.huawei.hms.support.log.HMSLog;
import io.flutter.Build;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p055d7.AbstractC2685g;
import p055d7.AbstractC2687i;
import p055d7.C;
import p055d7.C2681c;
import p055d7.y;
import p055d7.z;
import p134i7.C2855a;
import p134i7.C2856b;
import p134i7.C2857c;
import p134i7.w;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.K;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements p301t.a, AbstractC2687i.a, p261q7.d, InterfaceC1238c, ObjectConstructor, com.it_nomads.fluttersecurestorage.ciphers.h, z.a, C.a, AbstractC2685g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13224a;

    public /* synthetic */ j(int i10) {
        this.f13224a = i10;
    }

    public static int c(int i10, int i11, int i12) {
        return i12 - (Integer.numberOfLeadingZeros(i10) * i11);
    }

    public static G7.c g(int i10, G7.c.b bVar) {
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(i10);
        bVar.b(zzfaVar.zzb());
        return bVar.a();
    }

    public static G7.c h(C2203x c2203x, G7.c.b bVar) {
        bVar.b(c2203x.b());
        return bVar.a();
    }

    public static Y1 i(Y1 y10) {
        int size = y10.size();
        return y10.U0(size + size);
    }

    public static Object j(List list, String str, int i10, String str2) {
        Intrinsics.checkNotNullParameter(list, str);
        Object obj = list.get(i10);
        Intrinsics.d(obj, str2);
        return obj;
    }

    public static String k(int i10, String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    public static String l(String str, String str2) {
        return str + str2;
    }

    public static String m(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String n(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String o(StringBuilder sb2, int i10, char c10) {
        sb2.append(i10);
        sb2.append(c10);
        return sb2.toString();
    }

    public static String p(K k10, Class cls, StringBuilder sb2) {
        sb2.append(k10.b(cls));
        return sb2.toString();
    }

    public static /* synthetic */ List q(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        ArrayList arrayList = new ArrayList(2);
        for (int i10 = 0; i10 < 2; i10++) {
            Object obj3 = objArr[i10];
            Objects.requireNonNull(obj3);
            arrayList.add(obj3);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static void r(int i10, String str, String str2) {
        HMSLog.i(str2, str + i10);
    }

    public static boolean s(Qd.b.C0101b c0101b, int i10, String str) {
        Boolean boolC = c0101b.c(i10);
        Intrinsics.checkNotNullExpressionValue(boolC, str);
        return boolC.booleanValue();
    }

    public static int t(int i10, int i11, int i12) {
        return P0.a(i10) + i11 + i12;
    }

    @Override // p055d7.AbstractC2685g.a
    public V6.e a(com.google.crypto.tink.c cVar, V6.p pVar) throws GeneralSecurityException {
        y yVar = p087f7.a.f27278a;
        if (!cVar.f21118a.equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
        }
        try {
            C2855a c2855aO = C2855a.O(C2424q.a(), cVar.f21119b);
            if (c2855aO.M() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            e7.c.a aVarB = p071e7.c.b();
            aVarB.b(c2855aO.K().size());
            aVarB.c(c2855aO.L().K());
            aVarB.f26769c = p087f7.a.b(cVar.f21121d);
            p071e7.c cVarA = aVarB.a();
            p071e7.a.C0319a c0319a = new p071e7.a.C0319a(0);
            c0319a.f26757a = cVarA;
            byte[] bArrP = c2855aO.K().p();
            V6.p.a(pVar);
            c0319a.f26758b = p166k7.b.a(bArrP, pVar);
            c0319a.f26759c = cVar.f21122e;
            return c0319a.a();
        } catch (A | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing AesCmacKey failed");
        }
    }

    @Override // p301t.a
    public Object apply(Object obj) {
        U.c cVar = U.f13546C;
        return null;
    }

    @Override // p055d7.AbstractC2687i.a
    public com.google.crypto.tink.c b(V6.e eVar, V6.p pVar) throws GeneralSecurityException {
        switch (this.f13224a) {
            case 6:
                p007a7.a aVar = (p007a7.a) eVar;
                y yVar = p023b7.a.f16285a;
                i7.p.b bVarL = p134i7.p.L();
                p166k7.b bVar = aVar.f10578b;
                V6.p.a(pVar);
                byte[] bArrC = bVar.c(pVar);
                AbstractC2416i.h hVarD = AbstractC2416i.d(0, bArrC.length, bArrC);
                bVarL.r();
                p134i7.p.H((p134i7.p) bVarL.f21196b, hVarD);
                AbstractC2416i.h hVarH = bVarL.b().h();
                com.google.crypto.tink.c.a aVar2 = com.google.crypto.tink.c.a.f21124c;
                a7.c.b bVar2 = aVar.f10577a.f10589b;
                Map<a7.c.b, com.google.crypto.tink.c.b> map = p023b7.a.f16289e;
                if (map.containsKey(bVar2)) {
                    return com.google.crypto.tink.c.a("type.googleapis.com/google.crypto.tink.AesSivKey", hVarH, aVar2, map.get(bVar2), aVar.f10580d);
                }
                throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(bVar2)));
            default:
                p071e7.f fVar = (p071e7.f) eVar;
                C2681c<HashType, e7.h.b> c2681c = p087f7.f.f27285a;
                i7.u.b bVarO = p134i7.u.O();
                w wVarA = p087f7.f.a(fVar.f26776a);
                bVarO.r();
                p134i7.u.I((p134i7.u) bVarO.f21196b, wVarA);
                V6.p.a(pVar);
                byte[] bArrC2 = fVar.f26777b.c(pVar);
                AbstractC2416i.h hVarD2 = AbstractC2416i.d(0, bArrC2.length, bArrC2);
                bVarO.r();
                p134i7.u.H((p134i7.u) bVarO.f21196b, hVarD2);
                return com.google.crypto.tink.c.a("type.googleapis.com/google.crypto.tink.HmacKey", bVarO.b().h(), com.google.crypto.tink.c.a.f21124c, p087f7.f.b(fVar.f26776a.f26791c), fVar.f26779d);
        }
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        switch (this.f13224a) {
            case 16:
                return ConstructorConstructor.lambda$newMapConstructor$14();
            case 17:
                return ConstructorConstructor.lambda$newMapConstructor$17();
            case 18:
                return ConstructorConstructor.lambda$newCollectionConstructor$10();
            default:
                return ConstructorConstructor.lambda$newCollectionConstructor$13();
        }
    }

    @Override // p261q7.d
    public Object create(p261q7.b bVar) {
        return ExecutorsRegistrar.f21417c.get();
    }

    @Override // d7.z.a
    public com.google.crypto.tink.d d(V6.m mVar) {
        switch (this.f13224a) {
            case Build.API_LEVELS.API_23 /* 23 */:
                return ((p055d7.l) mVar).f26539a;
            default:
                p071e7.c cVar = (p071e7.c) mVar;
                y yVar = p087f7.a.f27278a;
                com.google.crypto.tink.c.b bVarA = p087f7.a.a(cVar.f26766c);
                C2856b.C0343b c0343bM = C2856b.M();
                C2857c.b bVarL = C2857c.L();
                bVarL.r();
                C2857c.H((C2857c) bVarL.f21196b, cVar.f26765b);
                C2857c c2857cO = bVarL.b();
                c0343bM.r();
                C2856b.I((C2856b) c0343bM.f21196b, c2857cO);
                c0343bM.r();
                C2856b.H((C2856b) c0343bM.f21196b, cVar.f26764a);
                return com.google.crypto.tink.d.a(c0343bM.b().h(), "type.googleapis.com/google.crypto.tink.AesCmacKey", bVarA);
        }
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.h
    public com.it_nomads.fluttersecurestorage.ciphers.f e(Context context, com.it_nomads.fluttersecurestorage.ciphers.a aVar) {
        return new com.it_nomads.fluttersecurestorage.ciphers.e(context, aVar);
    }

    @Override // d7.C.a
    public Object f(V6.e eVar) throws GeneralSecurityException {
        p071e7.a aVar = (p071e7.a) eVar;
        W6.o oVar = p071e7.b.f26760a;
        if (aVar.f26753a.f26764a == 32) {
            return p150j7.o.c(aVar);
        }
        throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
    }

    @Override // W5.InterfaceC1238c
    public Object then(Task task) {
        return -1;
    }
}
