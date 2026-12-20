package p299sd;

import java.util.NoSuchElementException;
import p174kotlin.Metadata;
import p174kotlin.collections.IntIterator;

/* JADX INFO: compiled from: ProgressionIterators.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B!\bF\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\u000b\u001a\u00020\fH\u0096\u0082\u0004J\n\u0010\u000e\u001a\u00020\u0003H\u0096\u0080\u0004R\u0015\u0010\u0005\u001a\u00020\u0003X\u0086\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000f\u0010\n\u001a\u00020\u0003X\u0082\u0084\b¢\u0006\u0002\n\u0000R\u000f\u0010\u000b\u001a\u00020\fX\u0082\u008e\b¢\u0006\u0002\n\u0000R\u000f\u0010\r\u001a\u00020\u0003X\u0082\u008e\b¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lkotlin/ranges/IntProgressionIterator;", "Lkotlin/collections/IntIterator;", "first", "", "last", "step", "<init>", "(III)V", "getStep", "()I", "finalElement", "hasNext", "", "next", "nextInt", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class a extends IntIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f35960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35961d;

    public a(int i10, int i11, int i12) {
        this.f35958a = i12;
        this.f35959b = i11;
        boolean z10 = false;
        if (i12 <= 0 ? i10 >= i11 : i10 <= i11) {
            z10 = true;
        }
        this.f35960c = z10;
        this.f35961d = z10 ? i10 : i11;
    }

    @Override // p174kotlin.collections.IntIterator
    public final int b() {
        int i10 = this.f35961d;
        if (i10 != this.f35959b) {
            this.f35961d = this.f35958a + i10;
        } else {
            if (!this.f35960c) {
                throw new NoSuchElementException();
            }
            this.f35960c = false;
        }
        return i10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f35960c;
    }
}
