package O1;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.k;
import pub.devrel.easypermissions.AppSettingsDialogHolderActivity;

/* loaded from: classes.dex */
public final class a implements d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4973a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4974b;

    public a(e registry) {
        k.f(registry, "registry");
        this.f4974b = new LinkedHashSet();
        registry.g("androidx.savedstate.Restarter", this);
    }

    @Override // O1.d
    public final Bundle a() {
        switch (this.f4973a) {
            case 0:
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("classes_to_restore", new ArrayList<>((LinkedHashSet) this.f4974b));
                return bundle;
            default:
                Bundle bundle2 = new Bundle();
                ((AppSettingsDialogHolderActivity) this.f4974b).r().getClass();
                return bundle2;
        }
    }

    public a(AppSettingsDialogHolderActivity appSettingsDialogHolderActivity) {
        this.f4974b = appSettingsDialogHolderActivity;
    }
}
