package p107gc;

import I8.AbstractC0635c;

/* JADX INFO: renamed from: gc.e3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2728e3 extends Q1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f28219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28220g;

    /* JADX INFO: renamed from: gc.e3$b */
    public static class b extends Q1.a<b> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f28221e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f28222f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f28223g;

        public b() {
            super(0);
            this.f28221e = 0;
            this.f28222f = 0;
            this.f28223g = 0;
        }

        public final Q1 a() {
            return new C2728e3(this);
        }
    }

    private C2728e3(b bVar) {
        super(bVar);
        this.f28218e = bVar.f28221e;
        this.f28219f = bVar.f28222f;
        this.f28220g = bVar.f28223g;
    }

    @Override // p107gc.Q1
    public final byte[] a() {
        byte[] bArrA = super.a();
        AbstractC0635c.h(this.f28218e, 16, bArrA);
        AbstractC0635c.h(this.f28219f, 20, bArrA);
        AbstractC0635c.h(this.f28220g, 24, bArrA);
        return bArrA;
    }
}
