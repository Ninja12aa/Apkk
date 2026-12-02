package org.bouncycastle.jcajce.util;

import j$.util.DesugarCollections;
import java.security.PrivateKey;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class PrivateKeyAnnotator {
    public static AnnotatedPrivateKey annotate(PrivateKey privateKey, String str) {
        return new AnnotatedPrivateKey(privateKey, str);
    }

    public static AnnotatedPrivateKey annotate(PrivateKey privateKey, Map<String, Object> map) {
        return new AnnotatedPrivateKey(privateKey, (Map<String, Object>) DesugarCollections.unmodifiableMap(new HashMap(map)));
    }
}
