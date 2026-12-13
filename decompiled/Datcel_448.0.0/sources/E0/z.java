package E0;

import C0.O;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* loaded from: classes.dex */
public final class z extends AudioTrack$StreamEventCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p2.b f2015a;

    public z(p2.b bVar) {
        this.f2015a = bVar;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i9) {
        A a2;
        L5.c cVar;
        O o8;
        if (audioTrack.equals(((A) this.f2015a.f14914d).f1850w) && (cVar = (a2 = (A) this.f2015a.f14914d).f1846s) != null && a2.f1814W && (o8 = ((C) cVar.f4340a).f4237T) != null) {
            o8.a();
        }
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        if (audioTrack.equals(((A) this.f2015a.f14914d).f1850w)) {
            ((A) this.f2015a.f14914d).f1813V = true;
        }
    }

    public final void onTearDown(AudioTrack audioTrack) {
        A a2;
        L5.c cVar;
        O o8;
        if (audioTrack.equals(((A) this.f2015a.f14914d).f1850w) && (cVar = (a2 = (A) this.f2015a.f14914d).f1846s) != null && a2.f1814W && (o8 = ((C) cVar.f4340a).f4237T) != null) {
            o8.a();
        }
    }
}
