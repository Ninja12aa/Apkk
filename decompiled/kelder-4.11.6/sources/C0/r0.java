package C0;

import android.os.FileObserver;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class r0 extends FileObserver {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f718b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f719c = new LinkedHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f720a;

    public r0(String str) {
        super(str, 128);
        this.f720a = new CopyOnWriteArrayList();
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i5, String str) {
        Iterator it = this.f720a.iterator();
        while (it.hasNext()) {
            ((R4.l) it.next()).invoke(str);
        }
    }
}
