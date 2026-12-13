package C0;

import android.media.MediaFormat;
import v0.C1372o;

/* loaded from: classes.dex */
public final class J implements Y0.t, p0 {

    /* renamed from: a, reason: collision with root package name */
    public Y0.t f637a;

    /* renamed from: b, reason: collision with root package name */
    public J f638b;

    @Override // Y0.t
    public final void e(long j9, long j10, C1372o c1372o, MediaFormat mediaFormat) {
        Y0.t tVar = this.f637a;
        if (tVar != null) {
            tVar.e(j9, j10, c1372o, mediaFormat);
        }
    }

    public final void h() {
        J j9 = this.f638b;
        if (j9 != null) {
            j9.h();
        }
    }

    public final void j() {
        J j9 = this.f638b;
        if (j9 != null) {
            j9.j();
        }
    }

    @Override // C0.p0
    public final void q(int i9, Object obj) {
        if (i9 == 7) {
            this.f637a = (Y0.t) obj;
        } else if (i9 == 8) {
            this.f638b = (J) obj;
        } else if (i9 == 10000 && obj != null) {
            throw new ClassCastException();
        }
    }
}
