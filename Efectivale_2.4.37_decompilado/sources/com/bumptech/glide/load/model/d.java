package com.bumptech.glide.load.model;

import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d implements Headers {

    /* renamed from: c, reason: collision with root package name */
    private final Map f6424c;

    /* renamed from: d, reason: collision with root package name */
    private volatile Map f6425d;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: d, reason: collision with root package name */
        private static final String f6426d;

        /* renamed from: e, reason: collision with root package name */
        private static final Map f6427e;

        /* renamed from: a, reason: collision with root package name */
        private boolean f6428a = true;

        /* renamed from: b, reason: collision with root package name */
        private Map f6429b = f6427e;

        /* renamed from: c, reason: collision with root package name */
        private boolean f6430c = true;

        static {
            String b7 = b();
            f6426d = b7;
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(b7)) {
                hashMap.put("User-Agent", Collections.singletonList(new b(b7)));
            }
            f6427e = DesugarCollections.unmodifiableMap(hashMap);
        }

        static String b() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i6 = 0; i6 < length; i6++) {
                char charAt = property.charAt(i6);
                if ((charAt > 31 || charAt == '\t') && charAt < 127) {
                    sb.append(charAt);
                } else {
                    sb.append('?');
                }
            }
            return sb.toString();
        }

        public d a() {
            this.f6428a = true;
            return new d(this.f6429b);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class b implements LazyHeaderFactory {

        /* renamed from: a, reason: collision with root package name */
        private final String f6431a;

        b(String str) {
            this.f6431a = str;
        }

        @Override // com.bumptech.glide.load.model.LazyHeaderFactory
        public String a() {
            return this.f6431a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f6431a.equals(((b) obj).f6431a);
            }
            return false;
        }

        public int hashCode() {
            return this.f6431a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f6431a + "'}";
        }
    }

    d(Map map) {
        this.f6424c = DesugarCollections.unmodifiableMap(map);
    }

    private String b(List list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            String a7 = ((LazyHeaderFactory) list.get(i6)).a();
            if (!TextUtils.isEmpty(a7)) {
                sb.append(a7);
                if (i6 != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }

    private Map c() {
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f6424c.entrySet()) {
            String b7 = b((List) entry.getValue());
            if (!TextUtils.isEmpty(b7)) {
                hashMap.put((String) entry.getKey(), b7);
            }
        }
        return hashMap;
    }

    @Override // com.bumptech.glide.load.model.Headers
    public Map a() {
        if (this.f6425d == null) {
            synchronized (this) {
                try {
                    if (this.f6425d == null) {
                        this.f6425d = DesugarCollections.unmodifiableMap(c());
                    }
                } finally {
                }
            }
        }
        return this.f6425d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f6424c.equals(((d) obj).f6424c);
        }
        return false;
    }

    public int hashCode() {
        return this.f6424c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f6424c + '}';
    }
}
