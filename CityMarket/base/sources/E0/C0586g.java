package E0;

import android.content.Context;
import android.view.VelocityTracker;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: E0.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DifferentialMotionFlingController.java */
/* JADX INFO: loaded from: classes.dex */
public class C0586g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0587h f1582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f1583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f1584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public VelocityTracker f1585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1589i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f1590j;

    /* JADX INFO: renamed from: E0.g$a */
    /* JADX INFO: compiled from: DifferentialMotionFlingController.java */
    public interface a {
    }

    /* JADX INFO: renamed from: E0.g$b */
    /* JADX INFO: compiled from: DifferentialMotionFlingController.java */
    public interface b {
    }

    public C0586g(@NonNull Context context, @NonNull InterfaceC0587h interfaceC0587h) {
        this(context, interfaceC0587h, new B.l(3), new E.z(1));
    }

    public C0586g(Context context, InterfaceC0587h interfaceC0587h, b bVar, a aVar) {
        this.f1587g = -1;
        this.f1588h = -1;
        this.f1589i = -1;
        this.f1590j = new int[]{Integer.MAX_VALUE, 0};
        this.f1581a = context;
        this.f1582b = interfaceC0587h;
        this.f1583c = bVar;
        this.f1584d = aVar;
    }
}
