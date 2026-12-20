package androidx.camera.camera2.impl;

import android.view.KeyEvent;
import androidx.camera.camera2.pipe.compat.C1388o;
import io.flutter.embedding.android.KeyEmbedderResponder;
import io.flutter.embedding.android.KeyboardMap;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f12013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f12015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f12016e;

    public /* synthetic */ Y(Object obj, Object obj2, long j10, Object obj3, int i10) {
        this.f12012a = i10;
        this.f12014c = obj;
        this.f12015d = obj2;
        this.f12013b = j10;
        this.f12016e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12012a) {
            case 0:
                ((androidx.camera.camera2.pipe.t.a) this.f12014c).l((E.L) this.f12015d, this.f12013b, (C1388o) this.f12016e);
                break;
            default:
                ((KeyEmbedderResponder) this.f12014c).lambda$synchronizePressingKey$0((KeyboardMap.KeyPair) this.f12015d, this.f12013b, (KeyEvent) this.f12016e);
                break;
        }
    }
}
