package B;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0011f0 implements InterfaceC0017i0 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f242H = 0;

    /* renamed from: L, reason: collision with root package name */
    public final ByteBuffer f243L;

    /* renamed from: M, reason: collision with root package name */
    public final int f244M;

    public C0011f0(int i6, ByteBuffer byteBuffer) {
        this.f244M = i6;
        this.f243L = byteBuffer;
    }

    @Override // B.InterfaceC0017i0
    public final int q() {
        switch (this.f242H) {
            case 0:
                return this.f244M;
            default:
                return this.f244M;
        }
    }

    @Override // B.InterfaceC0017i0
    public final int t() {
        switch (this.f242H) {
            case 0:
                return 1;
            default:
                return 2;
        }
    }

    @Override // B.InterfaceC0017i0
    public final ByteBuffer z() {
        switch (this.f242H) {
            case 0:
                return this.f243L;
            default:
                return this.f243L;
        }
    }

    public C0011f0(ByteBuffer byteBuffer, int i6) {
        this.f243L = byteBuffer;
        this.f244M = i6;
    }
}
