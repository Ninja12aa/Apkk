package G0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f2293a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2294b;

    /* renamed from: c, reason: collision with root package name */
    public final List f2295c;

    /* renamed from: d, reason: collision with root package name */
    public final List f2296d;

    /* renamed from: e, reason: collision with root package name */
    public final List f2297e;

    /* renamed from: f, reason: collision with root package name */
    public final List f2298f;

    public a(long j9, int i9, ArrayList arrayList, List list, List list2, List list3) {
        this.f2293a = j9;
        this.f2294b = i9;
        this.f2295c = Collections.unmodifiableList(arrayList);
        this.f2296d = Collections.unmodifiableList(list);
        this.f2297e = Collections.unmodifiableList(list2);
        this.f2298f = Collections.unmodifiableList(list3);
    }
}
