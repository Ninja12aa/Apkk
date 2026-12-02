package j$.util.stream;

import j$.util.C1203a;
import java.util.function.ObjDoubleConsumer;

/* renamed from: j$.util.stream.t, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1315t implements ObjDoubleConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11272a;

    @Override // java.util.function.ObjDoubleConsumer
    public final void accept(Object obj, double d6) {
        switch (this.f11272a) {
            case 0:
                double[] dArr = (double[]) obj;
                dArr[2] = dArr[2] + 1.0d;
                AbstractC1281m.a(dArr, d6);
                dArr[3] = dArr[3] + d6;
                return;
            case 1:
                ((C1203a) obj).accept(d6);
                return;
            default:
                double[] dArr2 = (double[]) obj;
                AbstractC1281m.a(dArr2, d6);
                dArr2[2] = dArr2[2] + d6;
                return;
        }
    }
}
