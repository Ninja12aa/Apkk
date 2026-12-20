package h2;

import java.io.InputStream;

/* loaded from: classes.dex */
class e0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    String f28461a;

    /* renamed from: b, reason: collision with root package name */
    Class f28462b;

    /* renamed from: c, reason: collision with root package name */
    InputStream f28463c;

    public e0(String str, Class cls) {
        this.f28461a = str;
        this.f28462b = cls;
    }

    public InputStream a() {
        return this.f28463c;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            InputStream resourceAsStream = this.f28462b.getResourceAsStream(this.f28461a.toLowerCase());
            this.f28463c = resourceAsStream;
            if (resourceAsStream == null) {
                this.f28463c = this.f28462b.getClassLoader().getResourceAsStream(this.f28461a.toLowerCase());
            }
        } catch (SecurityException e10) {
            System.err.println("security " + e10.getMessage());
            throw e10;
        }
    }
}
