package w0;

import com.bumptech.glide.load.ResourceDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final List f15366a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final Map f15367b = new HashMap();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Class f15368a;

        /* renamed from: b, reason: collision with root package name */
        final Class f15369b;

        /* renamed from: c, reason: collision with root package name */
        final ResourceDecoder f15370c;

        public a(Class cls, Class cls2, ResourceDecoder resourceDecoder) {
            this.f15368a = cls;
            this.f15369b = cls2;
            this.f15370c = resourceDecoder;
        }

        public boolean a(Class cls, Class cls2) {
            if (this.f15368a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f15369b)) {
                return true;
            }
            return false;
        }
    }

    private synchronized List c(String str) {
        List list;
        try {
            if (!this.f15366a.contains(str)) {
                this.f15366a.add(str);
            }
            list = (List) this.f15367b.get(str);
            if (list == null) {
                list = new ArrayList();
                this.f15367b.put(str, list);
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
        Iterator it = this.f15366a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f15367b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f15370c);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized List d(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f15366a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f15367b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f15369b)) {
                        arrayList.add(aVar.f15369b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void e(List list) {
        try {
            ArrayList arrayList = new ArrayList(this.f15366a);
            this.f15366a.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f15366a.add((String) it.next());
            }
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                String str = (String) obj;
                if (!list.contains(str)) {
                    this.f15366a.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
