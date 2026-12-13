package com.google.firebase.concurrent;

import D6.i;
import J5.C0134l;
import S0.f0;
import S4.a;
import S4.b;
import S4.c;
import S4.d;
import Z4.l;
import Z4.p;
import android.annotation.SuppressLint;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import w0.AbstractC1404c;

@SuppressLint({"ThreadPoolCreation"})
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* renamed from: a, reason: collision with root package name */
    public static final l f10952a = new l(new C0134l(3));

    /* renamed from: b, reason: collision with root package name */
    public static final l f10953b = new l(new C0134l(4));

    /* renamed from: c, reason: collision with root package name */
    public static final l f10954c = new l(new C0134l(5));

    /* renamed from: d, reason: collision with root package name */
    public static final l f10955d = new l(new C0134l(6));

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        p pVar = new p(a.class, ScheduledExecutorService.class);
        p[] pVarArr = {new p(a.class, ExecutorService.class), new p(a.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(pVar);
        for (p pVar2 : pVarArr) {
            AbstractC1404c.b(pVar2, "Null interface");
        }
        Collections.addAll(hashSet, pVarArr);
        Z4.a aVar = new Z4.a(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new f0(11), hashSet3);
        p pVar3 = new p(b.class, ScheduledExecutorService.class);
        p[] pVarArr2 = {new p(b.class, ExecutorService.class), new p(b.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(pVar3);
        for (p pVar4 : pVarArr2) {
            AbstractC1404c.b(pVar4, "Null interface");
        }
        Collections.addAll(hashSet4, pVarArr2);
        Z4.a aVar2 = new Z4.a(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new f0(12), hashSet6);
        p pVar5 = new p(c.class, ScheduledExecutorService.class);
        p[] pVarArr3 = {new p(c.class, ExecutorService.class), new p(c.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(pVar5);
        for (p pVar6 : pVarArr3) {
            AbstractC1404c.b(pVar6, "Null interface");
        }
        Collections.addAll(hashSet7, pVarArr3);
        Z4.a aVar3 = new Z4.a(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new f0(13), hashSet9);
        i a2 = Z4.a.a(new p(d.class, Executor.class));
        a2.f1556d = new f0(14);
        return Arrays.asList(aVar, aVar2, aVar3, a2.e());
    }
}
