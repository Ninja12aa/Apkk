package c0;

import android.app.Notification;
import android.graphics.drawable.Icon;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c0.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0742A {
    public static void a(Notification.ProgressStyle progressStyle, int i6) {
        progressStyle.setProgress(i6);
    }

    public static void b(Notification.ProgressStyle progressStyle, Icon icon) {
        progressStyle.setProgressEndIcon(icon);
    }

    public static void c(Notification.ProgressStyle progressStyle, boolean z3) {
        progressStyle.setProgressIndeterminate(z3);
    }

    public static void d(Notification.ProgressStyle progressStyle, List<C0743B> list) {
        for (C0743B c0743b : list) {
            progressStyle.addProgressPoint(new Notification.ProgressStyle.Point(c0743b.f6275a).setColor(c0743b.f6277c).setId(c0743b.f6276b));
        }
    }

    public static void e(Notification.ProgressStyle progressStyle, List<C0744C> list) {
        for (C0744C c0744c : list) {
            progressStyle.addProgressSegment(new Notification.ProgressStyle.Segment(c0744c.f6278a).setColor(c0744c.f6280c).setId(c0744c.f6279b));
        }
    }

    public static void f(Notification.ProgressStyle progressStyle, Icon icon) {
        progressStyle.setProgressStartIcon(icon);
    }

    public static void g(Notification.ProgressStyle progressStyle, Icon icon) {
        progressStyle.setProgressTrackerIcon(icon);
    }

    public static void h(Notification.ProgressStyle progressStyle, boolean z3) {
        progressStyle.setStyledByProgress(z3);
    }
}
