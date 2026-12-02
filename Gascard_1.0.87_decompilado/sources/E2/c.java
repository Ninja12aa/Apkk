package E2;

import android.content.Context;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static final c f900b;

    /* renamed from: a, reason: collision with root package name */
    public b f901a;

    /* JADX WARN: Type inference failed for: r0v0, types: [E2.c, java.lang.Object] */
    static {
        ?? obj = new Object();
        obj.f901a = null;
        f900b = obj;
    }

    public static b a(Context context) {
        b bVar;
        c cVar = f900b;
        synchronized (cVar) {
            try {
                if (cVar.f901a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    cVar.f901a = new b(context);
                }
                bVar = cVar.f901a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }
}
