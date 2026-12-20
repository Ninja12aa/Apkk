package androidx.camera.camera2.impl;

import android.view.KeyEvent;
import io.flutter.embedding.android.KeyEmbedderResponder;
import io.flutter.embedding.android.KeyboardMap;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f11923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11926e;

    public /* synthetic */ W(Object obj, Object obj2, long j10, Object obj3, int i10) {
        this.f11922a = i10;
        this.f11924c = obj;
        this.f11925d = obj2;
        this.f11923b = j10;
        this.f11926e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11922a) {
            case 0:
                ((androidx.camera.camera2.pipe.t.a) this.f11924c).e((E.L) this.f11925d, this.f11923b, (E.K) this.f11926e);
                break;
            default:
                ((KeyEmbedderResponder) this.f11924c).lambda$synchronizePressingKey$1((KeyboardMap.KeyPair) this.f11925d, this.f11923b, (KeyEvent) this.f11926e);
                break;
        }
    }
}
