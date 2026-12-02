package j$.util.stream;

import j$.util.C1204b;
import java.util.function.ObjIntConsumer;

/* renamed from: j$.util.stream.d0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1237d0 implements ObjIntConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11137a;

    @Override // java.util.function.ObjIntConsumer
    public final void accept(Object obj, int i6) {
        switch (this.f11137a) {
            case 0:
                ((C1204b) obj).accept(i6);
                return;
            default:
                long[] jArr = (long[]) obj;
                jArr[0] = jArr[0] + 1;
                jArr[1] = jArr[1] + i6;
                return;
        }
    }
}
