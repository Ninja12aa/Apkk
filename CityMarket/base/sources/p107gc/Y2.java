package p107gc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class Y2 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f28103b;

    public Y2(int i10, byte[] bArr) {
        this.f28102a = i10;
        this.f28103b = bArr;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Y2 clone() {
        return new Y2(this.f28102a, C2852z2.o(this.f28103b));
    }
}
