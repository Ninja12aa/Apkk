package O7;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class c implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5192a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5193b;

    /* renamed from: c, reason: collision with root package name */
    public final I7.l f5194c;

    public /* synthetic */ c(int i9, I7.l lVar, Object obj) {
        this.f5192a = i9;
        this.f5193b = obj;
        this.f5194c = lVar;
    }

    @Override // O7.e
    public final Iterator iterator() {
        switch (this.f5192a) {
            case 0:
                return new b(this);
            case 1:
                return new d(this);
            default:
                return new m(this);
        }
    }
}
