package j4;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import x3.v;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public String f29525a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f29526b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f29527c;

    /* renamed from: d, reason: collision with root package name */
    public final List f29528d;

    public b() {
        this(false);
    }

    public b(String str) {
        this(str, false);
    }

    public b(String str, boolean z10) {
        this.f29525a = v.d(str) ? str : UUID.randomUUID().toString();
        this.f29528d = new ArrayList();
        this.f29526b = true;
        this.f29527c = z10;
    }

    public b(boolean z10) {
        this("", z10);
    }
}
