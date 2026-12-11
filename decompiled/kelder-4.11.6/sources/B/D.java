package B;

import D.InterfaceC0119z0;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class D implements H1.C {

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f69a;

    public D(List list) {
        this.f69a = new ArrayList(list);
    }

    public static String e(D d4) {
        ArrayList arrayList = new ArrayList();
        Iterator it = d4.f69a.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC0119z0) it.next()).getClass().getSimpleName());
        }
        StringBuilder sb = new StringBuilder();
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            while (true) {
                sb.append((CharSequence) it2.next());
                if (!it2.hasNext()) {
                    break;
                }
                sb.append((CharSequence) " | ");
            }
        }
        return sb.toString();
    }

    @Override // H1.C
    public void a(String str, String value) {
        kotlin.jvm.internal.l.f(value, "value");
        this.f69a.add(String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{str, URLEncoder.encode(value, "UTF-8")}, 2)));
    }

    public boolean b(Class cls) {
        Iterator it = this.f69a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(((InterfaceC0119z0) it.next()).getClass())) {
                return true;
            }
        }
        return false;
    }

    public InterfaceC0119z0 c(Class cls) {
        Iterator it = this.f69a.iterator();
        while (it.hasNext()) {
            InterfaceC0119z0 interfaceC0119z0 = (InterfaceC0119z0) it.next();
            if (interfaceC0119z0.getClass() == cls) {
                return interfaceC0119z0;
            }
        }
        return null;
    }

    public ArrayList d(Class cls) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f69a.iterator();
        while (it.hasNext()) {
            InterfaceC0119z0 interfaceC0119z0 = (InterfaceC0119z0) it.next();
            if (cls.isAssignableFrom(interfaceC0119z0.getClass())) {
                arrayList.add(interfaceC0119z0);
            }
        }
        return arrayList;
    }
}
