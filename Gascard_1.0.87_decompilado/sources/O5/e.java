package O5;

import java.util.regex.Matcher;
import q2.C1567k;
import t5.AbstractC1724c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e extends AbstractC1724c {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ C1567k f3317H;

    public e(C1567k c1567k) {
        this.f3317H = c1567k;
    }

    @Override // t5.AbstractC1724c, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return super.contains((String) obj);
    }

    @Override // t5.AbstractC1724c
    public final int d() {
        return ((Matcher) this.f3317H.f12438L).groupCount() + 1;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        String group = ((Matcher) this.f3317H.f12438L).group(i6);
        if (group == null) {
            return "";
        }
        return group;
    }

    @Override // t5.AbstractC1724c, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof String)) {
            return -1;
        }
        return super.indexOf((String) obj);
    }

    @Override // t5.AbstractC1724c, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof String)) {
            return -1;
        }
        return super.lastIndexOf((String) obj);
    }
}
