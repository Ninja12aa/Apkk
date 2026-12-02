package j$.util.stream;

import j$.util.C1203a;
import j$.util.C1204b;
import j$.util.C1205c;
import java.util.LinkedHashSet;
import java.util.function.BiConsumer;

/* renamed from: j$.util.stream.o, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1291o implements BiConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11234a;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f11234a) {
            case 0:
                ((LinkedHashSet) obj).add(obj2);
                return;
            case 1:
                ((LinkedHashSet) obj).addAll((LinkedHashSet) obj2);
                return;
            case 2:
                double[] dArr = (double[]) obj;
                double[] dArr2 = (double[]) obj2;
                AbstractC1281m.a(dArr, dArr2[0]);
                AbstractC1281m.a(dArr, dArr2[1]);
                dArr[2] = dArr[2] + dArr2[2];
                return;
            case 3:
                double[] dArr3 = (double[]) obj;
                double[] dArr4 = (double[]) obj2;
                AbstractC1281m.a(dArr3, dArr4[0]);
                AbstractC1281m.a(dArr3, dArr4[1]);
                dArr3[2] = dArr3[2] + dArr4[2];
                dArr3[3] = dArr3[3] + dArr4[3];
                return;
            case 4:
                ((C1203a) obj).a((C1203a) obj2);
                return;
            case 5:
                ((C1204b) obj).a((C1204b) obj2);
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                long[] jArr = (long[]) obj;
                long[] jArr2 = (long[]) obj2;
                jArr[0] = jArr[0] + jArr2[0];
                jArr[1] = jArr[1] + jArr2[1];
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                ((C1205c) obj).a((C1205c) obj2);
                return;
            default:
                long[] jArr3 = (long[]) obj;
                long[] jArr4 = (long[]) obj2;
                jArr3[0] = jArr3[0] + jArr4[0];
                jArr3[1] = jArr3[1] + jArr4[1];
                return;
        }
    }
}
