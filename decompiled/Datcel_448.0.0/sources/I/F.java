package I;

import android.app.Notification;
import android.graphics.drawable.Icon;
import java.util.List;

/* loaded from: classes.dex */
public abstract class F {
    public static void a(Notification.ProgressStyle progressStyle, int i9) {
        progressStyle.setProgress(i9);
    }

    public static void b(Notification.ProgressStyle progressStyle, Icon icon) {
        progressStyle.setProgressEndIcon(icon);
    }

    public static void c(Notification.ProgressStyle progressStyle, boolean z8) {
        progressStyle.setProgressIndeterminate(z8);
    }

    public static void d(Notification.ProgressStyle progressStyle, List<G> list) {
        for (G g2 : list) {
            progressStyle.addProgressPoint(new Notification.ProgressStyle.Point(g2.f2878a).setColor(g2.f2880c).setId(g2.f2879b));
        }
    }

    public static void e(Notification.ProgressStyle progressStyle, List<H> list) {
        for (H h9 : list) {
            progressStyle.addProgressSegment(new Notification.ProgressStyle.Segment(h9.f2881a).setColor(h9.f2883c).setId(h9.f2882b));
        }
    }

    public static void f(Notification.ProgressStyle progressStyle, Icon icon) {
        progressStyle.setProgressStartIcon(icon);
    }

    public static void g(Notification.ProgressStyle progressStyle, Icon icon) {
        progressStyle.setProgressTrackerIcon(icon);
    }

    public static void h(Notification.ProgressStyle progressStyle, boolean z8) {
        progressStyle.setStyledByProgress(z8);
    }
}
