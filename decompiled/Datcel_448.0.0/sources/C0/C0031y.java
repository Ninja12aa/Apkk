package C0;

import v0.InterfaceC1346I;
import y0.InterfaceC1514i;

/* renamed from: C0.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0031y implements InterfaceC1514i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1038a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f1039b;

    public /* synthetic */ C0031y(int i9, boolean z8) {
        this.f1038a = i9;
        this.f1039b = z8;
    }

    @Override // y0.InterfaceC1514i
    public final void invoke(Object obj) {
        InterfaceC1346I interfaceC1346I = (InterfaceC1346I) obj;
        switch (this.f1038a) {
            case 0:
                interfaceC1346I.l(this.f1039b);
                break;
            case 1:
                interfaceC1346I.x(this.f1039b);
                break;
            default:
                interfaceC1346I.l(this.f1039b);
                break;
        }
    }
}
