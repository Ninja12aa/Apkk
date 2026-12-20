package x3;

import java.io.Serializable;

/* loaded from: classes.dex */
public class r implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final r f36065d = g();

    /* renamed from: e, reason: collision with root package name */
    public static final r f36066e = a();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f36067a;

    /* renamed from: b, reason: collision with root package name */
    private final String f36068b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f36069c;

    private r(boolean z10, String str, Object obj) {
        this.f36067a = z10;
        this.f36068b = str;
        this.f36069c = obj;
    }

    public static r a() {
        return b("");
    }

    public static r b(String str) {
        return c(str, null);
    }

    public static r c(String str, Object obj) {
        if (str == null) {
            str = "";
        }
        return new r(false, str, obj);
    }

    public static r g() {
        return h(null);
    }

    public static r h(Object obj) {
        return new r(true, "", obj);
    }

    public Object d() {
        return this.f36069c;
    }

    public String e() {
        return this.f36068b;
    }

    public boolean f() {
        return this.f36067a;
    }
}
