package Z7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.l;
import x7.C1502k;

/* loaded from: classes.dex */
public final class b extends l implements I7.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8227a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f8228b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f8229c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(d dVar, c cVar, int i9) {
        super(1);
        this.f8227a = i9;
        this.f8228b = dVar;
        this.f8229c = cVar;
    }

    @Override // I7.l
    public final Object invoke(Object obj) {
        switch (this.f8227a) {
            case 0:
                this.f8229c.getClass();
                this.f8228b.e(null);
                break;
            default:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f8232g;
                this.f8229c.getClass();
                d dVar = this.f8228b;
                atomicReferenceFieldUpdater.set(dVar, null);
                dVar.e(null);
                break;
        }
        return C1502k.f17666a;
    }
}
