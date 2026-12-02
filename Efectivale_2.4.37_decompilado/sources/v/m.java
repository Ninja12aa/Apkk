package v;

import androidx.fragment.app.Fragment;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class m extends RuntimeException {

    /* renamed from: b, reason: collision with root package name */
    private final Fragment f15299b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Fragment fragment, String str) {
        super(str);
        s5.h.f(fragment, "fragment");
        this.f15299b = fragment;
    }

    public final Fragment a() {
        return this.f15299b;
    }
}
