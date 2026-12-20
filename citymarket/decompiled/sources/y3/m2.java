package y3;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.drawable.Icon;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class m2 implements u3.z {

    /* renamed from: a, reason: collision with root package name */
    private final Context f36292a;

    /* renamed from: b, reason: collision with root package name */
    private final ShortcutManager f36293b;

    public m2(Context context) {
        Object systemService;
        aa.k.f(context, "mAppContext");
        this.f36292a = context;
        systemService = context.getSystemService((Class<Object>) b2.a());
        this.f36293b = d2.a(systemService);
    }

    private final Intent b(String str, String str2, String str3) {
        Intent b10 = com.genexus.android.core.activities.d0.b(this.f36292a, str, str3, str2, true);
        aa.k.e(b10, "createNotificationAction…k, shortcutsObject, true)");
        return b10;
    }

    private final ShortcutInfo c(String str, String str2, String str3, String str4, String str5, String str6) {
        Icon createWithResource;
        ShortcutInfo.Builder shortLabel;
        ShortcutInfo.Builder icon;
        ShortcutInfo.Builder intent;
        ShortcutInfo build;
        createWithResource = Icon.createWithResource(this.f36292a, u3.g0.f34471p.f(str2, "drawable"));
        aa.k.e(createWithResource, "createWithResource(mAppC…d(imageName, \"drawable\"))");
        Intent b10 = b(str5, str4, str6);
        c2.a();
        shortLabel = l2.a(this.f36292a, str3).setShortLabel(str);
        icon = shortLabel.setIcon(createWithResource);
        intent = icon.setIntent(b10);
        build = intent.build();
        aa.k.e(build, "Builder(mAppContext, id)…ent)\n            .build()");
        return build;
    }

    @Override // u3.z
    public void a(e3.g gVar) {
        ArrayList arrayList = new ArrayList();
        aa.k.c(gVar);
        Iterator it = gVar.A().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            e3.f fVar = (e3.f) it.next();
            if (arrayList.size() == 5) {
                u3.g0.f34465j.d("More than five shortcuts have been declared but only the first five will be used.");
                break;
            }
            String T0 = fVar.T0();
            String P0 = fVar.P0();
            String name = fVar.getName();
            String name2 = fVar.O0().getName();
            String Y = fVar.Y();
            String Y2 = gVar.Y();
            aa.k.e(T0, "title");
            aa.k.e(P0, "imageName");
            arrayList.add(c(T0, P0, name, Y2, name2, Y));
        }
        d();
        ShortcutManager shortcutManager = this.f36293b;
        if (shortcutManager == null) {
            return;
        }
        shortcutManager.setDynamicShortcuts(arrayList);
    }

    public void d() {
        ShortcutManager shortcutManager = this.f36293b;
        if (shortcutManager != null) {
            shortcutManager.removeAllDynamicShortcuts();
        }
    }
}
