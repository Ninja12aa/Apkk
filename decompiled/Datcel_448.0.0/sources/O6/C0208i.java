package O6;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* renamed from: O6.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0208i {

    /* renamed from: a, reason: collision with root package name */
    public String f5092a;

    /* renamed from: b, reason: collision with root package name */
    public String f5093b;

    /* renamed from: c, reason: collision with root package name */
    public List f5094c;

    /* renamed from: d, reason: collision with root package name */
    public String f5095d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f5096e;

    /* renamed from: f, reason: collision with root package name */
    public String f5097f;

    /* renamed from: g, reason: collision with root package name */
    public D0.n f5098g;

    /* renamed from: h, reason: collision with root package name */
    public int f5099h;

    /* renamed from: i, reason: collision with root package name */
    public int f5100i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f5101j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f5102k;

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("initial_route", this.f5095d);
        bundle.putBoolean("handle_deeplinking", this.f5096e);
        bundle.putString("app_bundle_path", this.f5097f);
        bundle.putString("dart_entrypoint", this.f5092a);
        bundle.putString("dart_entrypoint_uri", this.f5093b);
        bundle.putStringArrayList("dart_entrypoint_args", this.f5094c != null ? new ArrayList<>(this.f5094c) : null);
        D0.n nVar = this.f5098g;
        if (nVar != null) {
            HashSet hashSet = (HashSet) nVar.f1314b;
            bundle.putStringArray("initialization_args", (String[]) hashSet.toArray(new String[hashSet.size()]));
        }
        int i9 = this.f5099h;
        bundle.putString("flutterview_render_mode", i9 != 0 ? B2.v.r(i9) : "surface");
        int i10 = this.f5100i;
        bundle.putString("flutterview_transparency_mode", i10 != 0 ? B2.v.s(i10) : "transparent");
        bundle.putBoolean("should_attach_engine_to_activity", true);
        bundle.putBoolean("destroy_engine_with_fragment", true);
        bundle.putBoolean("should_automatically_handle_on_back_pressed", this.f5101j);
        bundle.putBoolean("should_delay_first_android_view_draw", this.f5102k);
        return bundle;
    }
}
