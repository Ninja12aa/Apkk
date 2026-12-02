package p;

import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: p.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1529a extends C1534f {

    /* renamed from: X, reason: collision with root package name */
    public final HashMap f12323X = new HashMap();

    @Override // p.C1534f
    public final C1531c d(Object obj) {
        return (C1531c) this.f12323X.get(obj);
    }

    @Override // p.C1534f
    public final Object e(Object obj) {
        Object e5 = super.e(obj);
        this.f12323X.remove(obj);
        return e5;
    }
}
