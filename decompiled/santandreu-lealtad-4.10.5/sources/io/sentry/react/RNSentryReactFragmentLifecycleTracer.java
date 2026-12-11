package io.sentry.react;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.EventDispatcherListener;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.BuildInfoProvider;
import io.sentry.android.core.internal.util.FirstDrawDoneListener;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class RNSentryReactFragmentLifecycleTracer extends FragmentManager.FragmentLifecycleCallbacks {
    private final BuildInfoProvider buildInfoProvider;
    private final Runnable emitNewFrameEvent;
    private final Map<Fragment, EventDispatcherListenerWrapper> listenerWrapperMap = new HashMap();
    private final ILogger logger;

    public RNSentryReactFragmentLifecycleTracer(BuildInfoProvider buildInfoProvider, Runnable runnable, ILogger iLogger) {
        this.buildInfoProvider = buildInfoProvider;
        this.emitNewFrameEvent = runnable;
        this.logger = iLogger;
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentViewCreated(FragmentManager fragmentManager, final Fragment fragment, final View view, Bundle bundle) {
        if (!"com.swmansion.rnscreens.ScreenStackFragment".equals(fragment.getClass().getCanonicalName())) {
            this.logger.log(SentryLevel.DEBUG, "Fragment is not a ScreenStackFragment, won't listen for the first draw.", new Object[0]);
            return;
        }
        if (!(view instanceof ViewGroup)) {
            this.logger.log(SentryLevel.WARNING, "Fragment view is not a ViewGroup, won't listen for the first draw.", new Object[0]);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getChildCount() == 0) {
            this.logger.log(SentryLevel.WARNING, "Fragment view has no children, won't listen for the first draw.", new Object[0]);
            return;
        }
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null || !(childAt.getContext() instanceof ReactContext)) {
            this.logger.log(SentryLevel.WARNING, "Fragment view has no ReactContext, won't listen for the first draw.", new Object[0]);
            return;
        }
        int id = childAt.getId();
        if (id == -1) {
            this.logger.log(SentryLevel.WARNING, "Screen has no id, won't listen for the first draw.", new Object[0]);
            return;
        }
        EventDispatcher eventDispatcherForReactTag = getEventDispatcherForReactTag(childAt, id);
        if (eventDispatcherForReactTag == null) {
            this.logger.log(SentryLevel.WARNING, "Screen has no event dispatcher, won't listen for the first draw.", new Object[0]);
            return;
        }
        EventDispatcherListenerWrapper eventDispatcherListenerWrapper = new EventDispatcherListenerWrapper(eventDispatcherForReactTag) { // from class: io.sentry.react.RNSentryReactFragmentLifecycleTracer.1
            @Override // com.facebook.react.uimanager.events.EventDispatcherListener
            public void onEventDispatch(Event event) {
                if ("com.swmansion.rnscreens.events.ScreenAppearEvent".equals(event.getClass().getCanonicalName())) {
                    this.dispatcher.removeListener(this);
                    RNSentryReactFragmentLifecycleTracer.this.listenerWrapperMap.remove(fragment);
                    FirstDrawDoneListener.registerForNextDraw(view, RNSentryReactFragmentLifecycleTracer.this.emitNewFrameEvent, RNSentryReactFragmentLifecycleTracer.this.buildInfoProvider);
                }
            }
        };
        eventDispatcherForReactTag.addListener(eventDispatcherListenerWrapper);
        this.listenerWrapperMap.put(fragment, eventDispatcherListenerWrapper);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentViewDestroyed(fragmentManager, fragment);
        EventDispatcherListenerWrapper eventDispatcherListenerWrapper = this.listenerWrapperMap.get(fragment);
        if (eventDispatcherListenerWrapper == null || eventDispatcherListenerWrapper.dispatcher == null) {
            return;
        }
        eventDispatcherListenerWrapper.dispatcher.removeListener(eventDispatcherListenerWrapper);
        this.listenerWrapperMap.remove(fragment);
    }

    static abstract class EventDispatcherListenerWrapper implements EventDispatcherListener {
        protected final EventDispatcher dispatcher;

        public EventDispatcherListenerWrapper(EventDispatcher eventDispatcher) {
            this.dispatcher = eventDispatcher;
        }
    }

    private static EventDispatcher getEventDispatcherForReactTag(View view, int i) {
        return UIManagerHelper.getEventDispatcherForReactTag(UIManagerHelper.getReactContext(view), i);
    }
}
