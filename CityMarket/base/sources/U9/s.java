package U9;

import com.onesignal.features.FeatureActivationMode;
import com.onesignal.features.FeatureFlag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartupFlags.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class s {
    @NotNull
    public static final LinkedHashSet a(@NotNull Collection remoteKeys) {
        Intrinsics.checkNotNullParameter(remoteKeys, "remoteKeys");
        HashSet hashSet = new HashSet();
        Iterator it = remoteKeys.iterator();
        while (it.hasNext()) {
            hashSet.add(b.a((String) it.next()));
        }
        p092fd.a<FeatureFlag> entries = FeatureFlag.getEntries();
        ArrayList arrayList = new ArrayList();
        for (FeatureFlag featureFlag : entries) {
            FeatureFlag featureFlag2 = featureFlag;
            if (featureFlag2.getActivationMode() == FeatureActivationMode.APP_STARTUP && hashSet.contains(featureFlag2.getKey())) {
                arrayList.add(featureFlag);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(((FeatureFlag) it2.next()).getKey());
        }
        return linkedHashSet;
    }
}
