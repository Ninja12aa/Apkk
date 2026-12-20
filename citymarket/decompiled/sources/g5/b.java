package g5;

import android.content.Intent;
import com.genexus.android.core.activities.GenexusActivity;
import e3.c0;
import e3.f;
import e3.g;
import e3.h0;
import e5.i;
import e5.k;
import u3.g0;
import x3.n;

/* loaded from: classes.dex */
public class b implements k {

    /* renamed from: a, reason: collision with root package name */
    static final e5.c f28155a = new e5.c("Left", "Target[1]", "Slide[1]");

    /* renamed from: b, reason: collision with root package name */
    static final e5.c f28156b = new e5.c("Center", "Content", "Detail", "Target[2]", "Slide[2]");

    /* renamed from: c, reason: collision with root package name */
    static final e5.c f28157c = new e5.c("Right", "Target[3]", "Slide[3]");

    public enum a {
        Left,
        Content,
        Right
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x006b, code lost:
    
        if (e5.c.f27324c.b(e5.b.b(r7)) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        r0.d(r1, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0099, code lost:
    
        if (r7 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x009f, code lost:
    
        if (r7.getExtras() == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a7, code lost:
    
        if (r7.getBooleanExtra("com.artech.ui.navigation.slide.isHub", false) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a9, code lost:
    
        r0.f28150a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0096, code lost:
    
        if (e5.c.f27324c.b(e5.b.b(r7)) != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static g5.a c(Intent intent, z2.b bVar) {
        a aVar;
        a aVar2;
        g5.a aVar3 = new g5.a();
        if (bVar.f36699b == g0.f34456a.get().m()) {
            aVar3.f28150a = true;
            if (g0.f34456a.get().H()) {
                aVar3.f28153d = true;
                aVar2 = a.Right;
            } else {
                aVar3.f28152c = true;
                aVar2 = a.Left;
            }
            aVar3.d(aVar2, bVar);
            aVar3.f28154e = d(bVar.f36699b);
        } else if (g0.f34456a.get().H()) {
            aVar = a.Right;
            aVar3.d(aVar, new z2.b(g0.f34456a.get().m()));
            aVar3.d(a.Content, bVar);
            aVar3.f28153d = false;
        } else {
            aVar = a.Left;
            aVar3.d(aVar, new z2.b(g0.f34456a.get().m()));
            aVar3.d(a.Content, bVar);
            aVar3.f28152c = false;
        }
        return aVar3;
    }

    private static e3.a d(h0 h0Var) {
        e3.a f10 = h0Var.f("Slide.Start");
        if (f10 != null) {
            return f10;
        }
        if (!(h0Var instanceof g)) {
            if (h0Var instanceof c0) {
                return h0Var.f("GxStart");
            }
            return null;
        }
        g gVar = (g) h0Var;
        if (gVar.A().size() != 0) {
            return ((f) gVar.A().get(0)).O0();
        }
        return null;
    }

    @Override // e5.k
    public i a(GenexusActivity genexusActivity, h0 h0Var) {
        return new c(genexusActivity);
    }

    @Override // e5.k
    public boolean b(GenexusActivity genexusActivity, h0 h0Var) {
        return n.f() == 3;
    }
}
