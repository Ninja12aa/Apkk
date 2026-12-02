package j$.util.concurrent;

import j$.util.Spliterator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class j extends p implements Spliterator {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f10837i;
    public long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(l[] lVarArr, int i6, int i7, int i8, long j, int i9) {
        super(lVarArr, i6, i7, i8);
        this.f10837i = i9;
        this.j = j;
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        switch (this.f10837i) {
            case 0:
                return 4353;
            default:
                return 4352;
        }
    }

    @Override // j$.util.Spliterator
    public final Spliterator trySplit() {
        switch (this.f10837i) {
            case 0:
                int i6 = this.f10854f;
                int i7 = this.f10855g;
                int i8 = (i6 + i7) >>> 1;
                if (i8 <= i6) {
                    return null;
                }
                l[] lVarArr = this.f10849a;
                this.f10855g = i8;
                long j = this.j >>> 1;
                this.j = j;
                return new j(lVarArr, this.f10856h, i8, i7, j, 0);
            default:
                int i9 = this.f10854f;
                int i10 = this.f10855g;
                int i11 = (i9 + i10) >>> 1;
                if (i11 <= i9) {
                    return null;
                }
                l[] lVarArr2 = this.f10849a;
                this.f10855g = i11;
                long j6 = this.j >>> 1;
                this.j = j6;
                return new j(lVarArr2, this.f10856h, i11, i10, j6, 1);
        }
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        switch (this.f10837i) {
            case 0:
                consumer.getClass();
                while (true) {
                    l a6 = a();
                    if (a6 == null) {
                        return;
                    } else {
                        consumer.accept(a6.f10842b);
                    }
                }
            default:
                consumer.getClass();
                while (true) {
                    l a7 = a();
                    if (a7 == null) {
                        return;
                    } else {
                        consumer.accept(a7.f10843c);
                    }
                }
        }
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        switch (this.f10837i) {
            case 0:
                consumer.getClass();
                l a6 = a();
                if (a6 == null) {
                    return false;
                }
                consumer.accept(a6.f10842b);
                return true;
            default:
                consumer.getClass();
                l a7 = a();
                if (a7 == null) {
                    return false;
                }
                consumer.accept(a7.f10843c);
                return true;
        }
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        switch (this.f10837i) {
            case 0:
                return this.j;
            default:
                return this.j;
        }
    }
}
