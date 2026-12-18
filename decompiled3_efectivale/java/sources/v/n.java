package v;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class n extends m {

    /* renamed from: e, reason: collision with root package name */
    private final ViewGroup f15288e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Fragment fragment, ViewGroup viewGroup) {
        super(fragment, "Attempting to add fragment " + fragment + " to container " + viewGroup + " which is not a FragmentContainerView");
        s5.h.f(fragment, "fragment");
        s5.h.f(viewGroup, "container");
        this.f15288e = viewGroup;
    }
}
