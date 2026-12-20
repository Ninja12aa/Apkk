package p238p0;

import android.app.AlarmManager;
import android.app.PendingIntent;

/* JADX INFO: renamed from: p0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AlarmManagerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class C3151h {
    private C3151h() {
    }

    public static void a(AlarmManager alarmManager, int i10, long j10, PendingIntent pendingIntent) {
        alarmManager.setAndAllowWhileIdle(i10, j10, pendingIntent);
    }

    public static void b(AlarmManager alarmManager, int i10, long j10, PendingIntent pendingIntent) {
        alarmManager.setExactAndAllowWhileIdle(i10, j10, pendingIntent);
    }
}
