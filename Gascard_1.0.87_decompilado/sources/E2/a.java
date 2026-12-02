package E2;

import E1.i;
import android.app.Activity;
import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.hardware.camera2.CameraCaptureSession;
import android.location.Location;
import android.media.Image;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.MenuItem;
import android.view.PixelCopy;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import com.google.android.libraries.barhopper.RecognitionOptions;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.Q;
import io.sentry.android.core.internal.util.k;
import io.sentry.util.thread.IThreadChecker;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import k4.C1373a;
import v2.v;
import v4.C1853a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static Context f897a;

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f898b;

    public static void A(Notification.Builder builder, long j) {
        builder.setTimeoutAfter(j);
    }

    public static void B(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setTooltipText(charSequence);
    }

    public static final void C(Image.Plane plane, int i6, int i7, byte[] bArr, int i8, int i9) {
        ByteBuffer buffer = plane.getBuffer();
        buffer.rewind();
        int rowStride = ((plane.getRowStride() + buffer.limit()) - 1) / plane.getRowStride();
        if (rowStride != 0) {
            int i10 = i6 / (i7 / rowStride);
            int i11 = 0;
            for (int i12 = 0; i12 < rowStride; i12++) {
                int i13 = i11;
                for (int i14 = 0; i14 < i10; i14++) {
                    bArr[i8] = buffer.get(i13);
                    i8 += i9;
                    i13 += plane.getPixelStride();
                }
                i11 += plane.getRowStride();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b3 A[Catch: all -> 0x00a5, TRY_ENTER, TryCatch #1 {all -> 0x00a5, blocks: (B:27:0x006c, B:35:0x00a1, B:37:0x00b3, B:46:0x00c8, B:47:0x00cc, B:50:0x00d8, B:43:0x00a9, B:29:0x007c, B:31:0x0096), top: B:25:0x006a, inners: #2, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap a(Activity activity, IThreadChecker iThreadChecker, ILogger iLogger, Q q6) {
        ILogger iLogger2;
        Throwable th;
        boolean z3 = false;
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            Window window = activity.getWindow();
            if (window == null) {
                iLogger.r(SentryLevel.DEBUG, "Activity window is null, not taking screenshot.", new Object[0]);
                return null;
            }
            View peekDecorView = window.peekDecorView();
            if (peekDecorView == null) {
                iLogger.r(SentryLevel.DEBUG, "DecorView is null, not taking screenshot.", new Object[0]);
                return null;
            }
            View rootView = peekDecorView.getRootView();
            if (rootView == null) {
                iLogger.r(SentryLevel.DEBUG, "Root view is null, not taking screenshot.", new Object[0]);
                return null;
            }
            if (rootView.getWidth() > 0 && rootView.getHeight() > 0) {
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(rootView.getWidth(), rootView.getHeight(), Bitmap.Config.RGB_565);
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    q6.getClass();
                    try {
                        if (Build.VERSION.SDK_INT >= 26) {
                            HandlerThread handlerThread = new HandlerThread("SentryScreenshot");
                            handlerThread.start();
                            AtomicInteger atomicInteger = new AtomicInteger(-1);
                            try {
                                PixelCopy.request(window, createBitmap, new k(atomicInteger, 0, countDownLatch), new Handler(handlerThread.getLooper()));
                                if (countDownLatch.await(1000L, TimeUnit.MILLISECONDS)) {
                                    if (atomicInteger.get() == 0) {
                                        z3 = true;
                                    }
                                }
                            } finally {
                                try {
                                    if (!z3) {
                                    }
                                } finally {
                                }
                            }
                            if (!z3) {
                                iLogger.r(SentryLevel.WARNING, "PixelCopy failed for screenshot capture (result=%d).", Integer.valueOf(atomicInteger.get()));
                                return null;
                            }
                        } else {
                            Canvas canvas = new Canvas(createBitmap);
                            if (iThreadChecker.c()) {
                                rootView.draw(canvas);
                                countDownLatch.countDown();
                                iLogger2 = iLogger;
                            } else {
                                iLogger2 = iLogger;
                                try {
                                    activity.runOnUiThread(new i(rootView, canvas, iLogger2, countDownLatch, 8));
                                } catch (Throwable th2) {
                                    th = th2;
                                    th = th;
                                    iLogger2.E(SentryLevel.ERROR, "Taking screenshot failed.", th);
                                    return null;
                                }
                            }
                            if (!countDownLatch.await(1000L, TimeUnit.MILLISECONDS)) {
                                return null;
                            }
                        }
                        return createBitmap;
                    } catch (Throwable th3) {
                        th = th3;
                        iLogger2 = iLogger;
                        iLogger2.E(SentryLevel.ERROR, "Taking screenshot failed.", th);
                        return null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    iLogger2 = iLogger;
                }
            } else {
                iLogger.r(SentryLevel.DEBUG, "View's width and height is zeroed, not taking screenshot.", new Object[0]);
                return null;
            }
        } else {
            iLogger.r(SentryLevel.DEBUG, "Activity isn't valid, not taking screenshot.", new Object[0]);
            return null;
        }
    }

    public static ByteBuffer b(C1853a c1853a) {
        boolean z3;
        int i6 = c1853a.f13842f;
        int i7 = 0;
        if (i6 != -1) {
            if (i6 != 17) {
                if (i6 != 35) {
                    if (i6 != 842094169) {
                        throw new C1373a("Unsupported image format", 13);
                    }
                    v.g(null);
                    throw null;
                }
                Image.Plane[] b6 = c1853a.b();
                v.g(b6);
                int i8 = c1853a.f13839c;
                int i9 = c1853a.f13840d;
                int i10 = i8 * i9;
                int i11 = i10 / 4;
                byte[] bArr = new byte[i11 + i11 + i10];
                ByteBuffer buffer = b6[1].getBuffer();
                ByteBuffer buffer2 = b6[2].getBuffer();
                int position = buffer2.position();
                int limit = buffer.limit();
                buffer2.position(position + 1);
                buffer.limit(limit - 1);
                int i12 = (i10 + i10) / 4;
                if (buffer2.remaining() == i12 - 2 && buffer2.compareTo(buffer) == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                buffer2.position(position);
                buffer.limit(limit);
                if (z3) {
                    b6[0].getBuffer().get(bArr, 0, i10);
                    ByteBuffer buffer3 = b6[1].getBuffer();
                    b6[2].getBuffer().get(bArr, i10, 1);
                    buffer3.get(bArr, i10 + 1, i12 - 1);
                } else {
                    C(b6[0], i8, i9, bArr, 0, 1);
                    C(b6[1], i8, i9, bArr, i10 + 1, 2);
                    C(b6[2], i8, i9, bArr, i10, 2);
                }
                return ByteBuffer.wrap(bArr);
            }
            v.g(null);
            throw null;
        }
        Bitmap bitmap = c1853a.f13837a;
        v.g(bitmap);
        if (Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
            bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, bitmap.isMutable());
        }
        Bitmap bitmap2 = bitmap;
        int width = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        int i13 = width * height;
        int[] iArr = new int[i13];
        bitmap2.getPixels(iArr, 0, width, 0, 0, width, height);
        int ceil = (int) Math.ceil(height / 2.0d);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((ceil + ceil) * ((int) Math.ceil(width / 2.0d))) + i13);
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < height) {
            int i17 = i7;
            while (i17 < width) {
                int i18 = iArr[i16];
                int i19 = i18 >> 16;
                int i20 = i18 >> 8;
                int i21 = i18 & 255;
                int i22 = i15 + 1;
                int i23 = i19 & 255;
                int i24 = i20 & 255;
                allocateDirect.put(i15, (byte) Math.min(255, ((((i21 * 25) + ((i24 * 129) + (i23 * 66))) + RecognitionOptions.ITF) >> 8) + 16));
                if (i14 % 2 == 0 && i16 % 2 == 0) {
                    int i25 = ((((i23 * 112) - (i24 * 94)) - (i21 * 18)) + RecognitionOptions.ITF) >> 8;
                    int i26 = ((((i23 * (-38)) - (i24 * 74)) + (i21 * 112)) + RecognitionOptions.ITF) >> 8;
                    int i27 = i25 + RecognitionOptions.ITF;
                    int i28 = i26 + RecognitionOptions.ITF;
                    int i29 = i13 + 1;
                    allocateDirect.put(i13, (byte) Math.min(255, i27));
                    i13 += 2;
                    allocateDirect.put(i29, (byte) Math.min(255, i28));
                }
                i16++;
                i17++;
                i15 = i22;
            }
            i14++;
            i7 = 0;
        }
        return allocateDirect;
    }

    public static Notification.Builder c(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    public static Icon d(Bitmap bitmap) {
        return Icon.createWithAdaptiveBitmap(bitmap);
    }

    public static float e(Location location) {
        return location.getBearingAccuracyDegrees();
    }

    public static float f(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHorizontalScrollFactor();
    }

    public static float g(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledVerticalScrollFactor();
    }

    public static float h(Location location) {
        return location.getSpeedAccuracyMetersPerSecond();
    }

    public static float i(Location location) {
        return location.getVerticalAccuracyMeters();
    }

    public static boolean j(Location location) {
        return location.hasBearingAccuracy();
    }

    public static boolean k(Location location) {
        return location.hasSpeedAccuracy();
    }

    public static boolean l(Location location) {
        return location.hasVerticalAccuracy();
    }

    public static synchronized boolean m(Context context) {
        Boolean bool;
        synchronized (a.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = f897a;
            if (context2 != null && (bool = f898b) != null && context2 == applicationContext) {
                return bool.booleanValue();
            }
            f898b = null;
            if (C2.b.a()) {
                f898b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
            } else {
                try {
                    context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                    f898b = Boolean.TRUE;
                } catch (ClassNotFoundException unused) {
                    f898b = Boolean.FALSE;
                }
            }
            f897a = applicationContext;
            return f898b.booleanValue();
        }
    }

    public static boolean n(File file, File file2) {
        try {
            Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public static void o(CameraCaptureSession.StateCallback stateCallback, CameraCaptureSession cameraCaptureSession) {
        stateCallback.onCaptureQueueEmpty(cameraCaptureSession);
    }

    public static void p(RemoteInput.Builder builder, String str) {
        builder.setAllowDataType(str, true);
    }

    public static void q(MenuItem menuItem, char c6, int i6) {
        menuItem.setAlphabeticShortcut(c6, i6);
    }

    public static void r(Notification.Builder builder) {
        builder.setBadgeIconType(0);
    }

    public static void s(Notification.Builder builder, boolean z3) {
        builder.setColorized(z3);
    }

    public static void t(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setContentDescription(charSequence);
    }

    public static void u(Notification.Builder builder, int i6) {
        builder.setGroupAlertBehavior(i6);
    }

    public static void v(MenuItem menuItem, ColorStateList colorStateList) {
        menuItem.setIconTintList(colorStateList);
    }

    public static void w(MenuItem menuItem, PorterDuff.Mode mode) {
        menuItem.setIconTintMode(mode);
    }

    public static void x(MenuItem menuItem, char c6, int i6) {
        menuItem.setNumericShortcut(c6, i6);
    }

    public static void y(Notification.Builder builder) {
        builder.setSettingsText(null);
    }

    public static void z(Notification.Builder builder, String str) {
        builder.setShortcutId(str);
    }
}
