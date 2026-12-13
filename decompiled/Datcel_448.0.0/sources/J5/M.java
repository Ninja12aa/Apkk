package J5;

import X4.AbstractC0301a;
import Y4.C0333k;
import Y4.C0335m;
import Y4.T;
import Y4.U;
import Y4.W;
import android.content.Intent;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import e7.C0692d;
import e7.C0700l;
import e7.C0701m;
import e7.C0704p;
import e7.C0707t;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ScheduledFuture;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public final /* synthetic */ class M implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3878a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3879b;

    public /* synthetic */ M(Object obj, int i9) {
        this.f3878a = i9;
        this.f3879b = obj;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        String str;
        int i9 = 0;
        String str2 = null;
        Object obj = this.f3879b;
        switch (this.f3878a) {
            case 0:
                N.b((Intent) obj);
                return;
            case 1:
                ((P) obj).f3885b.trySetResult(null);
                return;
            case 2:
                ((ScheduledFuture) obj).cancel(false);
                return;
            case 3:
                HashMap hashMap = C0692d.f11775v;
                C0704p c0704p = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p.c(t2.c.v((W) task.getResult()));
                    return;
                } else {
                    c0704p.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 4:
                HashMap hashMap2 = C0692d.f11775v;
                C0704p c0704p2 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p2.c(t2.c.v((W) task.getResult()));
                    return;
                } else {
                    c0704p2.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 5:
                HashMap hashMap3 = C0692d.f11775v;
                C0704p c0704p3 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p3.b();
                    return;
                } else {
                    c0704p3.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 6:
                HashMap hashMap4 = C0692d.f11775v;
                C0704p c0704p4 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p4.c((String) task.getResult());
                    return;
                } else {
                    c0704p4.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 7:
                HashMap hashMap5 = C0692d.f11775v;
                C0704p c0704p5 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p5.c(t2.c.v((W) task.getResult()));
                    return;
                } else {
                    c0704p5.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 8:
                HashMap hashMap6 = C0692d.f11775v;
                C0704p c0704p6 = (C0704p) obj;
                if (!task.isSuccessful()) {
                    c0704p6.a(AbstractC1198l.v(task.getException()));
                    return;
                }
                U u6 = (U) task.getResult();
                int i10 = u6.f7934a;
                if (i10 == 0) {
                    i9 = 2;
                } else if (i10 != 1) {
                    int i11 = 4;
                    if (i10 != 2) {
                        if (i10 != 4) {
                            i11 = 6;
                            if (i10 != 5) {
                                if (i10 == 6) {
                                    i9 = 7;
                                }
                            }
                        } else {
                            i9 = 5;
                        }
                    }
                    i9 = i11;
                } else {
                    i9 = 3;
                }
                AbstractC0301a abstractC0301a = u6.f7935b;
                if ((abstractC0301a != null && i10 == 1) || i10 == 0) {
                    str2 = abstractC0301a.a();
                    str = null;
                } else if (i10 == 2 || i10 == 5) {
                    Objects.requireNonNull(abstractC0301a);
                    T t5 = (T) abstractC0301a;
                    str2 = t5.f7533a;
                    str = t5.f7933b;
                } else {
                    str = null;
                }
                e7.C c3 = new e7.C();
                c3.f11679a = str2;
                c3.f11680b = str;
                e7.B b9 = new e7.B();
                if (i9 == 0) {
                    throw new IllegalStateException("Nonnull field \"operation\" is null.");
                }
                b9.f11677a = i9;
                b9.f11678b = c3;
                c0704p6.c(b9);
                return;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                HashMap hashMap7 = C0692d.f11775v;
                C0704p c0704p7 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p7.c(t2.c.v((W) task.getResult()));
                    return;
                } else {
                    c0704p7.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 10:
                HashMap hashMap8 = C0692d.f11775v;
                C0704p c0704p8 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p8.c(t2.c.v((W) task.getResult()));
                    return;
                } else {
                    c0704p8.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                HashMap hashMap9 = C0692d.f11775v;
                C0704p c0704p9 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p9.b();
                    return;
                } else {
                    c0704p9.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 12:
                HashMap hashMap10 = C0692d.f11775v;
                C0704p c0704p10 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p10.b();
                    return;
                } else {
                    c0704p10.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 13:
                HashMap hashMap11 = C0692d.f11775v;
                C0704p c0704p11 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p11.c(t2.c.v((W) task.getResult()));
                    return;
                } else {
                    c0704p11.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 14:
                HashMap hashMap12 = C0692d.f11775v;
                C0704p c0704p12 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p12.c(((C0335m) task.getResult()).f7998a);
                    return;
                } else {
                    c0704p12.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 15:
                HashMap hashMap13 = C0692d.f11775v;
                C0704p c0704p13 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p13.b();
                    return;
                } else {
                    c0704p13.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 16:
                HashMap hashMap14 = C0692d.f11775v;
                C0704p c0704p14 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p14.c(t2.c.v((W) task.getResult()));
                    return;
                } else {
                    c0704p14.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                C0704p c0704p15 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p15.c(t2.c.v((W) task.getResult()));
                    return;
                } else {
                    c0704p15.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 18:
                C0704p c0704p16 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p16.c(t2.c.v((W) task.getResult()));
                    return;
                } else {
                    c0704p16.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 19:
                C0704p c0704p17 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p17.c(t2.c.v((W) task.getResult()));
                    return;
                } else {
                    c0704p17.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                C0704p c0704p18 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p18.c(t2.c.v((W) task.getResult()));
                    return;
                }
                Exception exception = task.getException();
                if (exception.getMessage().contains("User was not linked to an account with the given provider.")) {
                    c0704p18.a(new C0707t("NO_SUCH_PROVIDER", "User was not linked to an account with the given provider.", null));
                    return;
                } else {
                    c0704p18.a(AbstractC1198l.v(exception));
                    return;
                }
            case 21:
                C0704p c0704p19 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p19.b();
                    return;
                } else {
                    c0704p19.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 22:
                C0704p c0704p20 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p20.c(t2.c.v((W) task.getResult()));
                    return;
                } else {
                    c0704p20.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 23:
                C0704p c0704p21 = (C0704p) obj;
                if (task.isSuccessful()) {
                    c0704p21.c(t2.c.v((W) task.getResult()));
                    return;
                } else {
                    c0704p21.a(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 24:
                e7.w wVar = (e7.w) obj;
                if (!task.isSuccessful()) {
                    wVar.b(AbstractC1198l.v(task.getException()));
                    return;
                }
                C0333k c0333k = (C0333k) task.getResult();
                String uuid = UUID.randomUUID().toString();
                C0700l.f11802b.put(uuid, c0333k);
                e7.J j9 = new e7.J();
                if (uuid == null) {
                    throw new IllegalStateException("Nonnull field \"id\" is null.");
                }
                j9.f11715a = uuid;
                wVar.f(j9);
                return;
            case 25:
                e7.w wVar2 = (e7.w) obj;
                if (task.isSuccessful()) {
                    wVar2.e();
                    return;
                } else {
                    wVar2.b(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 26:
                e7.w wVar3 = (e7.w) obj;
                if (task.isSuccessful()) {
                    wVar3.e();
                    return;
                } else {
                    wVar3.b(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 27:
                e7.w wVar4 = (e7.w) obj;
                if (task.isSuccessful()) {
                    wVar4.e();
                    return;
                } else {
                    wVar4.b(AbstractC1198l.v(task.getException()));
                    return;
                }
            case 28:
                e7.w wVar5 = (e7.w) obj;
                if (!task.isSuccessful()) {
                    wVar5.b(AbstractC1198l.v(task.getException()));
                    return;
                }
                Y4.E e9 = (Y4.E) task.getResult();
                C0701m.f11805a.put(e9.f7900a, e9);
                Long valueOf = Long.valueOf(e9.f7903d);
                Long valueOf2 = Long.valueOf(e9.f7902c);
                Long valueOf3 = Long.valueOf(e9.f7904e);
                e7.M m = new e7.M();
                m.f11721a = valueOf;
                m.f11722b = valueOf2;
                m.f11723c = valueOf3;
                m.f11724d = e9.f7901b;
                String str3 = e9.f7900a;
                if (str3 == null) {
                    throw new IllegalStateException("Nonnull field \"secretKey\" is null.");
                }
                m.f11725e = str3;
                wVar5.f(m);
                return;
            default:
                HashMap hashMap15 = f7.d.f12017c;
                e7.w wVar6 = (e7.w) obj;
                if (task.isSuccessful()) {
                    wVar6.e();
                    return;
                } else {
                    wVar6.b(task.getException());
                    return;
                }
        }
    }
}
