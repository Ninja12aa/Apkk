package com.google.android.recaptcha.internal;

import A7.a;
import E2.e;
import I7.l;
import I7.p;
import Q7.C0228h0;
import Q7.C0240t;
import Q7.C0242v;
import Q7.H;
import Q7.InterfaceC0216b0;
import Q7.InterfaceC0226g0;
import Q7.InterfaceC0237p;
import Q7.InterfaceC0239s;
import Q7.O;
import Q7.o0;
import Q7.r;
import Q7.r0;
import Q7.s0;
import Q7.t0;
import Q7.u0;
import Y7.b;
import Y7.c;
import Y7.d;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.v;
import z7.InterfaceC1572f;
import z7.InterfaceC1575i;
import z7.InterfaceC1576j;

/* loaded from: classes.dex */
public final class zzbw implements H {
    private final /* synthetic */ InterfaceC0239s zza;

    public zzbw(InterfaceC0239s interfaceC0239s) {
        this.zza = interfaceC0239s;
    }

    @Override // Q7.InterfaceC0226g0
    public final InterfaceC0237p attachChild(r rVar) {
        return this.zza.attachChild(rVar);
    }

    @Override // Q7.H
    public final Object await(InterfaceC1572f interfaceC1572f) {
        Object i9 = ((C0240t) this.zza).i(interfaceC1572f);
        a aVar = a.f168a;
        return i9;
    }

    @Override // Q7.InterfaceC0226g0
    public final void cancel(CancellationException cancellationException) {
        this.zza.cancel(cancellationException);
    }

    @Override // z7.k
    public final Object fold(Object obj, p operation) {
        u0 u0Var = (u0) this.zza;
        u0Var.getClass();
        k.f(operation, "operation");
        return operation.invoke(obj, u0Var);
    }

    @Override // z7.k
    public final InterfaceC1575i get(InterfaceC1576j interfaceC1576j) {
        u0 u0Var = (u0) this.zza;
        u0Var.getClass();
        return e.n(u0Var, interfaceC1576j);
    }

    @Override // Q7.InterfaceC0226g0
    public final CancellationException getCancellationException() {
        return this.zza.getCancellationException();
    }

    @Override // Q7.InterfaceC0226g0
    public final O7.e getChildren() {
        return this.zza.getChildren();
    }

    @Override // Q7.H
    public final Object getCompleted() {
        return ((C0240t) this.zza).r();
    }

    @Override // Q7.H
    public final Throwable getCompletionExceptionOrNull() {
        return ((u0) this.zza).getCompletionExceptionOrNull();
    }

    @Override // z7.InterfaceC1575i
    public final InterfaceC1576j getKey() {
        return this.zza.getKey();
    }

    public final c getOnAwait() {
        C0240t c0240t = (C0240t) this.zza;
        c0240t.getClass();
        v.b(3, r0.f5605a);
        v.b(3, s0.f5606a);
        return new d(c0240t);
    }

    public final Y7.a getOnJoin() {
        u0 u0Var = (u0) this.zza;
        u0Var.getClass();
        v.b(3, t0.f5607a);
        return new b(u0Var);
    }

    @Override // Q7.InterfaceC0226g0
    public final InterfaceC0226g0 getParent() {
        return ((u0) this.zza).getParent();
    }

    @Override // Q7.InterfaceC0226g0
    public final O invokeOnCompletion(l lVar) {
        return this.zza.invokeOnCompletion(lVar);
    }

    @Override // Q7.InterfaceC0226g0
    public final boolean isActive() {
        return this.zza.isActive();
    }

    public final boolean isCancelled() {
        Object w9 = ((u0) this.zza).w();
        if (w9 instanceof C0242v) {
            return true;
        }
        return (w9 instanceof o0) && ((o0) w9).c();
    }

    public final boolean isCompleted() {
        return !(((u0) this.zza).w() instanceof InterfaceC0216b0);
    }

    @Override // Q7.InterfaceC0226g0
    public final Object join(InterfaceC1572f interfaceC1572f) {
        return this.zza.join(interfaceC1572f);
    }

    @Override // z7.k
    public final z7.k minusKey(InterfaceC1576j interfaceC1576j) {
        return this.zza.minusKey(interfaceC1576j);
    }

    public final InterfaceC0226g0 plus(InterfaceC0226g0 interfaceC0226g0) {
        this.zza.getClass();
        return interfaceC0226g0;
    }

    @Override // Q7.InterfaceC0226g0
    public final boolean start() {
        return this.zza.start();
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        u0 u0Var = (u0) this.zza;
        u0Var.getClass();
        u0Var.k(th != null ? u0.M(u0Var, th) : new C0228h0(u0Var.m(), null, u0Var));
        return true;
    }

    @Override // Q7.InterfaceC0226g0
    public final O invokeOnCompletion(boolean z8, boolean z9, l lVar) {
        return this.zza.invokeOnCompletion(z8, z9, lVar);
    }

    @Override // z7.k
    public final z7.k plus(z7.k kVar) {
        return this.zza.plus(kVar);
    }

    public final /* synthetic */ void cancel() {
        ((u0) this.zza).cancel(null);
    }
}
