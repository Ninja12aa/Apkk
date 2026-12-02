package n;

import android.content.Context;
import android.view.View;
import com.github.dart_lang.jni.R;
import io.sentry.C1174q;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1421g extends m.l {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f11932l = 1;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C1427j f11933m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1421g(C1427j c1427j, Context context, m.h hVar, View view) {
        super(context, hVar, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.f11933m = c1427j;
        this.f11677f = 8388613;
        C1174q c1174q = c1427j.f11962o0;
        this.f11679h = c1174q;
        m.j jVar = this.f11680i;
        if (jVar != null) {
            jVar.j(c1174q);
        }
    }

    @Override // m.l
    public final void c() {
        switch (this.f11932l) {
            case 0:
                C1427j c1427j = this.f11933m;
                c1427j.f11959l0 = null;
                c1427j.getClass();
                super.c();
                return;
            default:
                C1427j c1427j2 = this.f11933m;
                m.h hVar = c1427j2.f11944M;
                if (hVar != null) {
                    hVar.c(true);
                }
                c1427j2.f11958k0 = null;
                super.c();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1421g(C1427j c1427j, Context context, m.r rVar, View view) {
        super(context, rVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.f11933m = c1427j;
        if ((rVar.f11701w.f11667x & 32) != 32) {
            View view2 = c1427j.f11949a0;
            this.f11676e = view2 == null ? c1427j.f11948Z : view2;
        }
        C1174q c1174q = c1427j.f11962o0;
        this.f11679h = c1174q;
        m.j jVar = this.f11680i;
        if (jVar != null) {
            jVar.j(c1174q);
        }
    }
}
