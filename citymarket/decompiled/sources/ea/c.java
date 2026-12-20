package ea;

import java.util.NoSuchElementException;
import o9.b0;

/* loaded from: classes3.dex */
public final class c extends b0 {

    /* renamed from: a, reason: collision with root package name */
    private final int f27369a;

    /* renamed from: b, reason: collision with root package name */
    private final int f27370b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f27371c;

    /* renamed from: d, reason: collision with root package name */
    private int f27372d;

    public c(int i10, int i11, int i12) {
        this.f27369a = i12;
        this.f27370b = i11;
        boolean z10 = true;
        if (i12 <= 0 ? i10 < i11 : i10 > i11) {
            z10 = false;
        }
        this.f27371c = z10;
        this.f27372d = z10 ? i10 : i11;
    }

    @Override // o9.b0
    public int a() {
        int i10 = this.f27372d;
        if (i10 != this.f27370b) {
            this.f27372d = this.f27369a + i10;
        } else {
            if (!this.f27371c) {
                throw new NoSuchElementException();
            }
            this.f27371c = false;
        }
        return i10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f27371c;
    }
}
