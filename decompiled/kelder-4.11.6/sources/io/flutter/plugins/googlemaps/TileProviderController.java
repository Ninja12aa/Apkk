package io.flutter.plugins.googlemaps;

import F4.p;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import e3.C1305B;
import e3.E;
import io.flutter.plugins.googlemaps.TileProviderController;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
class TileProviderController implements E {
    private static final String TAG = "TileProviderController";
    protected final MapsCallbackApi flutterApi;
    protected final Handler handler = new Handler(Looper.getMainLooper());
    protected final String tileOverlayId;

    public final class Worker {
        private final CountDownLatch countDownLatch = new CountDownLatch(1);
        private PlatformTile tile;

        /* renamed from: x, reason: collision with root package name */
        private final int f10134x;

        /* renamed from: y, reason: collision with root package name */
        private final int f10135y;
        private final int zoom;

        public Worker(int i5, int i6, int i7) {
            this.f10134x = i5;
            this.f10135y = i6;
            this.zoom = i7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ p lambda$getTile$0(ResultCompat resultCompat) {
            PlatformTile platformTile = (PlatformTile) resultCompat.getOrNull();
            this.tile = platformTile;
            if (platformTile == null) {
                Throwable exceptionOrNull = resultCompat.exceptionOrNull();
                if (exceptionOrNull instanceof FlutterError) {
                    FlutterError flutterError = (FlutterError) exceptionOrNull;
                    Log.e(TileProviderController.TAG, "Can't get tile: errorCode = " + flutterError.getCode() + ", errorMessage = " + flutterError.getMessage() + ", date = " + flutterError.getDetails());
                } else {
                    Log.e(TileProviderController.TAG, "Can't get tile: " + exceptionOrNull);
                }
            }
            this.countDownLatch.countDown();
            return p.f1660a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$getTile$1(PlatformPoint platformPoint) {
            TileProviderController tileProviderController = TileProviderController.this;
            tileProviderController.flutterApi.getTileOverlayTile(tileProviderController.tileOverlayId, platformPoint, this.zoom, ResultCompat.asCompatCallback(new k(0, this)));
        }

        public C1305B getTile() {
            C1305B c1305b = E.f8631a;
            final PlatformPoint platformPoint = new PlatformPoint(this.f10134x, this.f10135y);
            TileProviderController.this.handler.post(new Runnable() { // from class: io.flutter.plugins.googlemaps.l
                @Override // java.lang.Runnable
                public final void run() {
                    TileProviderController.Worker.this.lambda$getTile$1(platformPoint);
                }
            });
            try {
                this.countDownLatch.await();
                try {
                    PlatformTile platformTile = this.tile;
                    if (platformTile != null) {
                        return Convert.tileFromPigeon(platformTile);
                    }
                    Log.e(TileProviderController.TAG, String.format("Did not receive tile data for tile: x = %d, y= %d, zoom = %d", Integer.valueOf(this.f10134x), Integer.valueOf(this.f10135y), Integer.valueOf(this.zoom)));
                    return c1305b;
                } catch (Exception e6) {
                    Log.e(TileProviderController.TAG, "Can't parse tile data", e6);
                    return c1305b;
                }
            } catch (InterruptedException e7) {
                Log.e(TileProviderController.TAG, String.format("countDownLatch: can't get tile: x = %d, y= %d, zoom = %d", Integer.valueOf(this.f10134x), Integer.valueOf(this.f10135y), Integer.valueOf(this.zoom)), e7);
                return c1305b;
            }
        }
    }

    public TileProviderController(MapsCallbackApi mapsCallbackApi, String str) {
        this.tileOverlayId = str;
        this.flutterApi = mapsCallbackApi;
    }

    @Override // e3.E
    public C1305B getTile(int i5, int i6, int i7) {
        return new Worker(i5, i6, i7).getTile();
    }
}
