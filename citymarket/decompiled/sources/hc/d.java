package hc;

import com.google.common.net.HttpHeaders;
import java.io.PrintWriter;

/* loaded from: classes3.dex */
public class d implements kc.j {

    /* renamed from: a, reason: collision with root package name */
    protected PrintWriter f28757a;

    public d() {
        this(new PrintWriter(System.err));
    }

    private void a(String str, kc.l lVar) {
        this.f28757a.print("[");
        this.f28757a.print(str);
        this.f28757a.print("] ");
        String c10 = lVar.c();
        if (c10 != null) {
            int lastIndexOf = c10.lastIndexOf(47);
            if (lastIndexOf != -1) {
                c10 = c10.substring(lastIndexOf + 1);
            }
            this.f28757a.print(c10);
        }
        this.f28757a.print(':');
        this.f28757a.print(lVar.d());
        this.f28757a.print(':');
        this.f28757a.print(lVar.b());
        this.f28757a.print(": ");
        this.f28757a.print(lVar.getMessage());
        this.f28757a.println();
        this.f28757a.flush();
    }

    @Override // kc.j
    public void b(String str, String str2, kc.l lVar) {
        a("Error", lVar);
    }

    @Override // kc.j
    public void f(String str, String str2, kc.l lVar) {
        a(HttpHeaders.WARNING, lVar);
    }

    @Override // kc.j
    public void h(String str, String str2, kc.l lVar) {
        a("Fatal Error", lVar);
        throw lVar;
    }

    public d(PrintWriter printWriter) {
        this.f28757a = printWriter;
    }
}
