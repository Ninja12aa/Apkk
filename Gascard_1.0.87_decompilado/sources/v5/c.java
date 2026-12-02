package v5;

import java.io.Serializable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final j[] f13846H;

    public c(j[] jVarArr) {
        this.f13846H = jVarArr;
    }

    private final Object readResolve() {
        j[] jVarArr = this.f13846H;
        j jVar = k.f13850H;
        for (j jVar2 : jVarArr) {
            jVar = jVar.H(jVar2);
        }
        return jVar;
    }
}
