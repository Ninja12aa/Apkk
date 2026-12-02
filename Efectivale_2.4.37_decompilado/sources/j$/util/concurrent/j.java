package j$.util.concurrent;

import j$.util.i1;
import java.util.Comparator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class j extends p implements i1 {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f12401i;

    /* renamed from: j, reason: collision with root package name */
    public long f12402j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(l[] lVarArr, int i6, int i7, int i8, long j6, int i9) {
        super(lVarArr, i6, i7, i8);
        this.f12401i = i9;
        this.f12402j = j6;
    }

    @Override // j$.util.i1
    public final int characteristics() {
        switch (this.f12401i) {
            case 0:
                return 4353;
            default:
                return 4352;
        }
    }

    @Override // j$.util.i1
    public final /* synthetic */ long getExactSizeIfKnown() {
        switch (this.f12401i) {
            case 0:
                return j$.util.c.d(this);
            default:
                return j$.util.c.d(this);
        }
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        switch (this.f12401i) {
            case 0:
                return j$.util.c.e(this, i6);
            default:
                return j$.util.c.e(this, i6);
        }
    }

    @Override // j$.util.i1
    public final Comparator getComparator() {
        switch (this.f12401i) {
            case 0:
                throw new IllegalStateException();
            default:
                throw new IllegalStateException();
        }
    }

    @Override // j$.util.i1
    public final i1 trySplit() {
        switch (this.f12401i) {
            case 0:
                int i6 = this.f12419f;
                int i7 = this.f12420g;
                int i8 = (i6 + i7) >>> 1;
                if (i8 <= i6) {
                    return null;
                }
                l[] lVarArr = this.f12414a;
                this.f12420g = i8;
                long j6 = this.f12402j >>> 1;
                this.f12402j = j6;
                return new j(lVarArr, this.f12421h, i8, i7, j6, 0);
            default:
                int i9 = this.f12419f;
                int i10 = this.f12420g;
                int i11 = (i9 + i10) >>> 1;
                if (i11 <= i9) {
                    return null;
                }
                l[] lVarArr2 = this.f12414a;
                this.f12420g = i11;
                long j7 = this.f12402j >>> 1;
                this.f12402j = j7;
                return new j(lVarArr2, this.f12421h, i11, i10, j7, 1);
        }
    }

    @Override // j$.util.i1
    public final void forEachRemaining(Consumer consumer) {
        switch (this.f12401i) {
            case 0:
                consumer.getClass();
                while (true) {
                    l a7 = a();
                    if (a7 == null) {
                        return;
                    } else {
                        consumer.n(a7.f12407b);
                    }
                }
            default:
                consumer.getClass();
                while (true) {
                    l a8 = a();
                    if (a8 == null) {
                        return;
                    } else {
                        consumer.n(a8.f12408c);
                    }
                }
        }
    }

    @Override // j$.util.i1
    public final boolean tryAdvance(Consumer consumer) {
        switch (this.f12401i) {
            case 0:
                consumer.getClass();
                l a7 = a();
                if (a7 == null) {
                    return false;
                }
                consumer.n(a7.f12407b);
                return true;
            default:
                consumer.getClass();
                l a8 = a();
                if (a8 == null) {
                    return false;
                }
                consumer.n(a8.f12408c);
                return true;
        }
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        switch (this.f12401i) {
            case 0:
                return this.f12402j;
            default:
                return this.f12402j;
        }
    }
}
