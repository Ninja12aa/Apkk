package B;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0013g0 extends I {

    /* renamed from: Q, reason: collision with root package name */
    public final InterfaceC0017i0[] f247Q;

    /* renamed from: X, reason: collision with root package name */
    public final int f248X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f249Y;

    public C0013g0(InterfaceC0019j0 interfaceC0019j0, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i6, int i7) {
        super(interfaceC0019j0);
        this.f247Q = new InterfaceC0017i0[]{new C0011f0(i6, byteBuffer), new C0011f0(byteBuffer2, i6), new C0011f0(byteBuffer3, i6)};
        this.f248X = i6;
        this.f249Y = i7;
    }

    @Override // B.I, B.InterfaceC0019j0
    public final InterfaceC0017i0[] g() {
        return this.f247Q;
    }

    @Override // B.I, B.InterfaceC0019j0
    public final int getHeight() {
        return this.f249Y;
    }

    @Override // B.I, B.InterfaceC0019j0
    public final int getWidth() {
        return this.f248X;
    }
}
