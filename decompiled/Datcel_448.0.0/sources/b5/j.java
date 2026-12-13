package b5;

import c5.C0535d;
import g5.C0762e;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f9443a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Q4.i f9444b;

    /* renamed from: c, reason: collision with root package name */
    public final C0535d f9445c;

    /* renamed from: d, reason: collision with root package name */
    public final C0535d f9446d;

    public j(Q4.i iVar, Z4.n nVar, Z4.n nVar2) {
        this.f9444b = iVar;
        this.f9445c = new C0535d(nVar, 1);
        this.f9446d = new C0535d(nVar2, 0);
    }

    public final synchronized i a(g5.o oVar) {
        i iVar;
        try {
            iVar = (i) this.f9443a.get(oVar);
            if (iVar == null) {
                C0762e c0762e = new C0762e();
                c0762e.f12185h = 2;
                c0762e.f12187j = 10485760L;
                c0762e.l = false;
                Q4.i iVar2 = this.f9444b;
                iVar2.b();
                if (!"[DEFAULT]".equals(iVar2.f5449b)) {
                    Q4.i iVar3 = this.f9444b;
                    iVar3.b();
                    String str = iVar3.f5449b;
                    synchronized (c0762e) {
                        c0762e.a();
                        if (str == null || str.isEmpty()) {
                            throw new IllegalArgumentException("Session identifier is not allowed to be empty or null!");
                        }
                        c0762e.f12183f = str;
                    }
                }
                Q4.i iVar4 = this.f9444b;
                synchronized (c0762e) {
                    c0762e.f12188k = iVar4;
                }
                c0762e.f12180c = this.f9445c;
                c0762e.f12181d = this.f9446d;
                i iVar5 = new i(c0762e, oVar);
                this.f9443a.put(oVar, iVar5);
                iVar = iVar5;
            }
        } catch (Throwable th) {
            throw th;
        }
        return iVar;
    }
}
