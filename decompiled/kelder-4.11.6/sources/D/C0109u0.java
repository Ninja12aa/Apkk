package D;

import android.util.Size;
import com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence;
import java.io.File;
import java.util.Comparator;

/* renamed from: D.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0109u0 implements Comparator {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1182S;

    public /* synthetic */ C0109u0(int i5) {
        this.f1182S = i5;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int lambda$static$0;
        int oldestEventFileFirst;
        switch (this.f1182S) {
            case 0:
                return ((C0073c) obj).f1059a.compareTo(((C0073c) obj2).f1059a);
            case 1:
                P1.c cVar = (P1.c) obj;
                P1.c o22 = (P1.c) obj2;
                if (S1.a.b(Q1.c.class)) {
                    return 0;
                }
                try {
                    kotlin.jvm.internal.l.e(o22, "o2");
                    cVar.getClass();
                    Long l6 = cVar.f2854g;
                    if (l6 != null) {
                        long longValue = l6.longValue();
                        Long l7 = o22.f2854g;
                        if (l7 != null) {
                            long longValue2 = l7.longValue();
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
                    S1.a.a(Q1.c.class, th);
                    return 0;
                }
            case 2:
                P1.c cVar2 = (P1.c) obj;
                P1.c o23 = (P1.c) obj2;
                kotlin.jvm.internal.l.e(o23, "o2");
                cVar2.getClass();
                Long l8 = cVar2.f2854g;
                if (l8 != null) {
                    long longValue3 = l8.longValue();
                    Long l9 = o23.f2854g;
                    if (l9 != null) {
                        long longValue4 = l9.longValue();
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
                T1.a aVar = (T1.a) obj;
                T1.a o24 = (T1.a) obj2;
                kotlin.jvm.internal.l.e(o24, "o2");
                aVar.getClass();
                Long l10 = aVar.f3077c;
                if (l10 == null) {
                    return -1;
                }
                long longValue5 = l10.longValue();
                Long l11 = o24.f3077c;
                if (l11 != null) {
                    long longValue6 = l11.longValue();
                    if (longValue6 < longValue5) {
                        return -1;
                    }
                    if (longValue6 == longValue5) {
                        return 0;
                    }
                }
                return 1;
            case 4:
                lambda$static$0 = CrashlyticsReportPersistence.lambda$static$0((File) obj, (File) obj2);
                return lambda$static$0;
            case 5:
                oldestEventFileFirst = CrashlyticsReportPersistence.oldestEventFileFirst((File) obj, (File) obj2);
                return oldestEventFileFirst;
            case 6:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i5 = 0; i5 < bArr.length; i5++) {
                    byte b2 = bArr[i5];
                    byte b4 = bArr2[i5];
                    if (b2 != b4) {
                        return b2 - b4;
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
