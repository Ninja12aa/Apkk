package c1;

import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class d implements InterfaceC0518a {

    /* renamed from: a, reason: collision with root package name */
    public final int f9726a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9727b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9728c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9729d;

    /* renamed from: e, reason: collision with root package name */
    public final int f9730e;

    /* renamed from: f, reason: collision with root package name */
    public final int f9731f;

    public d(int i9, int i10, int i11, int i12, int i13, int i14) {
        this.f9726a = i9;
        this.f9727b = i10;
        this.f9728c = i11;
        this.f9729d = i12;
        this.f9730e = i13;
        this.f9731f = i14;
    }

    public final int a() {
        int i9 = this.f9726a;
        if (i9 == 1935960438) {
            return 2;
        }
        if (i9 == 1935963489) {
            return 1;
        }
        if (i9 == 1937012852) {
            return 3;
        }
        AbstractC1506a.A("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(i9));
        return -1;
    }

    @Override // c1.InterfaceC0518a
    public final int getType() {
        return 1752331379;
    }
}
