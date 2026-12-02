package coil.decode;

import android.adservices.measurement.DeletionRequest;
import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import android.app.Activity;
import android.app.ApplicationExitInfo;
import android.app.job.JobInfo;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.view.DisplayCutout;
import java.util.concurrent.CompletableFuture;

/* compiled from: D8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class Options$$ExternalSyntheticApiModelOutline0 {
    public static /* synthetic */ DeletionRequest.Builder m() {
        return new DeletionRequest.Builder();
    }

    /* renamed from: m */
    public static /* synthetic */ GetTopicsRequest.Builder m3912m() {
        return new GetTopicsRequest.Builder();
    }

    public static /* bridge */ /* synthetic */ GetTopicsResponse m(Object obj) {
        return (GetTopicsResponse) obj;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ Topic m3913m(Object obj) {
        return (Topic) obj;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ TopicsManager m3914m(Object obj) {
        return (TopicsManager) obj;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ ApplicationExitInfo m3915m(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* synthetic */ JobInfo.TriggerContentUri m(Uri uri, int i) {
        return new JobInfo.TriggerContentUri(uri, i);
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ ImageDecoder.Source m3917m(Object obj) {
        return (ImageDecoder.Source) obj;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ DisplayCutout m3919m(Object obj) {
        return (DisplayCutout) obj;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ Class m3920m() {
        return TopicsManager.class;
    }

    /* renamed from: m */
    public static /* synthetic */ CompletableFuture m3923m() {
        return new CompletableFuture();
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ CompletableFuture m3924m(Object obj) {
        return (CompletableFuture) obj;
    }

    /* renamed from: m */
    public static /* synthetic */ void m3925m() {
    }

    public static /* bridge */ /* synthetic */ boolean m(Activity activity) {
        return activity.isInMultiWindowMode();
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ boolean m3929m(Object obj) {
        return obj instanceof DisplayCutout;
    }

    public static /* synthetic */ void m$1() {
    }

    public static /* synthetic */ void m$2() {
    }
}
