package j$.util.stream;

import j$.util.C1205c;
import java.util.function.ObjLongConsumer;

/* renamed from: j$.util.stream.o0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1292o0 implements ObjLongConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11235a;

    @Override // java.util.function.ObjLongConsumer
    public final void accept(Object obj, long j) {
        switch (this.f11235a) {
            case 0:
                ((C1205c) obj).accept(j);
                return;
            default:
                long[] jArr = (long[]) obj;
                jArr[0] = jArr[0] + 1;
                jArr[1] = jArr[1] + j;
                return;
        }
    }
}
