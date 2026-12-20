package com.fasterxml.jackson.core;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class JsonFactory implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final J4.a f17021b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J4.a f17022a;

    public enum Feature {
        INTERN_FIELD_NAMES(true),
        CANONICALIZE_FIELD_NAMES(true),
        FAIL_ON_SYMBOL_HASH_OVERFLOW(true),
        USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING(true);

        private final boolean _defaultState;

        Feature(boolean z10) {
            this._defaultState = z10;
        }

        public static int collectDefaults() {
            int mask = 0;
            for (Feature feature : values()) {
                if (feature.enabledByDefault()) {
                    mask |= feature.getMask();
                }
            }
            return mask;
        }

        public boolean enabledByDefault() {
            return this._defaultState;
        }

        public boolean enabledIn(int i10) {
            return (i10 & getMask()) != 0;
        }

        public int getMask() {
            return 1 << ordinal();
        }
    }

    static {
        Feature.collectDefaults();
        JsonParser$Feature.collectDefaults();
        JsonGenerator$Feature.collectDefaults();
        f17021b = L4.b.f4544d;
    }

    public JsonFactory() {
        this(null);
    }

    public JsonFactory(JsonFactory jsonFactory, a aVar) {
        K4.b.a();
        K4.a.a();
        this.f17022a = f17021b;
        jsonFactory.getClass();
        this.f17022a = jsonFactory.f17022a;
    }

    public JsonFactory(a aVar) {
        K4.b.a();
        K4.a.a();
        this.f17022a = f17021b;
    }
}
