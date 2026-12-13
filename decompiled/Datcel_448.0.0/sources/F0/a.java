package F0;

import O0.C0199j;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.language.detect.LanguageDetector;
import org.apache.tika.language.translate.Translator;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.CompareUtils;
import org.apache.tika.utils.XMLReaderUtils;
import v0.C1372o;
import x4.AbstractC1441B;
import x4.C1490z;
import x4.h0;
import y1.C1531d;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2092a;

    public /* synthetic */ a(int i9) {
        this.f2092a = i9;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f2092a) {
            case 0:
                G0.b bVar = (G0.b) obj;
                G0.b bVar2 = (G0.b) obj2;
                int compare = Integer.compare(bVar.f2301c, bVar2.f2301c);
                return compare != 0 ? compare : bVar.f2300b.compareTo(bVar2.f2300b);
            case 1:
                return Integer.compare(((G1.d) obj).f2403a.f2406b, ((G1.d) obj2).f2403a.f2406b);
            case 2:
                return Long.compare(((G1.c) obj).f2400b, ((G1.c) obj2).f2400b);
            case 3:
                return ((J0.d) obj).f3298a.compareTo(((J0.d) obj2).f3298a);
            case 4:
                L2.d dVar = (L2.d) obj;
                L2.d o22 = (L2.d) obj2;
                if (O2.a.b(M2.c.class)) {
                    return 0;
                }
                try {
                    kotlin.jvm.internal.k.e(o22, "o2");
                    dVar.getClass();
                    Long l = dVar.f4325g;
                    if (l != null) {
                        long longValue = l.longValue();
                        Long l8 = o22.f4325g;
                        if (l8 != null) {
                            long longValue2 = l8.longValue();
                            if (longValue2 >= longValue) {
                                if (longValue2 == longValue) {
                                    return 0;
                                }
                            }
                        }
                        return 1;
                    }
                    return -1;
                } catch (Throwable th) {
                    O2.a.a(th, M2.c.class);
                    return 0;
                }
            case 5:
                L2.d dVar2 = (L2.d) obj;
                L2.d o23 = (L2.d) obj2;
                kotlin.jvm.internal.k.e(o23, "o2");
                dVar2.getClass();
                Long l9 = dVar2.f4325g;
                if (l9 != null) {
                    long longValue3 = l9.longValue();
                    Long l10 = o23.f4325g;
                    if (l10 != null) {
                        long longValue4 = l10.longValue();
                        if (longValue4 >= longValue3) {
                            if (longValue4 == longValue3) {
                                return 0;
                            }
                        }
                    }
                    return 1;
                }
                return -1;
            case 6:
                return O0.k.b(((C0199j) obj).f4877a.f4873c, ((C0199j) obj2).f4877a.f4873c);
            case 7:
                P2.a aVar = (P2.a) obj;
                P2.a o24 = (P2.a) obj2;
                kotlin.jvm.internal.k.e(o24, "o2");
                aVar.getClass();
                Long l11 = aVar.f5304c;
                if (l11 == null) {
                    return -1;
                }
                long longValue5 = l11.longValue();
                Long l12 = o24.f5304c;
                if (l12 != null) {
                    long longValue6 = l12.longValue();
                    if (longValue6 < longValue5) {
                        return -1;
                    }
                    if (longValue6 == longValue5) {
                        return 0;
                    }
                }
                return 1;
            case 8:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i9 = 0; i9 < bArr.length; i9++) {
                    byte b9 = bArr[i9];
                    byte b10 = bArr2[i9];
                    if (b9 != b10) {
                        return b9 - b10;
                    }
                }
                return 0;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return ((C1372o) obj2).f16968j - ((C1372o) obj).f16968j;
            case 10:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return Integer.compare(((V0.g) ((List) obj).get(0)).f6952f, ((V0.g) ((List) obj2).get(0)).f6952f);
            case 12:
                List list = (List) obj;
                List list2 = (List) obj2;
                return C1490z.f(V0.o.c((V0.o) Collections.max(list, new a(15)), (V0.o) Collections.max(list2, new a(15)))).a(list.size(), list2.size()).b((V0.o) Collections.max(list, new a(16)), (V0.o) Collections.max(list2, new a(16)), new a(16)).e();
            case 13:
                return ((V0.f) Collections.max((List) obj)).compareTo((V0.f) Collections.max((List) obj2));
            case 14:
                return ((V0.l) ((List) obj).get(0)).compareTo((V0.l) ((List) obj2).get(0));
            case 15:
                return V0.o.c((V0.o) obj, (V0.o) obj2);
            case 16:
                V0.o oVar = (V0.o) obj;
                V0.o oVar2 = (V0.o) obj2;
                h0 a2 = (oVar.f6997e && oVar.f7000u) ? V0.p.f7006k : V0.p.f7006k.a();
                C1490z c1490z = AbstractC1441B.f17481a;
                oVar.f6998f.getClass();
                return c1490z.b(Integer.valueOf(oVar.f7003x), Integer.valueOf(oVar2.f7003x), a2).b(Integer.valueOf(oVar.f7002w), Integer.valueOf(oVar2.f7002w), a2).e();
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                return ((W0.r) obj).f7231a - ((W0.r) obj2).f7231a;
            case 18:
                return Float.compare(((W0.r) obj).f7233c, ((W0.r) obj2).f7233c);
            case 19:
                return CompareUtils.compareClassName((Translator) obj, (Translator) obj2);
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                return CompareUtils.compareClassName((LanguageDetector) obj, (LanguageDetector) obj2);
            case 21:
                return CompareUtils.compareClassName(obj, obj2);
            default:
                return Integer.compare(((C1531d) obj2).f17779b, ((C1531d) obj).f17779b);
        }
    }
}
