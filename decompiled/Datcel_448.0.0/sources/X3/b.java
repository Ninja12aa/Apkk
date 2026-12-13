package X3;

import android.graphics.Typeface;
import c4.C0528i;
import c4.InterfaceC0527h;
import com.google.android.material.chip.Chip;

/* loaded from: classes.dex */
public final class b extends E2.e {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7413c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7414d;

    public /* synthetic */ b(Object obj, int i9) {
        this.f7413c = i9;
        this.f7414d = obj;
    }

    @Override // E2.e
    public final void A(Typeface typeface, boolean z8) {
        switch (this.f7413c) {
            case 0:
                Chip chip = (Chip) this.f7414d;
                f fVar = chip.f10352e;
                chip.setText(fVar.f7439P0 ? fVar.f7442R : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z8) {
                    C0528i c0528i = (C0528i) this.f7414d;
                    c0528i.f9825d = true;
                    InterfaceC0527h interfaceC0527h = (InterfaceC0527h) c0528i.f9826e.get();
                    if (interfaceC0527h != null) {
                        f fVar2 = (f) interfaceC0527h;
                        fVar2.u();
                        fVar2.invalidateSelf();
                        break;
                    }
                }
                break;
        }
    }

    @Override // E2.e
    public final void z(int i9) {
        switch (this.f7413c) {
            case 0:
                break;
            default:
                C0528i c0528i = (C0528i) this.f7414d;
                c0528i.f9825d = true;
                InterfaceC0527h interfaceC0527h = (InterfaceC0527h) c0528i.f9826e.get();
                if (interfaceC0527h != null) {
                    f fVar = (f) interfaceC0527h;
                    fVar.u();
                    fVar.invalidateSelf();
                    break;
                }
                break;
        }
    }

    private final void Q(int i9) {
    }
}
