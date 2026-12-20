package com.medallia.digital.mobilesdk;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
abstract class J<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected C2538h3 f23862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected K f23863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected C2614v f23864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected InterfaceC2532g3<T> f23865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f23866e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f23867f;

    public class a implements InterfaceC2532g3<Void> {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            J.this.f23865d.a(r10);
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            J.this.b();
        }
    }

    public J(C2538h3 c2538h3, K k10, InterfaceC2532g3<T> interfaceC2532g3) {
        this.f23862a = c2538h3;
        this.f23863b = k10 == null ? new K() : k10;
        this.f23864c = new C2614v(c2538h3);
        this.f23865d = interfaceC2532g3;
    }

    public abstract R1 a(C2502b3 c2502b3);

    public HashMap<String, String> a(C2555k2.c cVar) {
        return this.f23864c.a(cVar);
    }

    public HashMap<String, String> a(String str) {
        return this.f23864c.a(str);
    }

    public void a() {
        this.f23864c.a(new a());
    }

    public void a(boolean z10) {
        this.f23866e = z10;
    }

    public abstract void b();

    public void b(C2502b3 c2502b3) {
        int i10;
        if (c2502b3.b() == 401 && (i10 = this.f23867f) < 2) {
            this.f23867f = i10 + 1;
            a();
        } else {
            InterfaceC2532g3<T> interfaceC2532g3 = this.f23865d;
            if (interfaceC2532g3 != null) {
                interfaceC2532g3.a(a(c2502b3));
            }
        }
    }

    public void c() {
        if (this.f23866e) {
            a();
        } else {
            b();
        }
    }

    public abstract R1 d();
}
