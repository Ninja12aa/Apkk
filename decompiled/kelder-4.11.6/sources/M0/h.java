package M0;

import androidx.fragment.app.H;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class h extends RuntimeException {

    /* renamed from: S, reason: collision with root package name */
    public final H f2466S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(H fragment, String str) {
        super(str);
        l.f(fragment, "fragment");
        this.f2466S = fragment;
    }
}
