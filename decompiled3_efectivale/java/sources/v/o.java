package v;

import androidx.fragment.app.Fragment;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class o extends m {

    /* renamed from: e, reason: collision with root package name */
    private final Fragment f15289e;

    /* renamed from: f, reason: collision with root package name */
    private final int f15290f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Fragment fragment, Fragment fragment2, int i6) {
        super(fragment, "Attempting to nest fragment " + fragment + " within the view of parent fragment " + fragment2 + " via container with ID " + i6 + " without using parent's childFragmentManager");
        s5.h.f(fragment, "fragment");
        s5.h.f(fragment2, "expectedParentFragment");
        this.f15289e = fragment2;
        this.f15290f = i6;
    }
}
