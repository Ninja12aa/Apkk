package c1;

import M1.C0137i;
import M1.InterfaceC0135g;
import android.content.Intent;
import g5.InterfaceC1020n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements InterfaceC1020n {

    /* renamed from: H, reason: collision with root package name */
    public final C0137i f6415H;

    /* renamed from: L, reason: collision with root package name */
    public io.flutter.plugin.common.a f6416L;

    public d(C0137i c0137i) {
        this.f6415H = c0137i;
    }

    @Override // g5.InterfaceC1020n
    public final boolean onActivityResult(int i6, int i7, Intent intent) {
        InterfaceC0135g interfaceC0135g;
        InterfaceC0135g interfaceC0135g2 = (InterfaceC0135g) this.f6415H.f2076a.get(Integer.valueOf(i6));
        if (interfaceC0135g2 != null) {
            interfaceC0135g2.a(intent, i7);
            return true;
        }
        synchronized (C0137i.f2074b) {
            interfaceC0135g = (InterfaceC0135g) C0137i.f2075c.get(Integer.valueOf(i6));
        }
        if (interfaceC0135g != null) {
            interfaceC0135g.a(intent, i7);
            return true;
        }
        return false;
    }
}
