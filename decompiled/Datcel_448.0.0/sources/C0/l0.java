package C0;

import S0.AbstractC0251a;
import java.util.ArrayList;
import v0.AbstractC1352O;

/* loaded from: classes.dex */
public final class l0 implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final S0.F f942a;

    /* renamed from: d, reason: collision with root package name */
    public int f945d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f946e;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f944c = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final Object f943b = new Object();

    public l0(AbstractC0251a abstractC0251a, boolean z8) {
        this.f942a = new S0.F(abstractC0251a, z8);
    }

    @Override // C0.d0
    public final Object a() {
        return this.f943b;
    }

    @Override // C0.d0
    public final AbstractC1352O b() {
        return this.f942a.f5891B;
    }
}
