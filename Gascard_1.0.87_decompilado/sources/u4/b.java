package u4;

import O2.F8;
import java.util.concurrent.Executor;
import o4.C1503d;
import q4.C1623b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final d f13589a;

    /* renamed from: b, reason: collision with root package name */
    public final C1503d f13590b;

    /* renamed from: c, reason: collision with root package name */
    public final o4.f f13591c;

    public b(d dVar, C1503d c1503d, o4.f fVar) {
        this.f13589a = dVar;
        this.f13590b = c1503d;
        this.f13591c = fVar;
    }

    public final c a(C1623b c1623b) {
        String str;
        f fVar = (f) this.f13589a.d(c1623b);
        c1623b.getClass();
        Executor executor = (Executor) this.f13590b.f12197a.get();
        if (true != AbstractC1814a.c()) {
            str = "play-services-mlkit-barcode-scanning";
        } else {
            str = "barcode-scanning";
        }
        return new c(c1623b, fVar, executor, F8.b(str), this.f13591c);
    }
}
