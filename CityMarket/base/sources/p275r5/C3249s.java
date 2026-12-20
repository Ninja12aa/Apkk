package p275r5;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;

/* JADX INFO: renamed from: r5.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3249s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f35646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35647b;

    public C3249s(@NonNull Context context) {
        C3247p.h(context);
        Resources resources = context.getResources();
        this.f35646a = resources;
        this.f35647b = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public final String a(@NonNull String str) {
        String str2 = this.f35647b;
        Resources resources = this.f35646a;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }
}
