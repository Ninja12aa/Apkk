package v;

import androidx.fragment.app.Fragment;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class j extends l {

    /* renamed from: e, reason: collision with root package name */
    private final Fragment f15284e;

    /* renamed from: f, reason: collision with root package name */
    private final int f15285f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Fragment fragment, Fragment fragment2, int i6) {
        super(fragment, "Attempting to set target fragment " + fragment2 + " with request code " + i6 + " for fragment " + fragment);
        s5.h.f(fragment, "fragment");
        s5.h.f(fragment2, "targetFragment");
        this.f15284e = fragment2;
        this.f15285f = i6;
    }
}
