package h2;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class a1 implements Cloneable, Serializable {

    /* renamed from: a, reason: collision with root package name */
    protected byte f28409a;

    /* renamed from: b, reason: collision with root package name */
    protected String f28410b = "";

    /* renamed from: c, reason: collision with root package name */
    protected String f28411c = "";

    public String a() {
        return this.f28411c;
    }

    public String b() {
        return this.f28410b;
    }

    public byte c() {
        return this.f28409a;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public void d(String str) {
        this.f28411c = str;
    }

    public void e(String str) {
        this.f28410b = str;
    }

    public void f(byte b10) {
        this.f28409a = b10;
    }
}
