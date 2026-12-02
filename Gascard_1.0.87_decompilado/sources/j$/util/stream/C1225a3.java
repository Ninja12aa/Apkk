package j$.util.stream;

import java.util.ArrayList;
import java.util.Objects;

/* renamed from: j$.util.stream.a3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1225a3 extends R2 {

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f11109d;

    @Override // j$.util.stream.AbstractC1348z2, j$.util.stream.D2
    public final void f(long j) {
        if (j >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f11109d = j >= 0 ? new ArrayList((int) j) : new ArrayList();
    }

    @Override // j$.util.stream.AbstractC1348z2, j$.util.stream.D2
    public final void end() {
        this.f11109d.sort(this.f11035b);
        this.f11343a.f(this.f11109d.size());
        if (!this.f11036c) {
            ArrayList arrayList = this.f11109d;
            D2 d22 = this.f11343a;
            Objects.requireNonNull(d22);
            arrayList.forEach(new Z2(d22, 0));
        } else {
            ArrayList arrayList2 = this.f11109d;
            int size = arrayList2.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList2.get(i6);
                i6++;
                if (this.f11343a.h()) {
                    break;
                } else {
                    this.f11343a.accept((D2) obj);
                }
            }
        }
        this.f11343a.end();
        this.f11109d = null;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f11109d.add(obj);
    }
}
