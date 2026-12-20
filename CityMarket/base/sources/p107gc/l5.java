package p107gc;

import I8.AbstractC0635c;

/* JADX INFO: loaded from: classes3.dex */
public final class l5 extends Q1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f28331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28332g;

    public static class b extends Q1.a<b> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f28333e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f28334f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f28335g;

        public b() {
            super(1);
            this.f28333e = 0;
            this.f28334f = 0;
            this.f28335g = 0;
        }

        public final Q1 a() {
            return new l5(this);
        }
    }

    private l5(b bVar) {
        super(bVar);
        this.f28330e = bVar.f28333e;
        this.f28331f = bVar.f28334f;
        this.f28332g = bVar.f28335g;
    }

    @Override // p107gc.Q1
    public final byte[] a() {
        byte[] bArrA = super.a();
        AbstractC0635c.h(this.f28330e, 16, bArrA);
        AbstractC0635c.h(this.f28331f, 20, bArrA);
        AbstractC0635c.h(this.f28332g, 24, bArrA);
        return bArrA;
    }
}
