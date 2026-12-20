package HTTPClient;

import java.util.Enumeration;
import java.util.Hashtable;

/* loaded from: classes.dex */
class f extends Hashtable {
    public Object a(String str) {
        return super.get(new h(str));
    }

    public Object b(String str, Object obj) {
        return super.put(new h(str), obj);
    }

    public Object c(String str) {
        return super.remove(new h(str));
    }

    @Override // java.util.Hashtable, java.util.Dictionary
    public Enumeration keys() {
        return new g(super.keys());
    }
}
