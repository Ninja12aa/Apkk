package J5;

import X4.AbstractC0315o;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import e7.C0704p;
import i7.C0822e;
import j7.C0879a;
import java.util.HashMap;
import r2.AbstractC1192f;
import r2.AbstractC1198l;

/* renamed from: J5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0129g implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3913a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3914b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3915c;

    public /* synthetic */ C0129g(int i9, Object obj, Object obj2) {
        this.f3913a = i9;
        this.f3914b = obj;
        this.f3915c = obj2;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        g7.e b9;
        String message;
        Object obj = this.f3915c;
        Object obj2 = this.f3914b;
        switch (this.f3913a) {
            case 0:
                ((AbstractServiceC0130h) obj2).a((Intent) obj);
                break;
            case 1:
                C0704p c0704p = (C0704p) obj2;
                if (!task.isSuccessful()) {
                    c0704p.a(AbstractC1198l.v(task.getException()));
                    break;
                } else {
                    c0704p.c(t2.c.w((AbstractC0315o) obj));
                    break;
                }
            case 2:
                HashMap hashMap = g7.d.f12297e;
                Y6.i iVar = (Y6.i) obj2;
                if (!task.isSuccessful()) {
                    Exception exception = task.getException();
                    if (exception instanceof g7.e) {
                        b9 = (g7.e) exception;
                    } else if (exception instanceof b5.d) {
                        int i9 = g7.e.f12302d;
                        b9 = g7.e.a(b5.c.a((b5.d) exception));
                    } else {
                        Log.e("firebase_database", "An unknown error occurred handling native method call " + ((Z6.o) obj).f8214a, exception);
                        if (exception == null) {
                            b9 = g7.e.b(null);
                        } else {
                            int i10 = g7.e.f12302d;
                            b9 = g7.e.b(exception.getMessage());
                        }
                    }
                    iVar.a(b9.f12305c, b9.f12303a, b9.f12304b);
                    break;
                } else {
                    iVar.c(task.getResult());
                    break;
                }
            case 3:
                ((h7.b) obj2).getClass();
                Y6.i iVar2 = (Y6.i) obj;
                if (!task.isSuccessful()) {
                    Exception exception2 = task.getException();
                    message = exception2 != null ? exception2.getMessage() : null;
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("code", "unknown");
                    if (exception2 != null) {
                        hashMap2.put("message", exception2.getMessage());
                    } else {
                        hashMap2.put("message", "An unknown error has occurred.");
                    }
                    iVar2.a(hashMap2, "firebase_app_installations", message);
                    break;
                } else {
                    iVar2.c(task.getResult());
                    break;
                }
            case 4:
                ((C0822e) obj2).getClass();
                Y6.i iVar3 = (Y6.i) obj;
                if (!task.isSuccessful()) {
                    Exception exception3 = task.getException();
                    message = exception3 != null ? exception3.getMessage() : null;
                    HashMap hashMap3 = new HashMap();
                    hashMap3.put("code", "unknown");
                    if (exception3 != null) {
                        hashMap3.put("message", exception3.getMessage());
                    } else {
                        hashMap3.put("message", "An unknown error has occurred.");
                    }
                    iVar3.a(hashMap3, "firebase_messaging", message);
                    break;
                } else {
                    iVar3.c(task.getResult());
                    break;
                }
            case 5:
                HashMap hashMap4 = C0879a.f13419c;
                ((C0879a) obj2).getClass();
                e7.w wVar = (e7.w) obj;
                if (!task.isSuccessful()) {
                    wVar.a(AbstractC1192f.m(task.getException()));
                    break;
                } else {
                    HashMap f9 = C0879a.f((com.google.firebase.storage.k) task.getResult());
                    j7.g gVar = new j7.g();
                    gVar.f13438a = f9;
                    wVar.f(gVar);
                    break;
                }
            case 6:
                HashMap hashMap5 = C0879a.f13419c;
                ((C0879a) obj2).getClass();
                e7.w wVar2 = (e7.w) obj;
                if (!task.isSuccessful()) {
                    wVar2.a(AbstractC1192f.m(task.getException()));
                    break;
                } else {
                    wVar2.f(C0879a.b((com.google.firebase.storage.h) task.getResult()));
                    break;
                }
            case 7:
                HashMap hashMap6 = C0879a.f13419c;
                ((C0879a) obj2).getClass();
                e7.w wVar3 = (e7.w) obj;
                if (!task.isSuccessful()) {
                    wVar3.a(AbstractC1192f.m(task.getException()));
                    break;
                } else {
                    HashMap f10 = C0879a.f((com.google.firebase.storage.k) task.getResult());
                    j7.g gVar2 = new j7.g();
                    gVar2.f13438a = f10;
                    wVar3.f(gVar2);
                    break;
                }
            default:
                HashMap hashMap7 = C0879a.f13419c;
                ((C0879a) obj2).getClass();
                e7.w wVar4 = (e7.w) obj;
                if (!task.isSuccessful()) {
                    wVar4.a(AbstractC1192f.m(task.getException()));
                    break;
                } else {
                    wVar4.f(C0879a.b((com.google.firebase.storage.h) task.getResult()));
                    break;
                }
        }
    }
}
