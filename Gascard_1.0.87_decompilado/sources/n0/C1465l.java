package n0;

import android.os.Build;
import androidx.core.widget.NestedScrollView;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1465l {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1464k f12088a;

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, n0.k] */
    public C1465l(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f12088a = new C1463j(nestedScrollView);
        } else {
            this.f12088a = new Object();
        }
    }
}
