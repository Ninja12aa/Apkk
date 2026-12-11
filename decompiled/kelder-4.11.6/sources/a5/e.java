package a5;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.regex.Matcher;

/* loaded from: classes.dex */
public final class e extends G4.e {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ U.g f5280S;

    public e(U.g gVar) {
        this.f5280S = gVar;
    }

    @Override // G4.e
    public final int a() {
        return ((Matcher) this.f5280S.f3121T).groupCount() + 1;
    }

    @Override // G4.e, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof String) {
            return super.contains((String) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        String group = ((Matcher) this.f5280S.f3121T).group(i5);
        return group == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : group;
    }

    @Override // G4.e, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof String) {
            return super.indexOf((String) obj);
        }
        return -1;
    }

    @Override // G4.e, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof String) {
            return super.lastIndexOf((String) obj);
        }
        return -1;
    }
}
