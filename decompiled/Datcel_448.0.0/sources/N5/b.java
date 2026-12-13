package N5;

import Q4.i;
import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.apache.tika.utils.StringUtils;
import s3.k;

/* loaded from: classes.dex */
public final class b extends c {
    public final Integer m;

    /* renamed from: n, reason: collision with root package name */
    public final String f4750n;

    public b(k kVar, i iVar, Integer num, String str) {
        super(kVar, iVar);
        this.m = num;
        this.f4750n = str;
    }

    @Override // N5.c
    public final String d() {
        return "GET";
    }

    @Override // N5.c
    public final Map h() {
        HashMap hashMap = new HashMap();
        String path = ((Uri) this.f4753b.f16023d).getPath();
        if (path == null) {
            path = StringUtils.EMPTY;
        } else if (path.startsWith("/")) {
            path = path.substring(1);
        }
        if (!path.isEmpty()) {
            hashMap.put("prefix", path.concat("/"));
        }
        hashMap.put("delimiter", "/");
        Integer num = this.m;
        if (num != null) {
            hashMap.put("maxResults", Integer.toString(num.intValue()));
        }
        String str = this.f4750n;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("pageToken", str);
        }
        return hashMap;
    }

    @Override // N5.c
    public final Uri k() {
        k kVar = this.f4753b;
        return Uri.parse(((Uri) kVar.f16021b) + "/b/" + ((Uri) kVar.f16023d).getAuthority() + "/o");
    }
}
