package com.google.mlkit.vision.common.internal;

import N7.b;
import androidx.annotation.NonNull;
import com.google.mlkit.common.sdkinternal.ClientPriority;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public class MultiFlavorDetectorCreator {
    private final Map zza = new HashMap();

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
    public interface DetectorCreator<DetectorT extends MultiFlavorDetector, OptionsT extends DetectorOptions<DetectorT>> {
        @NonNull
        DetectorT create(@NonNull OptionsT optionst);
    }

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
    public interface DetectorOptions<DetectorT> {
    }

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
    public interface MultiFlavorDetector {
    }

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
    public static class Registration {
        private final Class zza;
        private final b zzb;

        @ClientPriority
        private final int zzc;

        public <DetectorT extends MultiFlavorDetector, OptionsT extends DetectorOptions<DetectorT>> Registration(@NonNull Class<? extends OptionsT> cls, @NonNull b<? extends DetectorCreator<DetectorT, OptionsT>> bVar) {
            this(cls, bVar, 100);
        }

        public <DetectorT extends MultiFlavorDetector, OptionsT extends DetectorOptions<DetectorT>> Registration(@NonNull Class<? extends OptionsT> cls, @NonNull b<? extends DetectorCreator<DetectorT, OptionsT>> bVar, @ClientPriority int i10) {
            this.zza = cls;
            this.zzb = bVar;
            this.zzc = i10;
        }

        @ClientPriority
        public final int zza() {
            return this.zzc;
        }

        public final b zzb() {
            return this.zzb;
        }

        public final Class zzc() {
            return this.zza;
        }
    }

    public MultiFlavorDetectorCreator(Set set) {
        HashMap map = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Registration registration = (Registration) it.next();
            Class clsZzc = registration.zzc();
            if (this.zza.containsKey(clsZzc)) {
                int iZza = registration.zza();
                Integer num = (Integer) map.get(clsZzc);
                C3247p.h(num);
                if (iZza >= num.intValue()) {
                }
            }
            this.zza.put(clsZzc, registration.zzb());
            map.put(clsZzc, Integer.valueOf(registration.zza()));
        }
    }

    @NonNull
    public static synchronized MultiFlavorDetectorCreator getInstance() {
        return (MultiFlavorDetectorCreator) MlKitContext.getInstance().get(MultiFlavorDetectorCreator.class);
    }

    @NonNull
    public <DetectorT extends MultiFlavorDetector, OptionsT extends DetectorOptions<DetectorT>> DetectorT create(@NonNull OptionsT optionst) {
        b bVar = (b) this.zza.get(optionst.getClass());
        C3247p.h(bVar);
        return (DetectorT) ((DetectorCreator) bVar.get()).create(optionst);
    }
}
