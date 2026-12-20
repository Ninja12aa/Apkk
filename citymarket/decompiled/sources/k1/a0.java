package k1;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class a0 {

    /* renamed from: a, reason: collision with root package name */
    private boolean f29915a = false;

    /* renamed from: b, reason: collision with root package name */
    private final Set f29916b = new androidx.collection.b();

    /* renamed from: c, reason: collision with root package name */
    private final Map f29917c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private final Comparator f29918d = new a();

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(androidx.core.util.d dVar, androidx.core.util.d dVar2) {
            float floatValue = ((Float) dVar.f2998b).floatValue();
            float floatValue2 = ((Float) dVar2.f2998b).floatValue();
            if (floatValue2 > floatValue) {
                return 1;
            }
            return floatValue > floatValue2 ? -1 : 0;
        }
    }

    public void a(String str, float f10) {
        if (this.f29915a) {
            w1.j jVar = (w1.j) this.f29917c.get(str);
            if (jVar == null) {
                jVar = new w1.j();
                this.f29917c.put(str, jVar);
            }
            jVar.a(f10);
            if (str.equals("__container")) {
                Iterator it = this.f29916b.iterator();
                if (it.hasNext()) {
                    android.support.v4.media.session.b.a(it.next());
                    throw null;
                }
            }
        }
    }

    void b(boolean z10) {
        this.f29915a = z10;
    }
}
