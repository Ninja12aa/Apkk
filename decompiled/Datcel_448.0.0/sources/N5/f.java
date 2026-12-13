package N5;

import Q4.i;
import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.apache.tika.utils.StringUtils;
import org.json.JSONObject;
import s3.k;

/* loaded from: classes.dex */
public final class f extends d {
    public final /* synthetic */ int m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f4764n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar, i iVar, Uri uri, int i9) {
        super(kVar, iVar);
        this.m = i9;
        switch (i9) {
            case 1:
                super(kVar, iVar);
                this.f4764n = uri;
                q("X-Goog-Upload-Protocol", "resumable");
                q("X-Goog-Upload-Command", "query");
                break;
            default:
                this.f4764n = uri;
                q("X-Goog-Upload-Protocol", "resumable");
                q("X-Goog-Upload-Command", "cancel");
                break;
        }
    }

    @Override // N5.c
    public final String d() {
        switch (this.m) {
        }
        return "POST";
    }

    @Override // N5.c
    public JSONObject e() {
        switch (this.m) {
            case 2:
                return (JSONObject) this.f4764n;
            default:
                return super.e();
        }
    }

    @Override // N5.c
    public Map h() {
        switch (this.m) {
            case 2:
                HashMap hashMap = new HashMap();
                String path = ((Uri) this.f4753b.f16023d).getPath();
                if (path == null) {
                    path = StringUtils.EMPTY;
                } else if (path.startsWith("/")) {
                    path = path.substring(1);
                }
                hashMap.put("name", path);
                hashMap.put("uploadType", "resumable");
                return hashMap;
            default:
                return super.h();
        }
    }

    @Override // N5.c
    public final Uri k() {
        switch (this.m) {
            case 0:
                return (Uri) this.f4764n;
            case 1:
                return (Uri) this.f4764n;
            default:
                k kVar = this.f4753b;
                String authority = ((Uri) kVar.f16023d).getAuthority();
                Uri.Builder buildUpon = ((Uri) kVar.f16021b).buildUpon();
                buildUpon.appendPath("b");
                buildUpon.appendPath(authority);
                buildUpon.appendPath("o");
                return buildUpon.build();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar, i iVar, JSONObject jSONObject, String str) {
        super(kVar, iVar);
        this.m = 2;
        this.f4764n = jSONObject;
        if (TextUtils.isEmpty(str)) {
            this.f4752a = new IllegalArgumentException("mContentType is null or empty");
        }
        q("X-Goog-Upload-Protocol", "resumable");
        q("X-Goog-Upload-Command", "start");
        q("X-Goog-Upload-Header-Content-Type", str);
    }
}
