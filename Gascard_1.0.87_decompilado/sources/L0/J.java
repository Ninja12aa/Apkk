package L0;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class J implements t1.y {

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f1764a;

    @Override // t1.y
    public void a(String str, String str2) {
        G5.i.f("value", str2);
        this.f1764a.add(String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{str, URLEncoder.encode(str2, "UTF-8")}, 2)));
    }
}
