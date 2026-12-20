package U9;

import com.onesignal.features.FeatureActivationMode;
import com.onesignal.features.FeatureFlag;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.I;
import p174kotlin.collections.O;

/* JADX INFO: compiled from: FeatureManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LU9/g;", "", "<init>", "()V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final o f8356a = new o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public Object f8357b = I.f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public Object f8359d;

    /* JADX INFO: compiled from: FeatureManager.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8360a;

        static {
            int[] iArr = new int[FeatureActivationMode.values().length];
            try {
                iArr[FeatureActivationMode.IMMEDIATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FeatureActivationMode.APP_STARTUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8360a = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Object, java.util.Set] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.Map] */
    public final ArrayList a(List list, boolean z10, List list2, boolean z11) {
        HashSet hashSet = new HashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            hashSet.add(b.a((String) it.next()));
        }
        HashSet hashSet2 = new HashSet();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            hashSet2.add(b.a((String) it2.next()));
        }
        LinkedHashSet linkedHashSetF = O.f(hashSet2, hashSet);
        ?? r12 = this.f8359d;
        LinkedHashMap linkedHashMapQ = I.q(this.f8357b);
        ArrayList arrayList = new ArrayList();
        Iterator<FeatureFlag> it3 = FeatureFlag.getEntries().iterator();
        while (true) {
            boolean z12 = true;
            if (!it3.hasNext()) {
                this.f8357b = linkedHashMapQ;
                this.f8358c = true;
                return arrayList;
            }
            FeatureFlag next = it3.next();
            boolean zIsEnabledIn = next.isEnabledIn(linkedHashSetF);
            int i10 = a.f8360a[next.getActivationMode().ordinal()];
            if (i10 == 1) {
                linkedHashMapQ.put(next, Boolean.valueOf(zIsEnabledIn));
            } else if (i10 == 2) {
                boolean zContainsKey = linkedHashMapQ.containsKey(next);
                if (z11 || !zContainsKey || (z10 && !this.f8358c)) {
                    if (r12 == 0) {
                        z12 = zIsEnabledIn;
                    } else if (!r12.contains(next.getKey()) && !hashSet.contains(next.getKey())) {
                        z12 = false;
                    }
                    linkedHashMapQ.put(next, Boolean.valueOf(z12));
                    if (z12 != zIsEnabledIn) {
                        arrayList.add(new U9.a(next.getKey(), zIsEnabledIn, z12));
                    }
                } else {
                    Boolean bool = (Boolean) linkedHashMapQ.get(next);
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    if (zBooleanValue != zIsEnabledIn) {
                        arrayList.add(new U9.a(next.getKey(), zIsEnabledIn, zBooleanValue));
                    }
                }
            }
        }
    }
}
