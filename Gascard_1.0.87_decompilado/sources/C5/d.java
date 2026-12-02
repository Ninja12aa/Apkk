package C5;

import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements N5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f731a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f732b;

    public /* synthetic */ d(int i6, Object obj) {
        this.f731a = i6;
        this.f732b = obj;
    }

    @Override // N5.e
    public final Iterator iterator() {
        switch (this.f731a) {
            case 0:
                return new c(this);
            case 1:
                return new N5.d(this);
            default:
                return (Iterator) this.f732b;
        }
    }
}
