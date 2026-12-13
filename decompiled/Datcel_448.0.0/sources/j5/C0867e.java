package j5;

import g5.C0764g;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import q2.x;

/* renamed from: j5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0867e implements InterfaceC0868f, x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f13390a;

    @Override // q2.x
    public void a(String str, String value) {
        kotlin.jvm.internal.k.f(value, "value");
        this.f13390a.add(String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{str, URLEncoder.encode(value, "UTF-8")}, 2)));
    }

    @Override // j5.InterfaceC0868f
    public Object e(C0764g c0764g, Object obj, Object obj2) {
        this.f13390a.add(obj);
        return null;
    }
}
