package k0;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: c, reason: collision with root package name */
    public static String f10450c;

    /* renamed from: f, reason: collision with root package name */
    public static q f10453f;

    /* renamed from: a, reason: collision with root package name */
    public final NotificationManager f10454a;

    /* renamed from: b, reason: collision with root package name */
    public static final Object f10449b = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static HashSet f10451d = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    public static final Object f10452e = new Object();

    public r(Context context) {
        this.f10454a = (NotificationManager) context.getSystemService("notification");
    }
}
