package p107gc;

import I8.AbstractC0635c;

/* JADX INFO: loaded from: classes3.dex */
public final class D extends Q1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f27649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27650f;

    public static class b extends Q1.a<b> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f27651e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f27652f;

        public b() {
            super(2);
            this.f27651e = 0;
            this.f27652f = 0;
        }

        public final Q1 a() {
            return new D(this);
        }
    }

    private D(b bVar) {
        super(bVar);
        this.f27649e = bVar.f27651e;
        this.f27650f = bVar.f27652f;
    }

    @Override // p107gc.Q1
    public final byte[] a() {
        byte[] bArrA = super.a();
        AbstractC0635c.h(0, 16, bArrA);
        AbstractC0635c.h(this.f27649e, 20, bArrA);
        AbstractC0635c.h(this.f27650f, 24, bArrA);
        return bArrA;
    }
}
