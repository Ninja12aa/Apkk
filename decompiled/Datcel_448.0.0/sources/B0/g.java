package B0;

import java.nio.ByteBuffer;
import u7.AbstractC1330t;
import v0.AbstractC1382y;
import v0.C1372o;

/* loaded from: classes.dex */
public class g extends a {

    /* renamed from: c, reason: collision with root package name */
    public C1372o f251c;

    /* renamed from: d, reason: collision with root package name */
    public final c f252d = new c();

    /* renamed from: e, reason: collision with root package name */
    public ByteBuffer f253e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f254f;

    /* renamed from: t, reason: collision with root package name */
    public long f255t;

    /* renamed from: u, reason: collision with root package name */
    public ByteBuffer f256u;

    /* renamed from: v, reason: collision with root package name */
    public final int f257v;

    static {
        AbstractC1382y.a("media3.decoder");
    }

    public g(int i9) {
        this.f257v = i9;
    }

    public void A() {
        this.f240b = 0;
        ByteBuffer byteBuffer = this.f253e;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f256u;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f254f = false;
    }

    public final ByteBuffer B(int i9) {
        int i10 = this.f257v;
        if (i10 == 1) {
            return ByteBuffer.allocate(i9);
        }
        if (i10 == 2) {
            return ByteBuffer.allocateDirect(i9);
        }
        ByteBuffer byteBuffer = this.f253e;
        throw new f(AbstractC1330t.b("Buffer too small (", byteBuffer == null ? 0 : byteBuffer.capacity(), " < ", i9, ")"));
    }

    public final void C(int i9) {
        ByteBuffer byteBuffer = this.f253e;
        if (byteBuffer == null) {
            this.f253e = B(i9);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        int i10 = i9 + position;
        if (capacity >= i10) {
            this.f253e = byteBuffer;
            return;
        }
        ByteBuffer B8 = B(i10);
        B8.order(byteBuffer.order());
        if (position > 0) {
            byteBuffer.flip();
            B8.put(byteBuffer);
        }
        this.f253e = B8;
    }

    public final void D() {
        ByteBuffer byteBuffer = this.f253e;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f256u;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
