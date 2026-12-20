package p3;

import java.util.HashMap;
import u3.g0;

/* loaded from: classes.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    private HashMap f32624a = new HashMap();

    public String a() {
        if (this.f32624a.containsKey("background_color")) {
            return (String) this.f32624a.get("background_color");
        }
        return null;
    }

    public String b() {
        if (this.f32624a.containsKey("background_image")) {
            return (String) this.f32624a.get("background_image");
        }
        return null;
    }

    public String c() {
        if (this.f32624a.containsKey("color")) {
            return (String) this.f32624a.get("color");
        }
        return null;
    }

    public void d(String str, String str2) {
        if (g0.f34473r.i(str2)) {
            this.f32624a.put(str, str2);
        } else {
            this.f32624a.remove(str);
        }
    }
}
