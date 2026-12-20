package je;

import java.io.InputStream;
import java.io.Reader;

/* loaded from: classes3.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private String f29877a;

    /* renamed from: b, reason: collision with root package name */
    private String f29878b;

    /* renamed from: c, reason: collision with root package name */
    private InputStream f29879c;

    /* renamed from: d, reason: collision with root package name */
    private String f29880d;

    /* renamed from: e, reason: collision with root package name */
    private Reader f29881e;

    public h(InputStream inputStream) {
        f(inputStream);
    }

    public InputStream a() {
        return this.f29879c;
    }

    public Reader b() {
        return this.f29881e;
    }

    public String c() {
        return this.f29880d;
    }

    public String d() {
        return this.f29877a;
    }

    public String e() {
        return this.f29878b;
    }

    public void f(InputStream inputStream) {
        this.f29879c = inputStream;
    }

    public void g(Reader reader) {
        this.f29881e = reader;
    }

    public h(Reader reader) {
        g(reader);
    }
}
