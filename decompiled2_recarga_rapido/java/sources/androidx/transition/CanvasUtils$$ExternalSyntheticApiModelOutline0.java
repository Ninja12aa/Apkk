package androidx.transition;

import android.adservices.measurement.DeletionRequest;
import android.adservices.measurement.WebSourceParams;
import android.adservices.measurement.WebSourceRegistrationRequest;
import android.adservices.measurement.WebTriggerParams;
import android.adservices.measurement.WebTriggerRegistrationRequest;
import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.util.AttributeSet;
import android.webkit.TracingConfig;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* compiled from: D8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class CanvasUtils$$ExternalSyntheticApiModelOutline0 {
    public static /* synthetic */ DeletionRequest.Builder m() {
        return new DeletionRequest.Builder();
    }

    public static /* synthetic */ WebSourceParams.Builder m(Uri uri) {
        return new WebSourceParams.Builder(uri);
    }

    public static /* synthetic */ WebSourceRegistrationRequest.Builder m(List list, Uri uri) {
        return new WebSourceRegistrationRequest.Builder(list, uri);
    }

    /* renamed from: m */
    public static /* synthetic */ WebTriggerParams.Builder m298m(Uri uri) {
        return new WebTriggerParams.Builder(uri);
    }

    /* renamed from: m */
    public static /* synthetic */ WebTriggerRegistrationRequest.Builder m299m(List list, Uri uri) {
        return new WebTriggerRegistrationRequest.Builder(list, uri);
    }

    /* renamed from: m */
    public static /* synthetic */ GetTopicsRequest.Builder m300m() {
        return new GetTopicsRequest.Builder();
    }

    public static /* bridge */ /* synthetic */ GetTopicsResponse m(Object obj) {
        return (GetTopicsResponse) obj;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ Topic m301m(Object obj) {
        return (Topic) obj;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ TopicsManager m302m(Object obj) {
        return (TopicsManager) obj;
    }

    /* renamed from: m */
    public static /* synthetic */ TracingConfig.Builder m306m() {
        return new TracingConfig.Builder();
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ Class m313m() {
        return TopicsManager.class;
    }

    /* renamed from: m */
    public static /* synthetic */ void m315m() {
    }

    public static /* bridge */ /* synthetic */ void m(RecyclerView recyclerView, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
        recyclerView.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i2);
    }

    public static /* synthetic */ void m$1() {
    }

    public static /* synthetic */ void m$2() {
    }

    public static /* synthetic */ void m$3() {
    }
}
