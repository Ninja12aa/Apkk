package m0;

import kotlin.jvm.internal.k;
import l0.AbstractComponentCallbacksC0965x;

/* loaded from: classes.dex */
public abstract class f extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractComponentCallbacksC0965x f14239a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AbstractComponentCallbacksC0965x fragment, String str) {
        super(str);
        k.f(fragment, "fragment");
        this.f14239a = fragment;
    }
}
