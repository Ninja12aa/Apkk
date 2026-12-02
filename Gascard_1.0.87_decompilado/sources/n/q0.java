package n;

import android.widget.EditText;
import androidx.appcompat.widget.SwitchCompat;
import java.lang.ref.WeakReference;
import w0.AbstractC1861g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q0 extends AbstractC1861g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11997a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f11998b;

    public q0(SwitchCompat switchCompat) {
        this.f11998b = new WeakReference(switchCompat);
    }

    @Override // w0.AbstractC1861g
    public void a() {
        switch (this.f11997a) {
            case 0:
                SwitchCompat switchCompat = (SwitchCompat) this.f11998b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // w0.AbstractC1861g
    public final void b() {
        switch (this.f11997a) {
            case 0:
                SwitchCompat switchCompat = (SwitchCompat) this.f11998b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                    return;
                }
                return;
            default:
                y0.h.a((EditText) this.f11998b.get(), 1);
                return;
        }
    }

    public q0(AbstractC1433n abstractC1433n) {
        this.f11998b = new WeakReference(abstractC1433n);
    }
}
