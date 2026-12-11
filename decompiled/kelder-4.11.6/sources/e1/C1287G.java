package e1;

import android.view.ViewGroup;
import android.view.WindowId;

/* renamed from: e1.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1287G {

    /* renamed from: a, reason: collision with root package name */
    public final WindowId f8545a;

    public C1287G(ViewGroup viewGroup) {
        this.f8545a = viewGroup.getWindowId();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1287G) && ((C1287G) obj).f8545a.equals(this.f8545a);
    }

    public final int hashCode() {
        return this.f8545a.hashCode();
    }
}
