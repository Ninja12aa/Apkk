package N1;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

/* renamed from: N1.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0152m {

    /* renamed from: a, reason: collision with root package name */
    public int[] f4630a;

    /* renamed from: b, reason: collision with root package name */
    public int f4631b;

    /* renamed from: c, reason: collision with root package name */
    public int f4632c;

    /* renamed from: d, reason: collision with root package name */
    public int f4633d;

    public C0152m() {
        int highestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.f4633d = highestOneBit - 1;
        this.f4630a = new int[highestOneBit];
    }

    public void a(int i9) {
        int[] iArr = this.f4630a;
        int i10 = this.f4632c;
        iArr[i10] = i9;
        int i11 = this.f4633d & (i10 + 1);
        this.f4632c = i11;
        int i12 = this.f4631b;
        if (i11 == i12) {
            int length = iArr.length;
            int i13 = length - i12;
            int i14 = length << 1;
            if (i14 < 0) {
                throw new RuntimeException("Max array capacity exceeded");
            }
            int[] iArr2 = new int[i14];
            y7.f.A(0, i12, length, iArr, iArr2);
            y7.f.A(i13, 0, this.f4631b, this.f4630a, iArr2);
            this.f4630a = iArr2;
            this.f4631b = 0;
            this.f4632c = length;
            this.f4633d = i14 - 1;
        }
    }

    public void b(int i9, int i10) {
        if (i9 < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
        int i11 = this.f4633d;
        int i12 = i11 * 2;
        int[] iArr = this.f4630a;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.f4630a = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i12 >= iArr.length) {
            int[] iArr3 = new int[i11 * 4];
            this.f4630a = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.f4630a;
        iArr4[i12] = i9;
        iArr4[i12 + 1] = i10;
        this.f4633d++;
    }

    public void c(RecyclerView recyclerView, boolean z8) {
        this.f4633d = 0;
        int[] iArr = this.f4630a;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        I i9 = recyclerView.f9264y;
        if (recyclerView.f9262x == null || i9 == null || !i9.f4441i) {
            return;
        }
        if (z8) {
            if (!recyclerView.f9236d.q()) {
                i9.i(recyclerView.f9262x.a(), this);
            }
        } else if (!recyclerView.K()) {
            i9.h(this.f4631b, this.f4632c, recyclerView.f9250p0, this);
        }
        int i10 = this.f4633d;
        if (i10 > i9.f4442j) {
            i9.f4442j = i10;
            i9.f4443k = z8;
            recyclerView.f9232b.k();
        }
    }
}
