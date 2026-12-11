package io.opentelemetry.exporter.internal.http;

/* loaded from: classes4.dex */
public interface HttpSenderProvider {
    HttpSender createSender(HttpSenderConfig httpSenderConfig);
}
