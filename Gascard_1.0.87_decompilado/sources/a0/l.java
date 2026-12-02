package a0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l extends h {

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ m f5388a0;

    public l(m mVar) {
        this.f5388a0 = mVar;
    }

    @Override // a0.h
    public final String h() {
        i iVar = (i) this.f5388a0.f5389H.get();
        if (iVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + iVar.f5384a + "]";
    }
}
