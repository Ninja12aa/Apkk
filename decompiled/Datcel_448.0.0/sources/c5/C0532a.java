package c5;

import Q4.i;
import Y4.C0334l;
import Y4.D;
import Y4.InterfaceC0323a;
import com.google.firebase.auth.FirebaseAuth;
import g5.G;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* renamed from: c5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0532a implements B5.a, W4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9831a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ScheduledThreadPoolExecutor f9832b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ G f9833c;

    public /* synthetic */ C0532a(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, G g2, int i9) {
        this.f9831a = i9;
        this.f9832b = scheduledThreadPoolExecutor;
        this.f9833c = g2;
    }

    @Override // B5.a
    public void a(B5.b bVar) {
        D d4;
        switch (this.f9831a) {
            case 0:
                W4.b bVar2 = (W4.b) bVar.get();
                U4.c cVar = (U4.c) bVar2;
                cVar.a(new C0532a(this.f9832b, this.f9833c, 1));
                return;
            default:
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f9832b;
                G g2 = this.f9833c;
                InterfaceC0323a interfaceC0323a = (InterfaceC0323a) bVar.get();
                C0536e c0536e = new C0536e(scheduledThreadPoolExecutor, g2);
                FirebaseAuth firebaseAuth = (FirebaseAuth) interfaceC0323a;
                firebaseAuth.getClass();
                firebaseAuth.f10924c.add(c0536e);
                synchronized (firebaseAuth) {
                    if (firebaseAuth.f10943x == null) {
                        i iVar = firebaseAuth.f10922a;
                        com.google.android.gms.common.internal.D.g(iVar);
                        firebaseAuth.f10943x = new D(iVar);
                    }
                    d4 = firebaseAuth.f10943x;
                }
                int size = firebaseAuth.f10924c.size();
                if (size > 0 && d4.f7897a == 0) {
                    d4.f7897a = size;
                    if (d4.f7897a > 0 && !d4.f7899c) {
                        d4.f7898b.a();
                    }
                } else if (size == 0 && d4.f7897a != 0) {
                    C0334l c0334l = d4.f7898b;
                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                }
                d4.f7897a = size;
                return;
        }
    }

    @Override // W4.a
    public void e(U4.a aVar) {
        this.f9832b.execute(new Z4.d(4, this.f9833c, aVar));
    }
}
