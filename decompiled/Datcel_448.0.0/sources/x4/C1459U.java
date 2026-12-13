package x4;

import java.util.Objects;

/* renamed from: x4.U, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1459U extends AbstractC1444E {
    @Override // x4.AbstractC1444E
    public final AbstractC1444E b(Object obj) {
        obj.getClass();
        a(obj);
        return this;
    }

    public final AbstractC1461W f() {
        int i9 = this.f17487b;
        if (i9 == 0) {
            int i10 = AbstractC1461W.f17514c;
            return o0.f17581w;
        }
        if (i9 != 1) {
            AbstractC1461W C8 = AbstractC1461W.C(i9, this.f17486a);
            this.f17487b = C8.size();
            this.f17488c = true;
            return C8;
        }
        Object obj = this.f17486a[0];
        Objects.requireNonNull(obj);
        int i11 = AbstractC1461W.f17514c;
        return new v0(obj);
    }
}
