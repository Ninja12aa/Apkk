package v2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class w extends Exception {

    /* renamed from: H, reason: collision with root package name */
    public final s2.b f13832H;

    public w(s2.b bVar) {
        boolean z3;
        if (bVar.f12765L != 0 && bVar.f12766M != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        v.a("ResolvableConnectionException can only be created with a connection result containing a resolution.", z3);
        this.f13832H = bVar;
    }
}
