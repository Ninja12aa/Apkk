package v5;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public String f12242a;

    /* renamed from: d, reason: collision with root package name */
    public String f12245d;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f12247f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f12248g;

    /* renamed from: h, reason: collision with root package name */
    public String f12249h;

    /* renamed from: b, reason: collision with root package name */
    public String f12243b = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    /* renamed from: c, reason: collision with root package name */
    public String f12244c = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    /* renamed from: e, reason: collision with root package name */
    public int f12246e = -1;

    public c() {
        ArrayList arrayList = new ArrayList();
        this.f12247f = arrayList;
        arrayList.add(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
    }

    public final int a() {
        int i5 = this.f12246e;
        if (i5 != -1) {
            return i5;
        }
        String str = this.f12242a;
        l.c(str);
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0089, code lost:
    
        if (r1 != r3) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v5.c.toString():java.lang.String");
    }
}
