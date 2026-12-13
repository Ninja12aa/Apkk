package w4;

import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class i implements h, Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    public transient Object f17302a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final h f17303b;

    /* renamed from: c, reason: collision with root package name */
    public volatile transient boolean f17304c;

    /* renamed from: d, reason: collision with root package name */
    public transient Object f17305d;

    public i(h hVar) {
        this.f17303b = hVar;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        this.f17302a = new Object();
    }

    @Override // w4.h
    public final Object get() {
        if (!this.f17304c) {
            synchronized (this.f17302a) {
                try {
                    if (!this.f17304c) {
                        Object obj = this.f17303b.get();
                        this.f17305d = obj;
                        this.f17304c = true;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.f17305d;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.f17304c) {
            obj = "<supplier that returned " + this.f17305d + ">";
        } else {
            obj = this.f17303b;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
