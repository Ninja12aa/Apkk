package J0;

import android.widget.EditText;
import androidx.appcompat.widget.SwitchCompat;
import java.lang.ref.WeakReference;
import n.AbstractC1609m;

/* loaded from: classes.dex */
public final class h extends H0.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2150a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f2151b;

    public h(SwitchCompat switchCompat) {
        this.f2151b = new WeakReference(switchCompat);
    }

    @Override // H0.g
    public void a() {
        switch (this.f2150a) {
            case 1:
                SwitchCompat switchCompat = (SwitchCompat) this.f2151b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                    break;
                }
                break;
        }
    }

    @Override // H0.g
    public final void b() {
        switch (this.f2150a) {
            case 0:
                i.a((EditText) this.f2151b.get(), 1);
                break;
            default:
                SwitchCompat switchCompat = (SwitchCompat) this.f2151b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                    break;
                }
                break;
        }
    }

    public h(AbstractC1609m abstractC1609m) {
        this.f2151b = new WeakReference(abstractC1609m);
    }
}
