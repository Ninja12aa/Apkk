package B;

import androidx.camera.core.ImageProcessingUtil;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0009e0 implements H {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f238H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0019j0 f239L;

    public /* synthetic */ C0009e0(InterfaceC0019j0 interfaceC0019j0, InterfaceC0019j0 interfaceC0019j02, int i6) {
        this.f238H = i6;
        this.f239L = interfaceC0019j02;
    }

    @Override // B.H
    public final void a(I i6) {
        int i7 = this.f238H;
        InterfaceC0019j0 interfaceC0019j0 = this.f239L;
        switch (i7) {
            case 0:
                int i8 = ImageProcessingUtil.f5776a;
                if (interfaceC0019j0 != null) {
                    interfaceC0019j0.close();
                    return;
                }
                return;
            default:
                int i9 = ImageProcessingUtil.f5776a;
                interfaceC0019j0.close();
                return;
        }
    }
}
