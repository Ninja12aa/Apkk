package w0;

import com.bumptech.glide.load.ResourceDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final List f15352a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final Map f15353b = new HashMap();

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Class f15354a;

        /* renamed from: b, reason: collision with root package name */
        final Class f15355b;

        /* renamed from: c, reason: collision with root package name */
        final ResourceDecoder f15356c;

        public a(Class cls, Class cls2, ResourceDecoder resourceDecoder) {
            this.f15354a = cls;
            this.f15355b = cls2;
            this.f15356c = resourceDecoder;
        }

        public boolean a(Class cls, Class cls2) {
            if (this.f15354a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f15355b)) {
                return true;
            }
            return false;
        }
    }

    private synchronized List c(String str) {
        List list;
        try {
            if (!this.f15352a.contains(str)) {
                this.f15352a.add(str);
            }
            list = (List) this.f15353b.get(str);
            if (list == null) {
                list = new ArrayList();
                this.f15353b.put(str, list);
            }
        } catch (Throwable th) {
            throw th;
        }
        return list;
    }

    public synchronized void a(String str, ResourceDecoder resourceDecoder, Class cls, Class cls2) {
        c(str).add(new a(cls, cls2, resourceDecoder));
    }

    public synchronized List b(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f15352a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f15353b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f15356c);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized List d(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f15352a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f15353b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f15355b)) {
                        arrayList.add(aVar.f15355b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void e(List list) {
        try {
            ArrayList arrayList = new ArrayList(this.f15352a);
            this.f15352a.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f15352a.add((String) it.next());
            }
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                String str = (String) obj;
                if (!list.contains(str)) {
                    this.f15352a.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
