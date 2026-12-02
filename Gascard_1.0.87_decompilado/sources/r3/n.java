package r3;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n extends ThreadLocal {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f12570a;

    public n(o oVar) {
        this.f12570a = oVar;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        o oVar = this.f12570a;
        try {
            j jVar = j.f12564c;
            Mac mac = (Mac) jVar.f12565a.B(oVar.f12573b);
            mac.init(oVar.f12574c);
            return mac;
        } catch (GeneralSecurityException e5) {
            throw new IllegalStateException(e5);
        }
    }
}
