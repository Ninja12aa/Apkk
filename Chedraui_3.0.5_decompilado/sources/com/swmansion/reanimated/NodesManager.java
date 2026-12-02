package com.swmansion.reanimated;

import android.util.SparseArray;
import androidx.core.app.NotificationCompat;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.core.ReactChoreographer;
import com.facebook.react.uimanager.GuardedFrameCallback;
import com.facebook.react.uimanager.ReactShadowNode;
import com.facebook.react.uimanager.UIImplementation;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.UIManagerReanimatedHelper;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.EventDispatcherListener;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import com.swmansion.reanimated.nodes.AlwaysNode;
import com.swmansion.reanimated.nodes.BezierNode;
import com.swmansion.reanimated.nodes.BlockNode;
import com.swmansion.reanimated.nodes.CallFuncNode;
import com.swmansion.reanimated.nodes.ClockNode;
import com.swmansion.reanimated.nodes.ClockOpNode;
import com.swmansion.reanimated.nodes.ConcatNode;
import com.swmansion.reanimated.nodes.CondNode;
import com.swmansion.reanimated.nodes.DebugNode;
import com.swmansion.reanimated.nodes.EventNode;
import com.swmansion.reanimated.nodes.FunctionNode;
import com.swmansion.reanimated.nodes.JSCallNode;
import com.swmansion.reanimated.nodes.Node;
import com.swmansion.reanimated.nodes.NoopNode;
import com.swmansion.reanimated.nodes.OperatorNode;
import com.swmansion.reanimated.nodes.ParamNode;
import com.swmansion.reanimated.nodes.PropsNode;
import com.swmansion.reanimated.nodes.SetNode;
import com.swmansion.reanimated.nodes.StyleNode;
import com.swmansion.reanimated.nodes.TransformNode;
import com.swmansion.reanimated.nodes.ValueNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class NodesManager implements EventDispatcherListener {
    private static final Double ZERO = Double.valueOf(0.0d);
    public double currentFrameTimeMs;
    private final GuardedFrameCallback mChoreographerCallback;
    private final ReactContext mContext;
    private final UIManagerModule.CustomEventNamesResolver mCustomEventNamesResolver;
    private final DeviceEventManagerModule.RCTDeviceEventEmitter mEventEmitter;
    private final NoopNode mNoopNode;
    private final ReactChoreographer mReactChoreographer;
    private final UIImplementation mUIImplementation;
    private final UIManagerModule mUIManager;
    private boolean mWantRunUpdates;
    public final UpdateContext updateContext;
    private final SparseArray<Node> mAnimatedNodes = new SparseArray<>();
    private final Map<String, EventNode> mEventMapping = new HashMap();
    private final AtomicBoolean mCallbackPosted = new AtomicBoolean();
    private List<OnAnimationFrame> mFrameCallbacks = new ArrayList();
    private ConcurrentLinkedQueue<Event> mEventQueue = new ConcurrentLinkedQueue<>();
    public Set<String> uiProps = Collections.emptySet();
    public Set<String> nativeProps = Collections.emptySet();
    private Queue<NativeUpdateOperation> mOperationsInBatch = new LinkedList();

    /* loaded from: classes2.dex */
    public interface OnAnimationFrame {
        void onAnimationFrame();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class NativeUpdateOperation {
        public WritableMap mNativeProps;
        public int mViewTag;

        public NativeUpdateOperation(int viewTag, WritableMap nativeProps) {
            this.mViewTag = viewTag;
            this.mNativeProps = nativeProps;
        }
    }

    public NodesManager(ReactContext context) {
        this.mContext = context;
        UIManagerModule uIManagerModule = (UIManagerModule) context.getNativeModule(UIManagerModule.class);
        this.mUIManager = uIManagerModule;
        this.updateContext = new UpdateContext();
        this.mUIImplementation = uIManagerModule.getUIImplementation();
        this.mCustomEventNamesResolver = uIManagerModule.getDirectEventNamesResolver();
        this.mEventEmitter = (DeviceEventManagerModule.RCTDeviceEventEmitter) context.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
        this.mReactChoreographer = ReactChoreographer.getInstance();
        this.mChoreographerCallback = new GuardedFrameCallback(context) { // from class: com.swmansion.reanimated.NodesManager.1
            @Override // com.facebook.react.uimanager.GuardedFrameCallback
            protected void doFrameGuarded(long frameTimeNanos) {
                NodesManager.this.onAnimationFrame(frameTimeNanos);
            }
        };
        this.mNoopNode = new NoopNode(this);
        uIManagerModule.getEventDispatcher().addListener(this);
    }

    public void onHostPause() {
        if (this.mCallbackPosted.get()) {
            stopUpdatingOnAnimationFrame();
            this.mCallbackPosted.set(true);
        }
    }

    public void onHostResume() {
        if (this.mCallbackPosted.getAndSet(false)) {
            startUpdatingOnAnimationFrame();
        }
    }

    private void startUpdatingOnAnimationFrame() {
        if (this.mCallbackPosted.getAndSet(true)) {
            return;
        }
        this.mReactChoreographer.postFrameCallback(ReactChoreographer.CallbackType.NATIVE_ANIMATED_MODULE, this.mChoreographerCallback);
    }

    private void stopUpdatingOnAnimationFrame() {
        if (this.mCallbackPosted.getAndSet(false)) {
            this.mReactChoreographer.removeFrameCallback(ReactChoreographer.CallbackType.NATIVE_ANIMATED_MODULE, this.mChoreographerCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAnimationFrame(long frameTimeNanos) {
        this.currentFrameTimeMs = frameTimeNanos / 1000000.0d;
        while (!this.mEventQueue.isEmpty()) {
            handleEvent(this.mEventQueue.poll());
        }
        if (!this.mFrameCallbacks.isEmpty()) {
            List<OnAnimationFrame> list = this.mFrameCallbacks;
            this.mFrameCallbacks = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                list.get(i).onAnimationFrame();
            }
        }
        if (this.mWantRunUpdates) {
            Node.runUpdates(this.updateContext);
        }
        if (!this.mOperationsInBatch.isEmpty()) {
            final Queue<NativeUpdateOperation> queue = this.mOperationsInBatch;
            this.mOperationsInBatch = new LinkedList();
            ReactContext reactContext = this.mContext;
            reactContext.runOnNativeModulesQueueThread(new GuardedRunnable(reactContext) { // from class: com.swmansion.reanimated.NodesManager.2
                @Override // com.facebook.react.bridge.GuardedRunnable
                public void runGuarded() {
                    boolean isOperationQueueEmpty = UIManagerReanimatedHelper.isOperationQueueEmpty(NodesManager.this.mUIImplementation);
                    while (!queue.isEmpty()) {
                        NativeUpdateOperation nativeUpdateOperation = (NativeUpdateOperation) queue.remove();
                        ReactShadowNode resolveShadowNode = NodesManager.this.mUIImplementation.resolveShadowNode(nativeUpdateOperation.mViewTag);
                        if (resolveShadowNode != null) {
                            NodesManager.this.mUIManager.updateView(nativeUpdateOperation.mViewTag, resolveShadowNode.getViewClass(), nativeUpdateOperation.mNativeProps);
                        }
                    }
                    if (isOperationQueueEmpty) {
                        NodesManager.this.mUIImplementation.dispatchViewUpdates(-1);
                    }
                }
            });
        }
        this.mCallbackPosted.set(false);
        this.mWantRunUpdates = false;
        if (this.mFrameCallbacks.isEmpty() && this.mEventQueue.isEmpty()) {
            return;
        }
        startUpdatingOnAnimationFrame();
    }

    public Object getNodeValue(int nodeID) {
        Node node = this.mAnimatedNodes.get(nodeID);
        if (node != null) {
            return node.value();
        }
        return ZERO;
    }

    public <T extends Node> T findNodeById(int id, Class<T> type) {
        T t = (T) this.mAnimatedNodes.get(id);
        if (t == null) {
            if (type == Node.class || type == ValueNode.class) {
                return this.mNoopNode;
            }
            throw new IllegalArgumentException("Requested node with id " + id + " of type " + type + " cannot be found");
        }
        if (type.isInstance(t)) {
            return t;
        }
        throw new IllegalArgumentException("Node with id " + id + " is of incompatible type " + t.getClass() + ", requested type was " + type);
    }

    public void createNode(int nodeID, ReadableMap config) {
        Node callFuncNode;
        if (this.mAnimatedNodes.get(nodeID) != null) {
            throw new JSApplicationIllegalArgumentException("Animated node with ID " + nodeID + " already exists");
        }
        String string = config.getString("type");
        if ("props".equals(string)) {
            callFuncNode = new PropsNode(nodeID, config, this, this.mUIImplementation);
        } else if ("style".equals(string)) {
            callFuncNode = new StyleNode(nodeID, config, this);
        } else if (ViewProps.TRANSFORM.equals(string)) {
            callFuncNode = new TransformNode(nodeID, config, this);
        } else if ("value".equals(string)) {
            callFuncNode = new ValueNode(nodeID, config, this);
        } else if ("block".equals(string)) {
            callFuncNode = new BlockNode(nodeID, config, this);
        } else if ("cond".equals(string)) {
            callFuncNode = new CondNode(nodeID, config, this);
        } else if ("op".equals(string)) {
            callFuncNode = new OperatorNode(nodeID, config, this);
        } else if ("set".equals(string)) {
            callFuncNode = new SetNode(nodeID, config, this);
        } else if ("debug".equals(string)) {
            callFuncNode = new DebugNode(nodeID, config, this);
        } else if ("clock".equals(string)) {
            callFuncNode = new ClockNode(nodeID, config, this);
        } else if ("clockStart".equals(string)) {
            callFuncNode = new ClockOpNode.ClockStartNode(nodeID, config, this);
        } else if ("clockStop".equals(string)) {
            callFuncNode = new ClockOpNode.ClockStopNode(nodeID, config, this);
        } else if ("clockTest".equals(string)) {
            callFuncNode = new ClockOpNode.ClockTestNode(nodeID, config, this);
        } else if (NotificationCompat.CATEGORY_CALL.equals(string)) {
            callFuncNode = new JSCallNode(nodeID, config, this);
        } else if ("bezier".equals(string)) {
            callFuncNode = new BezierNode(nodeID, config, this);
        } else if (NotificationCompat.CATEGORY_EVENT.equals(string)) {
            callFuncNode = new EventNode(nodeID, config, this);
        } else if (ReactScrollViewHelper.OVER_SCROLL_ALWAYS.equals(string)) {
            callFuncNode = new AlwaysNode(nodeID, config, this);
        } else if ("concat".equals(string)) {
            callFuncNode = new ConcatNode(nodeID, config, this);
        } else if ("param".equals(string)) {
            callFuncNode = new ParamNode(nodeID, config, this);
        } else if ("func".equals(string)) {
            callFuncNode = new FunctionNode(nodeID, config, this);
        } else if ("callfunc".equals(string)) {
            callFuncNode = new CallFuncNode(nodeID, config, this);
        } else {
            throw new JSApplicationIllegalArgumentException("Unsupported node type: " + string);
        }
        this.mAnimatedNodes.put(nodeID, callFuncNode);
    }

    public void dropNode(int tag) {
        this.mAnimatedNodes.remove(tag);
    }

    public void connectNodes(int parentID, int childID) {
        Node node = this.mAnimatedNodes.get(parentID);
        Node node2 = this.mAnimatedNodes.get(childID);
        if (node2 == null) {
            throw new JSApplicationIllegalArgumentException("Animated node with ID " + childID + " does not exists");
        }
        node.addChild(node2);
    }

    public void disconnectNodes(int parentID, int childID) {
        Node node = this.mAnimatedNodes.get(parentID);
        Node node2 = this.mAnimatedNodes.get(childID);
        if (node2 == null) {
            throw new JSApplicationIllegalArgumentException("Animated node with ID " + childID + " does not exists");
        }
        node.removeChild(node2);
    }

    public void connectNodeToView(int nodeID, int viewTag) {
        Node node = this.mAnimatedNodes.get(nodeID);
        if (node == null) {
            throw new JSApplicationIllegalArgumentException("Animated node with ID " + nodeID + " does not exists");
        }
        if (!(node instanceof PropsNode)) {
            throw new JSApplicationIllegalArgumentException("Animated node connected to view should beof type " + PropsNode.class.getName());
        }
        ((PropsNode) node).connectToView(viewTag);
    }

    public void disconnectNodeFromView(int nodeID, int viewTag) {
        Node node = this.mAnimatedNodes.get(nodeID);
        if (node == null) {
            throw new JSApplicationIllegalArgumentException("Animated node with ID " + nodeID + " does not exists");
        }
        if (!(node instanceof PropsNode)) {
            throw new JSApplicationIllegalArgumentException("Animated node connected to view should beof type " + PropsNode.class.getName());
        }
        ((PropsNode) node).disconnectFromView(viewTag);
    }

    public void enqueueUpdateViewOnNativeThread(int viewTag, WritableMap nativeProps) {
        this.mOperationsInBatch.add(new NativeUpdateOperation(viewTag, nativeProps));
    }

    public void attachEvent(int viewTag, String eventName, int eventNodeID) {
        String str = viewTag + eventName;
        EventNode eventNode = (EventNode) this.mAnimatedNodes.get(eventNodeID);
        if (eventNode == null) {
            throw new JSApplicationIllegalArgumentException("Event node " + eventNodeID + " does not exists");
        }
        if (this.mEventMapping.containsKey(str)) {
            throw new JSApplicationIllegalArgumentException("Event handler already set for the given view and event type");
        }
        this.mEventMapping.put(str, eventNode);
    }

    public void detachEvent(int viewTag, String eventName, int eventNodeID) {
        this.mEventMapping.remove(viewTag + eventName);
    }

    public void configureProps(Set<String> nativePropsSet, Set<String> uiPropsSet) {
        this.nativeProps = nativePropsSet;
        this.uiProps = uiPropsSet;
    }

    public void getValue(int nodeID, Callback callback) {
        callback.invoke(this.mAnimatedNodes.get(nodeID).value());
    }

    public void postRunUpdatesAfterAnimation() {
        this.mWantRunUpdates = true;
        startUpdatingOnAnimationFrame();
    }

    public void postOnAnimation(OnAnimationFrame onAnimationFrame) {
        this.mFrameCallbacks.add(onAnimationFrame);
        startUpdatingOnAnimationFrame();
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcherListener
    public void onEventDispatch(Event event) {
        if (UiThreadUtil.isOnUiThread()) {
            handleEvent(event);
        } else {
            this.mEventQueue.offer(event);
            startUpdatingOnAnimationFrame();
        }
    }

    private void handleEvent(Event event) {
        if (this.mEventMapping.isEmpty()) {
            return;
        }
        String resolveCustomEventName = this.mCustomEventNamesResolver.resolveCustomEventName(event.getEventName());
        EventNode eventNode = this.mEventMapping.get(event.getViewTag() + resolveCustomEventName);
        if (eventNode != null) {
            event.dispatch(eventNode);
        }
    }

    public void sendEvent(String name, WritableMap body) {
        this.mEventEmitter.emit(name, body);
    }

    public void setValue(int nodeID, Double newValue) {
        Node node = this.mAnimatedNodes.get(nodeID);
        if (node != null) {
            ((ValueNode) node).setValue(newValue);
        }
    }
}
