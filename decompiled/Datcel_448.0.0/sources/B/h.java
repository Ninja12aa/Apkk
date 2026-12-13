package B;

import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class h implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public k f210a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f211b;

    public h(i iVar) {
        this.f211b = iVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f210a.f218b - ((k) obj).f218b;
    }

    public final String toString() {
        String str = "[ ";
        if (this.f210a != null) {
            for (int i9 = 0; i9 < 9; i9++) {
                StringBuilder b9 = j.b(str);
                b9.append(this.f210a.f224h[i9]);
                b9.append(StringUtils.SPACE);
                str = b9.toString();
            }
        }
        StringBuilder c3 = j.c(str, "] ");
        c3.append(this.f210a);
        return c3.toString();
    }
}
