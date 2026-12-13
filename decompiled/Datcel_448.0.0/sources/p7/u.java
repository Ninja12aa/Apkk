package p7;

import f0.C0714d;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class u extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public Set f15077a;

    /* renamed from: b, reason: collision with root package name */
    public Map f15078b;

    /* renamed from: c, reason: collision with root package name */
    public Iterator f15079c;

    /* renamed from: d, reason: collision with root package name */
    public C0714d f15080d;

    /* renamed from: e, reason: collision with root package name */
    public int f15081e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f15082f;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C1071I f15083t;

    /* renamed from: u, reason: collision with root package name */
    public int f15084u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(C1071I c1071i, B7.c cVar) {
        super(cVar);
        this.f15083t = c1071i;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        this.f15082f = obj;
        this.f15084u |= Integer.MIN_VALUE;
        return C1071I.q(this.f15083t, null, this);
    }
}
