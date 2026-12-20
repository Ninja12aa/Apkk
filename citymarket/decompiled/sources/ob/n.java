package ob;

import java.util.Hashtable;
import java.util.Locale;

/* loaded from: classes3.dex */
public class n implements kc.a {

    /* renamed from: h, reason: collision with root package name */
    private static final String[] f32330h = {"http://apache.org/xml/features/continue-after-fatal-error"};

    /* renamed from: i, reason: collision with root package name */
    private static final Boolean[] f32331i = {null};

    /* renamed from: j, reason: collision with root package name */
    private static final String[] f32332j = {"http://apache.org/xml/properties/internal/error-handler"};

    /* renamed from: k, reason: collision with root package name */
    private static final Object[] f32333k = {null};

    /* renamed from: a, reason: collision with root package name */
    protected Locale f32334a;

    /* renamed from: c, reason: collision with root package name */
    protected kc.j f32336c;

    /* renamed from: d, reason: collision with root package name */
    protected ic.h f32337d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f32338e;

    /* renamed from: f, reason: collision with root package name */
    protected kc.j f32339f;

    /* renamed from: g, reason: collision with root package name */
    private je.g f32340g = null;

    /* renamed from: b, reason: collision with root package name */
    protected Hashtable f32335b = new Hashtable();

    @Override // kc.a
    public Object F(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = f32332j;
            if (i10 >= strArr.length) {
                return null;
            }
            if (strArr[i10].equals(str)) {
                return f32333k[i10];
            }
            i10++;
        }
    }

    @Override // kc.a
    public String[] M() {
        return (String[]) f32332j.clone();
    }

    @Override // kc.a
    public String[] N() {
        return (String[]) f32330h.clone();
    }

    public kc.j a() {
        return this.f32336c;
    }

    @Override // kc.a
    public void b(String str, Object obj) {
        if (str.startsWith("http://apache.org/xml/properties/") && str.length() - 33 == 22 && str.endsWith("internal/error-handler")) {
            this.f32336c = (kc.j) obj;
        }
    }

    public boolean c(String str) {
        if (str.startsWith("http://apache.org/xml/features/") && str.length() - 31 == 26 && str.endsWith("continue-after-fatal-error")) {
            return this.f32338e;
        }
        return false;
    }

    public Locale d() {
        return this.f32334a;
    }

    public hc.j e(String str) {
        return (hc.j) this.f32335b.get(str);
    }

    @Override // kc.a
    public void f(String str, boolean z10) {
        if (str.startsWith("http://apache.org/xml/features/") && str.length() - 31 == 26 && str.endsWith("continue-after-fatal-error")) {
            this.f32338e = z10;
        }
    }

    public void g(String str, hc.j jVar) {
        this.f32335b.put(str, jVar);
    }

    public String h(ic.h hVar, String str, String str2, Object[] objArr, short s10) {
        return i(hVar, str, str2, objArr, s10, null);
    }

    public String i(ic.h hVar, String str, String str2, Object[] objArr, short s10, Exception exc) {
        String stringBuffer;
        hc.j e10 = e(str);
        if (e10 != null) {
            stringBuffer = e10.a(this.f32334a, str2, objArr);
        } else {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(str);
            stringBuffer2.append('#');
            stringBuffer2.append(str2);
            int length = objArr != null ? objArr.length : 0;
            if (length > 0) {
                stringBuffer2.append('?');
                for (int i10 = 0; i10 < length; i10++) {
                    stringBuffer2.append(objArr[i10]);
                    if (i10 < length - 1) {
                        stringBuffer2.append('&');
                    }
                }
            }
            stringBuffer = stringBuffer2.toString();
        }
        kc.l lVar = exc != null ? new kc.l(hVar, stringBuffer, exc) : new kc.l(hVar, stringBuffer);
        kc.j jVar = this.f32336c;
        if (jVar == null) {
            if (this.f32339f == null) {
                this.f32339f = new hc.d();
            }
            jVar = this.f32339f;
        }
        if (s10 == 0) {
            jVar.f(str, str2, lVar);
        } else if (s10 == 1) {
            jVar.b(str, str2, lVar);
        } else if (s10 == 2) {
            jVar.h(str, str2, lVar);
            if (!this.f32338e) {
                throw lVar;
            }
        }
        return stringBuffer;
    }

    public String j(String str, String str2, Object[] objArr, short s10) {
        return h(this.f32337d, str, str2, objArr, s10);
    }

    public String k(String str, String str2, Object[] objArr, short s10, Exception exc) {
        return i(this.f32337d, str, str2, objArr, s10, exc);
    }

    public void l(ic.h hVar) {
        this.f32337d = hVar;
    }

    public void m(Locale locale) {
        this.f32334a = locale;
    }

    @Override // kc.a
    public Boolean n(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = f32330h;
            if (i10 >= strArr.length) {
                return null;
            }
            if (strArr[i10].equals(str)) {
                return f32331i[i10];
            }
            i10++;
        }
    }

    @Override // kc.a
    public void r(kc.b bVar) {
        try {
            this.f32338e = bVar.e("http://apache.org/xml/features/continue-after-fatal-error");
        } catch (ic.k unused) {
            this.f32338e = false;
        }
        this.f32336c = (kc.j) bVar.a("http://apache.org/xml/properties/internal/error-handler");
    }
}
