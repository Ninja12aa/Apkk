package com.google.android.gms.common.images;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.common.images.ImageManager;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class b implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    private final Uri f7365b;

    /* renamed from: e, reason: collision with root package name */
    private final Bitmap f7366e;

    /* renamed from: f, reason: collision with root package name */
    private final CountDownLatch f7367f;

    public b(ImageManager imageManager, Uri uri, Bitmap bitmap, boolean z6, CountDownLatch countDownLatch) {
        this.f7365b = uri;
        this.f7366e = bitmap;
        this.f7367f = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        HashSet hashSet;
        ArrayList arrayList;
        t1.b.a("OnBitmapLoadedRunnable must be executed in the main thread");
        Bitmap bitmap = this.f7366e;
        ImageManager.ImageReceiver imageReceiver = (ImageManager.ImageReceiver) ImageManager.g(null).remove(this.f7365b);
        if (imageReceiver != null) {
            arrayList = imageReceiver.f7358e;
            if (arrayList.size() > 0) {
                android.support.v4.media.session.a.a(arrayList.get(0));
                if (this.f7366e != null && bitmap != null) {
                    ImageManager.a(null);
                    throw null;
                }
                ImageManager.f(null).put(this.f7365b, Long.valueOf(SystemClock.elapsedRealtime()));
                ImageManager.a(null);
                ImageManager.c(null);
                throw null;
            }
        }
        this.f7367f.countDown();
        obj = ImageManager.f7355a;
        synchronized (obj) {
            hashSet = ImageManager.f7356b;
            hashSet.remove(this.f7365b);
        }
    }
}
