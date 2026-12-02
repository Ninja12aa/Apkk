package j$.util.stream;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* renamed from: j$.util.stream.q, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1301q extends AbstractC1348z2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11249b;

    /* renamed from: c, reason: collision with root package name */
    public Object f11250c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1301q(D2 d22) {
        super(d22);
        this.f11249b = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1301q(AbstractC1231c abstractC1231c, D2 d22, int i6) {
        super(d22);
        this.f11249b = i6;
        this.f11250c = abstractC1231c;
    }

    @Override // j$.util.stream.AbstractC1348z2, j$.util.stream.D2
    public void end() {
        switch (this.f11249b) {
            case 0:
                this.f11250c = null;
                this.f11343a.end();
                return;
            default:
                super.end();
                return;
        }
    }

    @Override // j$.util.stream.AbstractC1348z2, j$.util.stream.D2
    public void f(long j) {
        switch (this.f11249b) {
            case 0:
                this.f11250c = new HashSet();
                this.f11343a.f(-1L);
                return;
            case 1:
            default:
                super.f(j);
                return;
            case 2:
                this.f11343a.f(-1L);
                return;
        }
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f11249b) {
            case 0:
                if (((Set) this.f11250c).contains(obj)) {
                    return;
                }
                ((Set) this.f11250c).add(obj);
                this.f11343a.accept((D2) obj);
                return;
            case 1:
                ((Consumer) ((C1340y) this.f11250c).f11335t).accept(obj);
                this.f11343a.accept((D2) obj);
                return;
            case 2:
                if (((Predicate) ((C1340y) this.f11250c).f11335t).test(obj)) {
                    this.f11343a.accept((D2) obj);
                    return;
                }
                return;
            case 3:
                this.f11343a.accept((D2) ((C1313s2) this.f11250c).f11265t.apply(obj));
                return;
            case 4:
                this.f11343a.accept(((ToIntFunction) ((A) this.f11250c).f10903t).applyAsInt(obj));
                return;
            case 5:
                this.f11343a.accept(((ToLongFunction) ((B) this.f11250c).f10907t).applyAsLong(obj));
                return;
            default:
                this.f11343a.accept(((ToDoubleFunction) ((C1345z) this.f11250c).f11341t).applyAsDouble(obj));
                return;
        }
    }
}
