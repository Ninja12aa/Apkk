package G0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f2335a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2336b;

    /* renamed from: c, reason: collision with root package name */
    public final List f2337c;

    /* renamed from: d, reason: collision with root package name */
    public final List f2338d;

    public h(String str, long j9, ArrayList arrayList, List list) {
        this.f2335a = str;
        this.f2336b = j9;
        this.f2337c = Collections.unmodifiableList(arrayList);
        this.f2338d = Collections.unmodifiableList(list);
    }
}
