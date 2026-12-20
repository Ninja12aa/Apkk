package j3;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public class b implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f29511a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private String f29512b;

    /* renamed from: c, reason: collision with root package name */
    private a f29513c;

    /* renamed from: d, reason: collision with root package name */
    private String f29514d;

    private a b(List list) {
        if (this.f29511a.isEmpty()) {
            return null;
        }
        if (this.f29511a.size() == 1) {
            return (a) this.f29511a.get(0);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Locale locale = (Locale) it.next();
            String language = locale.getLanguage();
            String country = locale.getCountry();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = this.f29511a.iterator();
            while (it2.hasNext()) {
                a aVar = (a) it2.next();
                if (language.equalsIgnoreCase(aVar.g())) {
                    arrayList.add(aVar);
                }
            }
            if (v.d(country) && arrayList.size() > 1) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    a aVar2 = (a) it3.next();
                    if (country.equalsIgnoreCase(aVar2.b())) {
                        return aVar2;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return (a) arrayList.get(0);
            }
        }
        return e(this.f29512b);
    }

    private String h(String str, a aVar) {
        return (g0.f34473r.i(str) && aVar != null) ? aVar.j(str) : str;
    }

    public void a(a aVar) {
        this.f29511a.add(aVar);
        this.f29514d = null;
    }

    public a c() {
        List c10 = g0.f34463h.c();
        String join = TextUtils.join(",", c10);
        if (!join.equals(this.f29514d)) {
            this.f29513c = b(c10);
            this.f29514d = join;
        }
        return this.f29513c;
    }

    public String d(String str) {
        a c10;
        return (g0.f34473r.i(str) && (c10 = c()) != null) ? c10.e(str) : str;
    }

    public a e(String str) {
        Iterator it = this.f29511a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (str.equalsIgnoreCase(aVar.getName())) {
                return aVar;
            }
        }
        return null;
    }

    public a f(String str, String str2) {
        Iterator it = this.f29511a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.g().equalsIgnoreCase(str) && aVar.b().equalsIgnoreCase(str2)) {
                return aVar;
            }
        }
        return null;
    }

    public String g(String str) {
        return h(str, c());
    }

    public String i(String str, String str2) {
        return h(str, e(str2));
    }

    public void j(String str) {
        this.f29512b = str;
    }

    public int k() {
        return this.f29511a.size();
    }
}
