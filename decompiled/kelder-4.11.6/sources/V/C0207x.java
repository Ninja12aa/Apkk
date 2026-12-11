package V;

/* renamed from: V.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0207x implements H.c {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ Y.c f3413S;

    @Override // H.c
    public void onSuccess(Object obj) {
        B5.a.b("Recorder", String.format("Released audio source successfully: 0x%x", Integer.valueOf(this.f3413S.hashCode())));
    }

    @Override // H.c
    public void q(Throwable th) {
        B5.a.b("Recorder", String.format("An error occurred while attempting to release audio source: 0x%x", Integer.valueOf(this.f3413S.hashCode())));
    }
}
