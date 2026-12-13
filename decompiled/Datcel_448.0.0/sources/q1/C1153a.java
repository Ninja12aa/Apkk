package q1;

import y0.C1521p;

/* renamed from: q1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1153a extends AbstractC1154b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15425a;

    /* renamed from: b, reason: collision with root package name */
    public final long f15426b;

    /* renamed from: c, reason: collision with root package name */
    public final long f15427c;

    public C1153a(int i9, long j9, long j10) {
        this.f15425a = i9;
        switch (i9) {
            case 1:
                this.f15426b = j9;
                this.f15427c = j10;
                break;
            default:
                this.f15426b = j10;
                this.f15427c = j9;
                break;
        }
    }

    public static long d(long j9, C1521p c1521p) {
        long x8 = c1521p.x();
        if ((128 & x8) != 0) {
            return 8589934591L & ((((x8 & 1) << 32) | c1521p.z()) + j9);
        }
        return -9223372036854775807L;
    }

    @Override // q1.AbstractC1154b
    public final String toString() {
        switch (this.f15425a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.f15426b);
                sb.append(", identifier= ");
                return U4.e.j(sb, this.f15427c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.f15426b);
                sb2.append(", playbackPositionUs= ");
                return U4.e.j(sb2, this.f15427c, " }");
        }
    }
}
