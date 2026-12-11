package B;

import androidx.camera.core.ImageProcessingUtil;

/* renamed from: B.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0019h0 implements H {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f218S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0021i0 f219T;

    public /* synthetic */ C0019h0(InterfaceC0021i0 interfaceC0021i0, InterfaceC0021i0 interfaceC0021i02, int i5) {
        this.f218S = i5;
        this.f219T = interfaceC0021i02;
    }

    @Override // B.H
    public final void a(I i5) {
        InterfaceC0021i0 interfaceC0021i0 = this.f219T;
        switch (this.f218S) {
            case 0:
                int i6 = ImageProcessingUtil.f5541a;
                if (interfaceC0021i0 != null) {
                    interfaceC0021i0.close();
                    break;
                }
                break;
            default:
                int i7 = ImageProcessingUtil.f5541a;
                interfaceC0021i0.close();
                break;
        }
    }
}
