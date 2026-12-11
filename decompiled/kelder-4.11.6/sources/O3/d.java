package O3;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f2822a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f2823b;

    /* renamed from: c, reason: collision with root package name */
    public final Point[] f2824c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2825d;

    public d(String str, Rect rect, List list, String str2) {
        this.f2822a = str;
        this.f2823b = new Rect(rect);
        Point[] pointArr = new Point[list.size()];
        for (int i5 = 0; i5 < list.size(); i5++) {
            pointArr[i5] = new Point((Point) list.get(i5));
        }
        this.f2824c = pointArr;
        this.f2825d = str2;
    }

    public final String a() {
        String str = this.f2822a;
        return str == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : str;
    }
}
