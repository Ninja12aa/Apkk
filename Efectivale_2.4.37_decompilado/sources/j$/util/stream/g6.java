package j$.util.stream;

import j$.util.Objects;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class g6 extends y5 {

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f12634d;

    @Override // j$.util.stream.g5, j$.util.stream.k5
    public final void c(long j6) {
        if (j6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f12634d = j6 >= 0 ? new ArrayList((int) j6) : new ArrayList();
    }

    @Override // j$.util.stream.g5, j$.util.stream.k5
    public final void end() {
        j$.util.c.y(this.f12634d, this.f12891b);
        long size = this.f12634d.size();
        k5 k5Var = this.f12633a;
        k5Var.c(size);
        if (!this.f12892c) {
            ArrayList arrayList = this.f12634d;
            Objects.requireNonNull(k5Var);
            j$.util.c.s(arrayList, new j$.util.r(7, k5Var));
        } else {
            ArrayList arrayList2 = this.f12634d;
            int size2 = arrayList2.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj = arrayList2.get(i6);
                i6++;
                if (k5Var.e()) {
                    break;
                } else {
                    k5Var.n((k5) obj);
                }
            }
        }
        k5Var.end();
        this.f12634d = null;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void n(Object obj) {
        this.f12634d.add(obj);
    }
}
