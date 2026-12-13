package P7;

import java.util.regex.Matcher;
import org.apache.tika.utils.StringUtils;
import y7.AbstractC1547c;

/* loaded from: classes.dex */
public final class e extends AbstractC1547c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A0.l f5364a;

    public e(A0.l lVar) {
        this.f5364a = lVar;
    }

    @Override // y7.AbstractC1547c, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof String) {
            return super.contains((String) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        String group = ((Matcher) this.f5364a.f50b).group(i9);
        return group == null ? StringUtils.EMPTY : group;
    }

    @Override // y7.AbstractC1547c, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof String) {
            return super.indexOf((String) obj);
        }
        return -1;
    }

    @Override // y7.AbstractC1547c, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof String) {
            return super.lastIndexOf((String) obj);
        }
        return -1;
    }

    @Override // y7.AbstractC1547c
    public final int v() {
        return ((Matcher) this.f5364a.f50b).groupCount() + 1;
    }
}
