package m3;

import android.content.Context;
import com.appsflyer.AppsFlyerProperties;
import e3.z;
import u3.g0;
import u3.q;

/* loaded from: classes.dex */
public class j implements l3.h {

    /* renamed from: a, reason: collision with root package name */
    private final Context f30997a;

    /* renamed from: b, reason: collision with root package name */
    private final z f30998b;

    public j(Context context, z zVar) {
        this.f30997a = context;
        this.f30998b = zVar;
    }

    @Override // l3.h
    public void a() {
        q qVar;
        String str;
        t3.b c10 = l3.i.c(this.f30997a, AppsFlyerProperties.APP_ID);
        if (c10 != null) {
            String string = c10.getString("id");
            if (string != null) {
                this.f30998b.l0(string);
            } else {
                g0.f34465j.c("Invalid 'id' field in appid metadata");
            }
            int k10 = c10.k("servertype");
            if (k10 != 0) {
                this.f30998b.E0(k10, c10.getString("packagename"));
                return;
            } else {
                qVar = g0.f34465j;
                str = "Invalid 'ServerType' field in appid metadata";
            }
        } else {
            qVar = g0.f34465j;
            str = "Could not parse 'appid' metadata";
        }
        qVar.c(str);
    }
}
