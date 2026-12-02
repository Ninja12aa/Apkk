package v;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n extends m {

    /* renamed from: e, reason: collision with root package name */
    private final ViewGroup f15300e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Fragment fragment, ViewGroup viewGroup) {
        super(fragment, "Attempting to add fragment " + fragment + " to container " + viewGroup + " which is not a FragmentContainerView");
        s5.h.f(fragment, "fragment");
        s5.h.f(viewGroup, "container");
        this.f15300e = viewGroup;
    }
}
