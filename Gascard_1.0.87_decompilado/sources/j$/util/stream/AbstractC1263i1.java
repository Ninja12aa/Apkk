package j$.util.stream;

/* renamed from: j$.util.stream.i1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1263i1 extends Y0 implements V0 {
    @Override // j$.util.stream.V0
    public final void j(Object obj) {
        ((V0) this.f11075a).j(obj);
        ((V0) this.f11076b).j(obj);
    }

    @Override // j$.util.stream.V0
    public final void i(Object obj, int i6) {
        W0 w02 = this.f11075a;
        ((V0) w02).i(obj, i6);
        ((V0) this.f11076b).i(obj, i6 + ((int) ((V0) w02).count()));
    }

    @Override // j$.util.stream.V0
    public final Object e() {
        long j = this.f11077c;
        if (j >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object newArray = newArray((int) j);
        i(newArray, 0);
        return newArray;
    }

    public final String toString() {
        long j = this.f11077c;
        if (j < 32) {
            return String.format("%s[%s.%s]", getClass().getName(), this.f11075a, this.f11076b);
        }
        return String.format("%s[size=%d]", getClass().getName(), Long.valueOf(j));
    }
}
