package p050d2;

import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Map;

/* JADX INFO: compiled from: AndroidIconResource.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26380b;

    private a(String str, String str2) {
        this.f26379a = str;
        this.f26380b = str2;
    }

    public static a a(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new a((String) map.get(Constants.NAME), (String) map.get("defType"));
    }
}
