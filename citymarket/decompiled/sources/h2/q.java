package h2;

import java.io.Serializable;
import java.util.Vector;

/* loaded from: classes.dex */
public abstract class q extends Vector implements Serializable, s6.h, s6.i {

    /* renamed from: a, reason: collision with root package name */
    private boolean f28521a = true;

    public void l(Object obj, int i10) {
        if (i10 < 1 || i10 > size()) {
            add(obj);
        } else {
            super.add(i10 - 1, obj);
            this.f28521a = true;
        }
    }

    public void m(Object obj) {
        super.add(obj);
        this.f28521a = true;
    }

    public void o(Object obj) {
        super.add(obj);
        this.f28521a = true;
    }

    public void q() {
        super.clear();
        this.f28521a = true;
    }

    public byte s(int i10) {
        if (i10 <= 0 || i10 > size()) {
            return (byte) 0;
        }
        super.remove(i10 - 1);
        this.f28521a = true;
        return (byte) 1;
    }
}
