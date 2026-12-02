package N5;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2263a;

    /* renamed from: b, reason: collision with root package name */
    public final e f2264b;

    /* renamed from: c, reason: collision with root package name */
    public final Function1 f2265c;

    public /* synthetic */ c(e eVar, Function1 function1, int i6) {
        this.f2263a = i6;
        this.f2264b = eVar;
        this.f2265c = function1;
    }

    @Override // N5.e
    public final Iterator iterator() {
        switch (this.f2263a) {
            case 0:
                return new b(this);
            default:
                return new j(this);
        }
    }
}
