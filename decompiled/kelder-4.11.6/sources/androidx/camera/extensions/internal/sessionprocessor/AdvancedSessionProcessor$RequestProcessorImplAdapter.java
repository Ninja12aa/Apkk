package androidx.camera.extensions.internal.sessionprocessor;

import D.I0;
import Y2.AbstractC0554v0;
import android.media.Image;
import androidx.camera.extensions.impl.advanced.ImageProcessorImpl;
import androidx.camera.extensions.impl.advanced.ImageReferenceImpl;
import androidx.camera.extensions.impl.advanced.RequestProcessorImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class AdvancedSessionProcessor$RequestProcessorImplAdapter implements RequestProcessorImpl {
    private final I0 mRequestProcessor;
    final /* synthetic */ a this$0;

    public AdvancedSessionProcessor$RequestProcessorImplAdapter(a aVar, I0 i02) {
        this.mRequestProcessor = i02;
    }

    public void abortCaptures() {
        throw null;
    }

    public void setImageProcessor(int i5, final ImageProcessorImpl imageProcessorImpl) {
        new Object(imageProcessorImpl) { // from class: androidx.camera.extensions.internal.sessionprocessor.AdvancedSessionProcessor$ImageProcessorAdapter
            private final ImageProcessorImpl mImpl;

            {
                this.mImpl = imageProcessorImpl;
            }

            public void onNextImageAvailable(int i6, long j, final c cVar, String str) {
                this.mImpl.onNextImageAvailable(i6, j, new ImageReferenceImpl(cVar) { // from class: androidx.camera.extensions.internal.sessionprocessor.AdvancedSessionProcessor$ImageReferenceImplAdapter
                    private final c mImageReference;

                    public boolean decrement() {
                        throw null;
                    }

                    public Image get() {
                        throw null;
                    }

                    public boolean increment() {
                        throw null;
                    }
                }, str);
            }
        };
        throw null;
    }

    public int setRepeating(RequestProcessorImpl.Request request, RequestProcessorImpl.Callback callback) {
        new AdvancedSessionProcessor$RequestAdapter(request);
        new AdvancedSessionProcessor$CallbackAdapter(callback);
        throw null;
    }

    public void stopRepeating() {
        throw null;
    }

    public int submit(RequestProcessorImpl.Request request, RequestProcessorImpl.Callback callback) {
        I0 i02 = this.mRequestProcessor;
        AdvancedSessionProcessor$RequestAdapter advancedSessionProcessor$RequestAdapter = new AdvancedSessionProcessor$RequestAdapter(request);
        AdvancedSessionProcessor$CallbackAdapter advancedSessionProcessor$CallbackAdapter = new AdvancedSessionProcessor$CallbackAdapter(callback);
        AbstractC0554v0 abstractC0554v0 = (AbstractC0554v0) i02;
        abstractC0554v0.getClass();
        return abstractC0554v0.a(Arrays.asList(advancedSessionProcessor$RequestAdapter), advancedSessionProcessor$CallbackAdapter);
    }

    public int submit(List<RequestProcessorImpl.Request> list, RequestProcessorImpl.Callback callback) {
        ArrayList arrayList = new ArrayList();
        Iterator<RequestProcessorImpl.Request> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new AdvancedSessionProcessor$RequestAdapter(it.next()));
        }
        return ((AbstractC0554v0) this.mRequestProcessor).a(arrayList, new AdvancedSessionProcessor$CallbackAdapter(callback));
    }
}
