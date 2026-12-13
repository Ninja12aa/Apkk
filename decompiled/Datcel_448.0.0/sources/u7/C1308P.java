package u7;

import android.webkit.JsResult;
import java.util.Objects;

/* renamed from: u7.P, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1308P implements I7.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16611a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1310S f16612b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JsResult f16613c;

    public /* synthetic */ C1308P(C1310S c1310s, JsResult jsResult, int i9) {
        this.f16611a = i9;
        this.f16612b = c1310s;
        this.f16613c = jsResult;
    }

    @Override // I7.l
    public final Object invoke(Object obj) {
        C1304L c1304l = (C1304L) obj;
        switch (this.f16611a) {
            case 0:
                C1310S c1310s = this.f16612b;
                if (!c1304l.f16597d) {
                    boolean equals = Boolean.TRUE.equals(c1304l.f16595b);
                    JsResult jsResult = this.f16613c;
                    if (!equals) {
                        jsResult.cancel();
                        break;
                    } else {
                        jsResult.confirm();
                        break;
                    }
                } else {
                    C4.k kVar = c1310s.f16618b.f16684a;
                    Throwable th = c1304l.f16596c;
                    Objects.requireNonNull(th);
                    kVar.getClass();
                    C4.k.r(th);
                    break;
                }
            default:
                C1310S c1310s2 = this.f16612b;
                if (!c1304l.f16597d) {
                    this.f16613c.confirm();
                    break;
                } else {
                    C4.k kVar2 = c1310s2.f16618b.f16684a;
                    Throwable th2 = c1304l.f16596c;
                    Objects.requireNonNull(th2);
                    kVar2.getClass();
                    C4.k.r(th2);
                    break;
                }
        }
        return null;
    }
}
