package U4;

import R2.C;
import com.google.android.gms.common.api.internal.C0548g;
import com.google.android.gms.common.api.internal.InterfaceC0543b;

/* loaded from: classes.dex */
public final class g implements InterfaceC0543b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6806a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6807b;

    public g(C0548g c0548g) {
        this.f6807b = c0548g;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0543b
    public final void a(boolean z8) {
        switch (this.f6806a) {
            case 0:
                h hVar = (h) this.f6807b;
                hVar.getClass();
                if (!z8) {
                    hVar.getClass();
                    break;
                }
                break;
            default:
                Boolean valueOf = Boolean.valueOf(z8);
                C0548g c0548g = (C0548g) this.f6807b;
                c0548g.f10056A.sendMessage(c0548g.f10056A.obtainMessage(1, valueOf));
                break;
        }
    }

    public g(h hVar, C c3, i4.e eVar) {
        this.f6807b = hVar;
    }
}
