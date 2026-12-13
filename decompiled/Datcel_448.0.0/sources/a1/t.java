package a1;

import android.net.Uri;
import java.util.Map;

/* loaded from: classes.dex */
public interface t {
    q[] d();

    default q[] e(Uri uri, Map map) {
        return d();
    }
}
