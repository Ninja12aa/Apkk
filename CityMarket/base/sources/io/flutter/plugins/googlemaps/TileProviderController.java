package io.flutter.plugins.googlemaps;

import Q5.E;
import Q5.H;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.concurrent.CountDownLatch;
import p174kotlin.Unit;

/* JADX INFO: loaded from: classes3.dex */
class TileProviderController implements H {
    private static final String TAG = "TileProviderController";

    @NonNull
    protected final MapsCallbackApi flutterApi;
    protected final Handler handler = new Handler(Looper.getMainLooper());
    protected final String tileOverlayId;

    public final class Worker {
        private final CountDownLatch countDownLatch = new CountDownLatch(1);
        private PlatformTile tile;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final int f29013x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final int f29014y;
        private final int zoom;

        public Worker(int i10, int i11, int i12) {
            this.f29013x = i10;
            this.f29014y = i11;
            this.zoom = i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit lambda$getTile$0(ResultCompat resultCompat) {
            PlatformTile platformTile = (PlatformTile) resultCompat.getOrNull();
            this.tile = platformTile;
            if (platformTile == null) {
                Throwable exception = resultCompat.getException();
                if (exception instanceof FlutterError) {
                    FlutterError flutterError = (FlutterError) exception;
                    Log.e(TileProviderController.TAG, "Can't get tile: errorCode = " + flutterError.getCode() + ", errorMessage = " + flutterError.getMessage() + ", date = " + flutterError.getDetails());
                } else {
                    Log.e(TileProviderController.TAG, "Can't get tile: " + exception);
                }
            }
            this.countDownLatch.countDown();
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$getTile$1(PlatformPoint platformPoint) {
            TileProviderController tileProviderController = TileProviderController.this;
            tileProviderController.flutterApi.getTileOverlayTile(tileProviderController.tileOverlayId, platformPoint, this.zoom, ResultCompat.asCompatCallback(new v(this, 0)));
        }

        @NonNull
        public E getTile() {
            final PlatformPoint platformPoint = new PlatformPoint(this.f29013x, this.f29014y);
            TileProviderController.this.handler.post(new Runnable() { // from class: io.flutter.plugins.googlemaps.w
                @Override // java.lang.Runnable
                public final void run() {
                    this.f29044a.lambda$getTile$1(platformPoint);
                }
            });
            try {
                this.countDownLatch.await();
                try {
                    PlatformTile platformTile = this.tile;
                    if (platformTile != null) {
                        return Convert.tileFromPigeon(platformTile);
                    }
                    Log.e(TileProviderController.TAG, String.format("Did not receive tile data for tile: x = %d, y= %d, zoom = %d", Integer.valueOf(this.f29013x), Integer.valueOf(this.f29014y), Integer.valueOf(this.zoom)));
                    return H.f6219a;
                } catch (Exception e10) {
                    Log.e(TileProviderController.TAG, "Can't parse tile data", e10);
                    return H.f6219a;
                }
            } catch (InterruptedException e11) {
                Log.e(TileProviderController.TAG, String.format("countDownLatch: can't get tile: x = %d, y= %d, zoom = %d", Integer.valueOf(this.f29013x), Integer.valueOf(this.f29014y), Integer.valueOf(this.zoom)), e11);
                return H.f6219a;
            }
        }
    }

    public TileProviderController(@NonNull MapsCallbackApi mapsCallbackApi, String str) {
        this.tileOverlayId = str;
        this.flutterApi = mapsCallbackApi;
    }

    @Override // Q5.H
    public E getTile(int i10, int i11, int i12) {
        return new Worker(i10, i11, i12).getTile();
    }
}
