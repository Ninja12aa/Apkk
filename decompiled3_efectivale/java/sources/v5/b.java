package v5;

import java.util.NoSuchElementException;
import kotlin.collections.b0;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class b extends b0 {

    /* renamed from: b, reason: collision with root package name */
    private final int f15332b;

    /* renamed from: e, reason: collision with root package name */
    private final int f15333e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f15334f;

    /* renamed from: g, reason: collision with root package name */
    private int f15335g;

    public b(int i6, int i7, int i8) {
        this.f15332b = i8;
        this.f15333e = i7;
        boolean z6 = false;
        if (i8 <= 0 ? i6 >= i7 : i6 <= i7) {
            z6 = true;
        }
        this.f15334f = z6;
        this.f15335g = z6 ? i6 : i7;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f15334f;
    }

    @Override // kotlin.collections.b0
    public int nextInt() {
        int i6 = this.f15335g;
        if (i6 == this.f15333e) {
            if (this.f15334f) {
                this.f15334f = false;
                return i6;
            }
            throw new NoSuchElementException();
        }
        this.f15335g = this.f15332b + i6;
        return i6;
    }
}
