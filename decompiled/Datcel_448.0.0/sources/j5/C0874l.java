package j5;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import u7.AbstractC1330t;

/* renamed from: j5.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0874l {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f13400a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public List f13401b;

    public final String a(String str) {
        StringBuilder c3 = B.j.c(str, "<value>: ");
        c3.append(this.f13401b);
        c3.append("\n");
        String sb = c3.toString();
        HashMap hashMap = this.f13400a;
        if (hashMap.isEmpty()) {
            return AbstractC1330t.d(sb, str, "<empty>");
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            StringBuilder c9 = B.j.c(sb, str);
            c9.append(entry.getKey());
            c9.append(":\n");
            c9.append(((C0874l) entry.getValue()).a(str + "\t"));
            c9.append("\n");
            sb = c9.toString();
        }
        return sb;
    }
}
