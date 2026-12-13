package J0;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.apache.tika.utils.StringUtils;
import v0.C1348K;
import v0.C1372o;

/* loaded from: classes.dex */
public final class o extends p {

    /* renamed from: n, reason: collision with root package name */
    public static final o f3382n;

    /* renamed from: d, reason: collision with root package name */
    public final List f3383d;

    /* renamed from: e, reason: collision with root package name */
    public final List f3384e;

    /* renamed from: f, reason: collision with root package name */
    public final List f3385f;

    /* renamed from: g, reason: collision with root package name */
    public final List f3386g;

    /* renamed from: h, reason: collision with root package name */
    public final List f3387h;

    /* renamed from: i, reason: collision with root package name */
    public final List f3388i;

    /* renamed from: j, reason: collision with root package name */
    public final C1372o f3389j;

    /* renamed from: k, reason: collision with root package name */
    public final List f3390k;
    public final Map l;
    public final List m;

    static {
        List list = Collections.EMPTY_LIST;
        f3382n = new o(StringUtils.EMPTY, list, list, list, list, list, list, null, list, false, Collections.EMPTY_MAP, list);
    }

    public o(String str, List list, List list2, List list3, List list4, List list5, List list6, C1372o c1372o, List list7, boolean z8, Map map, List list8) {
        super(str, list, z8);
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < list2.size(); i9++) {
            Uri uri = ((n) list2.get(i9)).f3376a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        b(list3, arrayList);
        b(list4, arrayList);
        b(list5, arrayList);
        b(list6, arrayList);
        this.f3383d = Collections.unmodifiableList(arrayList);
        this.f3384e = Collections.unmodifiableList(list2);
        this.f3385f = Collections.unmodifiableList(list3);
        this.f3386g = Collections.unmodifiableList(list4);
        this.f3387h = Collections.unmodifiableList(list5);
        this.f3388i = Collections.unmodifiableList(list6);
        this.f3389j = c1372o;
        this.f3390k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.l = Collections.unmodifiableMap(map);
        this.m = Collections.unmodifiableList(list8);
    }

    public static void b(List list, ArrayList arrayList) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            Uri uri = ((m) list.get(i9)).f3373a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
    }

    public static ArrayList c(List list, int i9, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            Object obj = list.get(i10);
            int i11 = 0;
            while (true) {
                if (i11 < list2.size()) {
                    C1348K c1348k = (C1348K) list2.get(i11);
                    if (c1348k.f16778b == i9 && c1348k.f16779c == i10) {
                        arrayList.add(obj);
                        break;
                    }
                    i11++;
                }
            }
        }
        return arrayList;
    }

    @Override // N0.a
    public final Object a(List list) {
        ArrayList c3 = c(this.f3384e, 0, list);
        List list2 = Collections.EMPTY_LIST;
        return new o(this.f3391a, this.f3392b, c3, list2, c(this.f3386g, 1, list), c(this.f3387h, 2, list), list2, this.f3389j, this.f3390k, this.f3393c, this.l, this.m);
    }
}
