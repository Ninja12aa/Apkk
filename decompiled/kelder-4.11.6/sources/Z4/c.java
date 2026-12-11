package Z4;

import R4.l;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class c implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5106a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5107b;

    /* renamed from: c, reason: collision with root package name */
    public final l f5108c;

    public /* synthetic */ c(Object obj, l lVar, int i5) {
        this.f5106a = i5;
        this.f5107b = obj;
        this.f5108c = lVar;
    }

    @Override // Z4.e
    public final Iterator iterator() {
        switch (this.f5106a) {
            case 0:
                return new b(this);
            case 1:
                return new d(this);
            default:
                return new k(this);
        }
    }
}
