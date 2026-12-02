package H;

import android.util.Size;
import io.sentry.ISpan;
import java.io.File;
import java.util.Comparator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0097r0 implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1364a;

    public /* synthetic */ C0097r0(int i6) {
        this.f1364a = i6;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f1364a) {
            case 0:
                return ((C0075g) obj).f1313a.compareTo(((C0075g) obj2).f1313a);
            case 1:
                O1.e eVar = (O1.e) obj;
                O1.e eVar2 = (O1.e) obj2;
                if (R1.a.b(P1.c.class)) {
                    return 0;
                }
                try {
                    G5.i.e("o2", eVar2);
                    eVar.getClass();
                    Long l4 = eVar.f2294g;
                    if (l4 != null) {
                        long longValue = l4.longValue();
                        Long l6 = eVar2.f2294g;
                        if (l6 != null) {
                            long longValue2 = l6.longValue();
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
                    R1.a.a(th, P1.c.class);
                    return 0;
                }
            case 2:
                O1.e eVar3 = (O1.e) obj;
                O1.e eVar4 = (O1.e) obj2;
                G5.i.e("o2", eVar4);
                eVar3.getClass();
                Long l7 = eVar3.f2294g;
                if (l7 != null) {
                    long longValue3 = l7.longValue();
                    Long l8 = eVar4.f2294g;
                    if (l8 != null) {
                        long longValue4 = l8.longValue();
                        if (longValue4 >= longValue3) {
                            if (longValue4 == longValue3) {
                                return 0;
                            }
                        }
                    }
                    return 1;
                }
                return -1;
            case 3:
                S1.a aVar = (S1.a) obj;
                S1.a aVar2 = (S1.a) obj2;
                G5.i.e("o2", aVar2);
                aVar.getClass();
                Long l9 = aVar.f4054c;
                if (l9 == null) {
                    return -1;
                }
                long longValue5 = l9.longValue();
                Long l10 = aVar2.f4054c;
                if (l10 != null) {
                    long longValue6 = l10.longValue();
                    if (longValue6 < longValue5) {
                        return -1;
                    }
                    if (longValue6 == longValue5) {
                        return 0;
                    }
                }
                return 1;
            case 4:
                ISpan iSpan = (ISpan) obj;
                ISpan iSpan2 = (ISpan) obj2;
                if (iSpan == iSpan2) {
                    return 0;
                }
                int compareTo = iSpan.x().compareTo(iSpan2.x());
                if (compareTo != 0) {
                    return compareTo;
                }
                return iSpan.o().f10462L.a().compareTo(iSpan2.o().f10462L.a());
            case 5:
                return Float.compare((((io.sentry.android.core.anr.a) obj).f9065b + 1.0f) * r6.f9069f * r6.f9064a, (((io.sentry.android.core.anr.a) obj2).f9065b + 1.0f) * r7.f9069f * r7.f9064a);
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i6 = 0; i6 < bArr.length; i6++) {
                    byte b6 = bArr[i6];
                    byte b7 = bArr2[i6];
                    if (b6 != b7) {
                        return b6 - b7;
                    }
                }
                return 0;
            default:
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                return Long.signum((size.getWidth() * size.getHeight()) - (size2.getWidth() * size2.getHeight()));
        }
    }
}
