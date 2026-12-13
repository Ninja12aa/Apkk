package Z0;

import A0.l;
import B0.g;
import C0.AbstractC0013f;
import C0.J;
import C0.u0;
import java.nio.ByteBuffer;
import org.apache.tika.pipes.PipesConfigBase;
import v0.C1372o;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class a extends AbstractC0013f {

    /* renamed from: F, reason: collision with root package name */
    public final g f8101F;

    /* renamed from: G, reason: collision with root package name */
    public final C1521p f8102G;

    /* renamed from: H, reason: collision with root package name */
    public J f8103H;

    /* renamed from: I, reason: collision with root package name */
    public long f8104I;

    public a() {
        super(6);
        this.f8101F = new g(1);
        this.f8102G = new C1521p();
    }

    @Override // C0.AbstractC0013f
    public final void I() {
        J j9 = this.f8103H;
        if (j9 != null) {
            j9.j();
        }
    }

    @Override // C0.AbstractC0013f
    public final void K(long j9, boolean z8) {
        this.f8104I = Long.MIN_VALUE;
        J j10 = this.f8103H;
        if (j10 != null) {
            j10.j();
        }
    }

    @Override // C0.t0
    public final void c(long j9, long j10) {
        float[] fArr;
        while (!i() && this.f8104I < PipesConfigBase.DEFAULT_MAX_FOR_EMIT_BATCH + j9) {
            g gVar = this.f8101F;
            gVar.A();
            l lVar = this.f855c;
            lVar.I();
            if (Q(lVar, gVar, 0) != -4 || gVar.p(4)) {
                return;
            }
            long j11 = gVar.f255t;
            this.f8104I = j11;
            boolean z8 = j11 < this.f864y;
            if (this.f8103H != null && !z8) {
                gVar.D();
                ByteBuffer byteBuffer = gVar.f253e;
                String str = AbstractC1527v.f17731a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    C1521p c1521p = this.f8102G;
                    c1521p.H(array, limit);
                    c1521p.J(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i9 = 0; i9 < 3; i9++) {
                        fArr2[i9] = Float.intBitsToFloat(c1521p.m());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.f8103H.h();
                }
            }
        }
    }

    @Override // C0.u0
    public final int e(C1372o c1372o) {
        return "application/x-camera-motion".equals(c1372o.f16970n) ? u0.A(4, 0, 0, 0) : u0.A(0, 0, 0, 0);
    }

    @Override // C0.t0
    public final boolean f() {
        return true;
    }

    @Override // C0.t0, C0.u0
    public final String getName() {
        return "CameraMotionRenderer";
    }

    @Override // C0.AbstractC0013f, C0.p0
    public final void q(int i9, Object obj) {
        if (i9 == 8) {
            this.f8103H = (J) obj;
        }
    }
}
