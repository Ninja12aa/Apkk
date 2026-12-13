package y0;

import android.os.Message;
import java.util.ArrayList;

/* renamed from: y0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1524s {

    /* renamed from: a, reason: collision with root package name */
    public Message f17724a;

    public final void a() {
        this.f17724a = null;
        ArrayList arrayList = C1525t.f17725b;
        synchronized (arrayList) {
            if (arrayList.size() < 50) {
                arrayList.add(this);
            }
        }
    }

    public final void b() {
        Message message = this.f17724a;
        message.getClass();
        message.sendToTarget();
        a();
    }
}
