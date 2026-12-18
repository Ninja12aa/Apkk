package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class GlideExperiments {
    private final Map experiments;

    /* loaded from: classes.dex */
    interface Experiment {
    }

    GlideExperiments(Builder builder) {
        this.experiments = Collections.unmodifiableMap(new HashMap(builder.experiments));
    }

    public boolean isEnabled(Class<? extends Experiment> cls) {
        return this.experiments.containsKey(cls);
    }

    /* loaded from: classes.dex */
    static final class Builder {
        private final Map experiments = new HashMap();

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder update(Experiment experiment, boolean z) {
            if (z) {
                add(experiment);
                return this;
            }
            this.experiments.remove(experiment.getClass());
            return this;
        }

        Builder add(Experiment experiment) {
            this.experiments.put(experiment.getClass(), experiment);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public GlideExperiments build() {
            return new GlideExperiments(this);
        }
    }
}
