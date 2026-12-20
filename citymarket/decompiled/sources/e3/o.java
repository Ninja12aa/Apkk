package e3;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class o implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final b0 f27178a;

    public o(b0 b0Var) {
        this.f27178a = b0Var;
    }

    public b0 a() {
        return this.f27178a;
    }

    public abstract String getName();
}
