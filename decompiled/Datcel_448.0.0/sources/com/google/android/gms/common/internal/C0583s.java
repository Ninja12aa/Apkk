package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.internal.InterfaceC0556o;
import java.util.Objects;
import u3.C1283b;

/* renamed from: com.google.android.gms.common.internal.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0583s implements InterfaceC0569d, InterfaceC0567b, InterfaceC0568c {

    /* renamed from: b, reason: collision with root package name */
    public static C0583s f10192b;

    /* renamed from: c, reason: collision with root package name */
    public static final C0584t f10193c = new C0584t(0, false, false, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public Object f10194a;

    public /* synthetic */ C0583s(Object obj) {
        this.f10194a = obj;
    }

    public static synchronized C0583s b() {
        C0583s c0583s;
        synchronized (C0583s.class) {
            try {
                if (f10192b == null) {
                    f10192b = new C0583s();
                }
                c0583s = f10192b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0583s;
    }

    @Override // com.google.android.gms.common.internal.InterfaceC0569d
    public void a(C1283b c1283b) {
        boolean h9 = c1283b.h();
        AbstractC0571f abstractC0571f = (AbstractC0571f) this.f10194a;
        if (h9) {
            abstractC0571f.getRemoteService(null, abstractC0571f.getScopes());
        } else if (abstractC0571f.zzl() != null) {
            ((InterfaceC0556o) ((C0583s) abstractC0571f.zzl()).f10194a).g(c1283b);
        }
    }

    public C0583s(AbstractC0571f abstractC0571f) {
        Objects.requireNonNull(abstractC0571f);
        this.f10194a = abstractC0571f;
    }
}
