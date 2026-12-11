package m3;

import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class k implements j, Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: S, reason: collision with root package name */
    public transient Object f10936S = new Object();

    /* renamed from: T, reason: collision with root package name */
    public final j f10937T;

    /* renamed from: U, reason: collision with root package name */
    public volatile transient boolean f10938U;

    /* renamed from: V, reason: collision with root package name */
    public transient Object f10939V;

    public k(j jVar) {
        jVar.getClass();
        this.f10937T = jVar;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        this.f10936S = new Object();
    }

    @Override // m3.j
    public final Object get() {
        if (!this.f10938U) {
            synchronized (this.f10936S) {
                try {
                    if (!this.f10938U) {
                        Object obj = this.f10937T.get();
                        this.f10939V = obj;
                        this.f10938U = true;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.f10939V;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.f10938U) {
            obj = "<supplier that returned " + this.f10939V + ">";
        } else {
            obj = this.f10937T;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
