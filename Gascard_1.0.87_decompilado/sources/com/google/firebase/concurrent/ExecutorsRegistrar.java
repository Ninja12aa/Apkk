package com.google.firebase.concurrent;

import M4.i;
import O2.F8;
import O3.C0423k;
import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import u1.C1777l;
import v3.InterfaceC1849a;
import v3.InterfaceC1850b;
import v3.InterfaceC1851c;
import v3.InterfaceC1852d;
import w3.C1870a;
import w3.m;
import w3.r;
import x3.ThreadFactoryC1888a;
import x3.f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* renamed from: a, reason: collision with root package name */
    public static final m f7079a = new m(new C0423k(3));

    /* renamed from: b, reason: collision with root package name */
    public static final m f7080b = new m(new C0423k(4));

    /* renamed from: c, reason: collision with root package name */
    public static final m f7081c = new m(new C0423k(5));

    /* renamed from: d, reason: collision with root package name */
    public static final m f7082d = new m(new C0423k(6));

    public static f a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        int i6 = Build.VERSION.SDK_INT;
        detectNetwork.detectResourceMismatches();
        if (i6 >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new f(Executors.newFixedThreadPool(4, new ThreadFactoryC1888a("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) f7082d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        r rVar = new r(InterfaceC1849a.class, ScheduledExecutorService.class);
        r[] rVarArr = {new r(InterfaceC1849a.class, ExecutorService.class), new r(InterfaceC1849a.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(rVar);
        for (r rVar2 : rVarArr) {
            F8.a("Null interface", rVar2);
        }
        Collections.addAll(hashSet, rVarArr);
        C1870a c1870a = new C1870a(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new C1777l(22), hashSet3);
        r rVar3 = new r(InterfaceC1850b.class, ScheduledExecutorService.class);
        r[] rVarArr2 = {new r(InterfaceC1850b.class, ExecutorService.class), new r(InterfaceC1850b.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(rVar3);
        for (r rVar4 : rVarArr2) {
            F8.a("Null interface", rVar4);
        }
        Collections.addAll(hashSet4, rVarArr2);
        C1870a c1870a2 = new C1870a(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new C1777l(23), hashSet6);
        r rVar5 = new r(InterfaceC1851c.class, ScheduledExecutorService.class);
        r[] rVarArr3 = {new r(InterfaceC1851c.class, ExecutorService.class), new r(InterfaceC1851c.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(rVar5);
        for (r rVar6 : rVarArr3) {
            F8.a("Null interface", rVar6);
        }
        Collections.addAll(hashSet7, rVarArr3);
        C1870a c1870a3 = new C1870a(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new C1777l(24), hashSet9);
        i b6 = C1870a.b(new r(InterfaceC1852d.class, Executor.class));
        b6.f2149f = new C1777l(25);
        return Arrays.asList(c1870a, c1870a2, c1870a3, b6.e());
    }
}
