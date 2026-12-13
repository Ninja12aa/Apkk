package D6;

import I.RunnableC0054c;
import J5.B;
import R2.C;
import U.U;
import U.Y;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.google.android.gms.common.api.internal.AbstractC0552k;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import e5.s;
import g5.C0764g;
import g5.C0771n;
import j5.C0870h;
import j5.C0875m;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import l0.C0938V;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import t3.C1268a;
import y6.EnumC1541a;
import y6.EnumC1543c;

/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1575a;

    /* renamed from: b, reason: collision with root package name */
    public Object f1576b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1577c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1578d;

    public /* synthetic */ m() {
        this.f1575a = 1;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0151 A[Catch: Exception -> 0x0064, FileNotFoundException -> 0x0068, TryCatch #2 {FileNotFoundException -> 0x0068, blocks: (B:5:0x0019, B:7:0x003b, B:11:0x004c, B:12:0x0056, B:22:0x00aa, B:25:0x00af, B:27:0x00c3, B:28:0x00db, B:30:0x00e3, B:32:0x00fd, B:34:0x0115, B:36:0x0120, B:38:0x0131, B:41:0x0147, B:43:0x0143, B:44:0x014c, B:46:0x0151, B:48:0x0163, B:50:0x016d, B:52:0x005a, B:55:0x006b, B:58:0x0075, B:61:0x007e, B:64:0x0088, B:67:0x0092), top: B:4:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x005a A[Catch: Exception -> 0x0064, FileNotFoundException -> 0x0068, TryCatch #2 {FileNotFoundException -> 0x0068, blocks: (B:5:0x0019, B:7:0x003b, B:11:0x004c, B:12:0x0056, B:22:0x00aa, B:25:0x00af, B:27:0x00c3, B:28:0x00db, B:30:0x00e3, B:32:0x00fd, B:34:0x0115, B:36:0x0120, B:38:0x0131, B:41:0x0147, B:43:0x0143, B:44:0x014c, B:46:0x0151, B:48:0x0163, B:50:0x016d, B:52:0x005a, B:55:0x006b, B:58:0x0075, B:61:0x007e, B:64:0x0088, B:67:0x0092), top: B:4:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x006b A[Catch: Exception -> 0x0064, FileNotFoundException -> 0x0068, TryCatch #2 {FileNotFoundException -> 0x0068, blocks: (B:5:0x0019, B:7:0x003b, B:11:0x004c, B:12:0x0056, B:22:0x00aa, B:25:0x00af, B:27:0x00c3, B:28:0x00db, B:30:0x00e3, B:32:0x00fd, B:34:0x0115, B:36:0x0120, B:38:0x0131, B:41:0x0147, B:43:0x0143, B:44:0x014c, B:46:0x0151, B:48:0x0163, B:50:0x016d, B:52:0x005a, B:55:0x006b, B:58:0x0075, B:61:0x007e, B:64:0x0088, B:67:0x0092), top: B:4:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0075 A[Catch: Exception -> 0x0064, FileNotFoundException -> 0x0068, TryCatch #2 {FileNotFoundException -> 0x0068, blocks: (B:5:0x0019, B:7:0x003b, B:11:0x004c, B:12:0x0056, B:22:0x00aa, B:25:0x00af, B:27:0x00c3, B:28:0x00db, B:30:0x00e3, B:32:0x00fd, B:34:0x0115, B:36:0x0120, B:38:0x0131, B:41:0x0147, B:43:0x0143, B:44:0x014c, B:46:0x0151, B:48:0x0163, B:50:0x016d, B:52:0x005a, B:55:0x006b, B:58:0x0075, B:61:0x007e, B:64:0x0088, B:67:0x0092), top: B:4:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x007e A[Catch: Exception -> 0x0064, FileNotFoundException -> 0x0068, TryCatch #2 {FileNotFoundException -> 0x0068, blocks: (B:5:0x0019, B:7:0x003b, B:11:0x004c, B:12:0x0056, B:22:0x00aa, B:25:0x00af, B:27:0x00c3, B:28:0x00db, B:30:0x00e3, B:32:0x00fd, B:34:0x0115, B:36:0x0120, B:38:0x0131, B:41:0x0147, B:43:0x0143, B:44:0x014c, B:46:0x0151, B:48:0x0163, B:50:0x016d, B:52:0x005a, B:55:0x006b, B:58:0x0075, B:61:0x007e, B:64:0x0088, B:67:0x0092), top: B:4:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0088 A[Catch: Exception -> 0x0064, FileNotFoundException -> 0x0068, TryCatch #2 {FileNotFoundException -> 0x0068, blocks: (B:5:0x0019, B:7:0x003b, B:11:0x004c, B:12:0x0056, B:22:0x00aa, B:25:0x00af, B:27:0x00c3, B:28:0x00db, B:30:0x00e3, B:32:0x00fd, B:34:0x0115, B:36:0x0120, B:38:0x0131, B:41:0x0147, B:43:0x0143, B:44:0x014c, B:46:0x0151, B:48:0x0163, B:50:0x016d, B:52:0x005a, B:55:0x006b, B:58:0x0075, B:61:0x007e, B:64:0x0088, B:67:0x0092), top: B:4:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0092 A[Catch: Exception -> 0x0064, FileNotFoundException -> 0x0068, TryCatch #2 {FileNotFoundException -> 0x0068, blocks: (B:5:0x0019, B:7:0x003b, B:11:0x004c, B:12:0x0056, B:22:0x00aa, B:25:0x00af, B:27:0x00c3, B:28:0x00db, B:30:0x00e3, B:32:0x00fd, B:34:0x0115, B:36:0x0120, B:38:0x0131, B:41:0x0147, B:43:0x0143, B:44:0x014c, B:46:0x0151, B:48:0x0163, B:50:0x016d, B:52:0x005a, B:55:0x006b, B:58:0x0075, B:61:0x007e, B:64:0x0088, B:67:0x0092), top: B:4:0x0019 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object obj;
        int i9;
        Task f9;
        char c3;
        String str;
        switch (this.f1575a) {
            case 0:
                synchronized (o.f1587f) {
                    o.a((o) this.f1578d, (e) this.f1576b);
                }
                ((Y6.i) this.f1577c).c(null);
                return;
            case 1:
                try {
                    obj = ((R.e) this.f1576b).call();
                } catch (Exception unused) {
                    obj = null;
                }
                ((Handler) this.f1578d).post(new RunnableC0054c(5, (R.f) this.f1577c, obj));
                return;
            case 2:
                U.h((View) this.f1576b, (C) this.f1577c);
                ((ValueAnimator) this.f1578d).start();
                return;
            case 3:
                b5.m mVar = (b5.m) this.f1578d;
                C0771n c0771n = (C0771n) mVar.f9451b;
                C0764g c0764g = (C0764g) mVar.f9452c;
                C0875m c0875m = (C0875m) ((C0870h) this.f1577c).f13396b;
                s sVar = c0771n.f12229c;
                ArrayList i10 = c0764g.i();
                o5.s sVar2 = (o5.s) this.f1576b;
                Object s5 = sVar2.s(true);
                B b9 = new B(c0771n, c0764g, (Object) sVar2, (Object) c0875m, 25);
                sVar.f11631G = true;
                if (sVar.f11639h == e5.m.f11605e) {
                    sVar.m("o", i10, s5, b9);
                } else {
                    sVar.m.add(new e5.n("o", i10, s5, b9));
                }
                sVar.b();
                return;
            case 4:
                D0.k kVar = (D0.k) this.f1578d;
                int i11 = kVar.f1284a;
                AbstractC0552k abstractC0552k = (AbstractC0552k) this.f1576b;
                if (i11 > 0) {
                    Bundle bundle = (Bundle) kVar.f1286c;
                    abstractC0552k.onCreate(bundle != null ? bundle.getBundle((String) this.f1577c) : null);
                }
                if (kVar.f1284a >= 2) {
                    abstractC0552k.onStart();
                }
                if (kVar.f1284a >= 3) {
                    abstractC0552k.onResume();
                }
                if (kVar.f1284a >= 4) {
                    abstractC0552k.onStop();
                }
                if (kVar.f1284a >= 5) {
                    abstractC0552k.onDestroy();
                    return;
                }
                return;
            case 5:
                C1268a c1268a = (C1268a) this.f1577c;
                Intent intent = c1268a.f16255a;
                String stringExtra = intent.getStringExtra("google.message_id");
                if (stringExtra == null) {
                    stringExtra = intent.getStringExtra("message_id");
                }
                if (TextUtils.isEmpty(stringExtra)) {
                    f9 = Tasks.forResult(null);
                } else {
                    Bundle bundle2 = new Bundle();
                    Intent intent2 = c1268a.f16255a;
                    String stringExtra2 = intent2.getStringExtra("google.message_id");
                    if (stringExtra2 == null) {
                        stringExtra2 = intent2.getStringExtra("message_id");
                    }
                    bundle2.putString("google.message_id", stringExtra2);
                    Intent intent3 = c1268a.f16255a;
                    Integer valueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
                    if (valueOf != null) {
                        bundle2.putInt("google.product_id", valueOf.intValue());
                    }
                    bundle2.putBoolean("supports_message_handled", true);
                    t3.o e9 = t3.o.e((Context) this.f1576b);
                    synchronized (e9) {
                        i9 = e9.f16298b;
                        e9.f16298b = i9 + 1;
                    }
                    f9 = e9.f(new t3.n(i9, 2, bundle2, 0));
                }
                t3.i iVar = t3.i.f16275b;
                final CountDownLatch countDownLatch = (CountDownLatch) this.f1578d;
                f9.addOnCompleteListener(iVar, new OnCompleteListener() { // from class: t3.j
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        countDownLatch.countDown();
                    }
                });
                return;
            default:
                Z6.o oVar = (Z6.o) this.f1576b;
                A6.n nVar = (A6.n) this.f1577c;
                x6.b bVar = (x6.b) this.f1578d;
                char c9 = 0;
                try {
                    try {
                        bVar.f17652b.f17645d = (Map) ((Map) oVar.f8215b).get("options");
                        bVar.f17652b.d();
                        x6.a aVar = bVar.f17652b;
                        try {
                            if (aVar.f17645d.containsKey("resetOnError")) {
                                if (aVar.f17645d.get("resetOnError").equals("true")) {
                                    c3 = 1;
                                    str = oVar.f8214a;
                                    switch (str.hashCode()) {
                                        case -1335458389:
                                            if (str.equals("delete")) {
                                                c9 = 4;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -358737930:
                                            if (str.equals("deleteAll")) {
                                                c9 = 5;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 3496342:
                                            if (str.equals("read")) {
                                                c9 = 1;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 113399775:
                                            if (str.equals("write")) {
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 208013248:
                                            if (str.equals("containsKey")) {
                                                c9 = 3;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1080375339:
                                            if (str.equals("readAll")) {
                                                c9 = 2;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        default:
                                            c9 = 65535;
                                            break;
                                    }
                                    if (c9 != 0) {
                                        String a2 = x6.b.a(bVar, oVar);
                                        String str2 = (String) ((Map) oVar.f8215b).get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                        if (str2 == null) {
                                            nVar.a(null, "null", null);
                                            return;
                                        } else {
                                            bVar.f17652b.i(a2, str2);
                                            nVar.c(null);
                                            return;
                                        }
                                    }
                                    if (c9 == 1) {
                                        String a4 = x6.b.a(bVar, oVar);
                                        x6.a aVar2 = bVar.f17652b;
                                        aVar2.c();
                                        if (!aVar2.f17647f.contains(a4)) {
                                            nVar.c(null);
                                            return;
                                        }
                                        x6.a aVar3 = bVar.f17652b;
                                        aVar3.c();
                                        String string = aVar3.f17647f.getString(a4, null);
                                        if (!aVar3.e()) {
                                            string = aVar3.b(string);
                                        }
                                        nVar.c(string);
                                        return;
                                    }
                                    if (c9 == 2) {
                                        nVar.c(bVar.f17652b.h());
                                        return;
                                    }
                                    if (c9 == 3) {
                                        String a6 = x6.b.a(bVar, oVar);
                                        x6.a aVar4 = bVar.f17652b;
                                        aVar4.c();
                                        nVar.c(Boolean.valueOf(aVar4.f17647f.contains(a6)));
                                        return;
                                    }
                                    if (c9 == 4) {
                                        String a9 = x6.b.a(bVar, oVar);
                                        x6.a aVar5 = bVar.f17652b;
                                        aVar5.c();
                                        SharedPreferences.Editor edit = aVar5.f17647f.edit();
                                        edit.remove(a9);
                                        edit.apply();
                                        nVar.c(null);
                                        return;
                                    }
                                    if (c9 != 5) {
                                        nVar.b();
                                        return;
                                    }
                                    x6.a aVar6 = bVar.f17652b;
                                    aVar6.c();
                                    SharedPreferences.Editor edit2 = aVar6.f17647f.edit();
                                    edit2.clear();
                                    if (!aVar6.e()) {
                                        C0938V c0938v = aVar6.f17649h;
                                        edit2.putString("FlutterSecureSAlgorithmKey", ((EnumC1541a) c0938v.f13834c).name());
                                        edit2.putString("FlutterSecureSAlgorithmStorage", ((EnumC1543c) c0938v.f13835d).name());
                                    }
                                    edit2.apply();
                                    nVar.c(null);
                                    return;
                                }
                            }
                            str = oVar.f8214a;
                            switch (str.hashCode()) {
                                case -1335458389:
                                    break;
                                case -358737930:
                                    break;
                                case 3496342:
                                    break;
                                case 113399775:
                                    break;
                                case 208013248:
                                    break;
                                case 1080375339:
                                    break;
                            }
                            if (c9 != 0) {
                            }
                        } catch (Exception e10) {
                            e = e10;
                            c9 = c3;
                            if (c9 == 0) {
                                StringWriter stringWriter = new StringWriter();
                                e.printStackTrace(new PrintWriter(stringWriter));
                                nVar.a(stringWriter.toString(), "Exception encountered", oVar.f8214a);
                                return;
                            }
                            try {
                                x6.a aVar7 = bVar.f17652b;
                                aVar7.c();
                                SharedPreferences.Editor edit3 = aVar7.f17647f.edit();
                                edit3.clear();
                                if (!aVar7.e()) {
                                    C0938V c0938v2 = aVar7.f17649h;
                                    edit3.putString("FlutterSecureSAlgorithmKey", ((EnumC1541a) c0938v2.f13834c).name());
                                    edit3.putString("FlutterSecureSAlgorithmStorage", ((EnumC1543c) c0938v2.f13835d).name());
                                }
                                edit3.apply();
                                nVar.c("Data has been reset");
                                return;
                            } catch (Exception e11) {
                                StringWriter stringWriter2 = new StringWriter();
                                e11.printStackTrace(new PrintWriter(stringWriter2));
                                nVar.a(stringWriter2.toString(), "Exception encountered", oVar.f8214a);
                                return;
                            }
                        }
                        c3 = 0;
                    } catch (FileNotFoundException e12) {
                        Log.i("Creating sharedPrefs", e12.getLocalizedMessage());
                        return;
                    }
                } catch (Exception e13) {
                    e = e13;
                }
        }
    }

    public /* synthetic */ m(Z6.p pVar, Object obj, Object obj2, int i9) {
        this.f1575a = i9;
        this.f1578d = pVar;
        this.f1576b = obj;
        this.f1577c = obj2;
    }

    public /* synthetic */ m(Context context, C1268a c1268a, CountDownLatch countDownLatch) {
        this.f1575a = 5;
        this.f1576b = context;
        this.f1577c = c1268a;
        this.f1578d = countDownLatch;
    }

    public m(D0.k kVar, AbstractC0552k abstractC0552k, String str) {
        this.f1575a = 4;
        this.f1576b = abstractC0552k;
        this.f1577c = str;
        Objects.requireNonNull(kVar);
        this.f1578d = kVar;
    }

    public m(View view, Y y8, C c3, ValueAnimator valueAnimator) {
        this.f1575a = 2;
        this.f1576b = view;
        this.f1577c = c3;
        this.f1578d = valueAnimator;
    }
}
