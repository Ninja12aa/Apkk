package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.ThreadContextElement;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final CoroutineContext f13446a;

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f13447b;

    /* renamed from: c, reason: collision with root package name */
    private final ThreadContextElement[] f13448c;

    /* renamed from: d, reason: collision with root package name */
    private int f13449d;

    public t(CoroutineContext coroutineContext, int i6) {
        this.f13446a = coroutineContext;
        this.f13447b = new Object[i6];
        this.f13448c = new ThreadContextElement[i6];
    }

    public final void a(ThreadContextElement threadContextElement, Object obj) {
        Object[] objArr = this.f13447b;
        int i6 = this.f13449d;
        objArr[i6] = obj;
        ThreadContextElement[] threadContextElementArr = this.f13448c;
        this.f13449d = i6 + 1;
        threadContextElementArr[i6] = threadContextElement;
    }

    public final void b(CoroutineContext coroutineContext) {
        int length = this.f13448c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i6 = length - 1;
            ThreadContextElement threadContextElement = this.f13448c[length];
            s5.h.c(threadContextElement);
            threadContextElement.T(coroutineContext, this.f13447b[length]);
            if (i6 >= 0) {
                length = i6;
            } else {
                return;
            }
        }
    }
}
