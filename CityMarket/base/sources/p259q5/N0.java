package p259q5;

import W5.C1246k;
import java.util.Iterator;
import p080f0.a;
import p227o5.C3125b;
import p243p5.d;
import p243p5.i;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class N0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34978d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f34976b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1246k f34977c = new C1246k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f34979e = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f34975a = new a();

    public N0(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.f34975a.put(((i) it.next()).a(), null);
        }
        this.f34978d = this.f34975a.f27214c;
    }

    public final void a(C3183b c3183b, C3125b c3125b, String str) {
        a aVar = this.f34975a;
        aVar.put(c3183b, c3125b);
        a aVar2 = this.f34976b;
        aVar2.put(c3183b, str);
        this.f34978d--;
        if (!c3125b.v()) {
            this.f34979e = true;
        }
        if (this.f34978d == 0) {
            boolean z10 = this.f34979e;
            C1246k c1246k = this.f34977c;
            if (z10) {
                c1246k.a(new d(aVar));
            } else {
                c1246k.b(aVar2);
            }
        }
    }
}
