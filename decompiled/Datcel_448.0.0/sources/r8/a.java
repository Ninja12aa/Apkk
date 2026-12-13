package r8;

import java.util.concurrent.LinkedBlockingQueue;
import s8.c;
import s8.h;

/* loaded from: classes.dex */
public final class a extends c {
    private static final long serialVersionUID = -176083308134819629L;

    /* renamed from: a, reason: collision with root package name */
    public String f15822a;

    /* renamed from: b, reason: collision with root package name */
    public h f15823b;

    /* renamed from: c, reason: collision with root package name */
    public LinkedBlockingQueue f15824c;

    @Override // s8.a
    public final void D(int i9, Object[] objArr) {
        b bVar = new b();
        System.currentTimeMillis();
        bVar.f15825a = i9;
        bVar.f15826b = this.f15823b;
        Thread.currentThread().getName();
        bVar.f15827c = objArr;
        this.f15824c.add(bVar);
    }

    @Override // q8.b
    public final boolean c() {
        return true;
    }

    @Override // q8.b
    public final boolean d() {
        return true;
    }

    @Override // q8.b
    public final String getName() {
        return this.f15822a;
    }

    @Override // q8.b
    public final boolean o() {
        return true;
    }

    @Override // q8.b
    public final boolean t() {
        return true;
    }

    @Override // q8.b
    public final boolean v() {
        return true;
    }
}
