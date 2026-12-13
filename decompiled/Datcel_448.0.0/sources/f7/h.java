package f7;

import J5.M;
import Q4.l;
import R2.C;
import com.google.android.gms.common.api.internal.ComponentCallbacks2C0544c;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import e7.w;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements Z6.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12038a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f12039b;

    public /* synthetic */ h(d dVar, int i9) {
        this.f12038a = i9;
        this.f12039b = dVar;
    }

    @Override // Z6.b
    public final void t(Object obj, C c3) {
        switch (this.f12038a) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = (ArrayList) obj;
                final String str = (String) arrayList2.get(0);
                final Boolean bool = (Boolean) arrayList2.get(1);
                w wVar = new w(arrayList, c3, 5);
                this.f12039b.getClass();
                final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                final int i9 = 1;
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: f7.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                        Boolean bool2 = bool;
                        String str2 = str;
                        switch (i9) {
                            case 0:
                                HashMap hashMap = d.f12017c;
                                try {
                                    Q4.i g2 = Q4.i.g(str2);
                                    boolean booleanValue = bool2.booleanValue();
                                    g2.b();
                                    if (g2.f5452e.compareAndSet(!booleanValue, booleanValue)) {
                                        boolean z8 = ComponentCallbacks2C0544c.f10047e.f10048a.get();
                                        if (booleanValue && z8) {
                                            g2.l(true);
                                        } else if (!booleanValue && z8) {
                                            g2.l(false);
                                        }
                                    }
                                    taskCompletionSource2.setResult(null);
                                    break;
                                } catch (Exception e9) {
                                    taskCompletionSource2.setException(e9);
                                    return;
                                }
                            default:
                                HashMap hashMap2 = d.f12017c;
                                try {
                                    Q4.i.g(str2).m(bool2);
                                    taskCompletionSource2.setResult(null);
                                    break;
                                } catch (Exception e10) {
                                    taskCompletionSource2.setException(e10);
                                }
                        }
                    }
                });
                taskCompletionSource.getTask().addOnCompleteListener(new M(wVar, 29));
                break;
            case 1:
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = (ArrayList) obj;
                final String str2 = (String) arrayList4.get(0);
                final Boolean bool2 = (Boolean) arrayList4.get(1);
                w wVar2 = new w(arrayList3, c3, 6);
                this.f12039b.getClass();
                final TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                final int i10 = 0;
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: f7.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        TaskCompletionSource taskCompletionSource22 = taskCompletionSource2;
                        Boolean bool22 = bool2;
                        String str22 = str2;
                        switch (i10) {
                            case 0:
                                HashMap hashMap = d.f12017c;
                                try {
                                    Q4.i g2 = Q4.i.g(str22);
                                    boolean booleanValue = bool22.booleanValue();
                                    g2.b();
                                    if (g2.f5452e.compareAndSet(!booleanValue, booleanValue)) {
                                        boolean z8 = ComponentCallbacks2C0544c.f10047e.f10048a.get();
                                        if (booleanValue && z8) {
                                            g2.l(true);
                                        } else if (!booleanValue && z8) {
                                            g2.l(false);
                                        }
                                    }
                                    taskCompletionSource22.setResult(null);
                                    break;
                                } catch (Exception e9) {
                                    taskCompletionSource22.setException(e9);
                                    return;
                                }
                            default:
                                HashMap hashMap2 = d.f12017c;
                                try {
                                    Q4.i.g(str22).m(bool22);
                                    taskCompletionSource22.setResult(null);
                                    break;
                                } catch (Exception e10) {
                                    taskCompletionSource22.setException(e10);
                                }
                        }
                    }
                });
                taskCompletionSource2.getTask().addOnCompleteListener(new M(wVar2, 29));
                break;
            case 2:
                ArrayList arrayList5 = new ArrayList();
                String str3 = (String) ((ArrayList) obj).get(0);
                w wVar3 = new w(arrayList5, c3, 7);
                this.f12039b.getClass();
                TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Z4.d(12, str3, taskCompletionSource3));
                taskCompletionSource3.getTask().addOnCompleteListener(new M(wVar3, 29));
                break;
            case 3:
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = (ArrayList) obj;
                String str4 = (String) arrayList7.get(0);
                f fVar = (f) arrayList7.get(1);
                w wVar4 = new w(arrayList6, c3, 8);
                d dVar = this.f12039b;
                dVar.getClass();
                TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new A6.k(dVar, fVar, str4, taskCompletionSource4));
                taskCompletionSource4.getTask().addOnCompleteListener(new c(wVar4, 0));
                break;
            case 4:
                w wVar5 = new w(new ArrayList(), c3, 9);
                final d dVar2 = this.f12039b;
                dVar2.getClass();
                final TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                final int i11 = 1;
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: f7.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        ArrayList arrayList8;
                        switch (i11) {
                            case 0:
                                TaskCompletionSource taskCompletionSource6 = taskCompletionSource5;
                                HashMap hashMap = d.f12017c;
                                d dVar3 = dVar2;
                                dVar3.getClass();
                                try {
                                    l a2 = l.a(dVar3.f12018a);
                                    if (a2 == null) {
                                        taskCompletionSource6.setException(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                    } else {
                                        taskCompletionSource6.setResult(d.c(a2));
                                    }
                                    return;
                                } catch (Exception e9) {
                                    taskCompletionSource6.setException(e9);
                                    return;
                                }
                            default:
                                d dVar4 = dVar2;
                                TaskCompletionSource taskCompletionSource7 = taskCompletionSource5;
                                HashMap hashMap2 = d.f12017c;
                                dVar4.getClass();
                                try {
                                    if (dVar4.f12019b) {
                                        Tasks.await(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                    } else {
                                        dVar4.f12019b = true;
                                    }
                                    synchronized (Q4.i.f5447k) {
                                        arrayList8 = new ArrayList(Q4.i.l.values());
                                    }
                                    ArrayList arrayList9 = new ArrayList(arrayList8.size());
                                    Iterator it = arrayList8.iterator();
                                    while (it.hasNext()) {
                                        Q4.i iVar = (Q4.i) it.next();
                                        TaskCompletionSource taskCompletionSource8 = new TaskCompletionSource();
                                        FlutterFirebasePlugin.cachedThreadPool.execute(new B2.j(dVar4, iVar, taskCompletionSource8, 9));
                                        arrayList9.add((g) Tasks.await(taskCompletionSource8.getTask()));
                                    }
                                    taskCompletionSource7.setResult(arrayList9);
                                    return;
                                } catch (Exception e10) {
                                    taskCompletionSource7.setException(e10);
                                    return;
                                }
                        }
                    }
                });
                taskCompletionSource5.getTask().addOnCompleteListener(new c(wVar5, 0));
                break;
            default:
                w wVar6 = new w(new ArrayList(), c3, 10);
                final d dVar3 = this.f12039b;
                dVar3.getClass();
                final TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                final int i12 = 0;
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: f7.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        ArrayList arrayList8;
                        switch (i12) {
                            case 0:
                                TaskCompletionSource taskCompletionSource62 = taskCompletionSource6;
                                HashMap hashMap = d.f12017c;
                                d dVar32 = dVar3;
                                dVar32.getClass();
                                try {
                                    l a2 = l.a(dVar32.f12018a);
                                    if (a2 == null) {
                                        taskCompletionSource62.setException(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                    } else {
                                        taskCompletionSource62.setResult(d.c(a2));
                                    }
                                    return;
                                } catch (Exception e9) {
                                    taskCompletionSource62.setException(e9);
                                    return;
                                }
                            default:
                                d dVar4 = dVar3;
                                TaskCompletionSource taskCompletionSource7 = taskCompletionSource6;
                                HashMap hashMap2 = d.f12017c;
                                dVar4.getClass();
                                try {
                                    if (dVar4.f12019b) {
                                        Tasks.await(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                    } else {
                                        dVar4.f12019b = true;
                                    }
                                    synchronized (Q4.i.f5447k) {
                                        arrayList8 = new ArrayList(Q4.i.l.values());
                                    }
                                    ArrayList arrayList9 = new ArrayList(arrayList8.size());
                                    Iterator it = arrayList8.iterator();
                                    while (it.hasNext()) {
                                        Q4.i iVar = (Q4.i) it.next();
                                        TaskCompletionSource taskCompletionSource8 = new TaskCompletionSource();
                                        FlutterFirebasePlugin.cachedThreadPool.execute(new B2.j(dVar4, iVar, taskCompletionSource8, 9));
                                        arrayList9.add((g) Tasks.await(taskCompletionSource8.getTask()));
                                    }
                                    taskCompletionSource7.setResult(arrayList9);
                                    return;
                                } catch (Exception e10) {
                                    taskCompletionSource7.setException(e10);
                                    return;
                                }
                        }
                    }
                });
                taskCompletionSource6.getTask().addOnCompleteListener(new c(wVar6, 0));
                break;
        }
    }
}
