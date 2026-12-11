package K3;

import android.content.Context;
import com.google.firebase.components.Component;
import com.google.firebase.components.Dependency;
import java.util.UUID;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: b, reason: collision with root package name */
    public static final Component f2292b = Component.builder(k.class).add(Dependency.required((Class<?>) h.class)).add(Dependency.required((Class<?>) Context.class)).factory(new H3.a(8)).build();

    /* renamed from: a, reason: collision with root package name */
    public final Context f2293a;

    public k(Context context) {
        this.f2293a = context;
    }

    public final synchronized String a() {
        String string = this.f2293a.getSharedPreferences("com.google.mlkit.internal", 0).getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String uuid = UUID.randomUUID().toString();
        this.f2293a.getSharedPreferences("com.google.mlkit.internal", 0).edit().putString("ml_sdk_instance_id", uuid).apply();
        return uuid;
    }
}
