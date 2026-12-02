package j$.util.stream;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* loaded from: classes2.dex */
public final class l extends g5 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12699b;

    /* renamed from: c, reason: collision with root package name */
    public Object f12700c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(a aVar, k5 k5Var, int i6) {
        super(k5Var);
        this.f12699b = i6;
        this.f12700c = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(k5 k5Var) {
        super(k5Var);
        this.f12699b = 0;
    }

    @Override // j$.util.stream.g5, j$.util.stream.k5
    public void end() {
        switch (this.f12699b) {
            case 0:
                this.f12700c = null;
                this.f12633a.end();
                return;
            default:
                super.end();
                return;
        }
    }

    @Override // j$.util.stream.g5, j$.util.stream.k5
    public void c(long j6) {
        switch (this.f12699b) {
            case 0:
                this.f12700c = new HashSet();
                this.f12633a.c(-1L);
                return;
            case 1:
            default:
                super.c(j6);
                return;
            case 2:
                this.f12633a.c(-1L);
                return;
        }
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f12699b) {
            case 0:
                if (((Set) this.f12700c).contains(obj)) {
                    return;
                }
                ((Set) this.f12700c).add(obj);
                this.f12633a.accept((k5) obj);
                return;
            case 1:
                ((Consumer) ((p) this.f12700c).f12756t).accept(obj);
                this.f12633a.accept((k5) obj);
                return;
            case 2:
                if (((Predicate) ((p) this.f12700c).f12756t).test(obj)) {
                    this.f12633a.accept((k5) obj);
                    return;
                }
                return;
            case 3:
                this.f12633a.accept((k5) ((Function) ((p) this.f12700c).f12756t).apply(obj));
                return;
            case 4:
                this.f12633a.accept(((ToIntFunction) ((t0) this.f12700c).f12817t).applyAsInt(obj));
                return;
            case 5:
                this.f12633a.accept(((ToLongFunction) ((d1) this.f12700c).f12599t).applyAsLong(obj));
                return;
            default:
                this.f12633a.accept(((ToDoubleFunction) ((u) this.f12700c).f12832t).applyAsDouble(obj));
                return;
        }
    }
}
