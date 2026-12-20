package L4;

import java.io.Serializable;

/* JADX INFO: compiled from: DefaultPrettyPrinter.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements com.fasterxml.jackson.core.b, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final J4.a f4544d = new J4.a(" ");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f4545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L4.a f4546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.fasterxml.jackson.core.c f4547c;

    /* JADX INFO: compiled from: DefaultPrettyPrinter.java */
    public static class a extends C0057b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4548a = new a();
    }

    /* JADX INFO: renamed from: L4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultPrettyPrinter.java */
    public static class C0057b implements Serializable {
        static {
            new C0057b();
        }
    }

    public b() {
        this(f4544d);
    }

    public b(b bVar) {
        this(bVar, bVar.f4547c);
    }

    public b(b bVar, com.fasterxml.jackson.core.c cVar) {
        this.f4545a = a.f4548a;
        this.f4546b = L4.a.f4542c;
        this.f4545a = bVar.f4545a;
        this.f4546b = bVar.f4546b;
        this.f4547c = cVar;
    }

    public b(com.fasterxml.jackson.core.c cVar) {
        this.f4545a = a.f4548a;
        this.f4546b = L4.a.f4542c;
        this.f4547c = cVar;
        char c10 = com.fasterxml.jackson.core.b.f17023W2.f4549a;
    }

    public b(String str) {
        this(str == null ? null : new J4.a(str));
    }
}
