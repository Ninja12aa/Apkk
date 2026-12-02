package v5;

import java.util.NoSuchElementException;
import kotlin.collections.b0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b extends b0 {

    /* renamed from: b, reason: collision with root package name */
    private final int f15346b;

    /* renamed from: e, reason: collision with root package name */
    private final int f15347e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f15348f;

    /* renamed from: g, reason: collision with root package name */
    private int f15349g;

    public b(int i6, int i7, int i8) {
        this.f15346b = i8;
        this.f15347e = i7;
        boolean z6 = false;
        if (i8 <= 0 ? i6 >= i7 : i6 <= i7) {
            z6 = true;
        }
        this.f15348f = z6;
        this.f15349g = z6 ? i6 : i7;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f15348f;
    }

    @Override // kotlin.collections.b0
    public int nextInt() {
        int i6 = this.f15349g;
        if (i6 == this.f15347e) {
            if (this.f15348f) {
                this.f15348f = false;
                return i6;
            }
            throw new NoSuchElementException();
        }
        this.f15349g = this.f15346b + i6;
        return i6;
    }
}
