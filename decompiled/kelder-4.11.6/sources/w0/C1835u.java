package w0;

import android.os.Build;
import androidx.core.widget.NestedScrollView;

/* renamed from: w0.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1835u {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1834t f12370a;

    public C1835u(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f12370a = new C1833s(nestedScrollView);
        } else {
            this.f12370a = new g3.B(14);
        }
    }
}
