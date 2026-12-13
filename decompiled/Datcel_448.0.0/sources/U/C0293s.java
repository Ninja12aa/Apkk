package U;

import android.os.Build;
import androidx.core.widget.NestedScrollView;

/* renamed from: U.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0293s {

    /* renamed from: a, reason: collision with root package name */
    public final r f6714a;

    public C0293s(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f6714a = new C0292q(nestedScrollView);
        } else {
            this.f6714a = new i4.e(21);
        }
    }
}
