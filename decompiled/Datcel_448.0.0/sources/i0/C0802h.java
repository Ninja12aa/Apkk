package i0;

import android.widget.EditText;
import androidx.appcompat.widget.SwitchCompat;
import g0.AbstractC0734g;
import java.lang.ref.WeakReference;

/* renamed from: i0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0802h extends AbstractC0734g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12433a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f12434b;

    public C0802h(EditText editText) {
        this.f12434b = new WeakReference(editText);
    }

    @Override // g0.AbstractC0734g
    public void a() {
        switch (this.f12433a) {
            case 1:
                SwitchCompat switchCompat = (SwitchCompat) this.f12434b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                    break;
                }
                break;
        }
    }

    @Override // g0.AbstractC0734g
    public final void b() {
        switch (this.f12433a) {
            case 0:
                C0803i.a((EditText) this.f12434b.get(), 1);
                break;
            default:
                SwitchCompat switchCompat = (SwitchCompat) this.f12434b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                    break;
                }
                break;
        }
    }

    public C0802h(SwitchCompat switchCompat) {
        this.f12434b = new WeakReference(switchCompat);
    }
}
