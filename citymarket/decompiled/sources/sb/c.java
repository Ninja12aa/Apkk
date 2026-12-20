package sb;

import hc.j;
import java.io.CharConversionException;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class c extends CharConversionException {

    /* renamed from: a, reason: collision with root package name */
    private j f33990a;

    /* renamed from: b, reason: collision with root package name */
    private Locale f33991b;

    /* renamed from: c, reason: collision with root package name */
    private String f33992c;

    /* renamed from: d, reason: collision with root package name */
    private String f33993d;

    /* renamed from: e, reason: collision with root package name */
    private Object[] f33994e;

    /* renamed from: f, reason: collision with root package name */
    private String f33995f;

    public c(j jVar, Locale locale, String str, String str2, Object[] objArr) {
        this.f33990a = jVar;
        this.f33991b = locale;
        this.f33992c = str;
        this.f33993d = str2;
        this.f33994e = objArr;
    }

    public Object[] a() {
        return this.f33994e;
    }

    public String b() {
        return this.f33992c;
    }

    public String c() {
        return this.f33993d;
    }

    @Override // java.lang.Throwable
    public synchronized String getMessage() {
        try {
            if (this.f33995f == null) {
                this.f33995f = this.f33990a.a(this.f33991b, this.f33993d, this.f33994e);
                this.f33990a = null;
                this.f33991b = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f33995f;
    }
}
