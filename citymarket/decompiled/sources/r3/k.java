package r3;

import java.io.Serializable;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import u3.g0;

/* loaded from: classes.dex */
public class k implements Cloneable, Serializable, b2.h {

    /* renamed from: a, reason: collision with root package name */
    private x3.l f33404a;

    /* renamed from: b, reason: collision with root package name */
    private final ReentrantReadWriteLock f33405b;

    /* renamed from: c, reason: collision with root package name */
    private t3.b f33406c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f33407d;

    /* renamed from: e, reason: collision with root package name */
    private x3.l f33408e;

    /* renamed from: f, reason: collision with root package name */
    private x3.l f33409f;

    public k() {
        this.f33404a = new x3.l();
        this.f33405b = new ReentrantReadWriteLock(true);
        this.f33406c = null;
        this.f33407d = false;
        this.f33408e = new x3.l();
        this.f33409f = new x3.l();
    }

    private void J0(String str, Object obj) {
        this.f33405b.writeLock().lock();
        try {
            this.f33404a.put(str, obj);
        } finally {
            this.f33405b.writeLock().unlock();
        }
    }

    private Object x0(String str) {
        this.f33405b.readLock().lock();
        try {
            return this.f33404a.get(str);
        } finally {
            this.f33405b.readLock().unlock();
        }
    }

    public String A0(String str, String str2) {
        Object a10 = a(str);
        return a10 == null ? str2 : a10.toString();
    }

    protected void C0() {
        t3.b bVar;
        if (this.f33407d || (bVar = this.f33406c) == null) {
            return;
        }
        D0(bVar);
        this.f33407d = true;
        this.f33406c = null;
        X();
    }

    protected void D0(t3.b bVar) {
        Object string;
        for (String str : bVar.m()) {
            if (bVar.n(str)) {
                string = bVar.getString(str);
            } else {
                t3.b c10 = bVar.c(str);
                if (c10 != null && (string = E0(c10)) != null) {
                }
            }
            b(str, string);
        }
    }

    protected Object E0(t3.b bVar) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Boolean F0(String str) {
        Boolean bool = (Boolean) this.f33409f.get(str);
        return bool == null ? Boolean.FALSE : bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Boolean G0(String str) {
        Boolean bool = (Boolean) this.f33408e.get(str);
        return bool == null ? Boolean.FALSE : bool;
    }

    public int H0(String str, int i10) {
        String str2 = (String) a(str);
        if (str2 == null) {
            return i10;
        }
        try {
            return Integer.parseInt(str2);
        } catch (NumberFormatException unused) {
            return i10;
        }
    }

    public long I0(String str) {
        String str2 = (String) a(str);
        if (str2 == null) {
            return 0L;
        }
        try {
            return Long.parseLong(str2);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public void K0(String str) {
        this.f33409f.put(str, Boolean.TRUE);
    }

    public void L0(String str) {
        this.f33408e.put(str, Boolean.TRUE);
    }

    public void M0(x3.l lVar) {
        this.f33407d = true;
        this.f33404a = lVar;
    }

    public Iterable P() {
        C0();
        return this.f33404a.keySet();
    }

    public boolean R(String str) {
        return y0(str, false);
    }

    public void X() {
        this.f33408e = new x3.l();
        this.f33409f = new x3.l();
    }

    public Object a(String str) {
        if (str == null) {
            g0.f34465j.t("PropertiesObject.setProperty", "Attempting to read from null key");
            return null;
        }
        C0();
        return x0(str);
    }

    @Override // b2.h
    public boolean b(String str, Object obj) {
        if (str == null || obj == null) {
            g0.f34465j.t("PropertiesObject.setProperty", "Null key or value is not supported, ignoring.");
            return false;
        }
        J0(str, obj);
        return true;
    }

    public Iterable b0() {
        return this.f33404a.values();
    }

    public void g0(t3.b bVar) {
        this.f33406c = bVar;
    }

    @Override // b2.h
    public String k(String str) {
        return A0(str, "");
    }

    public Object o0(Class cls, String str) {
        return n5.d.a(cls, a(str));
    }

    protected x3.l w0() {
        return new x3.l(this.f33404a);
    }

    public int y(String str) {
        return H0(str, 0);
    }

    public boolean y0(String str, boolean z10) {
        Object a10 = a(str);
        return a10 instanceof Boolean ? ((Boolean) a10).booleanValue() : a10 instanceof String ? g0.f34473r.y((String) a10, z10) : z10;
    }

    public x3.l z0() {
        C0();
        return this.f33404a;
    }

    public k(x3.l lVar) {
        this.f33404a = new x3.l();
        this.f33405b = new ReentrantReadWriteLock(true);
        this.f33406c = null;
        this.f33407d = false;
        this.f33408e = new x3.l();
        this.f33409f = new x3.l();
        this.f33404a = lVar;
    }
}
