package v;

import androidx.fragment.app.Fragment;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class o extends m {

    /* renamed from: e, reason: collision with root package name */
    private final Fragment f15301e;

    /* renamed from: f, reason: collision with root package name */
    private final int f15302f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Fragment fragment, Fragment fragment2, int i6) {
        super(fragment, "Attempting to nest fragment " + fragment + " within the view of parent fragment " + fragment2 + " via container with ID " + i6 + " without using parent's childFragmentManager");
        s5.h.f(fragment, "fragment");
        s5.h.f(fragment2, "expectedParentFragment");
        this.f15301e = fragment2;
        this.f15302f = i6;
    }
}
