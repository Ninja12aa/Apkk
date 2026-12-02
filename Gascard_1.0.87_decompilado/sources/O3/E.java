package O3;

import H.C0079i;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class E {

    /* renamed from: b, reason: collision with root package name */
    public static WeakReference f3165b;

    /* renamed from: a, reason: collision with root package name */
    public C0079i f3166a;

    public final synchronized D a() {
        String str;
        D d6;
        C0079i c0079i = this.f3166a;
        synchronized (((ArrayDeque) c0079i.f1329Q)) {
            str = (String) ((ArrayDeque) c0079i.f1329Q).peek();
        }
        Pattern pattern = D.f3161d;
        d6 = null;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("!", -1);
            if (split.length == 2) {
                d6 = new D(split[0], split[1]);
            }
        }
        return d6;
    }
}
