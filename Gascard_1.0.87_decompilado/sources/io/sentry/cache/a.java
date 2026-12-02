package io.sentry.cache;

import io.flutter.plugins.googlemaps.r;
import io.sentry.ISerializer;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.W0;
import io.sentry.android.core.Z;
import io.sentry.util.LazyEvaluator;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: X, reason: collision with root package name */
    public static final Charset f9810X = Charset.forName("UTF-8");

    /* renamed from: H, reason: collision with root package name */
    public final SentryOptions f9811H;

    /* renamed from: L, reason: collision with root package name */
    public final LazyEvaluator f9812L = new LazyEvaluator(new Z(10, this));

    /* renamed from: M, reason: collision with root package name */
    public final r f9813M;

    /* renamed from: Q, reason: collision with root package name */
    public final int f9814Q;

    /* JADX WARN: Type inference failed for: r4v1, types: [io.flutter.plugins.googlemaps.r, java.lang.Object] */
    public a(SentryOptions sentryOptions, String str, int i6) {
        this.f9811H = sentryOptions;
        ?? obj = new Object();
        obj.f8262H = new File(str);
        this.f9813M = obj;
        this.f9814Q = i6;
    }

    public final SentryEnvelope d(File file) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                SentryEnvelope d6 = ((ISerializer) this.f9812L.a()).d(bufferedInputStream);
                bufferedInputStream.close();
                return d6;
            } finally {
            }
        } catch (IOException e5) {
            this.f9811H.getLogger().E(SentryLevel.ERROR, "Failed to deserialize the envelope.", e5);
            return null;
        }
    }

    public final Session e(W0 w02) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(w02.g()), f9810X));
            try {
                Session session = (Session) ((ISerializer) this.f9812L.a()).a(bufferedReader, Session.class);
                bufferedReader.close();
                return session;
            } finally {
            }
        } catch (Throwable th) {
            this.f9811H.getLogger().E(SentryLevel.ERROR, "Failed to deserialize the session.", th);
            return null;
        }
    }
}
