package v;

import androidx.fragment.app.Fragment;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class m extends RuntimeException {

    /* renamed from: b, reason: collision with root package name */
    private final Fragment f15287b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Fragment fragment, String str) {
        super(str);
        s5.h.f(fragment, "fragment");
        this.f15287b = fragment;
    }

    public final Fragment a() {
        return this.f15287b;
    }
}
