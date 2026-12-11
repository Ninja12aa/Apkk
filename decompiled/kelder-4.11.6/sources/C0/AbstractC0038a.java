package C0;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.location.Location;
import android.view.MenuItem;
import android.view.ViewConfiguration;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/* renamed from: C0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0038a {
    public static Notification.Builder a(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    public static void b(NotificationManager notificationManager, NotificationChannel notificationChannel) {
        notificationManager.createNotificationChannel(notificationChannel);
    }

    public static Icon c(Bitmap bitmap) {
        return Icon.createWithAdaptiveBitmap(bitmap);
    }

    public static float d(Location location) {
        return location.getBearingAccuracyDegrees();
    }

    public static float e(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHorizontalScrollFactor();
    }

    public static float f(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledVerticalScrollFactor();
    }

    public static float g(Location location) {
        return location.getSpeedAccuracyMetersPerSecond();
    }

    public static float h(Location location) {
        return location.getVerticalAccuracyMeters();
    }

    public static boolean i(Location location) {
        return location.hasBearingAccuracy();
    }

    public static boolean j(Location location) {
        return location.hasSpeedAccuracy();
    }

    public static boolean k(Location location) {
        return location.hasVerticalAccuracy();
    }

    public static boolean l(File file, File file2) {
        try {
            Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public static Intent m(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return context.registerReceiver(broadcastReceiver, intentFilter, null, null, 0);
    }

    public static Intent n(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return context.registerReceiver(broadcastReceiver, intentFilter, null, null, 2);
    }

    public static void o(MenuItem menuItem, char c6, int i5) {
        menuItem.setAlphabeticShortcut(c6, i5);
    }

    public static void p(Notification.Builder builder) {
        builder.setBadgeIconType(0);
    }

    public static void q(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setContentDescription(charSequence);
    }

    public static void r(Notification.Builder builder) {
        builder.setGroupAlertBehavior(0);
    }

    public static void s(MenuItem menuItem, ColorStateList colorStateList) {
        menuItem.setIconTintList(colorStateList);
    }

    public static void t(MenuItem menuItem, PorterDuff.Mode mode) {
        menuItem.setIconTintMode(mode);
    }

    public static void u(MenuItem menuItem, char c6, int i5) {
        menuItem.setNumericShortcut(c6, i5);
    }

    public static void v(Notification.Builder builder) {
        builder.setSettingsText(null);
    }

    public static void w(Notification.Builder builder) {
        builder.setShortcutId(null);
    }

    public static void x(Notification.Builder builder) {
        builder.setTimeoutAfter(0L);
    }

    public static void y(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setTooltipText(charSequence);
    }
}
