package cc;

import java.util.Hashtable;
import je.j;

/* loaded from: classes3.dex */
public class b extends j9.b {

    /* renamed from: g, reason: collision with root package name */
    private Hashtable f5919g;

    /* renamed from: h, reason: collision with root package name */
    private Hashtable f5920h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f5921i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f5922j = false;

    @Override // j9.b
    public j9.a g() {
        try {
            return new c(this, this.f5919g, this.f5920h, this.f5922j);
        } catch (j e10) {
            throw new j9.e(e10.getMessage());
        }
    }

    public l9.a j() {
        return null;
    }

    public boolean k() {
        return this.f5921i;
    }
}
