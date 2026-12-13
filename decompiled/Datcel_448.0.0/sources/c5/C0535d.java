package c5;

import C0.C0030x;
import X4.C0316p;
import Y4.InterfaceC0323a;
import Z4.n;
import b5.m;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import e5.InterfaceC0682a;
import g5.G;
import g5.RunnableC0761d;
import j5.C0864b;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: c5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0535d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9838a;

    /* renamed from: b, reason: collision with root package name */
    public final n f9839b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReference f9840c;

    public C0535d(n nVar, int i9) {
        this.f9838a = i9;
        switch (i9) {
            case 1:
                this.f9839b = nVar;
                this.f9840c = new AtomicReference();
                nVar.a(new C0030x(this, 25));
                break;
            default:
                this.f9839b = nVar;
                this.f9840c = new AtomicReference();
                nVar.a(new C0030x(this, 24));
                break;
        }
    }

    public final void a(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, G g2) {
        switch (this.f9838a) {
            case 0:
                this.f9839b.a(new C0532a(scheduledThreadPoolExecutor, g2, 0));
                break;
            default:
                this.f9839b.a(new C0532a(scheduledThreadPoolExecutor, g2, 2));
                break;
        }
    }

    public final void b(boolean z8, final m mVar) {
        switch (this.f9838a) {
            case 0:
                W4.b bVar = (W4.b) this.f9840c.get();
                if (bVar == null) {
                    mVar.X(null);
                    break;
                } else {
                    final int i9 = 0;
                    ((U4.c) bVar).b(z8).addOnSuccessListener(new OnSuccessListener() { // from class: c5.b
                        @Override // com.google.android.gms.tasks.OnSuccessListener
                        public final void onSuccess(Object obj) {
                            switch (i9) {
                                case 0:
                                    mVar.X(((U4.a) obj).f6787a);
                                    break;
                                default:
                                    mVar.X(((C0316p) obj).f7563a);
                                    break;
                            }
                        }
                    }).addOnFailureListener(new OnFailureListener() { // from class: c5.c
                        @Override // com.google.android.gms.tasks.OnFailureListener
                        public final void onFailure(Exception exc) {
                            switch (i9) {
                                case 0:
                                    String message = exc.getMessage();
                                    m mVar2 = mVar;
                                    ((C0864b) mVar2.f9451b).execute(new RunnableC0761d((InterfaceC0682a) mVar2.f9452c, message, 1));
                                    break;
                                default:
                                    boolean z9 = exc instanceof Q4.c;
                                    m mVar3 = mVar;
                                    if (!z9 && !(exc instanceof H5.a)) {
                                        ((C0864b) mVar3.f9451b).execute(new RunnableC0761d((InterfaceC0682a) mVar3.f9452c, exc.getMessage(), 1));
                                        break;
                                    } else {
                                        mVar3.X(null);
                                        break;
                                    }
                            }
                        }
                    });
                    break;
                }
            default:
                InterfaceC0323a interfaceC0323a = (InterfaceC0323a) this.f9840c.get();
                if (interfaceC0323a == null) {
                    mVar.X(null);
                    break;
                } else {
                    FirebaseAuth firebaseAuth = (FirebaseAuth) interfaceC0323a;
                    final int i10 = 1;
                    firebaseAuth.i(firebaseAuth.f10927f, z8).addOnSuccessListener(new OnSuccessListener() { // from class: c5.b
                        @Override // com.google.android.gms.tasks.OnSuccessListener
                        public final void onSuccess(Object obj) {
                            switch (i10) {
                                case 0:
                                    mVar.X(((U4.a) obj).f6787a);
                                    break;
                                default:
                                    mVar.X(((C0316p) obj).f7563a);
                                    break;
                            }
                        }
                    }).addOnFailureListener(new OnFailureListener() { // from class: c5.c
                        @Override // com.google.android.gms.tasks.OnFailureListener
                        public final void onFailure(Exception exc) {
                            switch (i10) {
                                case 0:
                                    String message = exc.getMessage();
                                    m mVar2 = mVar;
                                    ((C0864b) mVar2.f9451b).execute(new RunnableC0761d((InterfaceC0682a) mVar2.f9452c, message, 1));
                                    break;
                                default:
                                    boolean z9 = exc instanceof Q4.c;
                                    m mVar3 = mVar;
                                    if (!z9 && !(exc instanceof H5.a)) {
                                        ((C0864b) mVar3.f9451b).execute(new RunnableC0761d((InterfaceC0682a) mVar3.f9452c, exc.getMessage(), 1));
                                        break;
                                    } else {
                                        mVar3.X(null);
                                        break;
                                    }
                            }
                        }
                    });
                    break;
                }
        }
    }
}
