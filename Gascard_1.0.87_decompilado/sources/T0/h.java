package T0;

import O2.B5;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends B5 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f4218a;

    /* renamed from: b, reason: collision with root package name */
    public final i f4219b;

    /* renamed from: c, reason: collision with root package name */
    public final a f4220c;

    public h(Object obj, i iVar, a aVar) {
        G5.i.f("value", obj);
        this.f4218a = obj;
        this.f4219b = iVar;
        this.f4220c = aVar;
    }

    @Override // O2.B5
    public final Object a() {
        return this.f4218a;
    }

    @Override // O2.B5
    public final B5 c(String str, Function1 function1) {
        Object obj = this.f4218a;
        if (((Boolean) function1.invoke(obj)).booleanValue()) {
            return this;
        }
        return new g(obj, str, this.f4220c, this.f4219b);
    }
}
